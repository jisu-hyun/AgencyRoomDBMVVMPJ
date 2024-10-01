import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.group.mvvm.agency.databinding.KPopFragmentBinding
import com.group.mvvm.agency.databinding.RecyclerItemHorizonBinding
import com.group.mvvm.agency.ui.KPOPFragment

class KPopHorizontalRecyclerAdapter(
  private val memberList: List<Int>,  // 이미지 리스트
  private val mainBinding: KPopFragmentBinding,  // FragmentBinding
  private val owner: KPOPFragment  // Fragment 인스턴스
) : RecyclerView.Adapter<KPopHorizontalRecyclerAdapter.KPOPHolder>() {

  inner class KPOPHolder(val itemBinding: RecyclerItemHorizonBinding) : RecyclerView.ViewHolder(itemBinding.root)

  override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KPOPHolder {
    return KPOPHolder(RecyclerItemHorizonBinding.inflate(LayoutInflater.from(parent.context), parent, false))
  }

  override fun onBindViewHolder(holder: KPOPHolder, position: Int) {
    // memberList를 사용하여 이미지 설정
    holder.itemBinding.memberCircleImg.setImageResource(memberList[position])
    holder.itemBinding.memberCircleImg.setOnClickListener {
      mainBinding.memberImage.setImageResource(memberList[position])
      owner.memberImageRes = memberList[position]
    }
  }

  override fun getItemCount(): Int {
    return memberList.size // memberList의 크기 반환
  }

  class DiffCallback : DiffUtil.ItemCallback<Int>() {
    override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean {
      return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean {
      return oldItem == newItem
    }
  }
}
