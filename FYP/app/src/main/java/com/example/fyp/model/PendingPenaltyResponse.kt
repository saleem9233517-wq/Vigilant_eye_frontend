package com.example.fyp.model

import PendingPenaltyItem

data class PendingPenaltyResponse(
    val total_pending_penalties: Int,
    val pending_penalties: List<PendingPenaltyItem>
)