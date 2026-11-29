@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.show.v1

@pbandk.Export
public data class Item(
    val title: String = "",
    val cover: String = "",
    val param: String = "",
    val uri: String = "",
    val redirectUrl: String = "",
    val goto: String = "",
    val play: Int = 0,
    val danmaku: Int = 0,
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val reply: Int = 0,
    val favourite: Int = 0,
    val pubDate: Long = 0L,
    val rid: Int = 0,
    val rname: String = "",
    val duration: Long = 0L,
    val like: Int = 0,
    val cid: Long = 0L,
    val pts: Long = 0L,
    val cooperation: String = "",
    val attribute: Int = 0,
    val follower: Long = 0L,
    val officialVerify: bilibili.app.show.v1.OfficialVerify? = null,
    val children: List<bilibili.app.show.v1.Item> = emptyList(),
    val relation: bilibili.app.show.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.Item> {
        public val defaultInstance: bilibili.app.show.v1.Item by lazy { bilibili.app.show.v1.Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.Item = bilibili.app.show.v1.Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.Item",
            messageClass = bilibili.app.show.v1.Item::class,
            messageCompanion = this,
            fields = buildList(26) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.show.v1.Item::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.show.v1.Item::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.show.v1.Item::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.show.v1.Item::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "redirect_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "redirectUrl",
                        value = bilibili.app.show.v1.Item::redirectUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.show.v1.Item::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.app.show.v1.Item::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.app.show.v1.Item::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.show.v1.Item::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.show.v1.Item::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.app.show.v1.Item::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.app.show.v1.Item::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favourite",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favourite",
                        value = bilibili.app.show.v1.Item::favourite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_date",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pubDate",
                        value = bilibili.app.show.v1.Item::pubDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rid",
                        value = bilibili.app.show.v1.Item::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rname",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rname",
                        value = bilibili.app.show.v1.Item::rname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.show.v1.Item::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.app.show.v1.Item::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.show.v1.Item::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pts",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pts",
                        value = bilibili.app.show.v1.Item::pts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cooperation",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cooperation",
                        value = bilibili.app.show.v1.Item::cooperation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attribute",
                        value = bilibili.app.show.v1.Item::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follower",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "follower",
                        value = bilibili.app.show.v1.Item::follower
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.app.show.v1.Item::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "children",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.v1.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.Item.Companion)),
                        jsonName = "children",
                        value = bilibili.app.show.v1.Item::children
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.show.v1.Item::relation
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.OfficialVerify> {
        public val defaultInstance: bilibili.app.show.v1.OfficialVerify by lazy { bilibili.app.show.v1.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.OfficialVerify = bilibili.app.show.v1.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.OfficialVerify",
            messageClass = bilibili.app.show.v1.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.show.v1.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.show.v1.OfficialVerify::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RankAllResultReq(
    val order: String = "",
    val pn: Int = 0,
    val ps: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.RankAllResultReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankAllResultReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.RankAllResultReq> {
        public val defaultInstance: bilibili.app.show.v1.RankAllResultReq by lazy { bilibili.app.show.v1.RankAllResultReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.RankAllResultReq = bilibili.app.show.v1.RankAllResultReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankAllResultReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.RankAllResultReq",
            messageClass = bilibili.app.show.v1.RankAllResultReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "order",
                        value = bilibili.app.show.v1.RankAllResultReq::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pn",
                        value = bilibili.app.show.v1.RankAllResultReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.app.show.v1.RankAllResultReq::ps
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RankListReply(
    val items: List<bilibili.app.show.v1.Item> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.RankListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.RankListReply> {
        public val defaultInstance: bilibili.app.show.v1.RankListReply by lazy { bilibili.app.show.v1.RankListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.RankListReply = bilibili.app.show.v1.RankListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.RankListReply",
            messageClass = bilibili.app.show.v1.RankListReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.show.v1.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.show.v1.Item.Companion)),
                        jsonName = "items",
                        value = bilibili.app.show.v1.RankListReply::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RankRegionResultReq(
    val rid: Int = 0,
    val pn: Int = 0,
    val ps: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.RankRegionResultReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankRegionResultReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.RankRegionResultReq> {
        public val defaultInstance: bilibili.app.show.v1.RankRegionResultReq by lazy { bilibili.app.show.v1.RankRegionResultReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.RankRegionResultReq = bilibili.app.show.v1.RankRegionResultReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.RankRegionResultReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.RankRegionResultReq",
            messageClass = bilibili.app.show.v1.RankRegionResultReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rid",
                        value = bilibili.app.show.v1.RankRegionResultReq::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pn",
                        value = bilibili.app.show.v1.RankRegionResultReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.app.show.v1.RankRegionResultReq::ps
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relation(
    val status: Int = 0,
    val isFollow: Int = 0,
    val isFollowed: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.show.v1.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.show.v1.Relation> {
        public val defaultInstance: bilibili.app.show.v1.Relation by lazy { bilibili.app.show.v1.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.show.v1.Relation = bilibili.app.show.v1.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.show.v1.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.show.v1.Relation",
            messageClass = bilibili.app.show.v1.Relation::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.app.show.v1.Relation::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollow",
                        value = bilibili.app.show.v1.Relation::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_followed",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollowed",
                        value = bilibili.app.show.v1.Relation::isFollowed
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForItem")
public fun Item?.orDefault(): bilibili.app.show.v1.Item = this ?: Item.defaultInstance

private fun Item.protoMergeImpl(plus: pbandk.Message?): Item = (plus as? Item)?.let {
    it.copy(
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        children = children + plus.children,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Item {
    var title = ""
    var cover = ""
    var param = ""
    var uri = ""
    var redirectUrl = ""
    var goto = ""
    var play = 0
    var danmaku = 0
    var mid = 0L
    var name = ""
    var face = ""
    var reply = 0
    var favourite = 0
    var pubDate = 0L
    var rid = 0
    var rname = ""
    var duration = 0L
    var like = 0
    var cid = 0L
    var pts = 0L
    var cooperation = ""
    var attribute = 0
    var follower = 0L
    var officialVerify: bilibili.app.show.v1.OfficialVerify? = null
    var children: pbandk.ListWithSize.Builder<bilibili.app.show.v1.Item>? = null
    var relation: bilibili.app.show.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> param = _fieldValue as String
            4 -> uri = _fieldValue as String
            5 -> redirectUrl = _fieldValue as String
            6 -> goto = _fieldValue as String
            7 -> play = _fieldValue as Int
            8 -> danmaku = _fieldValue as Int
            9 -> mid = _fieldValue as Long
            10 -> name = _fieldValue as String
            11 -> face = _fieldValue as String
            12 -> reply = _fieldValue as Int
            13 -> favourite = _fieldValue as Int
            14 -> pubDate = _fieldValue as Long
            15 -> rid = _fieldValue as Int
            16 -> rname = _fieldValue as String
            17 -> duration = _fieldValue as Long
            18 -> like = _fieldValue as Int
            19 -> cid = _fieldValue as Long
            20 -> pts = _fieldValue as Long
            21 -> cooperation = _fieldValue as String
            22 -> attribute = _fieldValue as Int
            23 -> follower = _fieldValue as Long
            24 -> officialVerify = _fieldValue as bilibili.app.show.v1.OfficialVerify
            25 -> children = (children ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.v1.Item> }
            26 -> relation = _fieldValue as bilibili.app.show.v1.Relation
        }
    }

    return Item(title, cover, param, uri,
        redirectUrl, goto, play, danmaku,
        mid, name, face, reply,
        favourite, pubDate, rid, rname,
        duration, like, cid, pts,
        cooperation, attribute, follower, officialVerify,
        pbandk.ListWithSize.Builder.fixed(children), relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.app.show.v1.OfficialVerify = this ?: OfficialVerify.defaultInstance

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
@pbandk.JsName("orDefaultForRankAllResultReq")
public fun RankAllResultReq?.orDefault(): bilibili.app.show.v1.RankAllResultReq = this ?: RankAllResultReq.defaultInstance

private fun RankAllResultReq.protoMergeImpl(plus: pbandk.Message?): RankAllResultReq = (plus as? RankAllResultReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RankAllResultReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RankAllResultReq {
    var order = ""
    var pn = 0
    var ps = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> order = _fieldValue as String
            2 -> pn = _fieldValue as Int
            3 -> ps = _fieldValue as Int
        }
    }

    return RankAllResultReq(order, pn, ps, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRankListReply")
public fun RankListReply?.orDefault(): bilibili.app.show.v1.RankListReply = this ?: RankListReply.defaultInstance

private fun RankListReply.protoMergeImpl(plus: pbandk.Message?): RankListReply = (plus as? RankListReply)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RankListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RankListReply {
    var items: pbandk.ListWithSize.Builder<bilibili.app.show.v1.Item>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.show.v1.Item> }
        }
    }

    return RankListReply(pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRankRegionResultReq")
public fun RankRegionResultReq?.orDefault(): bilibili.app.show.v1.RankRegionResultReq = this ?: RankRegionResultReq.defaultInstance

private fun RankRegionResultReq.protoMergeImpl(plus: pbandk.Message?): RankRegionResultReq = (plus as? RankRegionResultReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RankRegionResultReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RankRegionResultReq {
    var rid = 0
    var pn = 0
    var ps = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rid = _fieldValue as Int
            2 -> pn = _fieldValue as Int
            3 -> ps = _fieldValue as Int
        }
    }

    return RankRegionResultReq(rid, pn, ps, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.app.show.v1.Relation = this ?: Relation.defaultInstance

private fun Relation.protoMergeImpl(plus: pbandk.Message?): Relation = (plus as? Relation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relation {
    var status = 0
    var isFollow = 0
    var isFollowed = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Int
            2 -> isFollow = _fieldValue as Int
            3 -> isFollowed = _fieldValue as Int
        }
    }

    return Relation(status, isFollow, isFollowed, unknownFields)
}
