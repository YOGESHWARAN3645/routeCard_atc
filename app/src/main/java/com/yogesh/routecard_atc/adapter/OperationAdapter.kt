package com.yogesh.routecard_atc.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textview.MaterialTextView
import com.yogesh.routecard_atc.R
import com.yogesh.routecard_atc.model.OperationDetail

class OperationAdapter(
    private val list: List<OperationDetail>,
    private val listener: (OperationDetail) -> Unit // click listener
) : RecyclerView.Adapter<OperationAdapter.OperationViewHolder>() {

    class OperationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val operationNumber: MaterialTextView = itemView.findViewById(R.id.tvOperationNumber)
        val operationName: MaterialTextView = itemView.findViewById(R.id.tvOperationName)
        val card: MaterialCardView = itemView.findViewById(R.id.cardOperation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OperationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_operation_detail, parent, false)
        return OperationViewHolder(view)
    }

    override fun onBindViewHolder(holder: OperationViewHolder, position: Int) {
        val item = list[position]
        holder.operationNumber.text = item.operationNumber
        holder.operationName.text = item.operationName

        holder.itemView.setOnClickListener {
            listener(item)
        }
    }

    override fun getItemCount(): Int = list.size
}
