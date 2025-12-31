package com.yogesh.routecard_atc.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textview.MaterialTextView
import com.yogesh.routecard_atc.MaterialIssueFormActivity
import com.yogesh.routecard_atc.R
import com.yogesh.routecard_atc.adapter.OperationAdapter
import com.yogesh.routecard_atc.adapter.RouteCardAdapter
import com.yogesh.routecard_atc.model.*
import com.yogesh.routecard_atc.network.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RouteCardFragment : Fragment() {

    private lateinit var recyclerRouteCards: RecyclerView
    private lateinit var recyclerOperations: RecyclerView
    private lateinit var tvDetailRouteCard: MaterialTextView
    private lateinit var tvDetailPartId: MaterialTextView
    private lateinit var tvDetailDrawingNumber: MaterialTextView

    private var selectedRouteCard: RouteCard? = null // store clicked RouteCard

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_route_card, container, false)
        recyclerRouteCards = view.findViewById(R.id.recyclerRouteCards)
        recyclerOperations = view.findViewById(R.id.recyclerOperations)
        tvDetailRouteCard = view.findViewById(R.id.tvDetailRouteCard)
        tvDetailPartId = view.findViewById(R.id.tvDetailPartId)
        tvDetailDrawingNumber = view.findViewById(R.id.tvDetailDrawingNumber)

        recyclerRouteCards.layoutManager = LinearLayoutManager(requireContext())
        recyclerOperations.layoutManager = LinearLayoutManager(requireContext())

        fetchRouteCards()
        return view
    }

    private fun fetchRouteCards() {
        ApiClient.apiService.getRouteCards().enqueue(object : Callback<RouteCardResponse> {
            override fun onResponse(
                call: Call<RouteCardResponse>,
                response: Response<RouteCardResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    val list = response.body()!!.data
                    recyclerRouteCards.adapter = RouteCardAdapter(list) { routeCard ->
                        // save clicked RouteCard
                        selectedRouteCard = routeCard

                        // update top info
                        tvDetailRouteCard.text = "RouteCard: ${routeCard.routeCardNumber}"
                        tvDetailPartId.text = "Part ID: ${routeCard.partId}"
                        tvDetailDrawingNumber.text = "Drawing No: ${routeCard.drawingNumber}"

                        // fetch operations for this route card
                        fetchOperations()
                    }
                } else {
                    Toast.makeText(requireContext(), "No data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<RouteCardResponse>, t: Throwable) {
                Toast.makeText(requireContext(), t.message ?: "Error fetching data", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun fetchOperations() {
        ApiClient.apiService.getOperations()
            .enqueue(object : Callback<OperationsResponse> {
                override fun onResponse(
                    call: Call<OperationsResponse>,
                    response: Response<OperationsResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        val operations = response.body()!!.data
                        recyclerOperations.adapter = OperationAdapter(operations) { operation ->
                            // open the static form activity for clicked operation
                            selectedRouteCard?.let { routeCard ->
                                val intent = Intent(requireContext(), MaterialIssueFormActivity::class.java)
                                intent.putExtra("routeCardNumber", routeCard.routeCardNumber)
                                intent.putExtra("partId", routeCard.partId)
                                intent.putExtra("drawingNumber", routeCard.drawingNumber)
                                intent.putExtra("userRole", "Store")
                                startActivity(intent)
                            }
                        }
                    }
                }

                override fun onFailure(call: Call<OperationsResponse>, t: Throwable) {
                    Toast.makeText(requireContext(), t.message ?: "Error fetching operations", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
