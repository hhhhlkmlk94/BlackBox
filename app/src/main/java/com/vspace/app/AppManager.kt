package com.vspace.app

import android.content.Context
import android.content.SharedPreferences
import com.vspace.view.main.BlackBoxLoader
//import top.niunaijun.blackbox.core.system.api.WorkConfirmed;
object AppManager {
    @JvmStatic
    val mBlackBoxLoader by lazy {
        BlackBoxLoader()
    }

    @JvmStatic
    val mRemarkSharedPreferences: SharedPreferences by lazy {
        App.getContext().getSharedPreferences("UserRemark", Context.MODE_PRIVATE)
    }

    fun doAttachBaseContext(context: Context) {
        try {
            mBlackBoxLoader.attachBaseContext(context)
            mBlackBoxLoader.addLifecycleCallback()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun doOnCreate() {
        mBlackBoxLoader.doOnCreate()
      //  WorkConfirmed.activateSdk("QNX4MLJ6A9CS");
        initThirdService()
    }

    private fun initThirdService() { }
}
