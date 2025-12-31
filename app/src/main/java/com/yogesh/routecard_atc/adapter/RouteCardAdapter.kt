package com.yogesh.routecard_atc.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textview.MaterialTextView
import com.yogesh.routecard_atc.R
import com.yogesh.routecard_atc.model.RouteCard

class RouteCardAdapter(
    private val list: List<RouteCard>,
    private val listener: (RouteCard) -> Unit
) : RecyclerView.Adapter<RouteCardAdapter.RouteCardViewHolder>() {

    class RouteCardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val routeCard: MaterialTextView = itemView.findViewById(R.id.tvRouteCardNumber)
        val customerName: MaterialTextView = itemView.findViewById(R.id.tvCustomerName)
        val partName: MaterialTextView = itemView.findViewById(R.id.tvPartName)
        val partId: MaterialTextView = itemView.findViewById(R.id.tvPartId)
        val drawingNumber: MaterialTextView = itemView.findViewById(R.id.tvDrawingNumber)
        val processDoc: MaterialTextView = itemView.findViewById(R.id.tvProcessDocumentNumber)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteCardViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_route_card, parent, false)
        return RouteCardViewHolder(view)
    }

    override fun onBindViewHolder(holder: RouteCardViewHolder, position: Int) {
        val item = list[position]

        holder.routeCard.text = item.routeCardNumber
        holder.customerName.text = item.customerName
        holder.partName.text = item.partName
        holder.partId.text = item.partId
        holder.drawingNumber.text = item.drawingNumber
        holder.processDoc.text = item.processDocumentNumber

        holder.itemView.setOnClickListener {
            listener(item)
        }
    }

    override fun getItemCount(): Int = list.size
}
