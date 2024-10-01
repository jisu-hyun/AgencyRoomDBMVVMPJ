package com.group.mvvm.agency.ui

import KPopHorizontalRecyclerAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.group.mvvm.agency.R
import com.group.mvvm.agency.common.KPOPInit
import com.group.mvvm.agency.common.toastMessage
import com.group.mvvm.agency.databinding.KPopFragmentBinding
import com.group.mvvm.agency.room.MemberInfo
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class KPOPFragment : Fragment() {

    companion object {
        fun newInstance() = KPOPFragment()
    }

    private val kpopViewModel: KPOPViewModel by viewModels()
    private lateinit var kPOPBinding: KPopFragmentBinding
    private lateinit var kPopMemberListAdapter: KPopMemberListRecyclerAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        kPOPBinding = KPopFragmentBinding.inflate(inflater, container, false)
        return kPOPBinding.root
    }

    private var groupName = "소녀시대"
    private var agentID = -1L
    var memberImageRes = -1

    override fun onViewCreated(fragmentView: View, savedInstanceState: Bundle?) {
        super.onViewCreated(fragmentView, savedInstanceState)

        // ListAdapter 초기화
        kPopMemberListAdapter = KPopMemberListRecyclerAdapter()
        kPOPBinding.memberListRV.adapter = kPopMemberListAdapter

        eventRegister()
        observeRegister()
        uiSetup()
        kpopViewModel.getAllMemberInfo()
    }

    private fun eventRegister() {
        with(kPOPBinding) {
            radioGroup.setOnCheckedChangeListener { _, checkedId ->
                groupName = if (checkedId == R.id.twice) {
                    company.text = "JYP"
                    "트와이스"
                } else {
                    company.text = "SM"
                    "소녀시대"
                }
                kpopViewModel.findAgentID(company.text.toString())
                toastMessage("$groupName 를 선택하셨네요!")
            }
            insertBtn.setOnClickListener {
                insertMemberToRoomDB()
            }
        }
    }

    // Flow 기반
    private fun observeRegister() {
        viewLifecycleOwner.lifecycleScope.launch {
            /**
             * Tutor Pyo
             * Sealed 클래스를 T(Generic 으로 두자)
             */
            kpopViewModel.state.collectLatest { state ->
                when (state) {
                    is KPOPState.Loading -> {
                        toastMessage("로딩 중...")
                    }

                    is KPOPState.Success -> {
                        kPopMemberListAdapter.refreshKPopList(state.memberList)
                    }

                    is KPOPState.Error -> {
                        toastMessage(state.message)
                    }
                }
            }
            /*    kpopViewModel.state.collect { state ->
                    when (state) {
                        is KPOPState<Any?>.Loading -> {
                            toastMessage("로딩 중...")
                        }
                        is KPOPState<Any?>.Success -> {
                            kPopMemberListAdapter.refreshKPopList(state.memberList)
                        }
                        is KPOPState<Any?>.Error -> {
                            toastMessage(state.message)
                        }
                    }
                }*/
        }

        viewLifecycleOwner.lifecycleScope.launch {
            kpopViewModel.agentID.collectLatest {
                agentID = it
                if (agentID == 1L) {
                    toastMessage("SM 소속입니다")
                } else if (agentID == 2L) {
                    toastMessage("JYP 소속입니다")
                }
            }

            kpopViewModel.resultID.collectLatest {
                if (it > 0) {
                    toastMessage("정상 입력 되었습니다")
                } else {
                    toastMessage("입력 중 문제 발생!")
                }
            }
        }
    }

    private fun uiSetup() {
        val horizontalManager = LinearLayoutManager(activity, RecyclerView.HORIZONTAL, false)
        with(kPOPBinding.memberImageRV) {
            layoutManager = horizontalManager
            adapter = KPopHorizontalRecyclerAdapter(
                KPOPInit.imageResources,
                kPOPBinding,
                this@KPOPFragment
            )
        }
    }

    private fun insertMemberToRoomDB() {
        if (kPOPBinding.memberName.text.trim().isNotEmpty()) {
            if (memberImageRes != -1 && agentID != -1L) {
                kpopViewModel.insertMemberInfo(
                    MemberInfo(
                        memberName = kPOPBinding.memberName.text.trim().toString(),
                        memberImage = memberImageRes,
                        agentFK = agentID
                    )
                )
                kPOPBinding.memberName.text = null
                kpopViewModel.getAllMemberInfo()
                kPOPBinding.memberName.requestFocus()
            }
        } else {
            toastMessage("멤버이름이 없네요!")
            kPOPBinding.memberName.requestFocus()
        }
    }
}
