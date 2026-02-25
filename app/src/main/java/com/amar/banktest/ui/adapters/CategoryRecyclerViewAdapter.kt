package com.amar.banktest.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.amar.banktest.R
import com.amar.banktest.models.CategoryItem

interface OnCategoryItemClicked {
    fun onCategoryClicked(position: Int)
}
class CategoryRecyclerViewAdapter(
    private var context: Context,
    private var items: List<CategoryItem>,
    private var listener: OnCategoryItemClicked
) :
    RecyclerView.Adapter<CategoryRecyclerViewAdapter.MenuViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return MenuViewHolder(inflater, parent)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(context,items[position], listener)
    }

    override fun getItemCount(): Int = items.size

    fun setData(list: List<CategoryItem>) {
        this.items = list
        notifyDataSetChanged()
    }

    class MenuViewHolder(inflater: LayoutInflater, parent: ViewGroup) :

        RecyclerView.ViewHolder(inflater.inflate(R.layout.category_list_item, parent, false)) {

        private var titleTV: TextView = itemView.findViewById(R.id.titleTV)

        fun bind(
            context: Context,
            categoryItem: CategoryItem,
            listener: OnCategoryItemClicked
        ) {

            titleTV.text = categoryItem.title

            if (categoryItem.is_selected) {
                titleTV.setTextColor(ContextCompat.getColor(context, R.color.white))
                titleTV.background = ContextCompat.getDrawable(context, R.drawable.secondary_button_background)
            } else {
                titleTV.setTextColor(ContextCompat.getColor(context, R.color.text_color_primary))
                titleTV.background = null
            }
            itemView.setOnClickListener {
                listener.onCategoryClicked(bindingAdapterPosition)
            }

        }
    }
}