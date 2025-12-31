package com.yogesh.routecard_atc.model

data class RouteCard(
    val routeCardNumber: String,
    val processDocumentNumber: String,
    val partId: String,
    val drawingNumber: String,
    val partName: String,
    val customerName: String
)