package net.nekocurit.x19.data.item

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

enum class X19ItemStatus(val code: Int) {
    /**
     * 正常
     */
    Normal(0),
    /**
     * 停服维护
     */
    Maintenance(1),
    /**
     * 停服整改
     */
    Remediation(3);

    object Serializer: KSerializer<X19ItemStatus> {

        override val descriptor = PrimitiveSerialDescriptor("X19ItemStatus", PrimitiveKind.LONG)

        override fun serialize(encoder: Encoder, value: X19ItemStatus) {
            encoder.encodeInt(value.code)
        }

        override fun deserialize(decoder: Decoder) = decoder.decodeInt()
            .let { value -> entries.firstOrNull { it.code == value } }
            ?: Normal
    }
}