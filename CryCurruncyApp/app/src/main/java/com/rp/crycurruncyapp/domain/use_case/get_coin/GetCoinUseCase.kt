package com.rp.crycurruncyapp.domain.use_case.get_coin

import com.rp.crycurruncyapp.common.Resource
import com.rp.crycurruncyapp.data.remote.dto.toCoin
import com.rp.crycurruncyapp.data.remote.dto.toCoinDetail
import com.rp.crycurruncyapp.domain.model.Coin
import com.rp.crycurruncyapp.domain.model.CoinDetails
import com.rp.crycurruncyapp.domain.repositary.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import javax.inject.Inject

class getCoinUseCase @Inject constructor(private val repository: CoinRepository) {

    operator fun invoke(coinId:String): Flow<Resource<CoinDetails>> = flow {
        try {
            emit(Resource.Loading())
            val coin =repository.getCoinByID(coinId).toCoinDetail()
            emit(Resource.Success(coin))
        }catch (e:retrofit2.HttpException){
            emit(Resource.Error(e.message() ?: "erroe Ouccure"))
        }catch (e:IOException){
            emit(Resource.Error( "Internate Error"))

        }

    }
}