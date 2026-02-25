package com.amar.banktest.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.amar.banktest.R
import com.amar.banktest.models.Card

class CardRecyclerViewAdapter(
    private var items: List<Card>,
) :
    RecyclerView.Adapter<CardRecyclerViewAdapter.CardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return CardViewHolder(inflater, parent)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(items[position], position)
    }

    override fun getItemCount(): Int = items.size

    fun setData(list: List<Card>) {
        this.items = list
        notifyDataSetChanged()
    }

    class CardViewHolder(inflater: LayoutInflater, parent: ViewGroup) :

        RecyclerView.ViewHolder(inflater.inflate(R.layout.card_list_item, parent, false)) {

        private var nameTV: TextView = itemView.findViewById(R.id.nameTV)
        private var cardNameTV: TextView = itemView.findViewById(R.id.cardNameTV)
        private var cardNoTV: TextView = itemView.findViewById(R.id.cardNoTV)
        private var balanceTV: TextView = itemView.findViewById(R.id.balanceTV)
        private var cardImage: AppCompatImageView = itemView.findViewById(R.id.cardImage)


        fun bind(
            card: Card,
            position: Int
        ) {

            nameTV.text = card.clientName
            cardNameTV.text = card.name
            cardNoTV.text = card.iban
            balanceTV.text = "${card.currency} ${card.avaliable}"

            if (position % 3 == 0) {
                cardImage.setImageResource(R.drawable.ic_card)
            } else if (position % 3 == 1) {
                cardImage.setImageResource(R.drawable.ic_card_red)
            } else {
                cardImage.setImageResource(R.drawable.ic_card_green)
            }

        }
    }
}