@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.archive.middleware.v1

@pbandk.Export
public data class PlayerArgs(
    val qn: Long = 0L,
    val fnver: Long = 0L,
    val fnval: Long = 0L,
    val forceHost: Long = 0L,
    val voiceBalance: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.middleware.v1.PlayerArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.middleware.v1.PlayerArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.middleware.v1.PlayerArgs> {
        public val defaultInstance: bilibili.app.archive.middleware.v1.PlayerArgs by lazy { bilibili.app.archive.middleware.v1.PlayerArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.middleware.v1.PlayerArgs = bilibili.app.archive.middleware.v1.PlayerArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.middleware.v1.PlayerArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.middleware.v1.PlayerArgs",
            messageClass = bilibili.app.archive.middleware.v1.PlayerArgs::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.app.archive.middleware.v1.PlayerArgs::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnver",
                        value = bilibili.app.archive.middleware.v1.PlayerArgs::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnval",
                        value = bilibili.app.archive.middleware.v1.PlayerArgs::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "forceHost",
                        value = bilibili.app.archive.middleware.v1.PlayerArgs::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "voice_balance",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "voiceBalance",
                        value = bilibili.app.archive.middleware.v1.PlayerArgs::voiceBalance
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerArgs")
public fun PlayerArgs?.orDefault(): bilibili.app.archive.middleware.v1.PlayerArgs = this ?: PlayerArgs.defaultInstance

private fun PlayerArgs.protoMergeImpl(plus: pbandk.Message?): PlayerArgs = (plus as? PlayerArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerArgs {
    var qn = 0L
    var fnver = 0L
    var fnval = 0L
    var forceHost = 0L
    var voiceBalance = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qn = _fieldValue as Long
            2 -> fnver = _fieldValue as Long
            3 -> fnval = _fieldValue as Long
            4 -> forceHost = _fieldValue as Long
            5 -> voiceBalance = _fieldValue as Long
        }
    }

    return PlayerArgs(qn, fnver, fnval, forceHost,
        voiceBalance, unknownFields)
}
