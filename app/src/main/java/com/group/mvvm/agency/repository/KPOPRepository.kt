package com.group.mvvm.agency.repository

import android.content.Context
import com.group.mvvm.agency.room.AgencyRoomDatabase
import com.group.mvvm.agency.room.KPOPDAO
import com.group.mvvm.agency.room.MemberInfo
import com.group.mvvm.agency.ui.KPOPState
import kotlinx.coroutines.flow.flow

class KPOPRepository(context: Context) {
    private  var kDAO: KPOPDAO

    init {
        kDAO = AgencyRoomDatabase.getInstance(context).generateDAO()
    }
    fun findPKWithAgentName(agentName: String): Long {
        return kDAO.findPKWithAgentName(agentName)
    }
    fun insertMemberInfo(memberInfo: MemberInfo) : Long {
            return kDAO.insertMemberInfo(memberInfo)
    }

    /**
     * Tutor Pyo
     */
    fun getAllMemberInfo()= flow {
        emit(KPOPState.Success(kDAO.getAllMemberInfo()))
    }
   /* fun getAllMemberInfo(): List<MemberInfo> {
        return kDAO.getAllMemberInfo()
    }*/
}

