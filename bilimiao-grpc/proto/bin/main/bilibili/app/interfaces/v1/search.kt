@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.interfaces.v1

@pbandk.Export
public data class DefaultWordsReply(
    val trackid: String = "",
    val param: String = "",
    val show: String = "",
    val word: String = "",
    val showFront: Long = 0L,
    val expStr: String = "",
    val goto: String = "",
    val value: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.DefaultWordsReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DefaultWordsReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.DefaultWordsReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.DefaultWordsReply by lazy { bilibili.app.interfaces.v1.DefaultWordsReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.DefaultWordsReply = bilibili.app.interfaces.v1.DefaultWordsReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DefaultWordsReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.DefaultWordsReply",
            messageClass = bilibili.app.interfaces.v1.DefaultWordsReply::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "show",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "word",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "word",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::word
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_front",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "showFront",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::showFront
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_str",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "expStr",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::expStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "value",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::value
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.DefaultWordsReply::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NftFaceIcon(
    val regionType: Int = 0,
    val icon: String = "",
    val showStatus: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.NftFaceIcon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.NftFaceIcon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.NftFaceIcon> {
        public val defaultInstance: bilibili.app.interfaces.v1.NftFaceIcon by lazy { bilibili.app.interfaces.v1.NftFaceIcon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.NftFaceIcon = bilibili.app.interfaces.v1.NftFaceIcon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.NftFaceIcon> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.NftFaceIcon",
            messageClass = bilibili.app.interfaces.v1.NftFaceIcon::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "region_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "regionType",
                        value = bilibili.app.interfaces.v1.NftFaceIcon::regionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.interfaces.v1.NftFaceIcon::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showStatus",
                        value = bilibili.app.interfaces.v1.NftFaceIcon::showStatus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DefaultWordsReq(
    val from: Long = 0L,
    val loginEvent: Long = 0L,
    val teenagersMode: Int = 0,
    val lessonsMode: Int = 0,
    val tab: String = "",
    val eventId: String = "",
    val avid: String = "",
    val query: String = "",
    val an: Long = 0L,
    val isFresh: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.DefaultWordsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DefaultWordsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.DefaultWordsReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.DefaultWordsReq by lazy { bilibili.app.interfaces.v1.DefaultWordsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.DefaultWordsReq = bilibili.app.interfaces.v1.DefaultWordsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DefaultWordsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.DefaultWordsReq",
            messageClass = bilibili.app.interfaces.v1.DefaultWordsReq::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "from",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "login_event",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "loginEvent",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::loginEvent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lessons_mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "lessonsMode",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::lessonsMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tab",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::tab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventId",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::eventId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avid",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::avid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "query",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "query",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::query
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "an",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "an",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::an
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_fresh",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "isFresh",
                        value = bilibili.app.interfaces.v1.DefaultWordsReq::isFresh
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SuggestionResult3Reply(
    val trackid: String = "",
    val list: List<bilibili.app.interfaces.v1.ResultItem> = emptyList(),
    val expStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SuggestionResult3Reply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SuggestionResult3Reply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SuggestionResult3Reply> {
        public val defaultInstance: bilibili.app.interfaces.v1.SuggestionResult3Reply by lazy { bilibili.app.interfaces.v1.SuggestionResult3Reply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SuggestionResult3Reply = bilibili.app.interfaces.v1.SuggestionResult3Reply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SuggestionResult3Reply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SuggestionResult3Reply",
            messageClass = bilibili.app.interfaces.v1.SuggestionResult3Reply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Reply::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.ResultItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.ResultItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Reply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_str",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "expStr",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Reply::expStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SuggestionResult3Req(
    val keyword: String = "",
    val highlight: Int = 0,
    val teenagersMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SuggestionResult3Req = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SuggestionResult3Req> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SuggestionResult3Req> {
        public val defaultInstance: bilibili.app.interfaces.v1.SuggestionResult3Req by lazy { bilibili.app.interfaces.v1.SuggestionResult3Req() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SuggestionResult3Req = bilibili.app.interfaces.v1.SuggestionResult3Req.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SuggestionResult3Req> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SuggestionResult3Req",
            messageClass = bilibili.app.interfaces.v1.SuggestionResult3Req::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Req::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "highlight",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "highlight",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Req::highlight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.app.interfaces.v1.SuggestionResult3Req::teenagersMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResultItem(
    val from: String = "",
    val title: String = "",
    val keyword: String = "",
    val position: Int = 0,
    val cover: String = "",
    val coverSize: Double = 0.0,
    val sugType: String = "",
    val termType: Int = 0,
    val goto: String = "",
    val uri: String = "",
    val officialVerify: bilibili.app.interfaces.v1.OfficialVerify? = null,
    val param: String = "",
    val mid: Long = 0L,
    val fans: Int = 0,
    val level: Int = 0,
    val archives: Int = 0,
    val ptime: Long = 0L,
    val seasonTypeName: String = "",
    val area: String = "",
    val style: String = "",
    val label: String = "",
    val rating: Double = 0.0,
    val vote: Int = 0,
    val badges: List<bilibili.app.interfaces.v1.ReasonStyle> = emptyList(),
    val styles: String = "",
    val moduleId: Long = 0L,
    val liveLink: String = "",
    val faceNftNew: Int = 0,
    val nftFaceIcon: bilibili.app.interfaces.v1.NftFaceIcon? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.ResultItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ResultItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.ResultItem> {
        public val defaultInstance: bilibili.app.interfaces.v1.ResultItem by lazy { bilibili.app.interfaces.v1.ResultItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.ResultItem = bilibili.app.interfaces.v1.ResultItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ResultItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.ResultItem",
            messageClass = bilibili.app.interfaces.v1.ResultItem::class,
            messageCompanion = this,
            fields = buildList(29) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.interfaces.v1.ResultItem::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.ResultItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.ResultItem::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.app.interfaces.v1.ResultItem::position
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.ResultItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_size",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "coverSize",
                        value = bilibili.app.interfaces.v1.ResultItem::coverSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sug_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sugType",
                        value = bilibili.app.interfaces.v1.ResultItem::sugType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "term_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "termType",
                        value = bilibili.app.interfaces.v1.ResultItem::termType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.interfaces.v1.ResultItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.ResultItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.app.interfaces.v1.ResultItem::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.interfaces.v1.ResultItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.ResultItem::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.app.interfaces.v1.ResultItem::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "level",
                        value = bilibili.app.interfaces.v1.ResultItem::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archives",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "archives",
                        value = bilibili.app.interfaces.v1.ResultItem::archives
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ptime",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ptime",
                        value = bilibili.app.interfaces.v1.ResultItem::ptime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type_name",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "seasonTypeName",
                        value = bilibili.app.interfaces.v1.ResultItem::seasonTypeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "area",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "area",
                        value = bilibili.app.interfaces.v1.ResultItem::area
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "style",
                        value = bilibili.app.interfaces.v1.ResultItem::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.app.interfaces.v1.ResultItem::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "rating",
                        value = bilibili.app.interfaces.v1.ResultItem::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vote",
                        value = bilibili.app.interfaces.v1.ResultItem::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.ReasonStyle.Companion)),
                        jsonName = "badges",
                        value = bilibili.app.interfaces.v1.ResultItem::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "styles",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "styles",
                        value = bilibili.app.interfaces.v1.ResultItem::styles
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_id",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "moduleId",
                        value = bilibili.app.interfaces.v1.ResultItem::moduleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.app.interfaces.v1.ResultItem::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.app.interfaces.v1.ResultItem::faceNftNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_face_icon",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.NftFaceIcon.Companion),
                        jsonName = "nftFaceIcon",
                        value = bilibili.app.interfaces.v1.ResultItem::nftFaceIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OfficialVerify(
    val type: Int = 0,
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.OfficialVerify> {
        public val defaultInstance: bilibili.app.interfaces.v1.OfficialVerify by lazy { bilibili.app.interfaces.v1.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.OfficialVerify = bilibili.app.interfaces.v1.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.OfficialVerify",
            messageClass = bilibili.app.interfaces.v1.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.interfaces.v1.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.interfaces.v1.OfficialVerify::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReasonStyle(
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.ReasonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ReasonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.ReasonStyle> {
        public val defaultInstance: bilibili.app.interfaces.v1.ReasonStyle by lazy { bilibili.app.interfaces.v1.ReasonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.ReasonStyle = bilibili.app.interfaces.v1.ReasonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ReasonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.ReasonStyle",
            messageClass = bilibili.app.interfaces.v1.ReasonStyle::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.interfaces.v1.ReasonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.interfaces.v1.ReasonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.interfaces.v1.ReasonStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.interfaces.v1.ReasonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.interfaces.v1.ReasonStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.app.interfaces.v1.ReasonStyle::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.app.interfaces.v1.ReasonStyle::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.app.interfaces.v1.ReasonStyle::bgStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForDefaultWordsReply")
public fun DefaultWordsReply?.orDefault(): bilibili.app.interfaces.v1.DefaultWordsReply = this ?: DefaultWordsReply.defaultInstance

private fun DefaultWordsReply.protoMergeImpl(plus: pbandk.Message?): DefaultWordsReply = (plus as? DefaultWordsReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DefaultWordsReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DefaultWordsReply {
    var trackid = ""
    var param = ""
    var show = ""
    var word = ""
    var showFront = 0L
    var expStr = ""
    var goto = ""
    var value = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trackid = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> show = _fieldValue as String
            4 -> word = _fieldValue as String
            5 -> showFront = _fieldValue as Long
            6 -> expStr = _fieldValue as String
            7 -> goto = _fieldValue as String
            8 -> value = _fieldValue as String
            9 -> uri = _fieldValue as String
        }
    }

    return DefaultWordsReply(trackid, param, show, word,
        showFront, expStr, goto, value,
        uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNftFaceIcon")
public fun NftFaceIcon?.orDefault(): bilibili.app.interfaces.v1.NftFaceIcon = this ?: NftFaceIcon.defaultInstance

private fun NftFaceIcon.protoMergeImpl(plus: pbandk.Message?): NftFaceIcon = (plus as? NftFaceIcon)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NftFaceIcon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NftFaceIcon {
    var regionType = 0
    var icon = ""
    var showStatus = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> regionType = _fieldValue as Int
            2 -> icon = _fieldValue as String
            3 -> showStatus = _fieldValue as Int
        }
    }

    return NftFaceIcon(regionType, icon, showStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDefaultWordsReq")
public fun DefaultWordsReq?.orDefault(): bilibili.app.interfaces.v1.DefaultWordsReq = this ?: DefaultWordsReq.defaultInstance

private fun DefaultWordsReq.protoMergeImpl(plus: pbandk.Message?): DefaultWordsReq = (plus as? DefaultWordsReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DefaultWordsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DefaultWordsReq {
    var from = 0L
    var loginEvent = 0L
    var teenagersMode = 0
    var lessonsMode = 0
    var tab = ""
    var eventId = ""
    var avid = ""
    var query = ""
    var an = 0L
    var isFresh = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> from = _fieldValue as Long
            2 -> loginEvent = _fieldValue as Long
            3 -> teenagersMode = _fieldValue as Int
            4 -> lessonsMode = _fieldValue as Int
            5 -> tab = _fieldValue as String
            6 -> eventId = _fieldValue as String
            7 -> avid = _fieldValue as String
            8 -> query = _fieldValue as String
            9 -> an = _fieldValue as Long
            10 -> isFresh = _fieldValue as Long
        }
    }

    return DefaultWordsReq(from, loginEvent, teenagersMode, lessonsMode,
        tab, eventId, avid, query,
        an, isFresh, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestionResult3Reply")
public fun SuggestionResult3Reply?.orDefault(): bilibili.app.interfaces.v1.SuggestionResult3Reply = this ?: SuggestionResult3Reply.defaultInstance

private fun SuggestionResult3Reply.protoMergeImpl(plus: pbandk.Message?): SuggestionResult3Reply = (plus as? SuggestionResult3Reply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestionResult3Reply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestionResult3Reply {
    var trackid = ""
    var list: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.ResultItem>? = null
    var expStr = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trackid = _fieldValue as String
            2 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.ResultItem> }
            3 -> expStr = _fieldValue as String
        }
    }

    return SuggestionResult3Reply(trackid, pbandk.ListWithSize.Builder.fixed(list), expStr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestionResult3Req")
public fun SuggestionResult3Req?.orDefault(): bilibili.app.interfaces.v1.SuggestionResult3Req = this ?: SuggestionResult3Req.defaultInstance

private fun SuggestionResult3Req.protoMergeImpl(plus: pbandk.Message?): SuggestionResult3Req = (plus as? SuggestionResult3Req)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestionResult3Req.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestionResult3Req {
    var keyword = ""
    var highlight = 0
    var teenagersMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> highlight = _fieldValue as Int
            3 -> teenagersMode = _fieldValue as Int
        }
    }

    return SuggestionResult3Req(keyword, highlight, teenagersMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResultItem")
public fun ResultItem?.orDefault(): bilibili.app.interfaces.v1.ResultItem = this ?: ResultItem.defaultInstance

private fun ResultItem.protoMergeImpl(plus: pbandk.Message?): ResultItem = (plus as? ResultItem)?.let {
    it.copy(
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        badges = badges + plus.badges,
        nftFaceIcon = nftFaceIcon?.plus(plus.nftFaceIcon) ?: plus.nftFaceIcon,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResultItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResultItem {
    var from = ""
    var title = ""
    var keyword = ""
    var position = 0
    var cover = ""
    var coverSize = 0.0
    var sugType = ""
    var termType = 0
    var goto = ""
    var uri = ""
    var officialVerify: bilibili.app.interfaces.v1.OfficialVerify? = null
    var param = ""
    var mid = 0L
    var fans = 0
    var level = 0
    var archives = 0
    var ptime = 0L
    var seasonTypeName = ""
    var area = ""
    var style = ""
    var label = ""
    var rating = 0.0
    var vote = 0
    var badges: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.ReasonStyle>? = null
    var styles = ""
    var moduleId = 0L
    var liveLink = ""
    var faceNftNew = 0
    var nftFaceIcon: bilibili.app.interfaces.v1.NftFaceIcon? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> from = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> keyword = _fieldValue as String
            4 -> position = _fieldValue as Int
            5 -> cover = _fieldValue as String
            6 -> coverSize = _fieldValue as Double
            7 -> sugType = _fieldValue as String
            8 -> termType = _fieldValue as Int
            9 -> goto = _fieldValue as String
            10 -> uri = _fieldValue as String
            11 -> officialVerify = _fieldValue as bilibili.app.interfaces.v1.OfficialVerify
            12 -> param = _fieldValue as String
            13 -> mid = _fieldValue as Long
            14 -> fans = _fieldValue as Int
            15 -> level = _fieldValue as Int
            16 -> archives = _fieldValue as Int
            17 -> ptime = _fieldValue as Long
            18 -> seasonTypeName = _fieldValue as String
            19 -> area = _fieldValue as String
            20 -> style = _fieldValue as String
            21 -> label = _fieldValue as String
            22 -> rating = _fieldValue as Double
            23 -> vote = _fieldValue as Int
            24 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.ReasonStyle> }
            25 -> styles = _fieldValue as String
            26 -> moduleId = _fieldValue as Long
            27 -> liveLink = _fieldValue as String
            28 -> faceNftNew = _fieldValue as Int
            29 -> nftFaceIcon = _fieldValue as bilibili.app.interfaces.v1.NftFaceIcon
        }
    }

    return ResultItem(from, title, keyword, position,
        cover, coverSize, sugType, termType,
        goto, uri, officialVerify, param,
        mid, fans, level, archives,
        ptime, seasonTypeName, area, style,
        label, rating, vote, pbandk.ListWithSize.Builder.fixed(badges),
        styles, moduleId, liveLink, faceNftNew,
        nftFaceIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.app.interfaces.v1.OfficialVerify = this ?: OfficialVerify.defaultInstance

private fun OfficialVerify.protoMergeImpl(plus: pbandk.Message?): OfficialVerify = (plus as? OfficialVerify)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OfficialVerify.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OfficialVerify {
    var type = 0
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> desc = _fieldValue as String
        }
    }

    return OfficialVerify(type, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReasonStyle")
public fun ReasonStyle?.orDefault(): bilibili.app.interfaces.v1.ReasonStyle = this ?: ReasonStyle.defaultInstance

private fun ReasonStyle.protoMergeImpl(plus: pbandk.Message?): ReasonStyle = (plus as? ReasonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReasonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReasonStyle {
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

    return ReasonStyle(text, textColor, textColorNight, bgColor,
        bgColorNight, borderColor, borderColorNight, bgStyle, unknownFields)
}
