package com.rp.crycurruncyapp.domain.use_case.get_coins

import android.net.http.HttpException
import android.os.Build
import androidx.annotation.RequiresExtension
import com.rp.crycurruncyapp.common.Resource
import com.rp.crycurruncyapp.data.remote.dto.toCoin
import com.rp.crycurruncyapp.domain.model.Coin
import com.rp.crycurruncyapp.domain.repositary.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import javax.inject.Inject

class getCoinsUseCase @Inject constructor(private val repository: CoinRepository) {

    operator fun invoke():Flow<Resource<List<Coin>>> = flow {
        try {
            emit(Resource.Loading())
            val coin =repository.getCoin().map { it.toCoin() }
            emit(Resource.Success(coin))
        }catch (e:retrofit2.HttpException){
             emit(Resource.Error(e.message() ?: "erroe Ouccure"))
        }catch (e:IOException){
            emit(Resource.Error( "Internate Error"))

        }

    }

}