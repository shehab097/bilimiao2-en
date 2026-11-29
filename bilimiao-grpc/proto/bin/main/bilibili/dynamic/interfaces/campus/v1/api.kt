@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dynamic.interfaces.campus.v1

@pbandk.Export
public sealed class ActionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.campus.v1.ActionType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ActionType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ACTION_NOTHING : ActionType(0, "ACTION_NOTHING")
    public object ACTION_CLOSE_YELLOW_BAR : ActionType(1, "ACTION_CLOSE_YELLOW_BAR")
    public class UNRECOGNIZED(value: Int) : ActionType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.campus.v1.ActionType> {
        public val values: List<bilibili.dynamic.interfaces.campus.v1.ActionType> by lazy { listOf(ACTION_NOTHING, ACTION_CLOSE_YELLOW_BAR) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.campus.v1.ActionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.campus.v1.ActionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ActionType with name: $name")
    }
}

@pbandk.Export
public data class ActionReportReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.campus.v1.ActionReportReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.campus.v1.ActionReportReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.campus.v1.ActionReportReply> {
        public val defaultInstance: bilibili.dynamic.interfaces.campus.v1.ActionReportReply by lazy { bilibili.dynamic.interfaces.campus.v1.ActionReportReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.campus.v1.ActionReportReply = bilibili.dynamic.interfaces.campus.v1.ActionReportReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.campus.v1.ActionReportReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.campus.v1.ActionReportReply",
            messageClass = bilibili.dynamic.interfaces.campus.v1.ActionReportReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class ActionReportReq(
    val identity: String = "",
    val action: bilibili.dynamic.interfaces.campus.v1.ActionType = bilibili.dynamic.interfaces.campus.v1.ActionType.fromValue(0),
    val campusId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.campus.v1.ActionReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.campus.v1.ActionReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.campus.v1.ActionReportReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.campus.v1.ActionReportReq by lazy { bilibili.dynamic.interfaces.campus.v1.ActionReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.campus.v1.ActionReportReq = bilibili.dynamic.interfaces.campus.v1.ActionReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.campus.v1.ActionReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.campus.v1.ActionReportReq",
            messageClass = bilibili.dynamic.interfaces.campus.v1.ActionReportReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "identity",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "identity",
                        value = bilibili.dynamic.interfaces.campus.v1.ActionReportReq::identity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.campus.v1.ActionType.Companion),
                        jsonName = "action",
                        value = bilibili.dynamic.interfaces.campus.v1.ActionReportReq::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "campus_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "campusId",
                        value = bilibili.dynamic.interfaces.campus.v1.ActionReportReq::campusId
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForActionReportReply")
public fun ActionReportReply?.orDefault(): bilibili.dynamic.interfaces.campus.v1.ActionReportReply = this ?: ActionReportReply.defaultInstance

private fun ActionReportReply.protoMergeImpl(plus: pbandk.Message?): ActionReportReply = (plus as? ActionReportReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActionReportReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActionReportReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ActionReportReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActionReportReq")
public fun ActionReportReq?.orDefault(): bilibili.dynamic.interfaces.campus.v1.ActionReportReq = this ?: ActionReportReq.defaultInstance

private fun ActionReportReq.protoMergeImpl(plus: pbandk.Message?): ActionReportReq = (plus as? ActionReportReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActionReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActionReportReq {
    var identity = ""
    var action: bilibili.dynamic.interfaces.campus.v1.ActionType = bilibili.dynamic.interfaces.campus.v1.ActionType.fromValue(0)
    var campusId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> identity = _fieldValue as String
            2 -> action = _fieldValue as bilibili.dynamic.interfaces.campus.v1.ActionType
            3 -> campusId = _fieldValue as Long
        }
    }

    return ActionReportReq(identity, action, campusId, unknownFields)
}
