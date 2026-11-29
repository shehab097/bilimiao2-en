@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.fawkes

@pbandk.Export
public data class FawkesReply(
    val config: String = "",
    val ff: String = "",
    val dd: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.fawkes.FawkesReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.fawkes.FawkesReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.fawkes.FawkesReply> {
        public val defaultInstance: bilibili.metadata.fawkes.FawkesReply by lazy { bilibili.metadata.fawkes.FawkesReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.fawkes.FawkesReply = bilibili.metadata.fawkes.FawkesReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.fawkes.FawkesReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.fawkes.FawkesReply",
            messageClass = bilibili.metadata.fawkes.FawkesReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "config",
                        value = bilibili.metadata.fawkes.FawkesReply::config
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ff",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ff",
                        value = bilibili.metadata.fawkes.FawkesReply::ff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dd",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dd",
                        value = bilibili.metadata.fawkes.FawkesReply::dd
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FawkesReq(
    val appkey: String = "",
    val env: String = "",
    val sessionId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.fawkes.FawkesReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.fawkes.FawkesReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.fawkes.FawkesReq> {
        public val defaultInstance: bilibili.metadata.fawkes.FawkesReq by lazy { bilibili.metadata.fawkes.FawkesReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.fawkes.FawkesReq = bilibili.metadata.fawkes.FawkesReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.fawkes.FawkesReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.fawkes.FawkesReq",
            messageClass = bilibili.metadata.fawkes.FawkesReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "appkey",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "appkey",
                        value = bilibili.metadata.fawkes.FawkesReq::appkey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "env",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "env",
                        value = bilibili.metadata.fawkes.FawkesReq::env
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.metadata.fawkes.FawkesReq::sessionId
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForFawkesReply")
public fun FawkesReply?.orDefault(): bilibili.metadata.fawkes.FawkesReply = this ?: FawkesReply.defaultInstance

private fun FawkesReply.protoMergeImpl(plus: pbandk.Message?): FawkesReply = (plus as? FawkesReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FawkesReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FawkesReply {
    var config = ""
    var ff = ""
    var dd = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> config = _fieldValue as String
            2 -> ff = _fieldValue as String
            3 -> dd = _fieldValue as String
        }
    }

    return FawkesReply(config, ff, dd, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFawkesReq")
public fun FawkesReq?.orDefault(): bilibili.metadata.fawkes.FawkesReq = this ?: FawkesReq.defaultInstance

private fun FawkesReq.protoMergeImpl(plus: pbandk.Message?): FawkesReq = (plus as? FawkesReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FawkesReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FawkesReq {
    var appkey = ""
    var env = ""
    var sessionId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> appkey = _fieldValue as String
            2 -> env = _fieldValue as String
            3 -> sessionId = _fieldValue as String
        }
    }

    return FawkesReq(appkey, env, sessionId, unknownFields)
}
