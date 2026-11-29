@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.vega.deneb.v1

@pbandk.Export
public data class MessagePullsReply(
    val data: List<com.google.protobuf.Any> = emptyList(),
    val pn: Int = 0,
    val ps: Int = 0,
    val count: Long = 0L,
    val hasNext: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.vega.deneb.v1.MessagePullsReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.vega.deneb.v1.MessagePullsReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.vega.deneb.v1.MessagePullsReply> {
        public val defaultInstance: bilibili.vega.deneb.v1.MessagePullsReply by lazy { bilibili.vega.deneb.v1.MessagePullsReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.vega.deneb.v1.MessagePullsReply = bilibili.vega.deneb.v1.MessagePullsReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.vega.deneb.v1.MessagePullsReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.vega.deneb.v1.MessagePullsReply",
            messageClass = bilibili.vega.deneb.v1.MessagePullsReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "data",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<com.google.protobuf.Any>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion)),
                        jsonName = "data",
                        value = bilibili.vega.deneb.v1.MessagePullsReply::data
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pn",
                        value = bilibili.vega.deneb.v1.MessagePullsReply::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.vega.deneb.v1.MessagePullsReply::ps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.vega.deneb.v1.MessagePullsReply::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_next",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasNext",
                        value = bilibili.vega.deneb.v1.MessagePullsReply::hasNext
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MessagePullsReq(
    val startSeqId: Long = 0L,
    val endSeqId: Long = 0L,
    val pn: Int = 0,
    val ps: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.vega.deneb.v1.MessagePullsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.vega.deneb.v1.MessagePullsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.vega.deneb.v1.MessagePullsReq> {
        public val defaultInstance: bilibili.vega.deneb.v1.MessagePullsReq by lazy { bilibili.vega.deneb.v1.MessagePullsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.vega.deneb.v1.MessagePullsReq = bilibili.vega.deneb.v1.MessagePullsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.vega.deneb.v1.MessagePullsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.vega.deneb.v1.MessagePullsReq",
            messageClass = bilibili.vega.deneb.v1.MessagePullsReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_seq_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startSeqId",
                        value = bilibili.vega.deneb.v1.MessagePullsReq::startSeqId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_seq_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endSeqId",
                        value = bilibili.vega.deneb.v1.MessagePullsReq::endSeqId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pn",
                        value = bilibili.vega.deneb.v1.MessagePullsReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.vega.deneb.v1.MessagePullsReq::ps
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForMessagePullsReply")
public fun MessagePullsReply?.orDefault(): bilibili.vega.deneb.v1.MessagePullsReply = this ?: MessagePullsReply.defaultInstance

private fun MessagePullsReply.protoMergeImpl(plus: pbandk.Message?): MessagePullsReply = (plus as? MessagePullsReply)?.let {
    it.copy(
        data = data + plus.data,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MessagePullsReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MessagePullsReply {
    var data: pbandk.ListWithSize.Builder<com.google.protobuf.Any>? = null
    var pn = 0
    var ps = 0
    var count = 0L
    var hasNext = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> data = (data ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<com.google.protobuf.Any> }
            2 -> pn = _fieldValue as Int
            3 -> ps = _fieldValue as Int
            4 -> count = _fieldValue as Long
            5 -> hasNext = _fieldValue as Boolean
        }
    }

    return MessagePullsReply(pbandk.ListWithSize.Builder.fixed(data), pn, ps, count,
        hasNext, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMessagePullsReq")
public fun MessagePullsReq?.orDefault(): bilibili.vega.deneb.v1.MessagePullsReq = this ?: MessagePullsReq.defaultInstance

private fun MessagePullsReq.protoMergeImpl(plus: pbandk.Message?): MessagePullsReq = (plus as? MessagePullsReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MessagePullsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MessagePullsReq {
    var startSeqId = 0L
    var endSeqId = 0L
    var pn = 0
    var ps = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> startSeqId = _fieldValue as Long
            2 -> endSeqId = _fieldValue as Long
            3 -> pn = _fieldValue as Int
            4 -> ps = _fieldValue as Int
        }
    }

    return MessagePullsReq(startSeqId, endSeqId, pn, ps, unknownFields)
}
