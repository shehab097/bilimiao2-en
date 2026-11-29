@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.archive.v1

@pbandk.Export
public data class Arc(
    val aid: Long = 0L,
    val videos: Long = 0L,
    val typeId: Int = 0,
    val typeName: String = "",
    val copyright: Int = 0,
    val pic: String = "",
    val title: String = "",
    val pubdate: Long = 0L,
    val ctime: Long = 0L,
    val desc: String = "",
    val state: Int = 0,
    val access: Int = 0,
    val attribute: Int = 0,
    val tag: String = "",
    val tags: List<String> = emptyList(),
    val duration: Long = 0L,
    val missionId: Long = 0L,
    val orderId: Long = 0L,
    val redirectUrl: String = "",
    val forward: Long = 0L,
    val rights: bilibili.app.archive.v1.Rights? = null,
    val author: bilibili.app.archive.v1.Author? = null,
    val stat: bilibili.app.archive.v1.Stat? = null,
    val reportResult: String = "",
    val dynamic: String = "",
    val firstCid: Long = 0L,
    val dimension: bilibili.app.archive.v1.Dimension? = null,
    val staffInfo: List<bilibili.app.archive.v1.StaffInfo> = emptyList(),
    val seasonId: Long = 0L,
    val attributeV2: Long = 0L,
    val seasonTheme: bilibili.app.archive.v1.SeasonTheme? = null,
    val shortLinkV2: String = "",
    val upFromV2: Int = 0,
    val firstFrame: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Arc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Arc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Arc> {
        public val defaultInstance: bilibili.app.archive.v1.Arc by lazy { bilibili.app.archive.v1.Arc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Arc = bilibili.app.archive.v1.Arc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Arc> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Arc",
            messageClass = bilibili.app.archive.v1.Arc::class,
            messageCompanion = this,
            fields = buildList(34) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.archive.v1.Arc::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videos",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "videos",
                        value = bilibili.app.archive.v1.Arc::videos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "typeId",
                        value = bilibili.app.archive.v1.Arc::typeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "typeName",
                        value = bilibili.app.archive.v1.Arc::typeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "copyright",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "copyright",
                        value = bilibili.app.archive.v1.Arc::copyright
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.archive.v1.Arc::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.archive.v1.Arc::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pubdate",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pubdate",
                        value = bilibili.app.archive.v1.Arc::pubdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.app.archive.v1.Arc::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.archive.v1.Arc::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.archive.v1.Arc::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "access",
                        value = bilibili.app.archive.v1.Arc::access
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attribute",
                        value = bilibili.app.archive.v1.Arc::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tag",
                        value = bilibili.app.archive.v1.Arc::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "tags",
                        value = bilibili.app.archive.v1.Arc::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.archive.v1.Arc::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mission_id",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "missionId",
                        value = bilibili.app.archive.v1.Arc::missionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_id",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "orderId",
                        value = bilibili.app.archive.v1.Arc::orderId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "redirect_url",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "redirectUrl",
                        value = bilibili.app.archive.v1.Arc::redirectUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "forward",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "forward",
                        value = bilibili.app.archive.v1.Arc::forward
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rights",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Rights.Companion),
                        jsonName = "rights",
                        value = bilibili.app.archive.v1.Arc::rights
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.app.archive.v1.Arc::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.archive.v1.Arc::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_result",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reportResult",
                        value = bilibili.app.archive.v1.Arc::reportResult
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamic",
                        value = bilibili.app.archive.v1.Arc::dynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_cid",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "firstCid",
                        value = bilibili.app.archive.v1.Arc::firstCid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.app.archive.v1.Arc::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff_info",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.archive.v1.StaffInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.StaffInfo.Companion)),
                        jsonName = "staffInfo",
                        value = bilibili.app.archive.v1.Arc::staffInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.archive.v1.Arc::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute_v2",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attributeV2",
                        value = bilibili.app.archive.v1.Arc::attributeV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_theme",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.SeasonTheme.Companion),
                        jsonName = "seasonTheme",
                        value = bilibili.app.archive.v1.Arc::seasonTheme
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link_v2",
                        number = 40,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLinkV2",
                        value = bilibili.app.archive.v1.Arc::shortLinkV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_from_v2",
                        number = 41,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "upFromV2",
                        value = bilibili.app.archive.v1.Arc::upFromV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_frame",
                        number = 42,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "firstFrame",
                        value = bilibili.app.archive.v1.Arc::firstFrame
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Author(
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Author = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Author> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Author> {
        public val defaultInstance: bilibili.app.archive.v1.Author by lazy { bilibili.app.archive.v1.Author() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Author = bilibili.app.archive.v1.Author.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Author> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Author",
            messageClass = bilibili.app.archive.v1.Author::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.archive.v1.Author::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.archive.v1.Author::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.app.archive.v1.Author::face
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dimension(
    val width: Long = 0L,
    val height: Long = 0L,
    val rotate: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Dimension = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Dimension> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Dimension> {
        public val defaultInstance: bilibili.app.archive.v1.Dimension by lazy { bilibili.app.archive.v1.Dimension() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Dimension = bilibili.app.archive.v1.Dimension.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Dimension> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Dimension",
            messageClass = bilibili.app.archive.v1.Dimension::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "width",
                        value = bilibili.app.archive.v1.Dimension::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "height",
                        value = bilibili.app.archive.v1.Dimension::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rotate",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rotate",
                        value = bilibili.app.archive.v1.Dimension::rotate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Page(
    val cid: Long = 0L,
    val page: Int = 0,
    val from: String = "",
    val part: String = "",
    val duration: Long = 0L,
    val vid: String = "",
    val desc: String = "",
    val webLink: String = "",
    val dimension: bilibili.app.archive.v1.Dimension? = null,
    val firstFrame: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Page = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Page> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Page> {
        public val defaultInstance: bilibili.app.archive.v1.Page by lazy { bilibili.app.archive.v1.Page() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Page = bilibili.app.archive.v1.Page.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Page> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Page",
            messageClass = bilibili.app.archive.v1.Page::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.archive.v1.Page::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.app.archive.v1.Page::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.archive.v1.Page::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "part",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "part",
                        value = bilibili.app.archive.v1.Page::part
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.archive.v1.Page::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vid",
                        value = bilibili.app.archive.v1.Page::vid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.archive.v1.Page::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "webLink",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "webLink",
                        value = bilibili.app.archive.v1.Page::webLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.app.archive.v1.Page::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_frame",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "firstFrame",
                        value = bilibili.app.archive.v1.Page::firstFrame
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Rights(
    val bp: Int = 0,
    val elec: Int = 0,
    val download: Int = 0,
    val movie: Int = 0,
    val pay: Int = 0,
    val hd5: Int = 0,
    val noReprint: Int = 0,
    val autoplay: Int = 0,
    val ugcPay: Int = 0,
    val isCooperation: Int = 0,
    val ugcPayPreview: Int = 0,
    val noBackground: Int = 0,
    val arcPay: Int = 0,
    val payFreeWatch: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Rights = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Rights> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Rights> {
        public val defaultInstance: bilibili.app.archive.v1.Rights by lazy { bilibili.app.archive.v1.Rights() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Rights = bilibili.app.archive.v1.Rights.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Rights> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Rights",
            messageClass = bilibili.app.archive.v1.Rights::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bp",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bp",
                        value = bilibili.app.archive.v1.Rights::bp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "elec",
                        value = bilibili.app.archive.v1.Rights::elec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "download",
                        value = bilibili.app.archive.v1.Rights::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "movie",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "movie",
                        value = bilibili.app.archive.v1.Rights::movie
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pay",
                        value = bilibili.app.archive.v1.Rights::pay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hd5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hd5",
                        value = bilibili.app.archive.v1.Rights::hd5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_reprint",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noReprint",
                        value = bilibili.app.archive.v1.Rights::noReprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "autoplay",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoplay",
                        value = bilibili.app.archive.v1.Rights::autoplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_pay",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ugcPay",
                        value = bilibili.app.archive.v1.Rights::ugcPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_cooperation",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isCooperation",
                        value = bilibili.app.archive.v1.Rights::isCooperation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_pay_preview",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ugcPayPreview",
                        value = bilibili.app.archive.v1.Rights::ugcPayPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_background",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noBackground",
                        value = bilibili.app.archive.v1.Rights::noBackground
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_pay",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "arcPay",
                        value = bilibili.app.archive.v1.Rights::arcPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_free_watch",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "payFreeWatch",
                        value = bilibili.app.archive.v1.Rights::payFreeWatch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonTheme(
    val bgColor: String = "",
    val selectedBgColor: String = "",
    val textColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.SeasonTheme = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.SeasonTheme> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.SeasonTheme> {
        public val defaultInstance: bilibili.app.archive.v1.SeasonTheme by lazy { bilibili.app.archive.v1.SeasonTheme() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.SeasonTheme = bilibili.app.archive.v1.SeasonTheme.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.SeasonTheme> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.SeasonTheme",
            messageClass = bilibili.app.archive.v1.SeasonTheme::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.archive.v1.SeasonTheme::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_bg_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedBgColor",
                        value = bilibili.app.archive.v1.SeasonTheme::selectedBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.archive.v1.SeasonTheme::textColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StaffInfo(
    val mid: Long = 0L,
    val title: String = "",
    val attribute: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.StaffInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.StaffInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.StaffInfo> {
        public val defaultInstance: bilibili.app.archive.v1.StaffInfo by lazy { bilibili.app.archive.v1.StaffInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.StaffInfo = bilibili.app.archive.v1.StaffInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.StaffInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.StaffInfo",
            messageClass = bilibili.app.archive.v1.StaffInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.archive.v1.StaffInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.archive.v1.StaffInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.app.archive.v1.StaffInfo::attribute
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Stat(
    val aid: Long = 0L,
    val view: Int = 0,
    val danmaku: Int = 0,
    val reply: Int = 0,
    val fav: Int = 0,
    val coin: Int = 0,
    val share: Int = 0,
    val nowRank: Int = 0,
    val hisRank: Int = 0,
    val like: Int = 0,
    val dislike: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.archive.v1.Stat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Stat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.archive.v1.Stat> {
        public val defaultInstance: bilibili.app.archive.v1.Stat by lazy { bilibili.app.archive.v1.Stat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.archive.v1.Stat = bilibili.app.archive.v1.Stat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.archive.v1.Stat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.archive.v1.Stat",
            messageClass = bilibili.app.archive.v1.Stat::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.archive.v1.Stat::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.app.archive.v1.Stat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.app.archive.v1.Stat::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.app.archive.v1.Stat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fav",
                        value = bilibili.app.archive.v1.Stat::fav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.app.archive.v1.Stat::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "share",
                        value = bilibili.app.archive.v1.Stat::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowRank",
                        value = bilibili.app.archive.v1.Stat::nowRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "his_rank",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hisRank",
                        value = bilibili.app.archive.v1.Stat::hisRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.app.archive.v1.Stat::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dislike",
                        value = bilibili.app.archive.v1.Stat::dislike
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArc")
public fun Arc?.orDefault(): bilibili.app.archive.v1.Arc = this ?: Arc.defaultInstance

private fun Arc.protoMergeImpl(plus: pbandk.Message?): Arc = (plus as? Arc)?.let {
    it.copy(
        tags = tags + plus.tags,
        rights = rights?.plus(plus.rights) ?: plus.rights,
        author = author?.plus(plus.author) ?: plus.author,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        staffInfo = staffInfo + plus.staffInfo,
        seasonTheme = seasonTheme?.plus(plus.seasonTheme) ?: plus.seasonTheme,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Arc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Arc {
    var aid = 0L
    var videos = 0L
    var typeId = 0
    var typeName = ""
    var copyright = 0
    var pic = ""
    var title = ""
    var pubdate = 0L
    var ctime = 0L
    var desc = ""
    var state = 0
    var access = 0
    var attribute = 0
    var tag = ""
    var tags: pbandk.ListWithSize.Builder<String>? = null
    var duration = 0L
    var missionId = 0L
    var orderId = 0L
    var redirectUrl = ""
    var forward = 0L
    var rights: bilibili.app.archive.v1.Rights? = null
    var author: bilibili.app.archive.v1.Author? = null
    var stat: bilibili.app.archive.v1.Stat? = null
    var reportResult = ""
    var dynamic = ""
    var firstCid = 0L
    var dimension: bilibili.app.archive.v1.Dimension? = null
    var staffInfo: pbandk.ListWithSize.Builder<bilibili.app.archive.v1.StaffInfo>? = null
    var seasonId = 0L
    var attributeV2 = 0L
    var seasonTheme: bilibili.app.archive.v1.SeasonTheme? = null
    var shortLinkV2 = ""
    var upFromV2 = 0
    var firstFrame = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> videos = _fieldValue as Long
            3 -> typeId = _fieldValue as Int
            4 -> typeName = _fieldValue as String
            5 -> copyright = _fieldValue as Int
            6 -> pic = _fieldValue as String
            7 -> title = _fieldValue as String
            8 -> pubdate = _fieldValue as Long
            9 -> ctime = _fieldValue as Long
            10 -> desc = _fieldValue as String
            11 -> state = _fieldValue as Int
            12 -> access = _fieldValue as Int
            13 -> attribute = _fieldValue as Int
            14 -> tag = _fieldValue as String
            15 -> tags = (tags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            16 -> duration = _fieldValue as Long
            17 -> missionId = _fieldValue as Long
            18 -> orderId = _fieldValue as Long
            19 -> redirectUrl = _fieldValue as String
            20 -> forward = _fieldValue as Long
            21 -> rights = _fieldValue as bilibili.app.archive.v1.Rights
            22 -> author = _fieldValue as bilibili.app.archive.v1.Author
            23 -> stat = _fieldValue as bilibili.app.archive.v1.Stat
            24 -> reportResult = _fieldValue as String
            25 -> dynamic = _fieldValue as String
            26 -> firstCid = _fieldValue as Long
            27 -> dimension = _fieldValue as bilibili.app.archive.v1.Dimension
            28 -> staffInfo = (staffInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.archive.v1.StaffInfo> }
            29 -> seasonId = _fieldValue as Long
            30 -> attributeV2 = _fieldValue as Long
            31 -> seasonTheme = _fieldValue as bilibili.app.archive.v1.SeasonTheme
            40 -> shortLinkV2 = _fieldValue as String
            41 -> upFromV2 = _fieldValue as Int
            42 -> firstFrame = _fieldValue as String
        }
    }

    return Arc(aid, videos, typeId, typeName,
        copyright, pic, title, pubdate,
        ctime, desc, state, access,
        attribute, tag, pbandk.ListWithSize.Builder.fixed(tags), duration,
        missionId, orderId, redirectUrl, forward,
        rights, author, stat, reportResult,
        dynamic, firstCid, dimension, pbandk.ListWithSize.Builder.fixed(staffInfo),
        seasonId, attributeV2, seasonTheme, shortLinkV2,
        upFromV2, firstFrame, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAuthor")
public fun Author?.orDefault(): bilibili.app.archive.v1.Author = this ?: Author.defaultInstance

private fun Author.protoMergeImpl(plus: pbandk.Message?): Author = (plus as? Author)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Author.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Author {
    var mid = 0L
    var name = ""
    var face = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
        }
    }

    return Author(mid, name, face, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDimension")
public fun Dimension?.orDefault(): bilibili.app.archive.v1.Dimension = this ?: Dimension.defaultInstance

private fun Dimension.protoMergeImpl(plus: pbandk.Message?): Dimension = (plus as? Dimension)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dimension.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dimension {
    var width = 0L
    var height = 0L
    var rotate = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> width = _fieldValue as Long
            2 -> height = _fieldValue as Long
            3 -> rotate = _fieldValue as Long
        }
    }

    return Dimension(width, height, rotate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPage")
public fun Page?.orDefault(): bilibili.app.archive.v1.Page = this ?: Page.defaultInstance

private fun Page.protoMergeImpl(plus: pbandk.Message?): Page = (plus as? Page)?.let {
    it.copy(
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Page.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Page {
    var cid = 0L
    var page = 0
    var from = ""
    var part = ""
    var duration = 0L
    var vid = ""
    var desc = ""
    var webLink = ""
    var dimension: bilibili.app.archive.v1.Dimension? = null
    var firstFrame = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> page = _fieldValue as Int
            3 -> from = _fieldValue as String
            4 -> part = _fieldValue as String
            5 -> duration = _fieldValue as Long
            6 -> vid = _fieldValue as String
            7 -> desc = _fieldValue as String
            8 -> webLink = _fieldValue as String
            9 -> dimension = _fieldValue as bilibili.app.archive.v1.Dimension
            10 -> firstFrame = _fieldValue as String
        }
    }

    return Page(cid, page, from, part,
        duration, vid, desc, webLink,
        dimension, firstFrame, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRights")
public fun Rights?.orDefault(): bilibili.app.archive.v1.Rights = this ?: Rights.defaultInstance

private fun Rights.protoMergeImpl(plus: pbandk.Message?): Rights = (plus as? Rights)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Rights.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Rights {
    var bp = 0
    var elec = 0
    var download = 0
    var movie = 0
    var pay = 0
    var hd5 = 0
    var noReprint = 0
    var autoplay = 0
    var ugcPay = 0
    var isCooperation = 0
    var ugcPayPreview = 0
    var noBackground = 0
    var arcPay = 0
    var payFreeWatch = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bp = _fieldValue as Int
            2 -> elec = _fieldValue as Int
            3 -> download = _fieldValue as Int
            4 -> movie = _fieldValue as Int
            5 -> pay = _fieldValue as Int
            6 -> hd5 = _fieldValue as Int
            7 -> noReprint = _fieldValue as Int
            8 -> autoplay = _fieldValue as Int
            9 -> ugcPay = _fieldValue as Int
            10 -> isCooperation = _fieldValue as Int
            11 -> ugcPayPreview = _fieldValue as Int
            12 -> noBackground = _fieldValue as Int
            13 -> arcPay = _fieldValue as Int
            14 -> payFreeWatch = _fieldValue as Int
        }
    }

    return Rights(bp, elec, download, movie,
        pay, hd5, noReprint, autoplay,
        ugcPay, isCooperation, ugcPayPreview, noBackground,
        arcPay, payFreeWatch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonTheme")
public fun SeasonTheme?.orDefault(): bilibili.app.archive.v1.SeasonTheme = this ?: SeasonTheme.defaultInstance

private fun SeasonTheme.protoMergeImpl(plus: pbandk.Message?): SeasonTheme = (plus as? SeasonTheme)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonTheme.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonTheme {
    var bgColor = ""
    var selectedBgColor = ""
    var textColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bgColor = _fieldValue as String
            2 -> selectedBgColor = _fieldValue as String
            3 -> textColor = _fieldValue as String
        }
    }

    return SeasonTheme(bgColor, selectedBgColor, textColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStaffInfo")
public fun StaffInfo?.orDefault(): bilibili.app.archive.v1.StaffInfo = this ?: StaffInfo.defaultInstance

private fun StaffInfo.protoMergeImpl(plus: pbandk.Message?): StaffInfo = (plus as? StaffInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StaffInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StaffInfo {
    var mid = 0L
    var title = ""
    var attribute = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> attribute = _fieldValue as Long
        }
    }

    return StaffInfo(mid, title, attribute, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStat")
public fun Stat?.orDefault(): bilibili.app.archive.v1.Stat = this ?: Stat.defaultInstance

private fun Stat.protoMergeImpl(plus: pbandk.Message?): Stat = (plus as? Stat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Stat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Stat {
    var aid = 0L
    var view = 0
    var danmaku = 0
    var reply = 0
    var fav = 0
    var coin = 0
    var share = 0
    var nowRank = 0
    var hisRank = 0
    var like = 0
    var dislike = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> view = _fieldValue as Int
            3 -> danmaku = _fieldValue as Int
            4 -> reply = _fieldValue as Int
            5 -> fav = _fieldValue as Int
            6 -> coin = _fieldValue as Int
            7 -> share = _fieldValue as Int
            8 -> nowRank = _fieldValue as Int
            9 -> hisRank = _fieldValue as Int
            10 -> like = _fieldValue as Int
            11 -> dislike = _fieldValue as Int
        }
    }

    return Stat(aid, view, danmaku, reply,
        fav, coin, share, nowRank,
        hisRank, like, dislike, unknownFields)
}
