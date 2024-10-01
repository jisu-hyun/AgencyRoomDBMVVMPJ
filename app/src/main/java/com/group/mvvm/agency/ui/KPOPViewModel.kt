package com.group.mvvm.agency.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.group.mvvm.agency.repository.KPOPRepository
import com.group.mvvm.agency.room.MemberInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * Tutor Pyo
 * package 를 common에 두자
 */
// 로딩 상태, 성공 상태, 오류 상태
sealed class KPOPState<out T> { //Generic 변경
    //object Loading : KPOPState<Any?>()
    /**
     * Any 보다는 Nothing
     */
    object Loading : KPOPState<Nothing>()
    data class Success(val memberList: List<MemberInfo>) : KPOPState<Any>()
    data class Error(val message: String) : KPOPState<Any?>()
}

class KPOPViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = KPOPRepository(application)
    private val _state = MutableStateFlow<KPOPState<Any?>>(KPOPState.Loading)
    val state: StateFlow<KPOPState<Any?>> = _state

    private val _agentID = MutableStateFlow<Long>(-1)
    val agentID: StateFlow<Long> = _agentID

    private val _resultID = MutableStateFlow<Long>(-1)
    val resultID: StateFlow<Long> = _resultID

    fun findAgentID(agentName: String) {
        viewModelScope.launch(Dispatchers.IO) {  // 비동기 실행
            _agentID.value = repository.findPKWithAgentName(agentName)
        }
    }

    fun insertMemberInfo(memberInfo: MemberInfo) {
        viewModelScope.launch(Dispatchers.IO) {  // 비동기 실행
            _resultID.value = repository.insertMemberInfo(memberInfo)
        }
    }

    /**
     * Tutor Pyo
     */
    private var _memberList = MutableStateFlow<KPOPState<List<MemberInfo>>>(KPOPState.Loading)
    val memberList = _memberList.asStateFlow()
    fun getAllMemberInfo() {
       /* viewModelScope.launch(Dispatchers.IO) {  // 비동기 실행
            _state.value = KPOPState.Loading
            try {
                val members = repository.getAllMemberInfo()
                _state.value = KPOPState.Success(members)
            } catch (e: Exception) {
                _state.value = KPOPState.Error(e.message ?: "error")
            }
        }*/
        viewModelScope.launch(Dispatchers.IO){
            repository.getAllMemberInfo().collectLatest {
                 _memberList.value = it as KPOPState<List<MemberInfo>>
            }
        }
    }
}
