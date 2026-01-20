package com.jvcodingsolutions.multipizza.core.domain.model

import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.UiText
import multipizza.composeapp.generated.resources.Res
import multipizza.composeapp.generated.resources.completed
import multipizza.composeapp.generated.resources.in_progress
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class Order @OptIn(ExperimentalTime::class) constructor(
    val orderId: String,
    val menuCardItems: List<MenuCardItem>,
    val totalAmount: Int,
    val orderStatus: OrderStatus,
    val orderCreatedAt: Instant,
    val earliestPickUpTime: Instant,
    val scheduledPickUpTime: Instant,
    val comment: String
)

enum class OrderStatus(val label: UiText) {
    COMPLETED( label = UiText.Resource (Res.string.completed)),
    IN_PROGRESS(label = UiText.Resource(Res.string.in_progress))
}