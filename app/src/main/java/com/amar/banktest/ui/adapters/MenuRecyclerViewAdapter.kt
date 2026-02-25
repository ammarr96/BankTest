package com.amar.banktest.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.amar.banktest.R
import com.amar.banktest.models.MenuItem

interface OnMenuItemClicked {
    fun onMenuClicked(menuItem: MenuItem)
}
class MenuRecyclerViewAdapter(
    private var items: List<MenuItem>,
    private var listener: OnMenuItemClicked
) :
    RecyclerView.Adapter<MenuRecyclerViewAdapter.MenuViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return MenuViewHolder(inflater, parent)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(items[position], listener)
    }

    override fun getItemCount(): Int = items.size

    fun setData(list: List<MenuItem>) {
        this.items = list
        notifyDataSetChanged()
    }

    class MenuViewHolder(inflater: LayoutInflater, parent: ViewGroup) :

        RecyclerView.ViewHolder(inflater.inflate(R.layout.menu_list_item, parent, false)) {

        private var titleTV: TextView = itemView.findViewById(R.id.titleTV)
        private var icon: AppCompatImageView = itemView.findViewById(R.id.icon)


        fun bind(
            menuItem: MenuItem,
            listener: OnMenuItemClicked
        ) {

            titleTV.text = menuItem.title
            icon.setImageResource(menuItem.resource)

            itemView.setOnClickListener {
                listener.onMenuClicked(menuItem)
            }

        }
    }
}