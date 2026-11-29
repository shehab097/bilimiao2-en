@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.render

@pbandk.Export
public data class Render(
    val code: Long = 0L,
    val message: String = "",
    val ttl: String = "",
    val data: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.render.Render = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.render.Render> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.render.Render> {
        public val defaultInstance: bilibili.render.Render by lazy { bilibili.render.Render() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.render.Render = bilibili.render.Render.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.render.Render> = pbandk.MessageDescriptor(
            fullName = "bilibili.render.Render",
            messageClass = bilibili.render.Render::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "code",
                        value = bilibili.render.Render::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.render.Render::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ttl",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ttl",
                        value = bilibili.render.Render::ttl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "data",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "data",
                        value = bilibili.render.Render::data
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForRender")
public fun Render?.orDefault(): bilibili.render.Render = this ?: Render.defaultInstance

private fun Render.protoMergeImpl(plus: pbandk.Message?): Render = (plus as? Render)?.let {
    it.copy(
        data = data?.plus(plus.data) ?: plus.data,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Render.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Render {
    var code = 0L
    var message = ""
    var ttl = ""
    var data: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Long
            2 -> message = _fieldValue as String
            3 -> ttl = _fieldValue as String
            4 -> data = _fieldValue as com.google.protobuf.Any
        }
    }

    return Render(code, message, ttl, data, unknownFields)
}
