package com.rp.crycurruncyapp.Presentation.coin_details

import com.rp.crycurruncyapp.common.Resource
import com.rp.crycurruncyapp.domain.model.Coin

data class CoinDetailsState(
    val isLoading: Boolean=false,
    val coins:List<Coin> = emptyList(),
    val error: String =""
)
