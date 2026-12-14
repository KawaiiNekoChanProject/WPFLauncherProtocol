package net.nekocurit.x19.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.nekocurit.utils.serializer.InstantLongSSerializer
import kotlin.time.Duration.Companion.hours
import kotlin.time.Instant

@Serializable
data class X19AuthenticationFailedEntity(
    @SerialName("ban_type")
    val type: String,
    @SerialName("ban_to_ts")
    @Serializable(with = InstantLongSSerializer::class)
    val unfreezeAt: Instant,
    @SerialName("ban_msg")
    val reason: String
): Exception(toString()) {
    // 对齐官方提示
    override fun toString() = "因 $reason 您的账号被禁止登录游戏至 ${(unfreezeAt + 8.hours).toString().replace("T", " ").replace("Z", "")}，如有疑问，请联系官方客服了解详情!"
}