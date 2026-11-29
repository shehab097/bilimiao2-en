@file:OptIn(pbandk.PublicForGeneratedCode::class)

package pgc.gateway.vega.v1

@pbandk.Export
public data class AuthReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.AuthReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.AuthReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.AuthReq> {
        public val defaultInstance: pgc.gateway.vega.v1.AuthReq by lazy { pgc.gateway.vega.v1.AuthReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.AuthReq = pgc.gateway.vega.v1.AuthReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.AuthReq> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.AuthReq",
            messageClass = pgc.gateway.vega.v1.AuthReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class AuthResp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.AuthResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.AuthResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.AuthResp> {
        public val defaultInstance: pgc.gateway.vega.v1.AuthResp by lazy { pgc.gateway.vega.v1.AuthResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.AuthResp = pgc.gateway.vega.v1.AuthResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.AuthResp> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.AuthResp",
            messageClass = pgc.gateway.vega.v1.AuthResp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class FrameOption(
    val vegaId: Long = 0L,
    val reqId: String = "",
    val sequence: Long = 0L,
    val isAck: Boolean = false,
    val status: bilibili.rpc.Status? = null,
    val ackOrigin: String = "",
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.FrameOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.FrameOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.FrameOption> {
        public val defaultInstance: pgc.gateway.vega.v1.FrameOption by lazy { pgc.gateway.vega.v1.FrameOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.FrameOption = pgc.gateway.vega.v1.FrameOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.FrameOption> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.FrameOption",
            messageClass = pgc.gateway.vega.v1.FrameOption::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vega_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "vegaId",
                        value = pgc.gateway.vega.v1.FrameOption::vegaId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reqId",
                        value = pgc.gateway.vega.v1.FrameOption::reqId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sequence",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sequence",
                        value = pgc.gateway.vega.v1.FrameOption::sequence
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_ack",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAck",
                        value = pgc.gateway.vega.v1.FrameOption::isAck
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.rpc.Status.Companion),
                        jsonName = "status",
                        value = pgc.gateway.vega.v1.FrameOption::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ack_origin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ackOrigin",
                        value = pgc.gateway.vega.v1.FrameOption::ackOrigin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = pgc.gateway.vega.v1.FrameOption::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HeartbeatReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.HeartbeatReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.HeartbeatReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.HeartbeatReq> {
        public val defaultInstance: pgc.gateway.vega.v1.HeartbeatReq by lazy { pgc.gateway.vega.v1.HeartbeatReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.HeartbeatReq = pgc.gateway.vega.v1.HeartbeatReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.HeartbeatReq> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.HeartbeatReq",
            messageClass = pgc.gateway.vega.v1.HeartbeatReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class HeartbeatResp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.HeartbeatResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.HeartbeatResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.HeartbeatResp> {
        public val defaultInstance: pgc.gateway.vega.v1.HeartbeatResp by lazy { pgc.gateway.vega.v1.HeartbeatResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.HeartbeatResp = pgc.gateway.vega.v1.HeartbeatResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.HeartbeatResp> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.HeartbeatResp",
            messageClass = pgc.gateway.vega.v1.HeartbeatResp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class MessageAckReq(
    val vegaId: String = "",
    val reqId: String = "",
    val origin: String = "",
    val targetPath: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.MessageAckReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.MessageAckReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.MessageAckReq> {
        public val defaultInstance: pgc.gateway.vega.v1.MessageAckReq by lazy { pgc.gateway.vega.v1.MessageAckReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.MessageAckReq = pgc.gateway.vega.v1.MessageAckReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.MessageAckReq> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.MessageAckReq",
            messageClass = pgc.gateway.vega.v1.MessageAckReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vega_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vegaId",
                        value = pgc.gateway.vega.v1.MessageAckReq::vegaId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reqId",
                        value = pgc.gateway.vega.v1.MessageAckReq::reqId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "origin",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origin",
                        value = pgc.gateway.vega.v1.MessageAckReq::origin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_path",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "targetPath",
                        value = pgc.gateway.vega.v1.MessageAckReq::targetPath
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubscribeReq(
    val targetPaths: List<pgc.gateway.vega.v1.TargetPath> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.SubscribeReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.SubscribeReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.SubscribeReq> {
        public val defaultInstance: pgc.gateway.vega.v1.SubscribeReq by lazy { pgc.gateway.vega.v1.SubscribeReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.SubscribeReq = pgc.gateway.vega.v1.SubscribeReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.SubscribeReq> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.SubscribeReq",
            messageClass = pgc.gateway.vega.v1.SubscribeReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_paths",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<pgc.gateway.vega.v1.TargetPath>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = pgc.gateway.vega.v1.TargetPath.Companion)),
                        jsonName = "targetPaths",
                        value = pgc.gateway.vega.v1.SubscribeReq::targetPaths
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TargetPath(
    val key: String = "",
    val subs: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.TargetPath = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.TargetPath> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.TargetPath> {
        public val defaultInstance: pgc.gateway.vega.v1.TargetPath by lazy { pgc.gateway.vega.v1.TargetPath() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.TargetPath = pgc.gateway.vega.v1.TargetPath.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.TargetPath> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.TargetPath",
            messageClass = pgc.gateway.vega.v1.TargetPath::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "key",
                        value = pgc.gateway.vega.v1.TargetPath::key
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subs",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "subs",
                        value = pgc.gateway.vega.v1.TargetPath::subs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VegaFrame(
    val options: pgc.gateway.vega.v1.FrameOption? = null,
    val routePath: String = "",
    val body: com.google.protobuf.Any? = null,
    val subBiz: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.gateway.vega.v1.VegaFrame = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.VegaFrame> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.gateway.vega.v1.VegaFrame> {
        public val defaultInstance: pgc.gateway.vega.v1.VegaFrame by lazy { pgc.gateway.vega.v1.VegaFrame() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.gateway.vega.v1.VegaFrame = pgc.gateway.vega.v1.VegaFrame.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.gateway.vega.v1.VegaFrame> = pbandk.MessageDescriptor(
            fullName = "pgc.gateway.vega.v1.VegaFrame",
            messageClass = pgc.gateway.vega.v1.VegaFrame::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "options",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = pgc.gateway.vega.v1.FrameOption.Companion),
                        jsonName = "options",
                        value = pgc.gateway.vega.v1.VegaFrame::options
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "route_path",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "routePath",
                        value = pgc.gateway.vega.v1.VegaFrame::routePath
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "body",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "body",
                        value = pgc.gateway.vega.v1.VegaFrame::body
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_biz",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "subBiz",
                        value = pgc.gateway.vega.v1.VegaFrame::subBiz
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAuthReq")
public fun AuthReq?.orDefault(): pgc.gateway.vega.v1.AuthReq = this ?: AuthReq.defaultInstance

private fun AuthReq.protoMergeImpl(plus: pbandk.Message?): AuthReq = (plus as? AuthReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AuthReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AuthReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return AuthReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAuthResp")
public fun AuthResp?.orDefault(): pgc.gateway.vega.v1.AuthResp = this ?: AuthResp.defaultInstance

private fun AuthResp.protoMergeImpl(plus: pbandk.Message?): AuthResp = (plus as? AuthResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AuthResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AuthResp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return AuthResp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFrameOption")
public fun FrameOption?.orDefault(): pgc.gateway.vega.v1.FrameOption = this ?: FrameOption.defaultInstance

private fun FrameOption.protoMergeImpl(plus: pbandk.Message?): FrameOption = (plus as? FrameOption)?.let {
    it.copy(
        status = status?.plus(plus.status) ?: plus.status,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FrameOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FrameOption {
    var vegaId = 0L
    var reqId = ""
    var sequence = 0L
    var isAck = false
    var status: bilibili.rpc.Status? = null
    var ackOrigin = ""
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> vegaId = _fieldValue as Long
            2 -> reqId = _fieldValue as String
            3 -> sequence = _fieldValue as Long
            4 -> isAck = _fieldValue as Boolean
            5 -> status = _fieldValue as bilibili.rpc.Status
            6 -> ackOrigin = _fieldValue as String
            7 -> mid = _fieldValue as Long
        }
    }

    return FrameOption(vegaId, reqId, sequence, isAck,
        status, ackOrigin, mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHeartbeatReq")
public fun HeartbeatReq?.orDefault(): pgc.gateway.vega.v1.HeartbeatReq = this ?: HeartbeatReq.defaultInstance

private fun HeartbeatReq.protoMergeImpl(plus: pbandk.Message?): HeartbeatReq = (plus as? HeartbeatReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HeartbeatReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HeartbeatReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return HeartbeatReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHeartbeatResp")
public fun HeartbeatResp?.orDefault(): pgc.gateway.vega.v1.HeartbeatResp = this ?: HeartbeatResp.defaultInstance

private fun HeartbeatResp.protoMergeImpl(plus: pbandk.Message?): HeartbeatResp = (plus as? HeartbeatResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HeartbeatResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HeartbeatResp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return HeartbeatResp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMessageAckReq")
public fun MessageAckReq?.orDefault(): pgc.gateway.vega.v1.MessageAckReq = this ?: MessageAckReq.defaultInstance

private fun MessageAckReq.protoMergeImpl(plus: pbandk.Message?): MessageAckReq = (plus as? MessageAckReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MessageAckReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MessageAckReq {
    var vegaId = ""
    var reqId = ""
    var origin = ""
    var targetPath = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> vegaId = _fieldValue as String
            2 -> reqId = _fieldValue as String
            3 -> origin = _fieldValue as String
            4 -> targetPath = _fieldValue as String
        }
    }

    return MessageAckReq(vegaId, reqId, origin, targetPath, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubscribeReq")
public fun SubscribeReq?.orDefault(): pgc.gateway.vega.v1.SubscribeReq = this ?: SubscribeReq.defaultInstance

private fun SubscribeReq.protoMergeImpl(plus: pbandk.Message?): SubscribeReq = (plus as? SubscribeReq)?.let {
    it.copy(
        targetPaths = targetPaths + plus.targetPaths,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubscribeReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubscribeReq {
    var targetPaths: pbandk.ListWithSize.Builder<pgc.gateway.vega.v1.TargetPath>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> targetPaths = (targetPaths ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<pgc.gateway.vega.v1.TargetPath> }
        }
    }

    return SubscribeReq(pbandk.ListWithSize.Builder.fixed(targetPaths), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTargetPath")
public fun TargetPath?.orDefault(): pgc.gateway.vega.v1.TargetPath = this ?: TargetPath.defaultInstance

private fun TargetPath.protoMergeImpl(plus: pbandk.Message?): TargetPath = (plus as? TargetPath)?.let {
    it.copy(
        subs = subs?.plus(plus.subs) ?: plus.subs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TargetPath.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TargetPath {
    var key = ""
    var subs: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> subs = _fieldValue as com.google.protobuf.Any
        }
    }

    return TargetPath(key, subs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVegaFrame")
public fun VegaFrame?.orDefault(): pgc.gateway.vega.v1.VegaFrame = this ?: VegaFrame.defaultInstance

private fun VegaFrame.protoMergeImpl(plus: pbandk.Message?): VegaFrame = (plus as? VegaFrame)?.let {
    it.copy(
        options = options?.plus(plus.options) ?: plus.options,
        body = body?.plus(plus.body) ?: plus.body,
        subBiz = subBiz?.plus(plus.subBiz) ?: plus.subBiz,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VegaFrame.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VegaFrame {
    var options: pgc.gateway.vega.v1.FrameOption? = null
    var routePath = ""
    var body: com.google.protobuf.Any? = null
    var subBiz: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> options = _fieldValue as pgc.gateway.vega.v1.FrameOption
            2 -> routePath = _fieldValue as String
            3 -> body = _fieldValue as com.google.protobuf.Any
            4 -> subBiz = _fieldValue as com.google.protobuf.Any
        }
    }

    return VegaFrame(options, routePath, body, subBiz, unknownFields)
}
