package com.group.mvvm.agency.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.group.mvvm.agency.databinding.KPopListRecyclerviewItemBinding
import com.group.mvvm.agency.room.MemberInfo

class KPopMemberListRecyclerAdapter : ListAdapter<MemberInfo, KPopMemberListRecyclerAdapter.KPOPWidgetInfo>(MemberDiffCallback()) {

  inner class KPOPWidgetInfo(val itemBinding: KPopListRecyclerviewItemBinding) : RecyclerView.ViewHolder(itemBinding.root)

  override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KPOPWidgetInfo {
    val binding = KPopListRecyclerviewItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    return KPOPWidgetInfo(binding)
  }

  override fun onBindViewHolder(holder: KPOPWidgetInfo, position: Int) {
    val memberInfo = getItem(position)
    with(holder.itemBinding) {
      girlImage.setImageResource(memberInfo.memberImage)
      agencyName.text = if (memberInfo.agentFK == 1L) {
        "JYP"
      } else {
        "SM"
      }
      memberNameTV.text = memberInfo.memberName
    }
  }

  fun refreshKPopList(list: List<MemberInfo>) {
    submitList(list)
  }

  class MemberDiffCallback : DiffUtil.ItemCallback<MemberInfo>() {
    override fun areItemsTheSame(oldItem: MemberInfo, newItem: MemberInfo): Boolean {
      return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: MemberInfo, newItem: MemberInfo): Boolean {
      return oldItem == newItem
    }
  }
}
