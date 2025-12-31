package com.yogesh.routecard_atc.network
import com.yogesh.routecard_atc.model.OperationsResponse
import com.yogesh.routecard_atc.model.RouteCardResponse
import retrofit2.Call
import retrofit2.http.GET


interface ApiService {
        @GET("api/list_of_routecards")
        fun getRouteCards(): Call<RouteCardResponse>
        @GET("api/list_of_operations")
        fun getOperations(): Call<OperationsResponse>
    }

