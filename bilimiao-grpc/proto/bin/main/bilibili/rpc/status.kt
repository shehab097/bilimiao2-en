@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.rpc

@pbandk.Export
public data class Status(
    val code: Int = 0,
    val message: String = "",
    val details: List<com.google.protobuf.Any> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.rpc.Status = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.rpc.Status> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.rpc.Status> {
        public val defaultInstance: bilibili.rpc.Status by lazy { bilibili.rpc.Status() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.rpc.Status = bilibili.rpc.Status.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.rpc.Status> = pbandk.MessageDescriptor(
            fullName = "bilibili.rpc.Status",
            messageClass = bilibili.rpc.Status::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "code",
                        value = bilibili.rpc.Status::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.rpc.Status::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "details",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<com.google.protobuf.Any>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion)),
                        jsonName = "details",
                        value = bilibili.rpc.Status::details
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForStatus")
public fun Status?.orDefault(): bilibili.rpc.Status = this ?: Status.defaultInstance

private fun Status.protoMergeImpl(plus: pbandk.Message?): Status = (plus as? Status)?.let {
    it.copy(
        details = details + plus.details,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Status.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Status {
    var code = 0
    var message = ""
    var details: pbandk.ListWithSize.Builder<com.google.protobuf.Any>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Int
            2 -> message = _fieldValue as String
            3 -> details = (details ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<com.google.protobuf.Any> }
        }
    }

    return Status(code, message, pbandk.ListWithSize.Builder.fixed(details), unknownFields)
}
