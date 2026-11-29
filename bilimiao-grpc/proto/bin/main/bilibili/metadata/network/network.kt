@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.network

@pbandk.Export
public sealed class NetworkType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.metadata.network.NetworkType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "NetworkType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NT_UNKNOWN : NetworkType(0, "NT_UNKNOWN")
    public object WIFI : NetworkType(1, "WIFI")
    public object CELLULAR : NetworkType(2, "CELLULAR")
    public object OFFLINE : NetworkType(3, "OFFLINE")
    public object OTHERNET : NetworkType(4, "OTHERNET")
    public object ETHERNET : NetworkType(5, "ETHERNET")
    public class UNRECOGNIZED(value: Int) : NetworkType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.metadata.network.NetworkType> {
        public val values: List<bilibili.metadata.network.NetworkType> by lazy { listOf(NT_UNKNOWN, WIFI, CELLULAR, OFFLINE, OTHERNET, ETHERNET) }
        override fun fromValue(value: Int): bilibili.metadata.network.NetworkType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.metadata.network.NetworkType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No NetworkType with name: $name")
    }
}

@pbandk.Export
public sealed class TFType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.metadata.network.TFType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TFType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TF_UNKNOWN : TFType(0, "TF_UNKNOWN")
    public object U_CARD : TFType(1, "U_CARD")
    public object U_PKG : TFType(2, "U_PKG")
    public object C_CARD : TFType(3, "C_CARD")
    public object C_PKG : TFType(4, "C_PKG")
    public object T_CARD : TFType(5, "T_CARD")
    public object T_PKG : TFType(6, "T_PKG")
    public class UNRECOGNIZED(value: Int) : TFType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.metadata.network.TFType> {
        public val values: List<bilibili.metadata.network.TFType> by lazy { listOf(TF_UNKNOWN, U_CARD, U_PKG, C_CARD, C_PKG, T_CARD, T_PKG) }
        override fun fromValue(value: Int): bilibili.metadata.network.TFType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.metadata.network.TFType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TFType with name: $name")
    }
}

@pbandk.Export
public data class Network(
    val type: bilibili.metadata.network.NetworkType = bilibili.metadata.network.NetworkType.fromValue(0),
    val tf: bilibili.metadata.network.TFType = bilibili.metadata.network.TFType.fromValue(0),
    val oid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.network.Network = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.network.Network> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.network.Network> {
        public val defaultInstance: bilibili.metadata.network.Network by lazy { bilibili.metadata.network.Network() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.network.Network = bilibili.metadata.network.Network.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.network.Network> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.network.Network",
            messageClass = bilibili.metadata.network.Network::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.metadata.network.NetworkType.Companion),
                        jsonName = "type",
                        value = bilibili.metadata.network.Network::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tf",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.metadata.network.TFType.Companion),
                        jsonName = "tf",
                        value = bilibili.metadata.network.Network::tf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "oid",
                        value = bilibili.metadata.network.Network::oid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForNetwork")
public fun Network?.orDefault(): bilibili.metadata.network.Network = this ?: Network.defaultInstance

private fun Network.protoMergeImpl(plus: pbandk.Message?): Network = (plus as? Network)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Network.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Network {
    var type: bilibili.metadata.network.NetworkType = bilibili.metadata.network.NetworkType.fromValue(0)
    var tf: bilibili.metadata.network.TFType = bilibili.metadata.network.TFType.fromValue(0)
    var oid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.metadata.network.NetworkType
            2 -> tf = _fieldValue as bilibili.metadata.network.TFType
            3 -> oid = _fieldValue as String
        }
    }

    return Network(type, tf, oid, unknownFields)
}
