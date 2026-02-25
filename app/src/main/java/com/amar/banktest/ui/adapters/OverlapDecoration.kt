package com.amar.banktest.ui.adapters

import android.view.View
import androidx.recyclerview.widget.RecyclerView

class OverlapDecoration(private val overlapHeight: Int) :
    RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: android.graphics.Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        if (parent.getChildAdapterPosition(view) != 0) {
            outRect.top = -overlapHeight
        }
    }
}