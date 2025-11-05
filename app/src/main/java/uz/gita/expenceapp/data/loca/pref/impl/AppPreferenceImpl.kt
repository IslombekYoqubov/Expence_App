package uz.gita.expenceapp.data.loca.pref.impl

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import uz.gita.expenceapp.data.loca.pref.AppPreference

class AppPreferenceImpl private constructor() : AppPreference{
    companion object{
        private lateinit var INSTANCE : AppPreference
        private lateinit var sharedPref : SharedPreferences

        fun init(context: Context){
            sharedPref = context.getSharedPreferences("MyPref", Context.MODE_PRIVATE)
        }
        fun getInstance() : AppPreference{
            if (!::INSTANCE.isInitialized) INSTANCE = AppPreferenceImpl()
            return INSTANCE
        }
    }
    override fun getToken() : String {
        return sharedPref.getString("TOKEN", "") ?: ""
    }
    override fun setToken(token: String) {
        sharedPref.edit {
            putString("TOKEN", token)
        }
    }
    override fun clearToken() {
        sharedPref.edit {
            putString("TOKEN", "")
        }
    }
}