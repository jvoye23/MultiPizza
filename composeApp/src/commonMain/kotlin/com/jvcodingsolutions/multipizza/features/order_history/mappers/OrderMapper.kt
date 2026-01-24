package com.jvcodingsolutions.multipizza.features.order_history.mappers

import com.jvcodingsolutions.multipizza.core.domain.model.Order
import com.jvcodingsolutions.multipizza.core.presentation.design_system.model.OrderUi
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.formatOrderTime
import com.jvcodingsolutions.multipizza.core.presentation.design_system.util.toCurrencyString
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
fun Order.toOrderUi(): OrderUi {
    return OrderUi(
        orderId = orderId,
        menuCardItems = menuCardItems,
        totalAmount = totalAmount.toCurrencyString(),
        orderStatus = orderStatus,
        formattedOrderCreatedAtTime = formatOrderTime(orderCreatedAt),
        earliestPickUpTime = formatOrderTime(earliestPickUpTime),
        scheduledPickUpTime = formatOrderTime(scheduledPickUpTime),
        comment = comment
    )
}
