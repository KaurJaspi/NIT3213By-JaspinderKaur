package au.vu.nit3213.data

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import au.vu.nit3213.data.remote.ApiService

object ServiceLocator {
    private const val BASE_URL = "https://nit3213api.onrender.com/"
    private val gson = GsonBuilder().create()
    private val okHttp by lazy {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        OkHttpClient.Builder().addInterceptor(logging).build()
    }
    private val retrofit by lazy {
        Retrofit.Builder().baseUrl(BASE_URL).client(okHttp)
            .addConverterFactory(GsonConverterFactory.create(gson)).build()
    }
    val api: ApiService by lazy { retrofit.create(ApiService::class.java) }
}