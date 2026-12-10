package app.huda.data.api

import com.google.gson.JsonObject
import retrofit2.http.GET
import retrofit2.http.Url

interface GithubUpdateApi {
    @GET
    suspend fun getLatestRelease(@Url url: String): JsonObject
}
