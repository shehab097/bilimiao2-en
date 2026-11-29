@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.dynamic.v2

@pbandk.Export
public sealed class OpusType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.dynamic.v2.OpusType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OpusType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DYN : OpusType(0, "OPUS_TYPE_DYN")
    public object ARTICLE : OpusType(1, "OPUS_TYPE_ARTICLE")
    public object NOTE : OpusType(2, "OPUS_TYPE_NOTE")
    public object WORD : OpusType(3, "OPUS_TYPE_WORD")
    public class UNRECOGNIZED(value: Int) : OpusType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.dynamic.v2.OpusType> {
        public val values: List<bilibili.app.dynamic.v2.OpusType> by lazy { listOf(DYN, ARTICLE, NOTE, WORD) }
        override fun fromValue(value: Int): bilibili.app.dynamic.v2.OpusType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.dynamic.v2.OpusType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OpusType with name: $name")
    }
}

@pbandk.Export
public data class ListFavReq(
    val localTime: Int = 0,
    val pagination: bilibili.pagination.Pagination? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.ListFavReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.ListFavReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.ListFavReq> {
        public val defaultInstance: bilibili.app.dynamic.v2.ListFavReq by lazy { bilibili.app.dynamic.v2.ListFavReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.ListFavReq = bilibili.app.dynamic.v2.ListFavReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.ListFavReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.ListFavReq",
            messageClass = bilibili.app.dynamic.v2.ListFavReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.app.dynamic.v2.ListFavReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.Pagination.Companion),
                        jsonName = "pagination",
                        value = bilibili.app.dynamic.v2.ListFavReq::pagination
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ListFavResp(
    val itemList: List<bilibili.app.dynamic.v2.OpusFavItem> = emptyList(),
    val nextPage: bilibili.pagination.PaginationReply? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.ListFavResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.ListFavResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.ListFavResp> {
        public val defaultInstance: bilibili.app.dynamic.v2.ListFavResp by lazy { bilibili.app.dynamic.v2.ListFavResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.ListFavResp = bilibili.app.dynamic.v2.ListFavResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.ListFavResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.ListFavResp",
            messageClass = bilibili.app.dynamic.v2.ListFavResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.dynamic.v2.OpusFavItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.OpusFavItem.Companion)),
                        jsonName = "itemList",
                        value = bilibili.app.dynamic.v2.ListFavResp::itemList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_page",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.PaginationReply.Companion),
                        jsonName = "nextPage",
                        value = bilibili.app.dynamic.v2.ListFavResp::nextPage
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusFavItem(
    val opusId: Long = 0L,
    val cardUri: String = "",
    val coverPic: bilibili.app.dynamic.v2.MdlDynDrawItem? = null,
    val textParagraph: bilibili.app.dynamic.v2.Paragraph? = null,
    val bottomText: bilibili.app.dynamic.v2.CoverIconWithText? = null,
    val clickToast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.OpusFavItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusFavItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.OpusFavItem> {
        public val defaultInstance: bilibili.app.dynamic.v2.OpusFavItem by lazy { bilibili.app.dynamic.v2.OpusFavItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.OpusFavItem = bilibili.app.dynamic.v2.OpusFavItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusFavItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.OpusFavItem",
            messageClass = bilibili.app.dynamic.v2.OpusFavItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "opusId",
                        value = bilibili.app.dynamic.v2.OpusFavItem::opusId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardUri",
                        value = bilibili.app.dynamic.v2.OpusFavItem::cardUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_pic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.MdlDynDrawItem.Companion),
                        jsonName = "coverPic",
                        value = bilibili.app.dynamic.v2.OpusFavItem::coverPic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_paragraph",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.Paragraph.Companion),
                        jsonName = "textParagraph",
                        value = bilibili.app.dynamic.v2.OpusFavItem::textParagraph
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.CoverIconWithText.Companion),
                        jsonName = "bottomText",
                        value = bilibili.app.dynamic.v2.OpusFavItem::bottomText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_toast",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickToast",
                        value = bilibili.app.dynamic.v2.OpusFavItem::clickToast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusDetailReq(
    val opusType: bilibili.app.dynamic.v2.OpusType = bilibili.app.dynamic.v2.OpusType.fromValue(0),
    val oid: Long = 0L,
    val dynType: Long = 0L,
    val shareId: String = "",
    val shareMode: Int = 0,
    val localTime: Int = 0,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val config: bilibili.app.dynamic.v2.Config? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.OpusDetailReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusDetailReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.OpusDetailReq> {
        public val defaultInstance: bilibili.app.dynamic.v2.OpusDetailReq by lazy { bilibili.app.dynamic.v2.OpusDetailReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.OpusDetailReq = bilibili.app.dynamic.v2.OpusDetailReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusDetailReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.OpusDetailReq",
            messageClass = bilibili.app.dynamic.v2.OpusDetailReq::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.dynamic.v2.OpusType.Companion),
                        jsonName = "opusType",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::opusType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareId",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::shareId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_mode",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "shareMode",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::shareMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.Config.Companion),
                        jsonName = "config",
                        value = bilibili.app.dynamic.v2.OpusDetailReq::config
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusDetailResp(
    val opusItem: bilibili.app.dynamic.v2.OpusItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.OpusDetailResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusDetailResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.OpusDetailResp> {
        public val defaultInstance: bilibili.app.dynamic.v2.OpusDetailResp by lazy { bilibili.app.dynamic.v2.OpusDetailResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.OpusDetailResp = bilibili.app.dynamic.v2.OpusDetailResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusDetailResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.OpusDetailResp",
            messageClass = bilibili.app.dynamic.v2.OpusDetailResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.OpusItem.Companion),
                        jsonName = "opusItem",
                        value = bilibili.app.dynamic.v2.OpusDetailResp::opusItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusItem(
    val opusId: Long = 0L,
    val opusType: bilibili.app.dynamic.v2.OpusType = bilibili.app.dynamic.v2.OpusType.fromValue(0),
    val oid: Long = 0L,
    val modules: List<bilibili.app.dynamic.v2.Module> = emptyList(),
    val extend: bilibili.app.dynamic.v2.Extend? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.OpusItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.OpusItem> {
        public val defaultInstance: bilibili.app.dynamic.v2.OpusItem by lazy { bilibili.app.dynamic.v2.OpusItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.OpusItem = bilibili.app.dynamic.v2.OpusItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.OpusItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.OpusItem",
            messageClass = bilibili.app.dynamic.v2.OpusItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "opusId",
                        value = bilibili.app.dynamic.v2.OpusItem::opusId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.dynamic.v2.OpusType.Companion),
                        jsonName = "opusType",
                        value = bilibili.app.dynamic.v2.OpusItem::opusType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.dynamic.v2.OpusItem::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "modules",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.dynamic.v2.Module>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.Module.Companion)),
                        jsonName = "modules",
                        value = bilibili.app.dynamic.v2.OpusItem::modules
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extend",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.Extend.Companion),
                        jsonName = "extend",
                        value = bilibili.app.dynamic.v2.OpusItem::extend
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForListFavReq")
public fun ListFavReq?.orDefault(): bilibili.app.dynamic.v2.ListFavReq = this ?: ListFavReq.defaultInstance

private fun ListFavReq.protoMergeImpl(plus: pbandk.Message?): ListFavReq = (plus as? ListFavReq)?.let {
    it.copy(
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ListFavReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ListFavReq {
    var localTime = 0
    var pagination: bilibili.pagination.Pagination? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> localTime = _fieldValue as Int
            2 -> pagination = _fieldValue as bilibili.pagination.Pagination
        }
    }

    return ListFavReq(localTime, pagination, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForListFavResp")
public fun ListFavResp?.orDefault(): bilibili.app.dynamic.v2.ListFavResp = this ?: ListFavResp.defaultInstance

private fun ListFavResp.protoMergeImpl(plus: pbandk.Message?): ListFavResp = (plus as? ListFavResp)?.let {
    it.copy(
        itemList = itemList + plus.itemList,
        nextPage = nextPage?.plus(plus.nextPage) ?: plus.nextPage,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ListFavResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ListFavResp {
    var itemList: pbandk.ListWithSize.Builder<bilibili.app.dynamic.v2.OpusFavItem>? = null
    var nextPage: bilibili.pagination.PaginationReply? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemList = (itemList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.dynamic.v2.OpusFavItem> }
            2 -> nextPage = _fieldValue as bilibili.pagination.PaginationReply
        }
    }

    return ListFavResp(pbandk.ListWithSize.Builder.fixed(itemList), nextPage, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusFavItem")
public fun OpusFavItem?.orDefault(): bilibili.app.dynamic.v2.OpusFavItem = this ?: OpusFavItem.defaultInstance

private fun OpusFavItem.protoMergeImpl(plus: pbandk.Message?): OpusFavItem = (plus as? OpusFavItem)?.let {
    it.copy(
        coverPic = coverPic?.plus(plus.coverPic) ?: plus.coverPic,
        textParagraph = textParagraph?.plus(plus.textParagraph) ?: plus.textParagraph,
        bottomText = bottomText?.plus(plus.bottomText) ?: plus.bottomText,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusFavItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusFavItem {
    var opusId = 0L
    var cardUri = ""
    var coverPic: bilibili.app.dynamic.v2.MdlDynDrawItem? = null
    var textParagraph: bilibili.app.dynamic.v2.Paragraph? = null
    var bottomText: bilibili.app.dynamic.v2.CoverIconWithText? = null
    var clickToast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusId = _fieldValue as Long
            2 -> cardUri = _fieldValue as String
            3 -> coverPic = _fieldValue as bilibili.app.dynamic.v2.MdlDynDrawItem
            4 -> textParagraph = _fieldValue as bilibili.app.dynamic.v2.Paragraph
            5 -> bottomText = _fieldValue as bilibili.app.dynamic.v2.CoverIconWithText
            6 -> clickToast = _fieldValue as String
        }
    }

    return OpusFavItem(opusId, cardUri, coverPic, textParagraph,
        bottomText, clickToast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusDetailReq")
public fun OpusDetailReq?.orDefault(): bilibili.app.dynamic.v2.OpusDetailReq = this ?: OpusDetailReq.defaultInstance

private fun OpusDetailReq.protoMergeImpl(plus: pbandk.Message?): OpusDetailReq = (plus as? OpusDetailReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        config = config?.plus(plus.config) ?: plus.config,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusDetailReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusDetailReq {
    var opusType: bilibili.app.dynamic.v2.OpusType = bilibili.app.dynamic.v2.OpusType.fromValue(0)
    var oid = 0L
    var dynType = 0L
    var shareId = ""
    var shareMode = 0
    var localTime = 0
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var config: bilibili.app.dynamic.v2.Config? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusType = _fieldValue as bilibili.app.dynamic.v2.OpusType
            2 -> oid = _fieldValue as Long
            3 -> dynType = _fieldValue as Long
            4 -> shareId = _fieldValue as String
            9 -> shareMode = _fieldValue as Int
            10 -> localTime = _fieldValue as Int
            11 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            12 -> config = _fieldValue as bilibili.app.dynamic.v2.Config
        }
    }

    return OpusDetailReq(opusType, oid, dynType, shareId,
        shareMode, localTime, playerArgs, config, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusDetailResp")
public fun OpusDetailResp?.orDefault(): bilibili.app.dynamic.v2.OpusDetailResp = this ?: OpusDetailResp.defaultInstance

private fun OpusDetailResp.protoMergeImpl(plus: pbandk.Message?): OpusDetailResp = (plus as? OpusDetailResp)?.let {
    it.copy(
        opusItem = opusItem?.plus(plus.opusItem) ?: plus.opusItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusDetailResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusDetailResp {
    var opusItem: bilibili.app.dynamic.v2.OpusItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusItem = _fieldValue as bilibili.app.dynamic.v2.OpusItem
        }
    }

    return OpusDetailResp(opusItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusItem")
public fun OpusItem?.orDefault(): bilibili.app.dynamic.v2.OpusItem = this ?: OpusItem.defaultInstance

private fun OpusItem.protoMergeImpl(plus: pbandk.Message?): OpusItem = (plus as? OpusItem)?.let {
    it.copy(
        modules = modules + plus.modules,
        extend = extend?.plus(plus.extend) ?: plus.extend,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusItem {
    var opusId = 0L
    var opusType: bilibili.app.dynamic.v2.OpusType = bilibili.app.dynamic.v2.OpusType.fromValue(0)
    var oid = 0L
    var modules: pbandk.ListWithSize.Builder<bilibili.app.dynamic.v2.Module>? = null
    var extend: bilibili.app.dynamic.v2.Extend? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusId = _fieldValue as Long
            2 -> opusType = _fieldValue as bilibili.app.dynamic.v2.OpusType
            3 -> oid = _fieldValue as Long
            4 -> modules = (modules ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.dynamic.v2.Module> }
            5 -> extend = _fieldValue as bilibili.app.dynamic.v2.Extend
        }
    }

    return OpusItem(opusId, opusType, oid, pbandk.ListWithSize.Builder.fixed(modules),
        extend, unknownFields)
}
