package com.group.mvvm.agency.common

import android.app.Application
import com.group.mvvm.agency.room.AgencyRoomDatabase


class KPOPApplication  : Application(){
    override fun onCreate() {
        super.onCreate()
        application = this
        AgencyRoomDatabase.getInstance(this)
    }
    companion object{
        private lateinit var application: Application
        fun getKPOPApplication() = application
    }
}