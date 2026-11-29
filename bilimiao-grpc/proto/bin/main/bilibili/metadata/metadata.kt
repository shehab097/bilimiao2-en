@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata

@pbandk.Export
public data class Metadata(
    val accessKey: String = "",
    val mobiApp: String = "",
    val device: String = "",
    val build: Int = 0,
    val channel: String = "",
    val buvid: String = "",
    val platform: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.Metadata = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.Metadata> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.Metadata> {
        public val defaultInstance: bilibili.metadata.Metadata by lazy { bilibili.metadata.Metadata() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.Metadata = bilibili.metadata.Metadata.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.Metadata> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.Metadata",
            messageClass = bilibili.metadata.Metadata::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access_key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "accessKey",
                        value = bilibili.metadata.Metadata::accessKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobi_app",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiApp",
                        value = bilibili.metadata.Metadata::mobiApp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.metadata.Metadata::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "build",
                        value = bilibili.metadata.Metadata::build
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "channel",
                        value = bilibili.metadata.Metadata::channel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buvid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buvid",
                        value = bilibili.metadata.Metadata::buvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "platform",
                        value = bilibili.metadata.Metadata::platform
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForMetadata")
public fun Metadata?.orDefault(): bilibili.metadata.Metadata = this ?: Metadata.defaultInstance

private fun Metadata.protoMergeImpl(plus: pbandk.Message?): Metadata = (plus as? Metadata)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Metadata.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Metadata {
    var accessKey = ""
    var mobiApp = ""
    var device = ""
    var build = 0
    var channel = ""
    var buvid = ""
    var platform = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> accessKey = _fieldValue as String
            2 -> mobiApp = _fieldValue as String
            3 -> device = _fieldValue as String
            4 -> build = _fieldValue as Int
            5 -> channel = _fieldValue as String
            6 -> buvid = _fieldValue as String
            7 -> platform = _fieldValue as String
        }
    }

    return Metadata(accessKey, mobiApp, device, build,
        channel, buvid, platform, unknownFields)
}
