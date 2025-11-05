package uz.gita.expenceapp.data.loca.pref

interface AppPreference {
    fun getToken() : String
    fun setToken(token: String)
    fun clearToken()
}