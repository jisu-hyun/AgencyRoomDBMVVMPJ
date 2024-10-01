package com.group.mvvm.agency.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Agent::class, MemberInfo::class], version = 1)
abstract class AgencyRoomDatabase : RoomDatabase() {
    abstract fun generateDAO(): KPOPDAO
    companion object {
        @Volatile
        private var instance: AgencyRoomDatabase? = null
        fun getInstance(context: Context): AgencyRoomDatabase {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also {
                    instance = it
                }
            }
        }
        private fun buildDatabase(context: Context): AgencyRoomDatabase{
            return Room.databaseBuilder(context.applicationContext,
                AgencyRoomDatabase::class.java, "agency_schema.db")
                .addCallback(AgencyRoomCallback(context))
                .build()
        }
    }
}
class AgencyRoomCallback(private val context: Context) : RoomDatabase.Callback(){
    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        CoroutineScope(Dispatchers.IO).launch {
            val dao = AgencyRoomDatabase.getInstance(context).generateDAO()
            dao.insertAgent(Agent("JYP"), Agent("SM"))
        }
    }
}
