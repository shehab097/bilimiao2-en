@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.api.ticket.v1

@pbandk.Export
public data class GenWebTicketRequest(
    val context: Map<String, String> = emptyMap(),
    val keyId: String = "",
    val hexsign: String = "",
    val token: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GenWebTicketRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GenWebTicketRequest> {
        public val defaultInstance: bilibili.api.ticket.v1.GenWebTicketRequest by lazy { bilibili.api.ticket.v1.GenWebTicketRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GenWebTicketRequest = bilibili.api.ticket.v1.GenWebTicketRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.ticket.v1.GenWebTicketRequest",
            messageClass = bilibili.api.ticket.v1.GenWebTicketRequest::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "context",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "context",
                        value = bilibili.api.ticket.v1.GenWebTicketRequest::context
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyId",
                        value = bilibili.api.ticket.v1.GenWebTicketRequest::keyId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hexsign",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hexsign",
                        value = bilibili.api.ticket.v1.GenWebTicketRequest::hexsign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "token",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "token",
                        value = bilibili.api.ticket.v1.GenWebTicketRequest::token
                    )
                )
            }
        )
    }

    public data class ContextEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry> {
            public val defaultInstance: bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry by lazy { bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry = bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry",
                messageClass = bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class GenWebTicketResponse(
    val ticket: String = "",
    val createdAt: Long = 0L,
    val ttl: Long = 0L,
    val context: bilibili.api.ticket.v1.GenWebTicketResponse.Context? = null,
    val nav: bilibili.api.ticket.v1.GenWebTicketResponse.Nav? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GenWebTicketResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GenWebTicketResponse> {
        public val defaultInstance: bilibili.api.ticket.v1.GenWebTicketResponse by lazy { bilibili.api.ticket.v1.GenWebTicketResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GenWebTicketResponse = bilibili.api.ticket.v1.GenWebTicketResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.ticket.v1.GenWebTicketResponse",
            messageClass = bilibili.api.ticket.v1.GenWebTicketResponse::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ticket",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ticket",
                        value = bilibili.api.ticket.v1.GenWebTicketResponse::ticket
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "created_at",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "createdAt",
                        value = bilibili.api.ticket.v1.GenWebTicketResponse::createdAt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ttl",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ttl",
                        value = bilibili.api.ticket.v1.GenWebTicketResponse::ttl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "context",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.api.ticket.v1.GenWebTicketResponse.Context.Companion),
                        jsonName = "context",
                        value = bilibili.api.ticket.v1.GenWebTicketResponse::context
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nav",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.api.ticket.v1.GenWebTicketResponse.Nav.Companion),
                        jsonName = "nav",
                        value = bilibili.api.ticket.v1.GenWebTicketResponse::nav
                    )
                )
            }
        )
    }

    public data class Context(
        val vVoucher: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GenWebTicketResponse.Context = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse.Context> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GenWebTicketResponse.Context> {
            public val defaultInstance: bilibili.api.ticket.v1.GenWebTicketResponse.Context by lazy { bilibili.api.ticket.v1.GenWebTicketResponse.Context() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GenWebTicketResponse.Context = bilibili.api.ticket.v1.GenWebTicketResponse.Context.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse.Context> = pbandk.MessageDescriptor(
                fullName = "bilibili.api.ticket.v1.GenWebTicketResponse.Context",
                messageClass = bilibili.api.ticket.v1.GenWebTicketResponse.Context::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "v_voucher",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "vVoucher",
                            value = bilibili.api.ticket.v1.GenWebTicketResponse.Context::vVoucher
                        )
                    )
                }
            )
        }
    }

    public data class Nav(
        val img: String = "",
        val sub: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GenWebTicketResponse.Nav = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse.Nav> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GenWebTicketResponse.Nav> {
            public val defaultInstance: bilibili.api.ticket.v1.GenWebTicketResponse.Nav by lazy { bilibili.api.ticket.v1.GenWebTicketResponse.Nav() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GenWebTicketResponse.Nav = bilibili.api.ticket.v1.GenWebTicketResponse.Nav.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GenWebTicketResponse.Nav> = pbandk.MessageDescriptor(
                fullName = "bilibili.api.ticket.v1.GenWebTicketResponse.Nav",
                messageClass = bilibili.api.ticket.v1.GenWebTicketResponse.Nav::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "img",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "img",
                            value = bilibili.api.ticket.v1.GenWebTicketResponse.Nav::img
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "sub",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "sub",
                            value = bilibili.api.ticket.v1.GenWebTicketResponse.Nav::sub
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class GetTicketRequest(
    val context: Map<String, pbandk.ByteArr> = emptyMap(),
    val keyId: String = "",
    val sign: pbandk.ByteArr = pbandk.ByteArr.empty,
    val token: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GetTicketRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GetTicketRequest> {
        public val defaultInstance: bilibili.api.ticket.v1.GetTicketRequest by lazy { bilibili.api.ticket.v1.GetTicketRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GetTicketRequest = bilibili.api.ticket.v1.GetTicketRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.ticket.v1.GetTicketRequest",
            messageClass = bilibili.api.ticket.v1.GetTicketRequest::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "context",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, pbandk.ByteArr>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Bytes()),
                        jsonName = "context",
                        value = bilibili.api.ticket.v1.GetTicketRequest::context
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyId",
                        value = bilibili.api.ticket.v1.GetTicketRequest::keyId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bytes(),
                        jsonName = "sign",
                        value = bilibili.api.ticket.v1.GetTicketRequest::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "token",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "token",
                        value = bilibili.api.ticket.v1.GetTicketRequest::token
                    )
                )
            }
        )
    }

    public data class ContextEntry(
        override val key: String = "",
        override val value: pbandk.ByteArr = pbandk.ByteArr.empty,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, pbandk.ByteArr> {
        override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GetTicketRequest.ContextEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketRequest.ContextEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GetTicketRequest.ContextEntry> {
            public val defaultInstance: bilibili.api.ticket.v1.GetTicketRequest.ContextEntry by lazy { bilibili.api.ticket.v1.GetTicketRequest.ContextEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GetTicketRequest.ContextEntry = bilibili.api.ticket.v1.GetTicketRequest.ContextEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketRequest.ContextEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.api.ticket.v1.GetTicketRequest.ContextEntry",
                messageClass = bilibili.api.ticket.v1.GetTicketRequest.ContextEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.api.ticket.v1.GetTicketRequest.ContextEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bytes(),
                            jsonName = "value",
                            value = bilibili.api.ticket.v1.GetTicketRequest.ContextEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class GetTicketResponse(
    val ticket: String = "",
    val createdAt: Long = 0L,
    val ttl: Long = 0L,
    val context: bilibili.api.ticket.v1.GetTicketResponse.Context? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GetTicketResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GetTicketResponse> {
        public val defaultInstance: bilibili.api.ticket.v1.GetTicketResponse by lazy { bilibili.api.ticket.v1.GetTicketResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GetTicketResponse = bilibili.api.ticket.v1.GetTicketResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.ticket.v1.GetTicketResponse",
            messageClass = bilibili.api.ticket.v1.GetTicketResponse::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ticket",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ticket",
                        value = bilibili.api.ticket.v1.GetTicketResponse::ticket
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "created_at",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "createdAt",
                        value = bilibili.api.ticket.v1.GetTicketResponse::createdAt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ttl",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ttl",
                        value = bilibili.api.ticket.v1.GetTicketResponse::ttl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "context",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.api.ticket.v1.GetTicketResponse.Context.Companion),
                        jsonName = "context",
                        value = bilibili.api.ticket.v1.GetTicketResponse::context
                    )
                )
            }
        )
    }

    public data class Context(
        val vVoucher: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.api.ticket.v1.GetTicketResponse.Context = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketResponse.Context> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.api.ticket.v1.GetTicketResponse.Context> {
            public val defaultInstance: bilibili.api.ticket.v1.GetTicketResponse.Context by lazy { bilibili.api.ticket.v1.GetTicketResponse.Context() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.ticket.v1.GetTicketResponse.Context = bilibili.api.ticket.v1.GetTicketResponse.Context.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.api.ticket.v1.GetTicketResponse.Context> = pbandk.MessageDescriptor(
                fullName = "bilibili.api.ticket.v1.GetTicketResponse.Context",
                messageClass = bilibili.api.ticket.v1.GetTicketResponse.Context::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "v_voucher",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "vVoucher",
                            value = bilibili.api.ticket.v1.GetTicketResponse.Context::vVoucher
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForGenWebTicketRequest")
public fun GenWebTicketRequest?.orDefault(): bilibili.api.ticket.v1.GenWebTicketRequest = this ?: GenWebTicketRequest.defaultInstance

private fun GenWebTicketRequest.protoMergeImpl(plus: pbandk.Message?): GenWebTicketRequest = (plus as? GenWebTicketRequest)?.let {
    it.copy(
        context = context + plus.context,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GenWebTicketRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GenWebTicketRequest {
    var context: pbandk.MessageMap.Builder<String, String>? = null
    var keyId = ""
    var hexsign = ""
    var token = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> context = (context ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            2 -> keyId = _fieldValue as String
            3 -> hexsign = _fieldValue as String
            4 -> token = _fieldValue as String
        }
    }

    return GenWebTicketRequest(pbandk.MessageMap.Builder.fixed(context), keyId, hexsign, token, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGenWebTicketRequestContextEntry")
public fun GenWebTicketRequest.ContextEntry?.orDefault(): bilibili.api.ticket.v1.GenWebTicketRequest.ContextEntry = this ?: GenWebTicketRequest.ContextEntry.defaultInstance

private fun GenWebTicketRequest.ContextEntry.protoMergeImpl(plus: pbandk.Message?): GenWebTicketRequest.ContextEntry = (plus as? GenWebTicketRequest.ContextEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GenWebTicketRequest.ContextEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GenWebTicketRequest.ContextEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return GenWebTicketRequest.ContextEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGenWebTicketResponse")
public fun GenWebTicketResponse?.orDefault(): bilibili.api.ticket.v1.GenWebTicketResponse = this ?: GenWebTicketResponse.defaultInstance

private fun GenWebTicketResponse.protoMergeImpl(plus: pbandk.Message?): GenWebTicketResponse = (plus as? GenWebTicketResponse)?.let {
    it.copy(
        context = context?.plus(plus.context) ?: plus.context,
        nav = nav?.plus(plus.nav) ?: plus.nav,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GenWebTicketResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GenWebTicketResponse {
    var ticket = ""
    var createdAt = 0L
    var ttl = 0L
    var context: bilibili.api.ticket.v1.GenWebTicketResponse.Context? = null
    var nav: bilibili.api.ticket.v1.GenWebTicketResponse.Nav? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ticket = _fieldValue as String
            2 -> createdAt = _fieldValue as Long
            3 -> ttl = _fieldValue as Long
            4 -> context = _fieldValue as bilibili.api.ticket.v1.GenWebTicketResponse.Context
            5 -> nav = _fieldValue as bilibili.api.ticket.v1.GenWebTicketResponse.Nav
        }
    }

    return GenWebTicketResponse(ticket, createdAt, ttl, context,
        nav, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGenWebTicketResponseContext")
public fun GenWebTicketResponse.Context?.orDefault(): bilibili.api.ticket.v1.GenWebTicketResponse.Context = this ?: GenWebTicketResponse.Context.defaultInstance

private fun GenWebTicketResponse.Context.protoMergeImpl(plus: pbandk.Message?): GenWebTicketResponse.Context = (plus as? GenWebTicketResponse.Context)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GenWebTicketResponse.Context.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GenWebTicketResponse.Context {
    var vVoucher = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> vVoucher = _fieldValue as String
        }
    }

    return GenWebTicketResponse.Context(vVoucher, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGenWebTicketResponseNav")
public fun GenWebTicketResponse.Nav?.orDefault(): bilibili.api.ticket.v1.GenWebTicketResponse.Nav = this ?: GenWebTicketResponse.Nav.defaultInstance

private fun GenWebTicketResponse.Nav.protoMergeImpl(plus: pbandk.Message?): GenWebTicketResponse.Nav = (plus as? GenWebTicketResponse.Nav)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GenWebTicketResponse.Nav.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GenWebTicketResponse.Nav {
    var img = ""
    var sub = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> img = _fieldValue as String
            2 -> sub = _fieldValue as String
        }
    }

    return GenWebTicketResponse.Nav(img, sub, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetTicketRequest")
public fun GetTicketRequest?.orDefault(): bilibili.api.ticket.v1.GetTicketRequest = this ?: GetTicketRequest.defaultInstance

private fun GetTicketRequest.protoMergeImpl(plus: pbandk.Message?): GetTicketRequest = (plus as? GetTicketRequest)?.let {
    it.copy(
        context = context + plus.context,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetTicketRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetTicketRequest {
    var context: pbandk.MessageMap.Builder<String, pbandk.ByteArr>? = null
    var keyId = ""
    var sign: pbandk.ByteArr = pbandk.ByteArr.empty
    var token = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> context = (context ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, pbandk.ByteArr>> }
            2 -> keyId = _fieldValue as String
            3 -> sign = _fieldValue as pbandk.ByteArr
            4 -> token = _fieldValue as String
        }
    }

    return GetTicketRequest(pbandk.MessageMap.Builder.fixed(context), keyId, sign, token, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetTicketRequestContextEntry")
public fun GetTicketRequest.ContextEntry?.orDefault(): bilibili.api.ticket.v1.GetTicketRequest.ContextEntry = this ?: GetTicketRequest.ContextEntry.defaultInstance

private fun GetTicketRequest.ContextEntry.protoMergeImpl(plus: pbandk.Message?): GetTicketRequest.ContextEntry = (plus as? GetTicketRequest.ContextEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetTicketRequest.ContextEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetTicketRequest.ContextEntry {
    var key = ""
    var value: pbandk.ByteArr = pbandk.ByteArr.empty

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as pbandk.ByteArr
        }
    }

    return GetTicketRequest.ContextEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetTicketResponse")
public fun GetTicketResponse?.orDefault(): bilibili.api.ticket.v1.GetTicketResponse = this ?: GetTicketResponse.defaultInstance

private fun GetTicketResponse.protoMergeImpl(plus: pbandk.Message?): GetTicketResponse = (plus as? GetTicketResponse)?.let {
    it.copy(
        context = context?.plus(plus.context) ?: plus.context,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetTicketResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetTicketResponse {
    var ticket = ""
    var createdAt = 0L
    var ttl = 0L
    var context: bilibili.api.ticket.v1.GetTicketResponse.Context? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ticket = _fieldValue as String
            2 -> createdAt = _fieldValue as Long
            3 -> ttl = _fieldValue as Long
            4 -> context = _fieldValue as bilibili.api.ticket.v1.GetTicketResponse.Context
        }
    }

    return GetTicketResponse(ticket, createdAt, ttl, context, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetTicketResponseContext")
public fun GetTicketResponse.Context?.orDefault(): bilibili.api.ticket.v1.GetTicketResponse.Context = this ?: GetTicketResponse.Context.defaultInstance

private fun GetTicketResponse.Context.protoMergeImpl(plus: pbandk.Message?): GetTicketResponse.Context = (plus as? GetTicketResponse.Context)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetTicketResponse.Context.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetTicketResponse.Context {
    var vVoucher = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> vVoucher = _fieldValue as String
        }
    }

    return GetTicketResponse.Context(vVoucher, unknownFields)
}
