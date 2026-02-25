package com.amar.banktest.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amar.banktest.R
import com.amar.banktest.models.Helper
import com.amar.banktest.models.TransactionItem

interface OnTransactionItemClicked {
    fun onTransactionClicked(transactionItem: TransactionItem)
}
class TransactionsRecyclerViewAdapter(
    private var items: List<TransactionItem>,
    private var listener: OnTransactionItemClicked
) :
    RecyclerView.Adapter<TransactionsRecyclerViewAdapter.CardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return CardViewHolder(inflater, parent)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(items[position], listener)
    }

    override fun getItemCount(): Int = items.size

    fun setData(list: List<TransactionItem>) {
        this.items = list
        notifyDataSetChanged()
    }

    class CardViewHolder(inflater: LayoutInflater, parent: ViewGroup) :

        RecyclerView.ViewHolder(inflater.inflate(R.layout.transaction_list_item, parent, false)) {

        private var monthTV: TextView = itemView.findViewById(R.id.monthTV)
        private var dateTV: TextView = itemView.findViewById(R.id.dateTV)
        private var companyNameTV: TextView = itemView.findViewById(R.id.companyNameTV)
        private var statusTV: TextView = itemView.findViewById(R.id.statusTV)
        private var amountTV: TextView = itemView.findViewById(R.id.amountTV)


        fun bind(
            transactionItem: TransactionItem,
            listener: OnTransactionItemClicked
        ) {

            monthTV.text = Helper.getMonthNameFromDateString(transactionItem.createdAt)
            dateTV.text = Helper.formatDate(transactionItem.createdAt)
            statusTV.text = transactionItem.type
            amountTV.text = "${transactionItem.amount} ${transactionItem.currency}"
            companyNameTV.text = transactionItem.description

            itemView.setOnClickListener {
                listener.onTransactionClicked(transactionItem)
            }

        }
    }
}