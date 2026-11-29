@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.pgc.service.premiere.v1

@pbandk.Export
public data class PremiereStatusReq(
    val epId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.service.premiere.v1.PremiereStatusReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.service.premiere.v1.PremiereStatusReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.service.premiere.v1.PremiereStatusReq> {
        public val defaultInstance: bilibili.pgc.service.premiere.v1.PremiereStatusReq by lazy { bilibili.pgc.service.premiere.v1.PremiereStatusReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.service.premiere.v1.PremiereStatusReq = bilibili.pgc.service.premiere.v1.PremiereStatusReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.service.premiere.v1.PremiereStatusReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.service.premiere.v1.PremiereStatusReq",
            messageClass = bilibili.pgc.service.premiere.v1.PremiereStatusReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epId",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReq::epId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereStatusReply(
    val progress: Long = 0L,
    val startTime: Long = 0L,
    val delayTime: Long = 0L,
    val onlineCount: Long = 0L,
    val status: Int = 0,
    val afterPremiereType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.service.premiere.v1.PremiereStatusReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.service.premiere.v1.PremiereStatusReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.service.premiere.v1.PremiereStatusReply> {
        public val defaultInstance: bilibili.pgc.service.premiere.v1.PremiereStatusReply by lazy { bilibili.pgc.service.premiere.v1.PremiereStatusReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.service.premiere.v1.PremiereStatusReply = bilibili.pgc.service.premiere.v1.PremiereStatusReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.service.premiere.v1.PremiereStatusReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.service.premiere.v1.PremiereStatusReply",
            messageClass = bilibili.pgc.service.premiere.v1.PremiereStatusReply::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startTime",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "delay_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "delayTime",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::delayTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlineCount",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::onlineCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "after_premiere_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "afterPremiereType",
                        value = bilibili.pgc.service.premiere.v1.PremiereStatusReply::afterPremiereType
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereStatusReq")
public fun PremiereStatusReq?.orDefault(): bilibili.pgc.service.premiere.v1.PremiereStatusReq = this ?: PremiereStatusReq.defaultInstance

private fun PremiereStatusReq.protoMergeImpl(plus: pbandk.Message?): PremiereStatusReq = (plus as? PremiereStatusReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereStatusReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereStatusReq {
    var epId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> epId = _fieldValue as Long
        }
    }

    return PremiereStatusReq(epId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereStatusReply")
public fun PremiereStatusReply?.orDefault(): bilibili.pgc.service.premiere.v1.PremiereStatusReply = this ?: PremiereStatusReply.defaultInstance

private fun PremiereStatusReply.protoMergeImpl(plus: pbandk.Message?): PremiereStatusReply = (plus as? PremiereStatusReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereStatusReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereStatusReply {
    var progress = 0L
    var startTime = 0L
    var delayTime = 0L
    var onlineCount = 0L
    var status = 0
    var afterPremiereType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> progress = _fieldValue as Long
            2 -> startTime = _fieldValue as Long
            3 -> delayTime = _fieldValue as Long
            4 -> onlineCount = _fieldValue as Long
            5 -> status = _fieldValue as Int
            6 -> afterPremiereType = _fieldValue as Int
        }
    }

    return PremiereStatusReply(progress, startTime, delayTime, onlineCount,
        status, afterPremiereType, unknownFields)
}
