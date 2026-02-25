package com.amar.banktest.models

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.abs
import kotlin.math.max

/**
 * Extension to snap the closest child to the vertical center of the RecyclerView.
 */
fun RecyclerView.snapToCenter() {
    val centerY = height / 2
    var closestChild: View? = null
    var closestDistance = Int.MAX_VALUE

    for (i in 0 until childCount) {
        val child = getChildAt(i)
        val childCenter = (child.top + child.bottom) / 2
        val distance = childCenter - centerY

        if (abs(distance) < abs(closestDistance)) {
            closestDistance = distance
            closestChild = child
        }
    }

    closestChild?.let {
        smoothScrollBy(0, closestDistance)
    }
}

/**
 * Extension to apply a focal scaling and elevation effect based on center proximity.
 */
fun RecyclerView.applyScaleEffect() {
    val centerY = height / 2f
    val minScale = 0.72f
    val minAlpha = 0.5f

    for (i in 0 until childCount) {
        val child = getChildAt(i)

        val childCenterY = (child.top + child.bottom) / 2f
        val distance = abs(centerY - childCenterY)

        // Calculate scale based on distance from center
        val scale = 1f - (distance / height)
        val scaleFactor = max(minScale, scale)

        child.scaleX = scaleFactor
        child.scaleY = scaleFactor

        // Optional Alpha transition based on scale
        val alphaFactor = minAlpha + (scaleFactor - minScale) / (1f - minScale) * (1f - minAlpha)
        child.alpha = 1f // Keeping alpha at 1.0 as per your original logic, or use alphaFactor

        // translationZ ensures the "focused" item stays on top of the stack
        child.translationZ = scaleFactor * 50
    }
}