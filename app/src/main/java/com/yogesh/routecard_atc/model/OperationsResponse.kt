package com.yogesh.routecard_atc.model

data class OperationsResponse(
    val data: List<OperationDetail>,
    val routeCardNumber: String,
    val partId: String,
    val drawingNumber: String,
    val message: String
)
