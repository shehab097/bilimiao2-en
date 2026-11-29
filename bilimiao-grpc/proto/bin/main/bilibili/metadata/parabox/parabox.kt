@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.parabox

@pbandk.Export
public data class Exp(
    val id: Long = 0L,
    val bucket: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.parabox.Exp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.parabox.Exp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.parabox.Exp> {
        public val defaultInstance: bilibili.metadata.parabox.Exp by lazy { bilibili.metadata.parabox.Exp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.parabox.Exp = bilibili.metadata.parabox.Exp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.parabox.Exp> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.parabox.Exp",
            messageClass = bilibili.metadata.parabox.Exp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.metadata.parabox.Exp::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bucket",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bucket",
                        value = bilibili.metadata.parabox.Exp::bucket
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Exps(
    val exps: List<bilibili.metadata.parabox.Exp> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.parabox.Exps = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.parabox.Exps> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.parabox.Exps> {
        public val defaultInstance: bilibili.metadata.parabox.Exps by lazy { bilibili.metadata.parabox.Exps() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.parabox.Exps = bilibili.metadata.parabox.Exps.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.parabox.Exps> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.parabox.Exps",
            messageClass = bilibili.metadata.parabox.Exps::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exps",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.metadata.parabox.Exp>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.metadata.parabox.Exp.Companion)),
                        jsonName = "exps",
                        value = bilibili.metadata.parabox.Exps::exps
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForExp")
public fun Exp?.orDefault(): bilibili.metadata.parabox.Exp = this ?: Exp.defaultInstance

private fun Exp.protoMergeImpl(plus: pbandk.Message?): Exp = (plus as? Exp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Exp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Exp {
    var id = 0L
    var bucket = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> bucket = _fieldValue as Int
        }
    }

    return Exp(id, bucket, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExps")
public fun Exps?.orDefault(): bilibili.metadata.parabox.Exps = this ?: Exps.defaultInstance

private fun Exps.protoMergeImpl(plus: pbandk.Message?): Exps = (plus as? Exps)?.let {
    it.copy(
        exps = exps + plus.exps,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Exps.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Exps {
    var exps: pbandk.ListWithSize.Builder<bilibili.metadata.parabox.Exp>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> exps = (exps ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.metadata.parabox.Exp> }
        }
    }

    return Exps(pbandk.ListWithSize.Builder.fixed(exps), unknownFields)
}
