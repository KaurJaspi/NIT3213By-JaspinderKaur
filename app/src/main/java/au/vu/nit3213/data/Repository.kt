package au.vu.nit3213.data

import au.vu.nit3213.data.remote.ApiService
import au.vu.nit3213.data.remote.LoginRequest

class Repository(private val api: ApiService) {
    suspend fun login(campus: String, username: String, password: String) =
        api.login(campus, LoginRequest(username, password))

    suspend fun dashboard(keypass: String) = api.getDashboard(keypass)
}