@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.locale

@pbandk.Export
public data class Locale(
    val cLocale: bilibili.metadata.locale.LocaleIds? = null,
    val sLocale: bilibili.metadata.locale.LocaleIds? = null,
    val simCode: String = "",
    val timezone: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.locale.Locale = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.locale.Locale> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.locale.Locale> {
        public val defaultInstance: bilibili.metadata.locale.Locale by lazy { bilibili.metadata.locale.Locale() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.locale.Locale = bilibili.metadata.locale.Locale.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.locale.Locale> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.locale.Locale",
            messageClass = bilibili.metadata.locale.Locale::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "c_locale",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.metadata.locale.LocaleIds.Companion),
                        jsonName = "cLocale",
                        value = bilibili.metadata.locale.Locale::cLocale
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "s_locale",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.metadata.locale.LocaleIds.Companion),
                        jsonName = "sLocale",
                        value = bilibili.metadata.locale.Locale::sLocale
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sim_code",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "simCode",
                        value = bilibili.metadata.locale.Locale::simCode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timezone",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "timezone",
                        value = bilibili.metadata.locale.Locale::timezone
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LocaleIds(
    val language: String = "",
    val script: String = "",
    val region: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.locale.LocaleIds = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.locale.LocaleIds> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.locale.LocaleIds> {
        public val defaultInstance: bilibili.metadata.locale.LocaleIds by lazy { bilibili.metadata.locale.LocaleIds() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.locale.LocaleIds = bilibili.metadata.locale.LocaleIds.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.locale.LocaleIds> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.locale.LocaleIds",
            messageClass = bilibili.metadata.locale.LocaleIds::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "language",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "language",
                        value = bilibili.metadata.locale.LocaleIds::language
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "script",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "script",
                        value = bilibili.metadata.locale.LocaleIds::script
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "region",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "region",
                        value = bilibili.metadata.locale.LocaleIds::region
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForLocale")
public fun Locale?.orDefault(): bilibili.metadata.locale.Locale = this ?: Locale.defaultInstance

private fun Locale.protoMergeImpl(plus: pbandk.Message?): Locale = (plus as? Locale)?.let {
    it.copy(
        cLocale = cLocale?.plus(plus.cLocale) ?: plus.cLocale,
        sLocale = sLocale?.plus(plus.sLocale) ?: plus.sLocale,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Locale.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Locale {
    var cLocale: bilibili.metadata.locale.LocaleIds? = null
    var sLocale: bilibili.metadata.locale.LocaleIds? = null
    var simCode = ""
    var timezone = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cLocale = _fieldValue as bilibili.metadata.locale.LocaleIds
            2 -> sLocale = _fieldValue as bilibili.metadata.locale.LocaleIds
            3 -> simCode = _fieldValue as String
            4 -> timezone = _fieldValue as String
        }
    }

    return Locale(cLocale, sLocale, simCode, timezone, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLocaleIds")
public fun LocaleIds?.orDefault(): bilibili.metadata.locale.LocaleIds = this ?: LocaleIds.defaultInstance

private fun LocaleIds.protoMergeImpl(plus: pbandk.Message?): LocaleIds = (plus as? LocaleIds)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LocaleIds.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LocaleIds {
    var language = ""
    var script = ""
    var region = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> language = _fieldValue as String
            2 -> script = _fieldValue as String
            3 -> region = _fieldValue as String
        }
    }

    return LocaleIds(language, script, region, unknownFields)
}
