package net.nekocurit.g79.data.net_game

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.nekocurit.g79.data.G79AuthEntity
import net.nekocurit.utils.serializer.InstantLongSSerializer
import kotlin.time.Instant

/**
 * 网络游戏
 *
 * @param id 游戏标识
 * @param name 游戏名称
 * @param totalDownload 总玩家数 (进入过服务器的玩家数量)
 * @param online 当前在线玩家数量
 */
@Serializable
data class G79NetGame(
    @SerialName("item_id")
    val id: ULong,
    @SerialName("res_name")
    val name: String = "",
    @SerialName("brief")
    val brief: String = "",
    @SerialName("tag_names")
    val tagNames: List<String> = emptyList(),
    @SerialName("title_image_url")
    val titleImageUrl: String = "",
    @SerialName("pic_url_list")
    val pictureUrls: List<String> = emptyList(),
    @SerialName("stars")
    val stars: Float = 0f,
    @SerialName("sort_description")
    val sortDescription: String = "",
    @SerialName("running_status")
    val runningStatus: String = "",
    @SerialName("game_type")
    val gameType: String = "",
    @SerialName("developer_id")
    val developerId: Int = 0,
    @SerialName("total_play_num")
    val totalDownload: Long = 0L,
    @SerialName("online_num")
    val online: Long = 0L,
    @SerialName("create_time")
    @Serializable(with = InstantLongSSerializer::class)
    val createTime: Instant
) : G79AuthEntity()