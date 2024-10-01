package com.group.mvvm.agency.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface KPOPDAO {


  @Query("""SELECT agent_id FROM k_pop_agent_tbl WHERE agent_name =:agentName""")
  fun findPKWithAgentName(agentName: String) : Long



  /**
   * Insert agent
   *
   * @param agent : 가변인자를 이용해 여러 Agent를 입력가능
   * @return : 입력된 Agent 의 primary key 값들
   */
  @Transaction
  @Insert
  fun insertAgent(vararg agent: Agent) : List<Long>

  /**
   * 여기선 멤버 하나만 입력
   *
   * @param memberInfo
   * @return 입력된 멤버의 primary key 값 실패 시 0보다 작은값 리턴
   */
  @Transaction
  @Insert(onConflict = OnConflictStrategy.REPLACE)
  fun insertMemberInfo(memberInfo: MemberInfo) : Long

  @Query("""SELECT * FROM k_pop_member_info_tbl""")
  fun getAllMemberInfo(): List<MemberInfo>
}