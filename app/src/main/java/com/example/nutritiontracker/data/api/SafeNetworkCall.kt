package com.example.nutritiontracker.data.api

import retrofit2.Response
import java.io.IOException

object SafeNetworkCall {
    suspend fun <T> safeRetrofitApiCall(
        apiCall: suspend () -> Response<T>
    ): ApiResult<T> {

        return try {

            val response = apiCall()

            if (response.isSuccessful) {

                val body = response.body()

                if (body != null) {
                    ApiResult.Success(body)
                } else {
                    ApiResult.UnknownError(
                        NullPointerException("Response body is null")
                    )
                }

            } else {

                ApiResult.HttpError(
                    code = response.code(),
                    message = response.message()
                )

            }

        } catch (e: IOException) {

            ApiResult.NetworkError(e)

        } catch (t: Throwable) {

            ApiResult.UnknownError(t)
        }
    }
}