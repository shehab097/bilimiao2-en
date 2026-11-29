@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.space.v1

@pbandk.Export
public data class ArchiveReply(
    val item: List<bilibili.app.space.v1.BiliSpaceVideo> = emptyList(),
    val count: Int = 0,
    val episodicButton: bilibili.app.space.v1.EpisodicButton? = null,
    val order: List<bilibili.app.space.v1.OrderConfig> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.ArchiveReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.ArchiveReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.ArchiveReply> {
        public val defaultInstance: bilibili.app.space.v1.ArchiveReply by lazy { bilibili.app.space.v1.ArchiveReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.ArchiveReply = bilibili.app.space.v1.ArchiveReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.ArchiveReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.ArchiveReply",
            messageClass = bilibili.app.space.v1.ArchiveReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.space.v1.BiliSpaceVideo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.space.v1.BiliSpaceVideo.Companion)),
                        jsonName = "item",
                        value = bilibili.app.space.v1.ArchiveReply::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "count",
                        value = bilibili.app.space.v1.ArchiveReply::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodic_button",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.space.v1.EpisodicButton.Companion),
                        jsonName = "episodicButton",
                        value = bilibili.app.space.v1.ArchiveReply::episodicButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.space.v1.OrderConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.space.v1.OrderConfig.Companion)),
                        jsonName = "order",
                        value = bilibili.app.space.v1.ArchiveReply::order
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ArchiveReq(
    val vmid: Long = 0L,
    val pn: Int = 0,
    val ps: Int = 0,
    val order: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.ArchiveReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.ArchiveReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.ArchiveReq> {
        public val defaultInstance: bilibili.app.space.v1.ArchiveReq by lazy { bilibili.app.space.v1.ArchiveReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.ArchiveReq = bilibili.app.space.v1.ArchiveReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.ArchiveReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.ArchiveReq",
            messageClass = bilibili.app.space.v1.ArchiveReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vmid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "vmid",
                        value = bilibili.app.space.v1.ArchiveReq::vmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pn",
                        value = bilibili.app.space.v1.ArchiveReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.app.space.v1.ArchiveReq::ps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "order",
                        value = bilibili.app.space.v1.ArchiveReq::order
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Badge(
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val borderColor: String = "",
    val borderColorNight: String = "",
    val bgStyle: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.Badge = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.Badge> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.Badge> {
        public val defaultInstance: bilibili.app.space.v1.Badge by lazy { bilibili.app.space.v1.Badge() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.Badge = bilibili.app.space.v1.Badge.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.Badge> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.Badge",
            messageClass = bilibili.app.space.v1.Badge::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.space.v1.Badge::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.space.v1.Badge::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.space.v1.Badge::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.space.v1.Badge::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.space.v1.Badge::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.app.space.v1.Badge::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.app.space.v1.Badge::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.app.space.v1.Badge::bgStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BiliSpaceVideo(
    val title: String = "",
    val tname: String = "",
    val duration: Long = 0L,
    val cover: String = "",
    val uri: String = "",
    val param: String = "",
    val danmaku: String = "",
    val play: Int = 0,
    val ctime: Long = 0L,
    val state: Boolean = false,
    val isPopular: Boolean = false,
    val badges: List<bilibili.app.space.v1.Badge> = emptyList(),
    val coverRight: String = "",
    val bvid: String = "",
    val isSteins: Boolean = false,
    val isUgcpay: Boolean = false,
    val isCooperation: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.BiliSpaceVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.BiliSpaceVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.BiliSpaceVideo> {
        public val defaultInstance: bilibili.app.space.v1.BiliSpaceVideo by lazy { bilibili.app.space.v1.BiliSpaceVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.BiliSpaceVideo = bilibili.app.space.v1.BiliSpaceVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.BiliSpaceVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.BiliSpaceVideo",
            messageClass = bilibili.app.space.v1.BiliSpaceVideo::class,
            messageCompanion = this,
            fields = buildList(17) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.space.v1.BiliSpaceVideo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tname",
                        value = bilibili.app.space.v1.BiliSpaceVideo::tname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.space.v1.BiliSpaceVideo::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.space.v1.BiliSpaceVideo::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.space.v1.BiliSpaceVideo::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.space.v1.BiliSpaceVideo::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "danmaku",
                        value = bilibili.app.space.v1.BiliSpaceVideo::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.app.space.v1.BiliSpaceVideo::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.app.space.v1.BiliSpaceVideo::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "state",
                        value = bilibili.app.space.v1.BiliSpaceVideo::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_popular",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPopular",
                        value = bilibili.app.space.v1.BiliSpaceVideo::isPopular
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.space.v1.Badge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.space.v1.Badge.Companion)),
                        jsonName = "badges",
                        value = bilibili.app.space.v1.BiliSpaceVideo::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRight",
                        value = bilibili.app.space.v1.BiliSpaceVideo::coverRight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.space.v1.BiliSpaceVideo::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_steins",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isSteins",
                        value = bilibili.app.space.v1.BiliSpaceVideo::isSteins
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_ugcpay",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isUgcpay",
                        value = bilibili.app.space.v1.BiliSpaceVideo::isUgcpay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_cooperation",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isCooperation",
                        value = bilibili.app.space.v1.BiliSpaceVideo::isCooperation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpisodicButton(
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.EpisodicButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.EpisodicButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.EpisodicButton> {
        public val defaultInstance: bilibili.app.space.v1.EpisodicButton by lazy { bilibili.app.space.v1.EpisodicButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.EpisodicButton = bilibili.app.space.v1.EpisodicButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.EpisodicButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.EpisodicButton",
            messageClass = bilibili.app.space.v1.EpisodicButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.space.v1.EpisodicButton::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.space.v1.EpisodicButton::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OrderConfig(
    val title: String = "",
    val value: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.space.v1.OrderConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.OrderConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.space.v1.OrderConfig> {
        public val defaultInstance: bilibili.app.space.v1.OrderConfig by lazy { bilibili.app.space.v1.OrderConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.space.v1.OrderConfig = bilibili.app.space.v1.OrderConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.space.v1.OrderConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.space.v1.OrderConfig",
            messageClass = bilibili.app.space.v1.OrderConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.space.v1.OrderConfig::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "value",
                        value = bilibili.app.space.v1.OrderConfig::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArchiveReply")
public fun ArchiveReply?.orDefault(): bilibili.app.space.v1.ArchiveReply = this ?: ArchiveReply.defaultInstance

private fun ArchiveReply.protoMergeImpl(plus: pbandk.Message?): ArchiveReply = (plus as? ArchiveReply)?.let {
    it.copy(
        item = item + plus.item,
        episodicButton = episodicButton?.plus(plus.episodicButton) ?: plus.episodicButton,
        order = order + plus.order,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArchiveReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArchiveReply {
    var item: pbandk.ListWithSize.Builder<bilibili.app.space.v1.BiliSpaceVideo>? = null
    var count = 0
    var episodicButton: bilibili.app.space.v1.EpisodicButton? = null
    var order: pbandk.ListWithSize.Builder<bilibili.app.space.v1.OrderConfig>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = (item ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.space.v1.BiliSpaceVideo> }
            2 -> count = _fieldValue as Int
            3 -> episodicButton = _fieldValue as bilibili.app.space.v1.EpisodicButton
            4 -> order = (order ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.space.v1.OrderConfig> }
        }
    }

    return ArchiveReply(pbandk.ListWithSize.Builder.fixed(item), count, episodicButton, pbandk.ListWithSize.Builder.fixed(order), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArchiveReq")
public fun ArchiveReq?.orDefault(): bilibili.app.space.v1.ArchiveReq = this ?: ArchiveReq.defaultInstance

private fun ArchiveReq.protoMergeImpl(plus: pbandk.Message?): ArchiveReq = (plus as? ArchiveReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArchiveReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArchiveReq {
    var vmid = 0L
    var pn = 0
    var ps = 0
    var order = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> vmid = _fieldValue as Long
            2 -> pn = _fieldValue as Int
            3 -> ps = _fieldValue as Int
            4 -> order = _fieldValue as String
        }
    }

    return ArchiveReq(vmid, pn, ps, order, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBadge")
public fun Badge?.orDefault(): bilibili.app.space.v1.Badge = this ?: Badge.defaultInstance

private fun Badge.protoMergeImpl(plus: pbandk.Message?): Badge = (plus as? Badge)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Badge.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Badge {
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""
    var borderColor = ""
    var borderColorNight = ""
    var bgStyle = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
            4 -> bgColor = _fieldValue as String
            5 -> bgColorNight = _fieldValue as String
            6 -> borderColor = _fieldValue as String
            7 -> borderColorNight = _fieldValue as String
            8 -> bgStyle = _fieldValue as Int
        }
    }

    return Badge(text, textColor, textColorNight, bgColor,
        bgColorNight, borderColor, borderColorNight, bgStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBiliSpaceVideo")
public fun BiliSpaceVideo?.orDefault(): bilibili.app.space.v1.BiliSpaceVideo = this ?: BiliSpaceVideo.defaultInstance

private fun BiliSpaceVideo.protoMergeImpl(plus: pbandk.Message?): BiliSpaceVideo = (plus as? BiliSpaceVideo)?.let {
    it.copy(
        badges = badges + plus.badges,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BiliSpaceVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BiliSpaceVideo {
    var title = ""
    var tname = ""
    var duration = 0L
    var cover = ""
    var uri = ""
    var param = ""
    var danmaku = ""
    var play = 0
    var ctime = 0L
    var state = false
    var isPopular = false
    var badges: pbandk.ListWithSize.Builder<bilibili.app.space.v1.Badge>? = null
    var coverRight = ""
    var bvid = ""
    var isSteins = false
    var isUgcpay = false
    var isCooperation = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> tname = _fieldValue as String
            3 -> duration = _fieldValue as Long
            4 -> cover = _fieldValue as String
            5 -> uri = _fieldValue as String
            6 -> param = _fieldValue as String
            7 -> danmaku = _fieldValue as String
            8 -> play = _fieldValue as Int
            9 -> ctime = _fieldValue as Long
            10 -> state = _fieldValue as Boolean
            11 -> isPopular = _fieldValue as Boolean
            12 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.space.v1.Badge> }
            13 -> coverRight = _fieldValue as String
            14 -> bvid = _fieldValue as String
            15 -> isSteins = _fieldValue as Boolean
            16 -> isUgcpay = _fieldValue as Boolean
            17 -> isCooperation = _fieldValue as Boolean
        }
    }

    return BiliSpaceVideo(title, tname, duration, cover,
        uri, param, danmaku, play,
        ctime, state, isPopular, pbandk.ListWithSize.Builder.fixed(badges),
        coverRight, bvid, isSteins, isUgcpay,
        isCooperation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisodicButton")
public fun EpisodicButton?.orDefault(): bilibili.app.space.v1.EpisodicButton = this ?: EpisodicButton.defaultInstance

private fun EpisodicButton.protoMergeImpl(plus: pbandk.Message?): EpisodicButton = (plus as? EpisodicButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpisodicButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpisodicButton {
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return EpisodicButton(text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOrderConfig")
public fun OrderConfig?.orDefault(): bilibili.app.space.v1.OrderConfig = this ?: OrderConfig.defaultInstance

private fun OrderConfig.protoMergeImpl(plus: pbandk.Message?): OrderConfig = (plus as? OrderConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OrderConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OrderConfig {
    var title = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return OrderConfig(title, value, unknownFields)
}
