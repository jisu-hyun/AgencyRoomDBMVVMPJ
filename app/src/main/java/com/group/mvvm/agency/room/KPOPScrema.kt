package com.group.mvvm.agency.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "k_pop_agent_tbl")
data class Agent(
    @ColumnInfo(name = "agent_name")
    var agentName: String,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "agent_id")
    var id: Long = 0
)
@Entity(
    tableName = "k_pop_member_info_tbl",
    foreignKeys = [
        ForeignKey(
            entity = Agent::class,
            parentColumns = ["agent_id"],
            childColumns = ["member_agent_fk"]
        )
    ]
)
data class MemberInfo(
    @ColumnInfo(name = "member_name")
    var memberName: String,

    @ColumnInfo(name = "member_image")
    var memberImage: Int,

    @ColumnInfo(name = "member_agent_fk")
    var agentFK: Long,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "member_id")
    var id: Long = 0
)
