@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.show.region.v1

@pbandk.Export
public data class RegionConfig(
    val scenesName: String = "",
    val scenesType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.region.v1.RegionConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.region.v1.RegionConfig> {
        public val defaultInstance: bilibili.app.show.region.v1.RegionConfig by lazy { bilibili.app.show.region.v1.RegionConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.region.v1.RegionConfig = bilibili.app.show.region.v1.RegionConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.region.v1.RegionConfig",
            messageClass = bilibili.app.show.region.v1.RegionConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scenes_name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "scenesName",
                        value = bilibili.app.show.region.v1.RegionConfig::scenesName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scenes_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "scenesType",
                        value = bilibili.app.show.region.v1.RegionConfig::scenesType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RegionInfo(
    val tid: Int = 0,
    val reid: Int = 0,
    val name: String = "",
    val logo: String = "",
    val goto: String = "",
    val param: String = "",
    val uri: String = "",
    val type: Int = 0,
    val isBangumi: Int = 0,
    val children: List<bilibili.app.show.region.v1.RegionInfo> = emptyList(),
    val config: List<bilibili.app.show.region.v1.RegionConfig> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.region.v1.RegionInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.region.v1.RegionInfo> {
        public val defaultInstance: bilibili.app.show.region.v1.RegionInfo by lazy { bilibili.app.show.region.v1.RegionInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.region.v1.RegionInfo = bilibili.app.show.region.v1.RegionInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.region.v1.RegionInfo",
            messageClass = bilibili.app.show.region.v1.RegionInfo::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tid",
                        value = bilibili.app.show.region.v1.RegionInfo::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reid",
                        value = bilibili.app.show.region.v1.RegionInfo::reid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.show.region.v1.RegionInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "logo",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logo",
                        value = bilibili.app.show.region.v1.RegionInfo::logo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.show.region.v1.RegionInfo::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.show.region.v1.RegionInfo::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.show.region.v1.RegionInfo::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.show.region.v1.RegionInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_bangumi",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isBangumi",
                        value = bilibili.app.show.region.v1.RegionInfo::isBangumi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "children",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.region.v1.RegionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.region.v1.RegionInfo.Companion)),
                        jsonName = "children",
                        value = bilibili.app.show.region.v1.RegionInfo::children
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.region.v1.RegionConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.region.v1.RegionConfig.Companion)),
                        jsonName = "config",
                        value = bilibili.app.show.region.v1.RegionInfo::config
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RegionReply(
    val regions: List<bilibili.app.show.region.v1.RegionInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.region.v1.RegionReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.region.v1.RegionReply> {
        public val defaultInstance: bilibili.app.show.region.v1.RegionReply by lazy { bilibili.app.show.region.v1.RegionReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.region.v1.RegionReply = bilibili.app.show.region.v1.RegionReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.region.v1.RegionReply",
            messageClass = bilibili.app.show.region.v1.RegionReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "regions",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.region.v1.RegionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.region.v1.RegionInfo.Companion)),
                        jsonName = "regions",
                        value = bilibili.app.show.region.v1.RegionReply::regions
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RegionReq(
    val lang: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.region.v1.RegionReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.region.v1.RegionReq> {
        public val defaultInstance: bilibili.app.show.region.v1.RegionReq by lazy { bilibili.app.show.region.v1.RegionReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.region.v1.RegionReq = bilibili.app.show.region.v1.RegionReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.region.v1.RegionReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.region.v1.RegionReq",
            messageClass = bilibili.app.show.region.v1.RegionReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lang",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lang",
                        value = bilibili.app.show.region.v1.RegionReq::lang
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForRegionConfig")
public fun RegionConfig?.orDefault(): bilibili.app.show.region.v1.RegionConfig = this ?: RegionConfig.defaultInstance

private fun RegionConfig.protoMergeImpl(plus: pbandk.Message?): RegionConfig = (plus as? RegionConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RegionConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RegionConfig {
    var scenesName = ""
    var scenesType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> scenesName = _fieldValue as String
            2 -> scenesType = _fieldValue as String
        }
    }

    return RegionConfig(scenesName, scenesType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRegionInfo")
public fun RegionInfo?.orDefault(): bilibili.app.show.region.v1.RegionInfo = this ?: RegionInfo.defaultInstance

private fun RegionInfo.protoMergeImpl(plus: pbandk.Message?): RegionInfo = (plus as? RegionInfo)?.let {
    it.copy(
        children = children + plus.children,
        config = config + plus.config,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RegionInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RegionInfo {
    var tid = 0
    var reid = 0
    var name = ""
    var logo = ""
    var goto = ""
    var param = ""
    var uri = ""
    var type = 0
    var isBangumi = 0
    var children: pbandk.ListWithSize.Builder<bilibili.app.show.region.v1.RegionInfo>? = null
    var config: pbandk.ListWithSize.Builder<bilibili.app.show.region.v1.RegionConfig>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tid = _fieldValue as Int
            2 -> reid = _fieldValue as Int
            3 -> name = _fieldValue as String
            4 -> logo = _fieldValue as String
            5 -> goto = _fieldValue as String
            6 -> param = _fieldValue as String
            7 -> uri = _fieldValue as String
            8 -> type = _fieldValue as Int
            9 -> isBangumi = _fieldValue as Int
            10 -> children = (children ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.region.v1.RegionInfo> }
            11 -> config = (config ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.region.v1.RegionConfig> }
        }
    }

    return RegionInfo(tid, reid, name, logo,
        goto, param, uri, type,
        isBangumi, pbandk.ListWithSize.Builder.fixed(children), pbandk.ListWithSize.Builder.fixed(config), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRegionReply")
public fun RegionReply?.orDefault(): bilibili.app.show.region.v1.RegionReply = this ?: RegionReply.defaultInstance

private fun RegionReply.protoMergeImpl(plus: pbandk.Message?): RegionReply = (plus as? RegionReply)?.let {
    it.copy(
        regions = regions + plus.regions,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RegionReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RegionReply {
    var regions: pbandk.ListWithSize.Builder<bilibili.app.show.region.v1.RegionInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> regions = (regions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.region.v1.RegionInfo> }
        }
    }

    return RegionReply(pbandk.ListWithSize.Builder.fixed(regions), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRegionReq")
public fun RegionReq?.orDefault(): bilibili.app.show.region.v1.RegionReq = this ?: RegionReq.defaultInstance

private fun RegionReq.protoMergeImpl(plus: pbandk.Message?): RegionReq = (plus as? RegionReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RegionReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RegionReq {
    var lang = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lang = _fieldValue as String
        }
    }

    return RegionReq(lang, unknownFields)
}
