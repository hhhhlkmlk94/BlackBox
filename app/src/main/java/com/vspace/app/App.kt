package com.vspace.app

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
//import top.niunaijun.blackbox.core.system.api.WorkConfirmed;

class App : Application() {
    companion object {
        @SuppressLint("StaticFieldLeak")
        @Volatile
        private lateinit var mContext: Context

        @JvmStatic
        fun getContext(): Context {
            return mContext
        }
    }

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        mContext = base!!
        AppManager.doAttachBaseContext(base)
    }

    override fun onCreate() {
        super.onCreate()
     //   WorkConfirmed.activateSdk("QNX4MLJ6A9CS");
        AppManager.doOnCreate()
    }
}
