@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.main.common.arch.doll.v1

@pbandk.Export
public data class ErrorRequest(
    val error: Int = 0,
    val time: Long = 0L,
    val delay: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.ErrorRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.ErrorRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.ErrorRequest> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.ErrorRequest by lazy { bilibili.main.common.arch.doll.v1.ErrorRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.ErrorRequest = bilibili.main.common.arch.doll.v1.ErrorRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.ErrorRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.ErrorRequest",
            messageClass = bilibili.main.common.arch.doll.v1.ErrorRequest::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.main.common.arch.doll.v1.ErrorRequest::time
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "error",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "error",
                        value = bilibili.main.common.arch.doll.v1.ErrorRequest::error
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "delay",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "delay",
                        value = bilibili.main.common.arch.doll.v1.ErrorRequest::delay
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ErrorResponse(
    val host: String = "",
    val time: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.ErrorResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.ErrorResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.ErrorResponse> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.ErrorResponse by lazy { bilibili.main.common.arch.doll.v1.ErrorResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.ErrorResponse = bilibili.main.common.arch.doll.v1.ErrorResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.ErrorResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.ErrorResponse",
            messageClass = bilibili.main.common.arch.doll.v1.ErrorResponse::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "host",
                        value = bilibili.main.common.arch.doll.v1.ErrorResponse::host
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.main.common.arch.doll.v1.ErrorResponse::time
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PingRequest(
    val time: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.PingRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.PingRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.PingRequest> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.PingRequest by lazy { bilibili.main.common.arch.doll.v1.PingRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.PingRequest = bilibili.main.common.arch.doll.v1.PingRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.PingRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.PingRequest",
            messageClass = bilibili.main.common.arch.doll.v1.PingRequest::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.main.common.arch.doll.v1.PingRequest::time
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PingResponse(
    val host: String = "",
    val time: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.PingResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.PingResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.PingResponse> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.PingResponse by lazy { bilibili.main.common.arch.doll.v1.PingResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.PingResponse = bilibili.main.common.arch.doll.v1.PingResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.PingResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.PingResponse",
            messageClass = bilibili.main.common.arch.doll.v1.PingResponse::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "host",
                        value = bilibili.main.common.arch.doll.v1.PingResponse::host
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.main.common.arch.doll.v1.PingResponse::time
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SayRequest(
    val content: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.SayRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.SayRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.SayRequest> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.SayRequest by lazy { bilibili.main.common.arch.doll.v1.SayRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.SayRequest = bilibili.main.common.arch.doll.v1.SayRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.SayRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.SayRequest",
            messageClass = bilibili.main.common.arch.doll.v1.SayRequest::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.main.common.arch.doll.v1.SayRequest::content
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SayResponse(
    val host: String = "",
    val content: String = "",
    val time: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.common.arch.doll.v1.SayResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.SayResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.common.arch.doll.v1.SayResponse> {
        public val defaultInstance: bilibili.main.common.arch.doll.v1.SayResponse by lazy { bilibili.main.common.arch.doll.v1.SayResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.common.arch.doll.v1.SayResponse = bilibili.main.common.arch.doll.v1.SayResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.common.arch.doll.v1.SayResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.common.arch.doll.v1.SayResponse",
            messageClass = bilibili.main.common.arch.doll.v1.SayResponse::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "host",
                        value = bilibili.main.common.arch.doll.v1.SayResponse::host
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.main.common.arch.doll.v1.SayResponse::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.main.common.arch.doll.v1.SayResponse::time
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForErrorRequest")
public fun ErrorRequest?.orDefault(): bilibili.main.common.arch.doll.v1.ErrorRequest = this ?: ErrorRequest.defaultInstance

private fun ErrorRequest.protoMergeImpl(plus: pbandk.Message?): ErrorRequest = (plus as? ErrorRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ErrorRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ErrorRequest {
    var error = 0
    var time = 0L
    var delay = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> time = _fieldValue as Long
            2 -> error = _fieldValue as Int
            3 -> delay = _fieldValue as Long
        }
    }

    return ErrorRequest(error, time, delay, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForErrorResponse")
public fun ErrorResponse?.orDefault(): bilibili.main.common.arch.doll.v1.ErrorResponse = this ?: ErrorResponse.defaultInstance

private fun ErrorResponse.protoMergeImpl(plus: pbandk.Message?): ErrorResponse = (plus as? ErrorResponse)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ErrorResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ErrorResponse {
    var host = ""
    var time = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> host = _fieldValue as String
            3 -> time = _fieldValue as Long
        }
    }

    return ErrorResponse(host, time, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPingRequest")
public fun PingRequest?.orDefault(): bilibili.main.common.arch.doll.v1.PingRequest = this ?: PingRequest.defaultInstance

private fun PingRequest.protoMergeImpl(plus: pbandk.Message?): PingRequest = (plus as? PingRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PingRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PingRequest {
    var time = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> time = _fieldValue as Long
        }
    }

    return PingRequest(time, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPingResponse")
public fun PingResponse?.orDefault(): bilibili.main.common.arch.doll.v1.PingResponse = this ?: PingResponse.defaultInstance

private fun PingResponse.protoMergeImpl(plus: pbandk.Message?): PingResponse = (plus as? PingResponse)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PingResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PingResponse {
    var host = ""
    var time = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> host = _fieldValue as String
            3 -> time = _fieldValue as Long
        }
    }

    return PingResponse(host, time, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSayRequest")
public fun SayRequest?.orDefault(): bilibili.main.common.arch.doll.v1.SayRequest = this ?: SayRequest.defaultInstance

private fun SayRequest.protoMergeImpl(plus: pbandk.Message?): SayRequest = (plus as? SayRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SayRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SayRequest {
    var content = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
        }
    }

    return SayRequest(content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSayResponse")
public fun SayResponse?.orDefault(): bilibili.main.common.arch.doll.v1.SayResponse = this ?: SayResponse.defaultInstance

private fun SayResponse.protoMergeImpl(plus: pbandk.Message?): SayResponse = (plus as? SayResponse)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SayResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SayResponse {
    var host = ""
    var content = ""
    var time = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> host = _fieldValue as String
            2 -> content = _fieldValue as String
            3 -> time = _fieldValue as Long
        }
    }

    return SayResponse(host, content, time, unknownFields)
}
