@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.show.v1

@pbandk.Export
public data class Bubble(
    val bubbleContent: String = "",
    val version: Int = 0,
    val stime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.Bubble = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Bubble> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.Bubble> {
        public val defaultInstance: bilibili.app.show.v1.Bubble by lazy { bilibili.app.show.v1.Bubble() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.Bubble = bilibili.app.show.v1.Bubble.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Bubble> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.Bubble",
            messageClass = bilibili.app.show.v1.Bubble::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bubbleContent",
                        value = bilibili.app.show.v1.Bubble::bubbleContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "version",
                        value = bilibili.app.show.v1.Bubble::version
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.app.show.v1.Bubble::stime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Config(
    val itemTitle: String = "",
    val bottomText: String = "",
    val bottomTextCover: String = "",
    val bottomTextUrl: String = "",
    val topItems: List<bilibili.app.show.v1.EntranceShow> = emptyList(),
    val headImage: String = "",
    val pageItems: List<bilibili.app.show.v1.EntranceShow> = emptyList(),
    val hit: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.Config = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Config> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.Config> {
        public val defaultInstance: bilibili.app.show.v1.Config by lazy { bilibili.app.show.v1.Config() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.Config = bilibili.app.show.v1.Config.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Config> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.Config",
            messageClass = bilibili.app.show.v1.Config::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "itemTitle",
                        value = bilibili.app.show.v1.Config::itemTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bottomText",
                        value = bilibili.app.show.v1.Config::bottomText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_text_cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bottomTextCover",
                        value = bilibili.app.show.v1.Config::bottomTextCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_text_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bottomTextUrl",
                        value = bilibili.app.show.v1.Config::bottomTextUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_items",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.v1.EntranceShow>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.EntranceShow.Companion)),
                        jsonName = "topItems",
                        value = bilibili.app.show.v1.Config::topItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_image",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headImage",
                        value = bilibili.app.show.v1.Config::headImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_items",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.v1.EntranceShow>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.EntranceShow.Companion)),
                        jsonName = "pageItems",
                        value = bilibili.app.show.v1.Config::pageItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hit",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hit",
                        value = bilibili.app.show.v1.Config::hit
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EntranceShow(
    val icon: String = "",
    val title: String = "",
    val moduleId: String = "",
    val uri: String = "",
    val bubble: bilibili.app.show.v1.Bubble? = null,
    val entranceId: Long = 0L,
    val topPhoto: String = "",
    val entranceType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.EntranceShow = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.EntranceShow> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.EntranceShow> {
        public val defaultInstance: bilibili.app.show.v1.EntranceShow by lazy { bilibili.app.show.v1.EntranceShow() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.EntranceShow = bilibili.app.show.v1.EntranceShow.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.EntranceShow> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.EntranceShow",
            messageClass = bilibili.app.show.v1.EntranceShow::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.show.v1.EntranceShow::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.show.v1.EntranceShow::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleId",
                        value = bilibili.app.show.v1.EntranceShow::moduleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.show.v1.EntranceShow::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.Bubble.Companion),
                        jsonName = "bubble",
                        value = bilibili.app.show.v1.EntranceShow::bubble
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "entranceId",
                        value = bilibili.app.show.v1.EntranceShow::entranceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_photo",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "topPhoto",
                        value = bilibili.app.show.v1.EntranceShow::topPhoto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "entranceType",
                        value = bilibili.app.show.v1.EntranceShow::entranceType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PopularReply(
    val items: List<bilibili.app.card.v1.Card> = emptyList(),
    val config: bilibili.app.show.v1.Config? = null,
    val ver: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.PopularReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.PopularReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.PopularReply> {
        public val defaultInstance: bilibili.app.show.v1.PopularReply by lazy { bilibili.app.show.v1.PopularReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.PopularReply = bilibili.app.show.v1.PopularReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.PopularReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.PopularReply",
            messageClass = bilibili.app.show.v1.PopularReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.Card>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Card.Companion)),
                        jsonName = "items",
                        value = bilibili.app.show.v1.PopularReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.Config.Companion),
                        jsonName = "config",
                        value = bilibili.app.show.v1.PopularReply::config
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ver",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ver",
                        value = bilibili.app.show.v1.PopularReply::ver
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PopularResultReq(
    val idx: Long = 0L,
    val loginEvent: Int = 0,
    val qn: Int = 0,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val forceHost: Int = 0,
    val fourk: Int = 0,
    val spmid: String = "",
    val lastParam: String = "",
    val ver: String = "",
    val entranceId: Long = 0L,
    val locationIds: String = "",
    val sourceId: Int = 0,
    val flush: Int = 0,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.PopularResultReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.PopularResultReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.PopularResultReq> {
        public val defaultInstance: bilibili.app.show.v1.PopularResultReq by lazy { bilibili.app.show.v1.PopularResultReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.PopularResultReq = bilibili.app.show.v1.PopularResultReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.PopularResultReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.PopularResultReq",
            messageClass = bilibili.app.show.v1.PopularResultReq::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idx",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "idx",
                        value = bilibili.app.show.v1.PopularResultReq::idx
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "login_event",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "loginEvent",
                        value = bilibili.app.show.v1.PopularResultReq::loginEvent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "qn",
                        value = bilibili.app.show.v1.PopularResultReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.show.v1.PopularResultReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.show.v1.PopularResultReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.app.show.v1.PopularResultReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fourk",
                        value = bilibili.app.show.v1.PopularResultReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.show.v1.PopularResultReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_param",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lastParam",
                        value = bilibili.app.show.v1.PopularResultReq::lastParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ver",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ver",
                        value = bilibili.app.show.v1.PopularResultReq::ver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "entranceId",
                        value = bilibili.app.show.v1.PopularResultReq::entranceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "location_ids",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "locationIds",
                        value = bilibili.app.show.v1.PopularResultReq::locationIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_id",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceId",
                        value = bilibili.app.show.v1.PopularResultReq::sourceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flush",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "flush",
                        value = bilibili.app.show.v1.PopularResultReq::flush
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.show.v1.PopularResultReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForBubble")
public fun Bubble?.orDefault(): bilibili.app.show.v1.Bubble = this ?: Bubble.defaultInstance

private fun Bubble.protoMergeImpl(plus: pbandk.Message?): Bubble = (plus as? Bubble)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Bubble.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Bubble {
    var bubbleContent = ""
    var version = 0
    var stime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bubbleContent = _fieldValue as String
            2 -> version = _fieldValue as Int
            3 -> stime = _fieldValue as Long
        }
    }

    return Bubble(bubbleContent, version, stime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForConfig")
public fun Config?.orDefault(): bilibili.app.show.v1.Config = this ?: Config.defaultInstance

private fun Config.protoMergeImpl(plus: pbandk.Message?): Config = (plus as? Config)?.let {
    it.copy(
        topItems = topItems + plus.topItems,
        pageItems = pageItems + plus.pageItems,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Config.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Config {
    var itemTitle = ""
    var bottomText = ""
    var bottomTextCover = ""
    var bottomTextUrl = ""
    var topItems: pbandk.ListWithSize.Builder<bilibili.app.show.v1.EntranceShow>? = null
    var headImage = ""
    var pageItems: pbandk.ListWithSize.Builder<bilibili.app.show.v1.EntranceShow>? = null
    var hit = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemTitle = _fieldValue as String
            2 -> bottomText = _fieldValue as String
            3 -> bottomTextCover = _fieldValue as String
            4 -> bottomTextUrl = _fieldValue as String
            5 -> topItems = (topItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.v1.EntranceShow> }
            6 -> headImage = _fieldValue as String
            7 -> pageItems = (pageItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.v1.EntranceShow> }
            8 -> hit = _fieldValue as Int
        }
    }

    return Config(itemTitle, bottomText, bottomTextCover, bottomTextUrl,
        pbandk.ListWithSize.Builder.fixed(topItems), headImage, pbandk.ListWithSize.Builder.fixed(pageItems), hit, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEntranceShow")
public fun EntranceShow?.orDefault(): bilibili.app.show.v1.EntranceShow = this ?: EntranceShow.defaultInstance

private fun EntranceShow.protoMergeImpl(plus: pbandk.Message?): EntranceShow = (plus as? EntranceShow)?.let {
    it.copy(
        bubble = bubble?.plus(plus.bubble) ?: plus.bubble,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EntranceShow.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EntranceShow {
    var icon = ""
    var title = ""
    var moduleId = ""
    var uri = ""
    var bubble: bilibili.app.show.v1.Bubble? = null
    var entranceId = 0L
    var topPhoto = ""
    var entranceType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> moduleId = _fieldValue as String
            4 -> uri = _fieldValue as String
            5 -> bubble = _fieldValue as bilibili.app.show.v1.Bubble
            6 -> entranceId = _fieldValue as Long
            7 -> topPhoto = _fieldValue as String
            8 -> entranceType = _fieldValue as Int
        }
    }

    return EntranceShow(icon, title, moduleId, uri,
        bubble, entranceId, topPhoto, entranceType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPopularReply")
public fun PopularReply?.orDefault(): bilibili.app.show.v1.PopularReply = this ?: PopularReply.defaultInstance

private fun PopularReply.protoMergeImpl(plus: pbandk.Message?): PopularReply = (plus as? PopularReply)?.let {
    it.copy(
        items = items + plus.items,
        config = config?.plus(plus.config) ?: plus.config,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PopularReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PopularReply {
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.Card>? = null
    var config: bilibili.app.show.v1.Config? = null
    var ver = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.Card> }
            2 -> config = _fieldValue as bilibili.app.show.v1.Config
            3 -> ver = _fieldValue as String
        }
    }

    return PopularReply(pbandk.ListWithSize.Builder.fixed(items), config, ver, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPopularResultReq")
public fun PopularResultReq?.orDefault(): bilibili.app.show.v1.PopularResultReq = this ?: PopularResultReq.defaultInstance

private fun PopularResultReq.protoMergeImpl(plus: pbandk.Message?): PopularResultReq = (plus as? PopularResultReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PopularResultReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PopularResultReq {
    var idx = 0L
    var loginEvent = 0
    var qn = 0
    var fnver = 0
    var fnval = 0
    var forceHost = 0
    var fourk = 0
    var spmid = ""
    var lastParam = ""
    var ver = ""
    var entranceId = 0L
    var locationIds = ""
    var sourceId = 0
    var flush = 0
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> idx = _fieldValue as Long
            2 -> loginEvent = _fieldValue as Int
            3 -> qn = _fieldValue as Int
            4 -> fnver = _fieldValue as Int
            5 -> fnval = _fieldValue as Int
            6 -> forceHost = _fieldValue as Int
            7 -> fourk = _fieldValue as Int
            8 -> spmid = _fieldValue as String
            9 -> lastParam = _fieldValue as String
            10 -> ver = _fieldValue as String
            11 -> entranceId = _fieldValue as Long
            12 -> locationIds = _fieldValue as String
            13 -> sourceId = _fieldValue as Int
            14 -> flush = _fieldValue as Int
            15 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return PopularResultReq(idx, loginEvent, qn, fnver,
        fnval, forceHost, fourk, spmid,
        lastParam, ver, entranceId, locationIds,
        sourceId, flush, playerArgs, unknownFields)
}
