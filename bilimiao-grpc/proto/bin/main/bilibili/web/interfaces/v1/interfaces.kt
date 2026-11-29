@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.web.interfaces.v1

@pbandk.Export
public sealed class ActivitySeasonStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.web.interfaces.v1.ActivitySeasonStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ActivitySeasonStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object STATUS_NONE : ActivitySeasonStatus(0, "StatusNone")
    public object STATUS_LIVE : ActivitySeasonStatus(1, "StatusLive")
    public object STATUS_VIEW : ActivitySeasonStatus(2, "StatusView")
    public class UNRECOGNIZED(value: Int) : ActivitySeasonStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.web.interfaces.v1.ActivitySeasonStatus> {
        public val values: List<bilibili.web.interfaces.v1.ActivitySeasonStatus> by lazy { listOf(STATUS_NONE, STATUS_LIVE, STATUS_VIEW) }
        override fun fromValue(value: Int): bilibili.web.interfaces.v1.ActivitySeasonStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.web.interfaces.v1.ActivitySeasonStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ActivitySeasonStatus with name: $name")
    }
}

@pbandk.Export
public sealed class OrderType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.web.interfaces.v1.OrderType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OrderType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TYPE_NONE : OrderType(0, "TypeNone")
    public object TYPE_ORDER_ACTIVITY : OrderType(1, "TypeOrderActivity")
    public object TYPE_FAV_SEASON : OrderType(2, "TypeFavSeason")
    public object TYPE_CLICK : OrderType(3, "TypeClick")
    public class UNRECOGNIZED(value: Int) : OrderType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.web.interfaces.v1.OrderType> {
        public val values: List<bilibili.web.interfaces.v1.OrderType> by lazy { listOf(TYPE_NONE, TYPE_ORDER_ACTIVITY, TYPE_FAV_SEASON, TYPE_CLICK) }
        override fun fromValue(value: Int): bilibili.web.interfaces.v1.OrderType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.web.interfaces.v1.OrderType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OrderType with name: $name")
    }
}

@pbandk.Export
public sealed class ReplyEmoteMetaSize(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.web.interfaces.v1.ReplyEmoteMetaSize && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ReplyEmoteMetaSize.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object EMOTE_META_SIZE_UNSPECIFIED : ReplyEmoteMetaSize(0, "EMOTE_META_SIZE_UNSPECIFIED")
    public object EMOTE_META_SIZE_SMALL : ReplyEmoteMetaSize(1, "EMOTE_META_SIZE_SMALL")
    public object EMOTE_META_SIZE_BIG : ReplyEmoteMetaSize(2, "EMOTE_META_SIZE_BIG")
    public class UNRECOGNIZED(value: Int) : ReplyEmoteMetaSize(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.web.interfaces.v1.ReplyEmoteMetaSize> {
        public val values: List<bilibili.web.interfaces.v1.ReplyEmoteMetaSize> by lazy { listOf(EMOTE_META_SIZE_UNSPECIFIED, EMOTE_META_SIZE_SMALL, EMOTE_META_SIZE_BIG) }
        override fun fromValue(value: Int): bilibili.web.interfaces.v1.ReplyEmoteMetaSize = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.web.interfaces.v1.ReplyEmoteMetaSize = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ReplyEmoteMetaSize with name: $name")
    }
}

@pbandk.Export
public data class AccInfo(
    val mid: Long = 0L,
    val name: String = "",
    val sex: String = "",
    val face: String = "",
    val sign: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.AccInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.AccInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.AccInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.AccInfo by lazy { bilibili.web.interfaces.v1.AccInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.AccInfo = bilibili.web.interfaces.v1.AccInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.AccInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.AccInfo",
            messageClass = bilibili.web.interfaces.v1.AccInfo::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.AccInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.AccInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.web.interfaces.v1.AccInfo::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.web.interfaces.v1.AccInfo::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.web.interfaces.v1.AccInfo::sign
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AccountCard(
    val mid: String = "",
    val name: String = "",
    val sex: String = "",
    val rank: String = "",
    val face: String = "",
    val spacesta: Int = 0,
    val sign: String = "",
    val levelInfo: bilibili.web.interfaces.v1.CardLevelInfo? = null,
    val pendant: bilibili.web.interfaces.v1.PendantInfo? = null,
    val nameplate: bilibili.web.interfaces.v1.NameplateInfo? = null,
    val official: bilibili.web.interfaces.v1.OfficialInfo? = null,
    val officialVerify: bilibili.web.interfaces.v1.OfficialVerify? = null,
    val vip: bilibili.web.interfaces.v1.CardVip? = null,
    val fans: Long = 0L,
    val friend: Long = 0L,
    val attention: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.AccountCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.AccountCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.AccountCard> {
        public val defaultInstance: bilibili.web.interfaces.v1.AccountCard by lazy { bilibili.web.interfaces.v1.AccountCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.AccountCard = bilibili.web.interfaces.v1.AccountCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.AccountCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.AccountCard",
            messageClass = bilibili.web.interfaces.v1.AccountCard::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.AccountCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.AccountCard::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.web.interfaces.v1.AccountCard::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rank",
                        value = bilibili.web.interfaces.v1.AccountCard::rank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.web.interfaces.v1.AccountCard::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spacesta",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "spacesta",
                        value = bilibili.web.interfaces.v1.AccountCard::spacesta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.web.interfaces.v1.AccountCard::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level_info",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.CardLevelInfo.Companion),
                        jsonName = "levelInfo",
                        value = bilibili.web.interfaces.v1.AccountCard::levelInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pendant",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.PendantInfo.Companion),
                        jsonName = "pendant",
                        value = bilibili.web.interfaces.v1.AccountCard::pendant
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nameplate",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.NameplateInfo.Companion),
                        jsonName = "nameplate",
                        value = bilibili.web.interfaces.v1.AccountCard::nameplate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OfficialInfo.Companion),
                        jsonName = "official",
                        value = bilibili.web.interfaces.v1.AccountCard::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.web.interfaces.v1.AccountCard::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.CardVip.Companion),
                        jsonName = "vip",
                        value = bilibili.web.interfaces.v1.AccountCard::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fans",
                        value = bilibili.web.interfaces.v1.AccountCard::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "friend",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "friend",
                        value = bilibili.web.interfaces.v1.AccountCard::friend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attention",
                        value = bilibili.web.interfaces.v1.AccountCard::attention
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityArchiveReply(
    val arc: bilibili.web.interfaces.v1.Arc? = null,
    val bvid: String = "",
    val pages: List<bilibili.web.interfaces.v1.Page> = emptyList(),
    val reqUser: bilibili.web.interfaces.v1.ReqUser? = null,
    val staff: List<bilibili.web.interfaces.v1.Staff> = emptyList(),
    val rightRelate: bilibili.web.interfaces.v1.OperationRelate? = null,
    val bottomRelate: bilibili.web.interfaces.v1.OperationRelate? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityArchiveReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityArchiveReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityArchiveReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityArchiveReply by lazy { bilibili.web.interfaces.v1.ActivityArchiveReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityArchiveReply = bilibili.web.interfaces.v1.ActivityArchiveReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityArchiveReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityArchiveReply",
            messageClass = bilibili.web.interfaces.v1.ActivityArchiveReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Page>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Page.Companion)),
                        jsonName = "pages",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_user",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReqUser.Companion),
                        jsonName = "reqUser",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::reqUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Staff>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Staff.Companion)),
                        jsonName = "staff",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_relate",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OperationRelate.Companion),
                        jsonName = "rightRelate",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::rightRelate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_relate",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OperationRelate.Companion),
                        jsonName = "bottomRelate",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReply::bottomRelate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityArchiveReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val activityKey: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityArchiveReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityArchiveReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityArchiveReq> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityArchiveReq by lazy { bilibili.web.interfaces.v1.ActivityArchiveReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityArchiveReq = bilibili.web.interfaces.v1.ActivityArchiveReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityArchiveReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityArchiveReq",
            messageClass = bilibili.web.interfaces.v1.ActivityArchiveReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_key",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityKey",
                        value = bilibili.web.interfaces.v1.ActivityArchiveReq::activityKey
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityEpisode(
    val id: Long = 0L,
    val aid: Long = 0L,
    val bvid: String = "",
    val cid: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val author: bilibili.web.interfaces.v1.Author? = null,
    val rights: bilibili.web.interfaces.v1.Rights? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityEpisode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityEpisode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityEpisode> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityEpisode by lazy { bilibili.web.interfaces.v1.ActivityEpisode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityEpisode = bilibili.web.interfaces.v1.ActivityEpisode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityEpisode> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityEpisode",
            messageClass = bilibili.web.interfaces.v1.ActivityEpisode::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rights",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Rights.Companion),
                        jsonName = "rights",
                        value = bilibili.web.interfaces.v1.ActivityEpisode::rights
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityGame(
    val iframes: List<bilibili.web.interfaces.v1.ActivityGameIframe> = emptyList(),
    val disclaimer: String = "",
    val disclaimerUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityGame = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityGame> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityGame> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityGame by lazy { bilibili.web.interfaces.v1.ActivityGame() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityGame = bilibili.web.interfaces.v1.ActivityGame.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityGame> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityGame",
            messageClass = bilibili.web.interfaces.v1.ActivityGame::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "iframes",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.ActivityGameIframe>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityGameIframe.Companion)),
                        jsonName = "iframes",
                        value = bilibili.web.interfaces.v1.ActivityGame::iframes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disclaimer",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "disclaimer",
                        value = bilibili.web.interfaces.v1.ActivityGame::disclaimer
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disclaimer_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "disclaimerUrl",
                        value = bilibili.web.interfaces.v1.ActivityGame::disclaimerUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityGameIframe(
    val url: String = "",
    val height: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityGameIframe = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityGameIframe> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityGameIframe> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityGameIframe by lazy { bilibili.web.interfaces.v1.ActivityGameIframe() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityGameIframe = bilibili.web.interfaces.v1.ActivityGameIframe.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityGameIframe> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityGameIframe",
            messageClass = bilibili.web.interfaces.v1.ActivityGameIframe::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.web.interfaces.v1.ActivityGameIframe::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "height",
                        value = bilibili.web.interfaces.v1.ActivityGameIframe::height
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityLive(
    val roomId: Long = 0L,
    val nowTime: Long = 0L,
    val startTime: Long = 0L,
    val endTime: Long = 0L,
    val hoverPic: String = "",
    val hoverJumpUrl: String = "",
    val breakCycle: Long = 0L,
    val timeline: List<bilibili.web.interfaces.v1.LiveTimeline> = emptyList(),
    val operationRelate: bilibili.web.interfaces.v1.OperationRelate? = null,
    val replyType: Long = 0L,
    val replyId: Long = 0L,
    val hoverPicClose: String = "",
    val giftDisclaimer: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityLive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityLive> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityLive by lazy { bilibili.web.interfaces.v1.ActivityLive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityLive = bilibili.web.interfaces.v1.ActivityLive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLive> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityLive",
            messageClass = bilibili.web.interfaces.v1.ActivityLive::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.web.interfaces.v1.ActivityLive::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nowTime",
                        value = bilibili.web.interfaces.v1.ActivityLive::nowTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startTime",
                        value = bilibili.web.interfaces.v1.ActivityLive::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endTime",
                        value = bilibili.web.interfaces.v1.ActivityLive::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hover_pic",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hoverPic",
                        value = bilibili.web.interfaces.v1.ActivityLive::hoverPic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hover_jump_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hoverJumpUrl",
                        value = bilibili.web.interfaces.v1.ActivityLive::hoverJumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "break_cycle",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "breakCycle",
                        value = bilibili.web.interfaces.v1.ActivityLive::breakCycle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timeline",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.LiveTimeline>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.LiveTimeline.Companion)),
                        jsonName = "timeline",
                        value = bilibili.web.interfaces.v1.ActivityLive::timeline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operation_relate",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OperationRelate.Companion),
                        jsonName = "operationRelate",
                        value = bilibili.web.interfaces.v1.ActivityLive::operationRelate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "replyType",
                        value = bilibili.web.interfaces.v1.ActivityLive::replyType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "replyId",
                        value = bilibili.web.interfaces.v1.ActivityLive::replyId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hover_pic_close",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hoverPicClose",
                        value = bilibili.web.interfaces.v1.ActivityLive::hoverPicClose
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gift_disclaimer",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "giftDisclaimer",
                        value = bilibili.web.interfaces.v1.ActivityLive::giftDisclaimer
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityLiveTimeInfoReply(
    val nowTime: Long = 0L,
    val startTime: Long = 0L,
    val endTime: Long = 0L,
    val timeline: List<bilibili.web.interfaces.v1.LiveTimeline> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply by lazy { bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply",
            messageClass = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nowTime",
                        value = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply::nowTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startTime",
                        value = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endTime",
                        value = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timeline",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.LiveTimeline>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.LiveTimeline.Companion)),
                        jsonName = "timeline",
                        value = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply::timeline
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityLiveTimeInfoReq(
    val activityKey: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq by lazy { bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq",
            messageClass = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityKey",
                        value = bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq::activityKey
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivitySeasonReply(
    val status: bilibili.web.interfaces.v1.ActivitySeasonStatus = bilibili.web.interfaces.v1.ActivitySeasonStatus.fromValue(0),
    val title: String = "",
    val live: bilibili.web.interfaces.v1.ActivityLive? = null,
    val subscribe: bilibili.web.interfaces.v1.ActivitySubscribe? = null,
    val game: bilibili.web.interfaces.v1.ActivityGame? = null,
    val view: bilibili.web.interfaces.v1.ActivityView? = null,
    val theme: bilibili.web.interfaces.v1.ActivityTheme? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivitySeasonReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivitySeasonReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivitySeasonReply by lazy { bilibili.web.interfaces.v1.ActivitySeasonReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivitySeasonReply = bilibili.web.interfaces.v1.ActivitySeasonReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivitySeasonReply",
            messageClass = bilibili.web.interfaces.v1.ActivitySeasonReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.web.interfaces.v1.ActivitySeasonStatus.Companion),
                        jsonName = "status",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityLive.Companion),
                        jsonName = "live",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::live
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subscribe",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivitySubscribe.Companion),
                        jsonName = "subscribe",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::subscribe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityGame.Companion),
                        jsonName = "game",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::game
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityView.Companion),
                        jsonName = "view",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityTheme.Companion),
                        jsonName = "theme",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReply::theme
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivitySeasonReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val activityKey: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivitySeasonReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivitySeasonReq> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivitySeasonReq by lazy { bilibili.web.interfaces.v1.ActivitySeasonReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivitySeasonReq = bilibili.web.interfaces.v1.ActivitySeasonReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivitySeasonReq",
            messageClass = bilibili.web.interfaces.v1.ActivitySeasonReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_key",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityKey",
                        value = bilibili.web.interfaces.v1.ActivitySeasonReq::activityKey
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivitySeasonSection(
    val id: Long = 0L,
    val title: String = "",
    val type: Long = 0L,
    val episodes: List<bilibili.web.interfaces.v1.ActivityEpisode> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivitySeasonSection = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonSection> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivitySeasonSection> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivitySeasonSection by lazy { bilibili.web.interfaces.v1.ActivitySeasonSection() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivitySeasonSection = bilibili.web.interfaces.v1.ActivitySeasonSection.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySeasonSection> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivitySeasonSection",
            messageClass = bilibili.web.interfaces.v1.ActivitySeasonSection::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.ActivitySeasonSection::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.ActivitySeasonSection::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.ActivitySeasonSection::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodes",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.ActivityEpisode>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivityEpisode.Companion)),
                        jsonName = "episodes",
                        value = bilibili.web.interfaces.v1.ActivitySeasonSection::episodes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivitySubscribe(
    val status: Boolean = false,
    val title: String = "",
    val buttonTitle: String = "",
    val buttonSelectedTitle: String = "",
    val seasonStatView: Long = 0L,
    val seasonStatDanmaku: Long = 0L,
    val orderType: bilibili.web.interfaces.v1.OrderType = bilibili.web.interfaces.v1.OrderType.fromValue(0),
    val param: Param<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Param<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ReserveActivityParam(reserveActivityParam: bilibili.web.interfaces.v1.ReserveActivityParam) : Param<bilibili.web.interfaces.v1.ReserveActivityParam>(reserveActivityParam)
        public class FavSeasonParam(favSeasonParam: bilibili.web.interfaces.v1.FavSeasonParam) : Param<bilibili.web.interfaces.v1.FavSeasonParam>(favSeasonParam)
        public class JumpURLParam(jumpURLParam: bilibili.web.interfaces.v1.JumpURLParam) : Param<bilibili.web.interfaces.v1.JumpURLParam>(jumpURLParam)
    }

    val reserveActivityParam: bilibili.web.interfaces.v1.ReserveActivityParam?
        get() = (param as? Param.ReserveActivityParam)?.value
    val favSeasonParam: bilibili.web.interfaces.v1.FavSeasonParam?
        get() = (param as? Param.FavSeasonParam)?.value
    val jumpURLParam: bilibili.web.interfaces.v1.JumpURLParam?
        get() = (param as? Param.JumpURLParam)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivitySubscribe = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySubscribe> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivitySubscribe> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivitySubscribe by lazy { bilibili.web.interfaces.v1.ActivitySubscribe() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivitySubscribe = bilibili.web.interfaces.v1.ActivitySubscribe.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivitySubscribe> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivitySubscribe",
            messageClass = bilibili.web.interfaces.v1.ActivitySubscribe::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "status",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_selected_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonSelectedTitle",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::buttonSelectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_stat_view",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonStatView",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::seasonStatView
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_stat_danmaku",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonStatDanmaku",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::seasonStatDanmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.web.interfaces.v1.OrderType.Companion),
                        jsonName = "orderType",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::orderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_activity_param",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "reserveActivityParam",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::reserveActivityParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_season_param",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.FavSeasonParam.Companion),
                        oneofMember = true,
                        jsonName = "favSeasonParam",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::favSeasonParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_URL_param",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.JumpURLParam.Companion),
                        oneofMember = true,
                        jsonName = "jumpURLParam",
                        value = bilibili.web.interfaces.v1.ActivitySubscribe::jumpURLParam
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivityTheme(
    val baseColor: String = "",
    val loadingBgColor: String = "",
    val operatedBgColor: String = "",
    val defaultElementColor: String = "",
    val hoverElementColor: String = "",
    val selectedElementColor: String = "",
    val baseFontColor: String = "",
    val infoFontColor: String = "",
    val maskBgColor: String = "",
    val pageBgColor: String = "",
    val centerLogoImg: String = "",
    val pageBgImg: String = "",
    val decorations2233Img: String = "",
    val mainBannerBgImg: String = "",
    val mainBannerTitleImg: String = "",
    val likeAnimationImg: String = "",
    val comboLikeImg: String = "",
    val comboCoinImg: String = "",
    val comboFavImg: String = "",
    val arrowBtnImg: String = "",
    val shareIconBgImg: String = "",
    val liveListLocationImg: String = "",
    val liveListLocationImgActive: String = "",
    val playerLoadingImg: String = "",
    val shareImg: String = "",
    val kvColor: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityTheme = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityTheme> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityTheme> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityTheme by lazy { bilibili.web.interfaces.v1.ActivityTheme() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityTheme = bilibili.web.interfaces.v1.ActivityTheme.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityTheme> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityTheme",
            messageClass = bilibili.web.interfaces.v1.ActivityTheme::class,
            messageCompanion = this,
            fields = buildList(26) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_color",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::baseColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "loading_bg_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "loadingBgColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::loadingBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operated_bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "operatedBgColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::operatedBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_element_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "defaultElementColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::defaultElementColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hover_element_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hoverElementColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::hoverElementColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_element_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedElementColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::selectedElementColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_font_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseFontColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::baseFontColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "info_font_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "infoFontColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::infoFontColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_bg_color",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskBgColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::maskBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_bg_color",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pageBgColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::pageBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "center_logo_img",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "centerLogoImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::centerLogoImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_bg_img",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pageBgImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::pageBgImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "decorations2233_img",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "decorations2233Img",
                        value = bilibili.web.interfaces.v1.ActivityTheme::decorations2233Img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main_banner_bg_img",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mainBannerBgImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::mainBannerBgImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main_banner_title_img",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mainBannerTitleImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::mainBannerTitleImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_animation_img",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likeAnimationImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::likeAnimationImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "combo_like_img",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comboLikeImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::comboLikeImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "combo_coin_img",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comboCoinImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::comboCoinImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "combo_fav_img",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comboFavImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::comboFavImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arrow_btn_img",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "arrowBtnImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::arrowBtnImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_icon_bg_img",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareIconBgImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::shareIconBgImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_list_location_img",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveListLocationImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::liveListLocationImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_list_location_img_active",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveListLocationImgActive",
                        value = bilibili.web.interfaces.v1.ActivityTheme::liveListLocationImgActive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_loading_img",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playerLoadingImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::playerLoadingImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_img",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareImg",
                        value = bilibili.web.interfaces.v1.ActivityTheme::shareImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "kv_color",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "kvColor",
                        value = bilibili.web.interfaces.v1.ActivityTheme::kvColor
                    )
                )
            }
        )
    }

    public data class KvColorEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry> {
            public val defaultInstance: bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry by lazy { bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry = bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry",
                messageClass = bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ActivityView(
    val arc: bilibili.web.interfaces.v1.Arc? = null,
    val bvid: String = "",
    val pages: List<bilibili.web.interfaces.v1.Page> = emptyList(),
    val staff: List<bilibili.web.interfaces.v1.Staff> = emptyList(),
    val reqUser: bilibili.web.interfaces.v1.ReqUser? = null,
    val rightRelate: bilibili.web.interfaces.v1.OperationRelate? = null,
    val bottomRelate: bilibili.web.interfaces.v1.OperationRelate? = null,
    val sections: List<bilibili.web.interfaces.v1.ActivitySeasonSection> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ActivityView = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityView> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ActivityView> {
        public val defaultInstance: bilibili.web.interfaces.v1.ActivityView by lazy { bilibili.web.interfaces.v1.ActivityView() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ActivityView = bilibili.web.interfaces.v1.ActivityView.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ActivityView> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ActivityView",
            messageClass = bilibili.web.interfaces.v1.ActivityView::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.web.interfaces.v1.ActivityView::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ActivityView::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Page>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Page.Companion)),
                        jsonName = "pages",
                        value = bilibili.web.interfaces.v1.ActivityView::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Staff>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Staff.Companion)),
                        jsonName = "staff",
                        value = bilibili.web.interfaces.v1.ActivityView::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_user",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReqUser.Companion),
                        jsonName = "reqUser",
                        value = bilibili.web.interfaces.v1.ActivityView::reqUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_relate",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OperationRelate.Companion),
                        jsonName = "rightRelate",
                        value = bilibili.web.interfaces.v1.ActivityView::rightRelate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_relate",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OperationRelate.Companion),
                        jsonName = "bottomRelate",
                        value = bilibili.web.interfaces.v1.ActivityView::bottomRelate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sections",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.ActivitySeasonSection>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ActivitySeasonSection.Companion)),
                        jsonName = "sections",
                        value = bilibili.web.interfaces.v1.ActivityView::sections
                    )
                )
            }
        )
    }
}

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
    val rights: bilibili.web.interfaces.v1.Rights? = null,
    val author: bilibili.web.interfaces.v1.Author? = null,
    val stat: bilibili.web.interfaces.v1.Stat? = null,
    val reportResult: String = "",
    val dynamic: String = "",
    val firstCid: Long = 0L,
    val dimension: bilibili.web.interfaces.v1.Dimension? = null,
    val staffInfo: List<bilibili.web.interfaces.v1.StaffInfo> = emptyList(),
    val seasonId: Long = 0L,
    val descV2: List<bilibili.web.interfaces.v1.DescV2> = emptyList(),
    val isChargeableSeason: Boolean = false,
    val isBlooper: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Arc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Arc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Arc> {
        public val defaultInstance: bilibili.web.interfaces.v1.Arc by lazy { bilibili.web.interfaces.v1.Arc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Arc = bilibili.web.interfaces.v1.Arc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Arc> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Arc",
            messageClass = bilibili.web.interfaces.v1.Arc::class,
            messageCompanion = this,
            fields = buildList(32) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.Arc::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videos",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "videos",
                        value = bilibili.web.interfaces.v1.Arc::videos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "typeId",
                        value = bilibili.web.interfaces.v1.Arc::typeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "typeName",
                        value = bilibili.web.interfaces.v1.Arc::typeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "copyright",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "copyright",
                        value = bilibili.web.interfaces.v1.Arc::copyright
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.web.interfaces.v1.Arc::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.Arc::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pubdate",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pubdate",
                        value = bilibili.web.interfaces.v1.Arc::pubdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.web.interfaces.v1.Arc::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.web.interfaces.v1.Arc::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.web.interfaces.v1.Arc::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "access",
                        value = bilibili.web.interfaces.v1.Arc::access
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attribute",
                        value = bilibili.web.interfaces.v1.Arc::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tag",
                        value = bilibili.web.interfaces.v1.Arc::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "tags",
                        value = bilibili.web.interfaces.v1.Arc::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.web.interfaces.v1.Arc::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mission_id",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "missionId",
                        value = bilibili.web.interfaces.v1.Arc::missionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_id",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "orderId",
                        value = bilibili.web.interfaces.v1.Arc::orderId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "redirect_url",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "redirectUrl",
                        value = bilibili.web.interfaces.v1.Arc::redirectUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "forward",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "forward",
                        value = bilibili.web.interfaces.v1.Arc::forward
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rights",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Rights.Companion),
                        jsonName = "rights",
                        value = bilibili.web.interfaces.v1.Arc::rights
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.web.interfaces.v1.Arc::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.web.interfaces.v1.Arc::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_result",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reportResult",
                        value = bilibili.web.interfaces.v1.Arc::reportResult
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamic",
                        value = bilibili.web.interfaces.v1.Arc::dynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_cid",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "firstCid",
                        value = bilibili.web.interfaces.v1.Arc::firstCid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.web.interfaces.v1.Arc::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff_info",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.StaffInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.StaffInfo.Companion)),
                        jsonName = "staffInfo",
                        value = bilibili.web.interfaces.v1.Arc::staffInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.web.interfaces.v1.Arc::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_v2",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.DescV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.DescV2.Companion)),
                        jsonName = "descV2",
                        value = bilibili.web.interfaces.v1.Arc::descV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_chargeable_season",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isChargeableSeason",
                        value = bilibili.web.interfaces.v1.Arc::isChargeableSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_blooper",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isBlooper",
                        value = bilibili.web.interfaces.v1.Arc::isBlooper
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
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Author = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Author> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Author> {
        public val defaultInstance: bilibili.web.interfaces.v1.Author by lazy { bilibili.web.interfaces.v1.Author() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Author = bilibili.web.interfaces.v1.Author.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Author> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Author",
            messageClass = bilibili.web.interfaces.v1.Author::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.Author::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.Author::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.web.interfaces.v1.Author::face
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Card(
    val card: bilibili.web.interfaces.v1.AccountCard? = null,
    val space: bilibili.web.interfaces.v1.Space? = null,
    val following: Boolean = false,
    val archiveCount: Long = 0L,
    val articleCount: Int = 0,
    val follower: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Card = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Card> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Card> {
        public val defaultInstance: bilibili.web.interfaces.v1.Card by lazy { bilibili.web.interfaces.v1.Card() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Card = bilibili.web.interfaces.v1.Card.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Card> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Card",
            messageClass = bilibili.web.interfaces.v1.Card::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.AccountCard.Companion),
                        jsonName = "card",
                        value = bilibili.web.interfaces.v1.Card::card
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "space",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Space.Companion),
                        jsonName = "space",
                        value = bilibili.web.interfaces.v1.Card::space
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "following",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "following",
                        value = bilibili.web.interfaces.v1.Card::following
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archive_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "archiveCount",
                        value = bilibili.web.interfaces.v1.Card::archiveCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "article_count",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "articleCount",
                        value = bilibili.web.interfaces.v1.Card::articleCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follower",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "follower",
                        value = bilibili.web.interfaces.v1.Card::follower
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardLevelInfo(
    val cur: Int = 0,
    val min: Int = 0,
    val nowExp: Int = 0,
    val nextExp: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.CardLevelInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.CardLevelInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.CardLevelInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.CardLevelInfo by lazy { bilibili.web.interfaces.v1.CardLevelInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.CardLevelInfo = bilibili.web.interfaces.v1.CardLevelInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.CardLevelInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.CardLevelInfo",
            messageClass = bilibili.web.interfaces.v1.CardLevelInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cur",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cur",
                        value = bilibili.web.interfaces.v1.CardLevelInfo::cur
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "min",
                        value = bilibili.web.interfaces.v1.CardLevelInfo::min
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_exp",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowExp",
                        value = bilibili.web.interfaces.v1.CardLevelInfo::nowExp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_exp",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nextExp",
                        value = bilibili.web.interfaces.v1.CardLevelInfo::nextExp
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardVip(
    val type: Int = 0,
    val dueRemark: String = "",
    val accessStatus: Int = 0,
    val vipStatus: Int = 0,
    val vipStatusWarn: String = "",
    val themeType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.CardVip = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.CardVip> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.CardVip> {
        public val defaultInstance: bilibili.web.interfaces.v1.CardVip by lazy { bilibili.web.interfaces.v1.CardVip() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.CardVip = bilibili.web.interfaces.v1.CardVip.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.CardVip> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.CardVip",
            messageClass = bilibili.web.interfaces.v1.CardVip::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.CardVip::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_remark",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dueRemark",
                        value = bilibili.web.interfaces.v1.CardVip::dueRemark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access_status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "accessStatus",
                        value = bilibili.web.interfaces.v1.CardVip::accessStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipStatus",
                        value = bilibili.web.interfaces.v1.CardVip::vipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status_warn",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipStatusWarn",
                        value = bilibili.web.interfaces.v1.CardVip::vipStatusWarn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.web.interfaces.v1.CardVip::themeType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickActivitySeasonReq(
    val orderType: bilibili.web.interfaces.v1.OrderType = bilibili.web.interfaces.v1.OrderType.fromValue(0),
    val spmid: String = "",
    val action: Long = 0L,
    val param: Param<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Param<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ReserveActivityParam(reserveActivityParam: bilibili.web.interfaces.v1.ReserveActivityParam) : Param<bilibili.web.interfaces.v1.ReserveActivityParam>(reserveActivityParam)
        public class FavSeasonParam(favSeasonParam: bilibili.web.interfaces.v1.FavSeasonParam) : Param<bilibili.web.interfaces.v1.FavSeasonParam>(favSeasonParam)
        public class JumpURLParam(jumpURLParam: bilibili.web.interfaces.v1.JumpURLParam) : Param<bilibili.web.interfaces.v1.JumpURLParam>(jumpURLParam)
    }

    val reserveActivityParam: bilibili.web.interfaces.v1.ReserveActivityParam?
        get() = (param as? Param.ReserveActivityParam)?.value
    val favSeasonParam: bilibili.web.interfaces.v1.FavSeasonParam?
        get() = (param as? Param.FavSeasonParam)?.value
    val jumpURLParam: bilibili.web.interfaces.v1.JumpURLParam?
        get() = (param as? Param.JumpURLParam)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ClickActivitySeasonReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ClickActivitySeasonReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ClickActivitySeasonReq> {
        public val defaultInstance: bilibili.web.interfaces.v1.ClickActivitySeasonReq by lazy { bilibili.web.interfaces.v1.ClickActivitySeasonReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ClickActivitySeasonReq = bilibili.web.interfaces.v1.ClickActivitySeasonReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ClickActivitySeasonReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ClickActivitySeasonReq",
            messageClass = bilibili.web.interfaces.v1.ClickActivitySeasonReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.web.interfaces.v1.OrderType.Companion),
                        jsonName = "orderType",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::orderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_activity_param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "reserveActivityParam",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::reserveActivityParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_season_param",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.FavSeasonParam.Companion),
                        oneofMember = true,
                        jsonName = "favSeasonParam",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::favSeasonParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_URL_param",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.JumpURLParam.Companion),
                        oneofMember = true,
                        jsonName = "jumpURLParam",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::jumpURLParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "action",
                        value = bilibili.web.interfaces.v1.ClickActivitySeasonReq::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DescV2(
    val rawText: String = "",
    val type: Long = 0L,
    val bizId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.DescV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.DescV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.DescV2> {
        public val defaultInstance: bilibili.web.interfaces.v1.DescV2 by lazy { bilibili.web.interfaces.v1.DescV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.DescV2 = bilibili.web.interfaces.v1.DescV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.DescV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.DescV2",
            messageClass = bilibili.web.interfaces.v1.DescV2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "raw_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rawText",
                        value = bilibili.web.interfaces.v1.DescV2::rawText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.DescV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.web.interfaces.v1.DescV2::bizId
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
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Dimension = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Dimension> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Dimension> {
        public val defaultInstance: bilibili.web.interfaces.v1.Dimension by lazy { bilibili.web.interfaces.v1.Dimension() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Dimension = bilibili.web.interfaces.v1.Dimension.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Dimension> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Dimension",
            messageClass = bilibili.web.interfaces.v1.Dimension::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "width",
                        value = bilibili.web.interfaces.v1.Dimension::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "height",
                        value = bilibili.web.interfaces.v1.Dimension::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rotate",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rotate",
                        value = bilibili.web.interfaces.v1.Dimension::rotate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavSeasonParam(
    val seasonId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.FavSeasonParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.FavSeasonParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.FavSeasonParam> {
        public val defaultInstance: bilibili.web.interfaces.v1.FavSeasonParam by lazy { bilibili.web.interfaces.v1.FavSeasonParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.FavSeasonParam = bilibili.web.interfaces.v1.FavSeasonParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.FavSeasonParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.FavSeasonParam",
            messageClass = bilibili.web.interfaces.v1.FavSeasonParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.web.interfaces.v1.FavSeasonParam::seasonId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HotReply(
    val page: bilibili.web.interfaces.v1.ReplyPage? = null,
    val replies: List<bilibili.web.interfaces.v1.Reply> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.HotReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.HotReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.HotReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.HotReply by lazy { bilibili.web.interfaces.v1.HotReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.HotReply = bilibili.web.interfaces.v1.HotReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.HotReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.HotReply",
            messageClass = bilibili.web.interfaces.v1.HotReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyPage.Companion),
                        jsonName = "page",
                        value = bilibili.web.interfaces.v1.HotReply::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Reply>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Reply.Companion)),
                        jsonName = "replies",
                        value = bilibili.web.interfaces.v1.HotReply::replies
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class JumpURLParam(
    val jumpUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.JumpURLParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.JumpURLParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.JumpURLParam> {
        public val defaultInstance: bilibili.web.interfaces.v1.JumpURLParam by lazy { bilibili.web.interfaces.v1.JumpURLParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.JumpURLParam = bilibili.web.interfaces.v1.JumpURLParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.JumpURLParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.JumpURLParam",
            messageClass = bilibili.web.interfaces.v1.JumpURLParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.web.interfaces.v1.JumpURLParam::jumpUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveTimeline(
    val name: String = "",
    val startTime: Long = 0L,
    val endTime: Long = 0L,
    val cover: String = "",
    val subtitle: String = "",
    val h5Cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.LiveTimeline = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.LiveTimeline> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.LiveTimeline> {
        public val defaultInstance: bilibili.web.interfaces.v1.LiveTimeline by lazy { bilibili.web.interfaces.v1.LiveTimeline() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.LiveTimeline = bilibili.web.interfaces.v1.LiveTimeline.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.LiveTimeline> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.LiveTimeline",
            messageClass = bilibili.web.interfaces.v1.LiveTimeline::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.LiveTimeline::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startTime",
                        value = bilibili.web.interfaces.v1.LiveTimeline::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endTime",
                        value = bilibili.web.interfaces.v1.LiveTimeline::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.web.interfaces.v1.LiveTimeline::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.web.interfaces.v1.LiveTimeline::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "h5_cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "h5Cover",
                        value = bilibili.web.interfaces.v1.LiveTimeline::h5Cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NameplateInfo(
    val nid: Int = 0,
    val name: String = "",
    val image: String = "",
    val imageSmall: String = "",
    val level: String = "",
    val condition: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.NameplateInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.NameplateInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.NameplateInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.NameplateInfo by lazy { bilibili.web.interfaces.v1.NameplateInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.NameplateInfo = bilibili.web.interfaces.v1.NameplateInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.NameplateInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.NameplateInfo",
            messageClass = bilibili.web.interfaces.v1.NameplateInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nid",
                        value = bilibili.web.interfaces.v1.NameplateInfo::nid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.NameplateInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.web.interfaces.v1.NameplateInfo::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_small",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageSmall",
                        value = bilibili.web.interfaces.v1.NameplateInfo::imageSmall
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "level",
                        value = bilibili.web.interfaces.v1.NameplateInfo::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "condition",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "condition",
                        value = bilibili.web.interfaces.v1.NameplateInfo::condition
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NoReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.NoReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.NoReply by lazy { bilibili.web.interfaces.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.NoReply = bilibili.web.interfaces.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.NoReply",
            messageClass = bilibili.web.interfaces.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class OfficialInfo(
    val role: Int = 0,
    val title: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.OfficialInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OfficialInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.OfficialInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.OfficialInfo by lazy { bilibili.web.interfaces.v1.OfficialInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.OfficialInfo = bilibili.web.interfaces.v1.OfficialInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OfficialInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.OfficialInfo",
            messageClass = bilibili.web.interfaces.v1.OfficialInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "role",
                        value = bilibili.web.interfaces.v1.OfficialInfo::role
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.OfficialInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.web.interfaces.v1.OfficialInfo::desc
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
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.OfficialVerify> {
        public val defaultInstance: bilibili.web.interfaces.v1.OfficialVerify by lazy { bilibili.web.interfaces.v1.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.OfficialVerify = bilibili.web.interfaces.v1.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.OfficialVerify",
            messageClass = bilibili.web.interfaces.v1.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.web.interfaces.v1.OfficialVerify::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationRelate(
    val title: String = "",
    val relateItem: List<bilibili.web.interfaces.v1.RelateItem> = emptyList(),
    val aiRelateItem: List<bilibili.web.interfaces.v1.Relate> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.OperationRelate = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OperationRelate> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.OperationRelate> {
        public val defaultInstance: bilibili.web.interfaces.v1.OperationRelate by lazy { bilibili.web.interfaces.v1.OperationRelate() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.OperationRelate = bilibili.web.interfaces.v1.OperationRelate.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.OperationRelate> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.OperationRelate",
            messageClass = bilibili.web.interfaces.v1.OperationRelate::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.OperationRelate::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relate_item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.RelateItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.RelateItem.Companion)),
                        jsonName = "relateItem",
                        value = bilibili.web.interfaces.v1.OperationRelate::relateItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_relate_item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Relate.Companion)),
                        jsonName = "aiRelateItem",
                        value = bilibili.web.interfaces.v1.OperationRelate::aiRelateItem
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
    val weblink: String = "",
    val dimension: bilibili.web.interfaces.v1.Dimension? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Page = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Page> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Page> {
        public val defaultInstance: bilibili.web.interfaces.v1.Page by lazy { bilibili.web.interfaces.v1.Page() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Page = bilibili.web.interfaces.v1.Page.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Page> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Page",
            messageClass = bilibili.web.interfaces.v1.Page::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.web.interfaces.v1.Page::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.web.interfaces.v1.Page::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.web.interfaces.v1.Page::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "part",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "part",
                        value = bilibili.web.interfaces.v1.Page::part
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.web.interfaces.v1.Page::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vid",
                        value = bilibili.web.interfaces.v1.Page::vid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.web.interfaces.v1.Page::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weblink",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "weblink",
                        value = bilibili.web.interfaces.v1.Page::weblink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.web.interfaces.v1.Page::dimension
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PendantInfo(
    val pid: Int = 0,
    val name: String = "",
    val image: String = "",
    val expire: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.PendantInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.PendantInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.PendantInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.PendantInfo by lazy { bilibili.web.interfaces.v1.PendantInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.PendantInfo = bilibili.web.interfaces.v1.PendantInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.PendantInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.PendantInfo",
            messageClass = bilibili.web.interfaces.v1.PendantInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pid",
                        value = bilibili.web.interfaces.v1.PendantInfo::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.PendantInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.web.interfaces.v1.PendantInfo::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expire",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "expire",
                        value = bilibili.web.interfaces.v1.PendantInfo::expire
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReasonStyle(
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReasonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReasonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReasonStyle> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReasonStyle by lazy { bilibili.web.interfaces.v1.ReasonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReasonStyle = bilibili.web.interfaces.v1.ReasonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReasonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReasonStyle",
            messageClass = bilibili.web.interfaces.v1.ReasonStyle::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.web.interfaces.v1.ReasonStyle::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relate(
    val arc: bilibili.web.interfaces.v1.Arc? = null,
    val bvid: String = "",
    val seasonType: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Relate = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Relate> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Relate> {
        public val defaultInstance: bilibili.web.interfaces.v1.Relate by lazy { bilibili.web.interfaces.v1.Relate() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Relate = bilibili.web.interfaces.v1.Relate.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Relate> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Relate",
            messageClass = bilibili.web.interfaces.v1.Relate::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.web.interfaces.v1.Relate::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.Relate::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonType",
                        value = bilibili.web.interfaces.v1.Relate::seasonType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RelateItem(
    val url: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.RelateItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.RelateItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.RelateItem> {
        public val defaultInstance: bilibili.web.interfaces.v1.RelateItem by lazy { bilibili.web.interfaces.v1.RelateItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.RelateItem = bilibili.web.interfaces.v1.RelateItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.RelateItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.RelateItem",
            messageClass = bilibili.web.interfaces.v1.RelateItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.web.interfaces.v1.RelateItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.web.interfaces.v1.RelateItem::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relation(
    val attribute: Long = 0L,
    val special: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Relation> {
        public val defaultInstance: bilibili.web.interfaces.v1.Relation by lazy { bilibili.web.interfaces.v1.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Relation = bilibili.web.interfaces.v1.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Relation",
            messageClass = bilibili.web.interfaces.v1.Relation::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.web.interfaces.v1.Relation::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "special",
                        value = bilibili.web.interfaces.v1.Relation::special
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Reply(
    val rpid: Long = 0L,
    val oid: Long = 0L,
    val type: Int = 0,
    val mid: Long = 0L,
    val root: Long = 0L,
    val parent: Long = 0L,
    val dialog: Long = 0L,
    val count: Int = 0,
    val rcount: Int = 0,
    val floor: Int = 0,
    val state: Int = 0,
    val fansGrade: Int = 0,
    val attr: Int = 0,
    val ctime: Long = 0L,
    val rpidStr: String = "",
    val rootStr: String = "",
    val parentStr: String = "",
    val dialogStr: String = "",
    val like: Int = 0,
    val hate: Int = 0,
    val action: Int = 0,
    val member: bilibili.web.interfaces.v1.ReplyMember? = null,
    val content: bilibili.web.interfaces.v1.ReplyContent? = null,
    val replies: List<bilibili.web.interfaces.v1.Reply> = emptyList(),
    val assist: Int = 0,
    val folder: bilibili.web.interfaces.v1.ReplyFolder? = null,
    val upAction: bilibili.web.interfaces.v1.ReplyUpAction? = null,
    val label: bilibili.web.interfaces.v1.ReplyLabel? = null,
    val rawInput: String = "",
    val showFollow: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Reply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Reply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Reply> {
        public val defaultInstance: bilibili.web.interfaces.v1.Reply by lazy { bilibili.web.interfaces.v1.Reply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Reply = bilibili.web.interfaces.v1.Reply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Reply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Reply",
            messageClass = bilibili.web.interfaces.v1.Reply::class,
            messageCompanion = this,
            fields = buildList(30) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.web.interfaces.v1.Reply::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.web.interfaces.v1.Reply::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.Reply::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.Reply::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "root",
                        value = bilibili.web.interfaces.v1.Reply::root
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parent",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "parent",
                        value = bilibili.web.interfaces.v1.Reply::parent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dialog",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dialog",
                        value = bilibili.web.interfaces.v1.Reply::dialog
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "count",
                        value = bilibili.web.interfaces.v1.Reply::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcount",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rcount",
                        value = bilibili.web.interfaces.v1.Reply::rcount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "floor",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "floor",
                        value = bilibili.web.interfaces.v1.Reply::floor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.web.interfaces.v1.Reply::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_grade",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fansGrade",
                        value = bilibili.web.interfaces.v1.Reply::fansGrade
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attr",
                        value = bilibili.web.interfaces.v1.Reply::attr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.web.interfaces.v1.Reply::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid_str",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rpidStr",
                        value = bilibili.web.interfaces.v1.Reply::rpidStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root_str",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rootStr",
                        value = bilibili.web.interfaces.v1.Reply::rootStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parent_str",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "parentStr",
                        value = bilibili.web.interfaces.v1.Reply::parentStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dialog_str",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dialogStr",
                        value = bilibili.web.interfaces.v1.Reply::dialogStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.web.interfaces.v1.Reply::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hate",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hate",
                        value = bilibili.web.interfaces.v1.Reply::hate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.web.interfaces.v1.Reply::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyMember.Companion),
                        jsonName = "member",
                        value = bilibili.web.interfaces.v1.Reply::member
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyContent.Companion),
                        jsonName = "content",
                        value = bilibili.web.interfaces.v1.Reply::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Reply>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Reply.Companion)),
                        jsonName = "replies",
                        value = bilibili.web.interfaces.v1.Reply::replies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "assist",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "assist",
                        value = bilibili.web.interfaces.v1.Reply::assist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyFolder.Companion),
                        jsonName = "folder",
                        value = bilibili.web.interfaces.v1.Reply::folder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_action",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyUpAction.Companion),
                        jsonName = "upAction",
                        value = bilibili.web.interfaces.v1.Reply::upAction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyLabel.Companion),
                        jsonName = "label",
                        value = bilibili.web.interfaces.v1.Reply::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "raw_input",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rawInput",
                        value = bilibili.web.interfaces.v1.Reply::rawInput
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_follow",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showFollow",
                        value = bilibili.web.interfaces.v1.Reply::showFollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyContent(
    val rpId: Long = 0L,
    val message: String = "",
    val vote: bilibili.web.interfaces.v1.ReplyVote? = null,
    val topics: List<String> = emptyList(),
    val ip: Int = 0,
    val plat: Int = 0,
    val device: String = "",
    val version: String = "",
    val members: List<bilibili.web.interfaces.v1.ReplyMemberInfo> = emptyList(),
    val emote: Map<String, bilibili.web.interfaces.v1.ReplyEmote?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyContent> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyContent by lazy { bilibili.web.interfaces.v1.ReplyContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyContent = bilibili.web.interfaces.v1.ReplyContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyContent",
            messageClass = bilibili.web.interfaces.v1.ReplyContent::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rp_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpId",
                        value = bilibili.web.interfaces.v1.ReplyContent::rpId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.web.interfaces.v1.ReplyContent::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyVote.Companion),
                        jsonName = "vote",
                        value = bilibili.web.interfaces.v1.ReplyContent::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topics",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "topics",
                        value = bilibili.web.interfaces.v1.ReplyContent::topics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ip",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ip",
                        value = bilibili.web.interfaces.v1.ReplyContent::ip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plat",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "plat",
                        value = bilibili.web.interfaces.v1.ReplyContent::plat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.web.interfaces.v1.ReplyContent::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "version",
                        value = bilibili.web.interfaces.v1.ReplyContent::version
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "members",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.ReplyMemberInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyMemberInfo.Companion)),
                        jsonName = "members",
                        value = bilibili.web.interfaces.v1.ReplyContent::members
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "emote",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.web.interfaces.v1.ReplyEmote?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyEmote.Companion)),
                        jsonName = "emote",
                        value = bilibili.web.interfaces.v1.ReplyContent::emote
                    )
                )
            }
        )
    }

    public data class EmoteEntry(
        override val key: String = "",
        override val value: bilibili.web.interfaces.v1.ReplyEmote? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.web.interfaces.v1.ReplyEmote?> {
        override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyContent.EmoteEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyContent.EmoteEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyContent.EmoteEntry> {
            public val defaultInstance: bilibili.web.interfaces.v1.ReplyContent.EmoteEntry by lazy { bilibili.web.interfaces.v1.ReplyContent.EmoteEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyContent.EmoteEntry = bilibili.web.interfaces.v1.ReplyContent.EmoteEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyContent.EmoteEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.web.interfaces.v1.ReplyContent.EmoteEntry",
                messageClass = bilibili.web.interfaces.v1.ReplyContent.EmoteEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.web.interfaces.v1.ReplyContent.EmoteEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyEmote.Companion),
                            jsonName = "value",
                            value = bilibili.web.interfaces.v1.ReplyContent.EmoteEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ReplyEmote(
    val id: Long = 0L,
    val packageId: Long = 0L,
    val state: Long = 0L,
    val type: Long = 0L,
    val attr: Long = 0L,
    val text: String = "",
    val url: String = "",
    val meta: bilibili.web.interfaces.v1.ReplyEmoteMeta? = null,
    val ctime: Long = 0L,
    val mtime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyEmote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyEmote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyEmote> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyEmote by lazy { bilibili.web.interfaces.v1.ReplyEmote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyEmote = bilibili.web.interfaces.v1.ReplyEmote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyEmote> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyEmote",
            messageClass = bilibili.web.interfaces.v1.ReplyEmote::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.ReplyEmote::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "package_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "packageId",
                        value = bilibili.web.interfaces.v1.ReplyEmote::packageId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.web.interfaces.v1.ReplyEmote::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.ReplyEmote::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attr",
                        value = bilibili.web.interfaces.v1.ReplyEmote::attr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.web.interfaces.v1.ReplyEmote::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.web.interfaces.v1.ReplyEmote::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyEmoteMeta.Companion),
                        jsonName = "meta",
                        value = bilibili.web.interfaces.v1.ReplyEmote::meta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.web.interfaces.v1.ReplyEmote::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mtime",
                        value = bilibili.web.interfaces.v1.ReplyEmote::mtime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyEmoteMeta(
    val size: bilibili.web.interfaces.v1.ReplyEmoteMetaSize = bilibili.web.interfaces.v1.ReplyEmoteMetaSize.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyEmoteMeta = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyEmoteMeta> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyEmoteMeta> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyEmoteMeta by lazy { bilibili.web.interfaces.v1.ReplyEmoteMeta() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyEmoteMeta = bilibili.web.interfaces.v1.ReplyEmoteMeta.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyEmoteMeta> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyEmoteMeta",
            messageClass = bilibili.web.interfaces.v1.ReplyEmoteMeta::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.web.interfaces.v1.ReplyEmoteMetaSize.Companion),
                        jsonName = "size",
                        value = bilibili.web.interfaces.v1.ReplyEmoteMeta::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyFansDetail(
    val uid: Long = 0L,
    val medalId: Int = 0,
    val medalName: String = "",
    val score: Int = 0,
    val level: Int = 0,
    val intimacy: Int = 0,
    val status: Int = 0,
    val received: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyFansDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyFansDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyFansDetail> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyFansDetail by lazy { bilibili.web.interfaces.v1.ReplyFansDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyFansDetail = bilibili.web.interfaces.v1.ReplyFansDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyFansDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyFansDetail",
            messageClass = bilibili.web.interfaces.v1.ReplyFansDetail::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "medalId",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::medalId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "medalName",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::medalName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "score",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::score
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "level",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intimacy",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "intimacy",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::intimacy
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "received",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "received",
                        value = bilibili.web.interfaces.v1.ReplyFansDetail::received
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyFolder(
    val hasFolded: Boolean = false,
    val isFolded: Boolean = false,
    val rule: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyFolder = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyFolder> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyFolder> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyFolder by lazy { bilibili.web.interfaces.v1.ReplyFolder() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyFolder = bilibili.web.interfaces.v1.ReplyFolder.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyFolder> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyFolder",
            messageClass = bilibili.web.interfaces.v1.ReplyFolder::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_folded",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasFolded",
                        value = bilibili.web.interfaces.v1.ReplyFolder::hasFolded
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_folded",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFolded",
                        value = bilibili.web.interfaces.v1.ReplyFolder::isFolded
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rule",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rule",
                        value = bilibili.web.interfaces.v1.ReplyFolder::rule
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyLabel(
    val rpid: Long = 0L,
    val content: String = "",
    val textColor: String = "",
    val textColorNightMode: String = "",
    val bgColor: String = "",
    val bgColorNightMode: String = "",
    val link: String = "",
    val position: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyLabel> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyLabel by lazy { bilibili.web.interfaces.v1.ReplyLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyLabel = bilibili.web.interfaces.v1.ReplyLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyLabel",
            messageClass = bilibili.web.interfaces.v1.ReplyLabel::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.web.interfaces.v1.ReplyLabel::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.web.interfaces.v1.ReplyLabel::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.web.interfaces.v1.ReplyLabel::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night_mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNightMode",
                        value = bilibili.web.interfaces.v1.ReplyLabel::textColorNightMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.web.interfaces.v1.ReplyLabel::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night_mode",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNightMode",
                        value = bilibili.web.interfaces.v1.ReplyLabel::bgColorNightMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.web.interfaces.v1.ReplyLabel::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "position",
                        value = bilibili.web.interfaces.v1.ReplyLabel::position
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyLevelInfo(
    val cur: Int = 0,
    val min: Int = 0,
    val nowExp: Int = 0,
    val nextExp: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyLevelInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyLevelInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyLevelInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyLevelInfo by lazy { bilibili.web.interfaces.v1.ReplyLevelInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyLevelInfo = bilibili.web.interfaces.v1.ReplyLevelInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyLevelInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyLevelInfo",
            messageClass = bilibili.web.interfaces.v1.ReplyLevelInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cur",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cur",
                        value = bilibili.web.interfaces.v1.ReplyLevelInfo::cur
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "min",
                        value = bilibili.web.interfaces.v1.ReplyLevelInfo::min
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_exp",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowExp",
                        value = bilibili.web.interfaces.v1.ReplyLevelInfo::nowExp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_exp",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nextExp",
                        value = bilibili.web.interfaces.v1.ReplyLevelInfo::nextExp
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyMember(
    val info: bilibili.web.interfaces.v1.ReplyMemberInfo? = null,
    val fansDetail: bilibili.web.interfaces.v1.ReplyFansDetail? = null,
    val following: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyMember = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyMember> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyMember> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyMember by lazy { bilibili.web.interfaces.v1.ReplyMember() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyMember = bilibili.web.interfaces.v1.ReplyMember.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyMember> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyMember",
            messageClass = bilibili.web.interfaces.v1.ReplyMember::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyMemberInfo.Companion),
                        jsonName = "info",
                        value = bilibili.web.interfaces.v1.ReplyMember::info
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_detail",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyFansDetail.Companion),
                        jsonName = "fansDetail",
                        value = bilibili.web.interfaces.v1.ReplyMember::fansDetail
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "following",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "following",
                        value = bilibili.web.interfaces.v1.ReplyMember::following
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyMemberInfo(
    val role: Int = 0,
    val mid: String = "",
    val name: String = "",
    val sex: String = "",
    val sign: String = "",
    val avatar: String = "",
    val rank: String = "",
    val displayRank: String = "",
    val levelInfo: bilibili.web.interfaces.v1.ReplyLevelInfo? = null,
    val pendant: bilibili.web.interfaces.v1.PendantInfo? = null,
    val nameplate: bilibili.web.interfaces.v1.NameplateInfo? = null,
    val officialVerify: bilibili.web.interfaces.v1.OfficialVerify? = null,
    val vip: bilibili.web.interfaces.v1.ReplyVip? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyMemberInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyMemberInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyMemberInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyMemberInfo by lazy { bilibili.web.interfaces.v1.ReplyMemberInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyMemberInfo = bilibili.web.interfaces.v1.ReplyMemberInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyMemberInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyMemberInfo",
            messageClass = bilibili.web.interfaces.v1.ReplyMemberInfo::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "role",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::role
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rank",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::rank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayRank",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::displayRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level_info",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyLevelInfo.Companion),
                        jsonName = "levelInfo",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::levelInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pendant",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.PendantInfo.Companion),
                        jsonName = "pendant",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::pendant
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nameplate",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.NameplateInfo.Companion),
                        jsonName = "nameplate",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::nameplate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReplyVip.Companion),
                        jsonName = "vip",
                        value = bilibili.web.interfaces.v1.ReplyMemberInfo::vip
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyPage(
    val acount: Long = 0L,
    val count: Long = 0L,
    val num: Long = 0L,
    val size: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyPage = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyPage> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyPage> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyPage by lazy { bilibili.web.interfaces.v1.ReplyPage() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyPage = bilibili.web.interfaces.v1.ReplyPage.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyPage> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyPage",
            messageClass = bilibili.web.interfaces.v1.ReplyPage::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "acount",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "acount",
                        value = bilibili.web.interfaces.v1.ReplyPage::acount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.web.interfaces.v1.ReplyPage::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "num",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "num",
                        value = bilibili.web.interfaces.v1.ReplyPage::num
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "size",
                        value = bilibili.web.interfaces.v1.ReplyPage::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyUpAction(
    val like: Boolean = false,
    val reply: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyUpAction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyUpAction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyUpAction> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyUpAction by lazy { bilibili.web.interfaces.v1.ReplyUpAction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyUpAction = bilibili.web.interfaces.v1.ReplyUpAction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyUpAction> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyUpAction",
            messageClass = bilibili.web.interfaces.v1.ReplyUpAction::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "like",
                        value = bilibili.web.interfaces.v1.ReplyUpAction::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "reply",
                        value = bilibili.web.interfaces.v1.ReplyUpAction::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyVip(
    val type: Int = 0,
    val dueDate: Long = 0L,
    val dueRemark: String = "",
    val accessStatus: Int = 0,
    val vipStatus: Int = 0,
    val vipStatusWarn: String = "",
    val themeType: Int = 0,
    val label: bilibili.web.interfaces.v1.VipLabel? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyVip = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyVip> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyVip> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyVip by lazy { bilibili.web.interfaces.v1.ReplyVip() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyVip = bilibili.web.interfaces.v1.ReplyVip.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyVip> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyVip",
            messageClass = bilibili.web.interfaces.v1.ReplyVip::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.ReplyVip::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_date",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dueDate",
                        value = bilibili.web.interfaces.v1.ReplyVip::dueDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_remark",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dueRemark",
                        value = bilibili.web.interfaces.v1.ReplyVip::dueRemark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "accessStatus",
                        value = bilibili.web.interfaces.v1.ReplyVip::accessStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipStatus",
                        value = bilibili.web.interfaces.v1.ReplyVip::vipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status_warn",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipStatusWarn",
                        value = bilibili.web.interfaces.v1.ReplyVip::vipStatusWarn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.web.interfaces.v1.ReplyVip::themeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.VipLabel.Companion),
                        jsonName = "label",
                        value = bilibili.web.interfaces.v1.ReplyVip::label
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyVote(
    val id: Long = 0L,
    val title: String = "",
    val cnt: Int = 0,
    val desc: String = "",
    val deleted: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReplyVote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyVote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReplyVote> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReplyVote by lazy { bilibili.web.interfaces.v1.ReplyVote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReplyVote = bilibili.web.interfaces.v1.ReplyVote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReplyVote> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReplyVote",
            messageClass = bilibili.web.interfaces.v1.ReplyVote::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.ReplyVote::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.ReplyVote::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cnt",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cnt",
                        value = bilibili.web.interfaces.v1.ReplyVote::cnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.web.interfaces.v1.ReplyVote::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "deleted",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "deleted",
                        value = bilibili.web.interfaces.v1.ReplyVote::deleted
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqUser(
    val favorite: Boolean = false,
    val like: Boolean = false,
    val dislike: Boolean = false,
    val multiply: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReqUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReqUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReqUser> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReqUser by lazy { bilibili.web.interfaces.v1.ReqUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReqUser = bilibili.web.interfaces.v1.ReqUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReqUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReqUser",
            messageClass = bilibili.web.interfaces.v1.ReqUser::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favorite",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "favorite",
                        value = bilibili.web.interfaces.v1.ReqUser::favorite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "like",
                        value = bilibili.web.interfaces.v1.ReqUser::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dislike",
                        value = bilibili.web.interfaces.v1.ReqUser::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "multiply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "multiply",
                        value = bilibili.web.interfaces.v1.ReqUser::multiply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveActivityParam(
    val reserveId: Long = 0L,
    val from: String = "",
    val type: String = "",
    val oid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ReserveActivityParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReserveActivityParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ReserveActivityParam> {
        public val defaultInstance: bilibili.web.interfaces.v1.ReserveActivityParam by lazy { bilibili.web.interfaces.v1.ReserveActivityParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ReserveActivityParam = bilibili.web.interfaces.v1.ReserveActivityParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ReserveActivityParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ReserveActivityParam",
            messageClass = bilibili.web.interfaces.v1.ReserveActivityParam::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.web.interfaces.v1.ReserveActivityParam::reserveId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.web.interfaces.v1.ReserveActivityParam::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.ReserveActivityParam::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.web.interfaces.v1.ReserveActivityParam::oid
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
    val arcPay: Int = 0,
    val freeWatch: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Rights = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Rights> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Rights> {
        public val defaultInstance: bilibili.web.interfaces.v1.Rights by lazy { bilibili.web.interfaces.v1.Rights() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Rights = bilibili.web.interfaces.v1.Rights.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Rights> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Rights",
            messageClass = bilibili.web.interfaces.v1.Rights::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bp",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bp",
                        value = bilibili.web.interfaces.v1.Rights::bp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "elec",
                        value = bilibili.web.interfaces.v1.Rights::elec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "download",
                        value = bilibili.web.interfaces.v1.Rights::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "movie",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "movie",
                        value = bilibili.web.interfaces.v1.Rights::movie
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pay",
                        value = bilibili.web.interfaces.v1.Rights::pay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hd5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hd5",
                        value = bilibili.web.interfaces.v1.Rights::hd5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_reprint",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noReprint",
                        value = bilibili.web.interfaces.v1.Rights::noReprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "autoplay",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoplay",
                        value = bilibili.web.interfaces.v1.Rights::autoplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_pay",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ugcPay",
                        value = bilibili.web.interfaces.v1.Rights::ugcPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_cooperation",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isCooperation",
                        value = bilibili.web.interfaces.v1.Rights::isCooperation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_pay_preview",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ugcPayPreview",
                        value = bilibili.web.interfaces.v1.Rights::ugcPayPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_pay",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "arcPay",
                        value = bilibili.web.interfaces.v1.Rights::arcPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "free_watch",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "freeWatch",
                        value = bilibili.web.interfaces.v1.Rights::freeWatch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonEpisode(
    val seasonId: Long = 0L,
    val sectionId: Long = 0L,
    val id: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val title: String = "",
    val attribute: Long = 0L,
    val arc: bilibili.web.interfaces.v1.Arc? = null,
    val page: bilibili.web.interfaces.v1.Page? = null,
    val bvid: String = "",
    val badgeStyle: bilibili.web.interfaces.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.SeasonEpisode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonEpisode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.SeasonEpisode> {
        public val defaultInstance: bilibili.web.interfaces.v1.SeasonEpisode by lazy { bilibili.web.interfaces.v1.SeasonEpisode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.SeasonEpisode = bilibili.web.interfaces.v1.SeasonEpisode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonEpisode> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.SeasonEpisode",
            messageClass = bilibili.web.interfaces.v1.SeasonEpisode::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "section_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sectionId",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::sectionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Page.Companion),
                        jsonName = "page",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_style",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ReasonStyle.Companion),
                        jsonName = "badgeStyle",
                        value = bilibili.web.interfaces.v1.SeasonEpisode::badgeStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonSection(
    val seasonId: Long = 0L,
    val id: Long = 0L,
    val title: String = "",
    val type: Long = 0L,
    val episodes: List<bilibili.web.interfaces.v1.SeasonEpisode> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.SeasonSection = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonSection> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.SeasonSection> {
        public val defaultInstance: bilibili.web.interfaces.v1.SeasonSection by lazy { bilibili.web.interfaces.v1.SeasonSection() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.SeasonSection = bilibili.web.interfaces.v1.SeasonSection.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonSection> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.SeasonSection",
            messageClass = bilibili.web.interfaces.v1.SeasonSection::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.web.interfaces.v1.SeasonSection::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.SeasonSection::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.SeasonSection::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.SeasonSection::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodes",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.SeasonEpisode>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.SeasonEpisode.Companion)),
                        jsonName = "episodes",
                        value = bilibili.web.interfaces.v1.SeasonSection::episodes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonStat(
    val seasonId: Long = 0L,
    val view: Int = 0,
    val danmaku: Int = 0,
    val reply: Int = 0,
    val fav: Int = 0,
    val coin: Int = 0,
    val share: Int = 0,
    val nowRank: Int = 0,
    val hisRank: Int = 0,
    val like: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.SeasonStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.SeasonStat> {
        public val defaultInstance: bilibili.web.interfaces.v1.SeasonStat by lazy { bilibili.web.interfaces.v1.SeasonStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.SeasonStat = bilibili.web.interfaces.v1.SeasonStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SeasonStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.SeasonStat",
            messageClass = bilibili.web.interfaces.v1.SeasonStat::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.web.interfaces.v1.SeasonStat::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.web.interfaces.v1.SeasonStat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.web.interfaces.v1.SeasonStat::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.web.interfaces.v1.SeasonStat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fav",
                        value = bilibili.web.interfaces.v1.SeasonStat::fav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.web.interfaces.v1.SeasonStat::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "share",
                        value = bilibili.web.interfaces.v1.SeasonStat::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowRank",
                        value = bilibili.web.interfaces.v1.SeasonStat::nowRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "his_rank",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hisRank",
                        value = bilibili.web.interfaces.v1.SeasonStat::hisRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.web.interfaces.v1.SeasonStat::like
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Space(
    val sImg: String = "",
    val lImg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Space = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Space> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Space> {
        public val defaultInstance: bilibili.web.interfaces.v1.Space by lazy { bilibili.web.interfaces.v1.Space() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Space = bilibili.web.interfaces.v1.Space.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Space> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Space",
            messageClass = bilibili.web.interfaces.v1.Space::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "s_img",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sImg",
                        value = bilibili.web.interfaces.v1.Space::sImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "l_img",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lImg",
                        value = bilibili.web.interfaces.v1.Space::lImg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Staff(
    val mid: Long = 0L,
    val title: String = "",
    val name: String = "",
    val face: String = "",
    val vip: bilibili.web.interfaces.v1.VipInfo? = null,
    val official: bilibili.web.interfaces.v1.OfficialInfo? = null,
    val follower: Long = 0L,
    val labelStyle: Int = 0,
    val relation: bilibili.web.interfaces.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Staff = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Staff> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Staff> {
        public val defaultInstance: bilibili.web.interfaces.v1.Staff by lazy { bilibili.web.interfaces.v1.Staff() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Staff = bilibili.web.interfaces.v1.Staff.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Staff> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Staff",
            messageClass = bilibili.web.interfaces.v1.Staff::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.Staff::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.Staff::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.Staff::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.web.interfaces.v1.Staff::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.web.interfaces.v1.Staff::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.OfficialInfo.Companion),
                        jsonName = "official",
                        value = bilibili.web.interfaces.v1.Staff::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follower",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "follower",
                        value = bilibili.web.interfaces.v1.Staff::follower
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "labelStyle",
                        value = bilibili.web.interfaces.v1.Staff::labelStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.web.interfaces.v1.Staff::relation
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
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.StaffInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.StaffInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.StaffInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.StaffInfo by lazy { bilibili.web.interfaces.v1.StaffInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.StaffInfo = bilibili.web.interfaces.v1.StaffInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.StaffInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.StaffInfo",
            messageClass = bilibili.web.interfaces.v1.StaffInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.StaffInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.StaffInfo::title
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
    val evaluation: String = "",
    val argueMsg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Stat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Stat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Stat> {
        public val defaultInstance: bilibili.web.interfaces.v1.Stat by lazy { bilibili.web.interfaces.v1.Stat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Stat = bilibili.web.interfaces.v1.Stat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Stat> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Stat",
            messageClass = bilibili.web.interfaces.v1.Stat::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.Stat::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.web.interfaces.v1.Stat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.web.interfaces.v1.Stat::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.web.interfaces.v1.Stat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fav",
                        value = bilibili.web.interfaces.v1.Stat::fav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.web.interfaces.v1.Stat::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "share",
                        value = bilibili.web.interfaces.v1.Stat::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowRank",
                        value = bilibili.web.interfaces.v1.Stat::nowRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "his_rank",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hisRank",
                        value = bilibili.web.interfaces.v1.Stat::hisRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.web.interfaces.v1.Stat::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dislike",
                        value = bilibili.web.interfaces.v1.Stat::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "evaluation",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "evaluation",
                        value = bilibili.web.interfaces.v1.Stat::evaluation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "argue_msg",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "argueMsg",
                        value = bilibili.web.interfaces.v1.Stat::argueMsg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Subtitle(
    val allowSubmit: Boolean = false,
    val list: List<bilibili.web.interfaces.v1.SubtitleItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Subtitle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Subtitle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Subtitle> {
        public val defaultInstance: bilibili.web.interfaces.v1.Subtitle by lazy { bilibili.web.interfaces.v1.Subtitle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Subtitle = bilibili.web.interfaces.v1.Subtitle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Subtitle> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Subtitle",
            messageClass = bilibili.web.interfaces.v1.Subtitle::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow_submit",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "allowSubmit",
                        value = bilibili.web.interfaces.v1.Subtitle::allowSubmit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.SubtitleItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.SubtitleItem.Companion)),
                        jsonName = "list",
                        value = bilibili.web.interfaces.v1.Subtitle::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubtitleItem(
    val id: Long = 0L,
    val lan: String = "",
    val lanDoc: String = "",
    val isLock: Boolean = false,
    val authorMid: Long = 0L,
    val subtitleUrl: String = "",
    val author: bilibili.web.interfaces.v1.AccInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.SubtitleItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SubtitleItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.SubtitleItem> {
        public val defaultInstance: bilibili.web.interfaces.v1.SubtitleItem by lazy { bilibili.web.interfaces.v1.SubtitleItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.SubtitleItem = bilibili.web.interfaces.v1.SubtitleItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.SubtitleItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.SubtitleItem",
            messageClass = bilibili.web.interfaces.v1.SubtitleItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.SubtitleItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lan",
                        value = bilibili.web.interfaces.v1.SubtitleItem::lan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan_doc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDoc",
                        value = bilibili.web.interfaces.v1.SubtitleItem::lanDoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_lock",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLock",
                        value = bilibili.web.interfaces.v1.SubtitleItem::isLock
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_mid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "authorMid",
                        value = bilibili.web.interfaces.v1.SubtitleItem::authorMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitleUrl",
                        value = bilibili.web.interfaces.v1.SubtitleItem::subtitleUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.AccInfo.Companion),
                        jsonName = "author",
                        value = bilibili.web.interfaces.v1.SubtitleItem::author
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Tag(
    val id: Long = 0L,
    val name: String = "",
    val cover: String = "",
    val headCover: String = "",
    val content: String = "",
    val shortContent: String = "",
    val type: Int = 0,
    val state: Int = 0,
    val ctime: Long = 0L,
    val tagCount: bilibili.web.interfaces.v1.TagCount? = null,
    val isAtten: Int = 0,
    val likes: Long = 0L,
    val hates: Long = 0L,
    val attribute: Int = 0,
    val liked: Int = 0,
    val hated: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.Tag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Tag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.Tag> {
        public val defaultInstance: bilibili.web.interfaces.v1.Tag by lazy { bilibili.web.interfaces.v1.Tag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.Tag = bilibili.web.interfaces.v1.Tag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.Tag> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.Tag",
            messageClass = bilibili.web.interfaces.v1.Tag::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.Tag::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.interfaces.v1.Tag::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.web.interfaces.v1.Tag::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headCover",
                        value = bilibili.web.interfaces.v1.Tag::headCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.web.interfaces.v1.Tag::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_content",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortContent",
                        value = bilibili.web.interfaces.v1.Tag::shortContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.Tag::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.web.interfaces.v1.Tag::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.web.interfaces.v1.Tag::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag_count",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.TagCount.Companion),
                        jsonName = "tagCount",
                        value = bilibili.web.interfaces.v1.Tag::tagCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_atten",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isAtten",
                        value = bilibili.web.interfaces.v1.Tag::isAtten
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "likes",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "likes",
                        value = bilibili.web.interfaces.v1.Tag::likes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hates",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hates",
                        value = bilibili.web.interfaces.v1.Tag::hates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attribute",
                        value = bilibili.web.interfaces.v1.Tag::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "liked",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liked",
                        value = bilibili.web.interfaces.v1.Tag::liked
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hated",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hated",
                        value = bilibili.web.interfaces.v1.Tag::hated
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TagCount(
    val view: Long = 0L,
    val use: Long = 0L,
    val atten: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.TagCount = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.TagCount> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.TagCount> {
        public val defaultInstance: bilibili.web.interfaces.v1.TagCount by lazy { bilibili.web.interfaces.v1.TagCount() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.TagCount = bilibili.web.interfaces.v1.TagCount.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.TagCount> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.TagCount",
            messageClass = bilibili.web.interfaces.v1.TagCount::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "view",
                        value = bilibili.web.interfaces.v1.TagCount::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "use",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "use",
                        value = bilibili.web.interfaces.v1.TagCount::use
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "atten",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "atten",
                        value = bilibili.web.interfaces.v1.TagCount::atten
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UGCPayAsset(
    val price: Long = 0L,
    val platformPrice: Map<String, Long> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.UGCPayAsset = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCPayAsset> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.UGCPayAsset> {
        public val defaultInstance: bilibili.web.interfaces.v1.UGCPayAsset by lazy { bilibili.web.interfaces.v1.UGCPayAsset() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.UGCPayAsset = bilibili.web.interfaces.v1.UGCPayAsset.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCPayAsset> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.UGCPayAsset",
            messageClass = bilibili.web.interfaces.v1.UGCPayAsset::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "price",
                        value = bilibili.web.interfaces.v1.UGCPayAsset::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform_price",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Map<String, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "platformPrice",
                        value = bilibili.web.interfaces.v1.UGCPayAsset::platformPrice
                    )
                )
            }
        )
    }

    public data class PlatformPriceEntry(
        override val key: String = "",
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry> {
            public val defaultInstance: bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry by lazy { bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry = bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry",
                messageClass = bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class UGCSeason(
    val id: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val mid: Long = 0L,
    val intro: String = "",
    val signState: Int = 0,
    val attribute: Long = 0L,
    val sections: List<bilibili.web.interfaces.v1.SeasonSection> = emptyList(),
    val stat: bilibili.web.interfaces.v1.SeasonStat? = null,
    val epCount: Long = 0L,
    val seasonType: Long = 0L,
    val isPaySeason: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.UGCSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.UGCSeason> {
        public val defaultInstance: bilibili.web.interfaces.v1.UGCSeason by lazy { bilibili.web.interfaces.v1.UGCSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.UGCSeason = bilibili.web.interfaces.v1.UGCSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.UGCSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.UGCSeason",
            messageClass = bilibili.web.interfaces.v1.UGCSeason::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.interfaces.v1.UGCSeason::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.web.interfaces.v1.UGCSeason::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.web.interfaces.v1.UGCSeason::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.interfaces.v1.UGCSeason::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "intro",
                        value = bilibili.web.interfaces.v1.UGCSeason::intro
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign_state",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "signState",
                        value = bilibili.web.interfaces.v1.UGCSeason::signState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.web.interfaces.v1.UGCSeason::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sections",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.SeasonSection>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.SeasonSection.Companion)),
                        jsonName = "sections",
                        value = bilibili.web.interfaces.v1.UGCSeason::sections
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.SeasonStat.Companion),
                        jsonName = "stat",
                        value = bilibili.web.interfaces.v1.UGCSeason::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_count",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epCount",
                        value = bilibili.web.interfaces.v1.UGCSeason::epCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonType",
                        value = bilibili.web.interfaces.v1.UGCSeason::seasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_pay_season",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPaySeason",
                        value = bilibili.web.interfaces.v1.UGCSeason::isPaySeason
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class View(
    val arc: bilibili.web.interfaces.v1.Arc? = null,
    val noCache: Boolean = false,
    val pages: List<bilibili.web.interfaces.v1.Page> = emptyList(),
    val subtitle: bilibili.web.interfaces.v1.Subtitle? = null,
    val asset: bilibili.web.interfaces.v1.UGCPayAsset? = null,
    val label: bilibili.web.interfaces.v1.ViewLabel? = null,
    val staff: List<bilibili.web.interfaces.v1.Staff> = emptyList(),
    val ugcSeason: bilibili.web.interfaces.v1.UGCSeason? = null,
    val steinGuideCid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.View = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.View> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.View> {
        public val defaultInstance: bilibili.web.interfaces.v1.View by lazy { bilibili.web.interfaces.v1.View() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.View = bilibili.web.interfaces.v1.View.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.View> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.View",
            messageClass = bilibili.web.interfaces.v1.View::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.web.interfaces.v1.View::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_cache",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noCache",
                        value = bilibili.web.interfaces.v1.View::noCache
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Page>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Page.Companion)),
                        jsonName = "pages",
                        value = bilibili.web.interfaces.v1.View::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Subtitle.Companion),
                        jsonName = "subtitle",
                        value = bilibili.web.interfaces.v1.View::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "asset",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.UGCPayAsset.Companion),
                        jsonName = "asset",
                        value = bilibili.web.interfaces.v1.View::asset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.ViewLabel.Companion),
                        jsonName = "label",
                        value = bilibili.web.interfaces.v1.View::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Staff>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Staff.Companion)),
                        jsonName = "staff",
                        value = bilibili.web.interfaces.v1.View::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_season",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.UGCSeason.Companion),
                        jsonName = "ugcSeason",
                        value = bilibili.web.interfaces.v1.View::ugcSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stein_guide_cid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "steinGuideCid",
                        value = bilibili.web.interfaces.v1.View::steinGuideCid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewDetailReply(
    val view: bilibili.web.interfaces.v1.View? = null,
    val card: bilibili.web.interfaces.v1.Card? = null,
    val tags: List<bilibili.web.interfaces.v1.Tag> = emptyList(),
    val reply: bilibili.web.interfaces.v1.HotReply? = null,
    val related: List<bilibili.web.interfaces.v1.Arc> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ViewDetailReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewDetailReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ViewDetailReply> {
        public val defaultInstance: bilibili.web.interfaces.v1.ViewDetailReply by lazy { bilibili.web.interfaces.v1.ViewDetailReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ViewDetailReply = bilibili.web.interfaces.v1.ViewDetailReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewDetailReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ViewDetailReply",
            messageClass = bilibili.web.interfaces.v1.ViewDetailReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.View.Companion),
                        jsonName = "view",
                        value = bilibili.web.interfaces.v1.ViewDetailReply::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Card.Companion),
                        jsonName = "card",
                        value = bilibili.web.interfaces.v1.ViewDetailReply::card
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Tag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Tag.Companion)),
                        jsonName = "tags",
                        value = bilibili.web.interfaces.v1.ViewDetailReply::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.HotReply.Companion),
                        jsonName = "reply",
                        value = bilibili.web.interfaces.v1.ViewDetailReply::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "related",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.interfaces.v1.Arc>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.interfaces.v1.Arc.Companion)),
                        jsonName = "related",
                        value = bilibili.web.interfaces.v1.ViewDetailReply::related
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewDetailReq(
    val aid: Long = 0L,
    val bvid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ViewDetailReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewDetailReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ViewDetailReq> {
        public val defaultInstance: bilibili.web.interfaces.v1.ViewDetailReq by lazy { bilibili.web.interfaces.v1.ViewDetailReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ViewDetailReq = bilibili.web.interfaces.v1.ViewDetailReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewDetailReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ViewDetailReq",
            messageClass = bilibili.web.interfaces.v1.ViewDetailReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.interfaces.v1.ViewDetailReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.web.interfaces.v1.ViewDetailReq::bvid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewLabel(
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.ViewLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.ViewLabel> {
        public val defaultInstance: bilibili.web.interfaces.v1.ViewLabel by lazy { bilibili.web.interfaces.v1.ViewLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.ViewLabel = bilibili.web.interfaces.v1.ViewLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.ViewLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.ViewLabel",
            messageClass = bilibili.web.interfaces.v1.ViewLabel::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.ViewLabel::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VipInfo(
    val type: Int = 0,
    val status: Int = 0,
    val vipPayType: Int = 0,
    val themeType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.VipInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.VipInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.VipInfo> {
        public val defaultInstance: bilibili.web.interfaces.v1.VipInfo by lazy { bilibili.web.interfaces.v1.VipInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.VipInfo = bilibili.web.interfaces.v1.VipInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.VipInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.VipInfo",
            messageClass = bilibili.web.interfaces.v1.VipInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.interfaces.v1.VipInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.web.interfaces.v1.VipInfo::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_pay_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipPayType",
                        value = bilibili.web.interfaces.v1.VipInfo::vipPayType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.web.interfaces.v1.VipInfo::themeType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VipLabel(
    val path: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.interfaces.v1.VipLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.VipLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.interfaces.v1.VipLabel> {
        public val defaultInstance: bilibili.web.interfaces.v1.VipLabel by lazy { bilibili.web.interfaces.v1.VipLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.interfaces.v1.VipLabel = bilibili.web.interfaces.v1.VipLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.interfaces.v1.VipLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.interfaces.v1.VipLabel",
            messageClass = bilibili.web.interfaces.v1.VipLabel::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "path",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "path",
                        value = bilibili.web.interfaces.v1.VipLabel::path
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAccInfo")
public fun AccInfo?.orDefault(): bilibili.web.interfaces.v1.AccInfo = this ?: AccInfo.defaultInstance

private fun AccInfo.protoMergeImpl(plus: pbandk.Message?): AccInfo = (plus as? AccInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AccInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AccInfo {
    var mid = 0L
    var name = ""
    var sex = ""
    var face = ""
    var sign = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> sex = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> sign = _fieldValue as String
        }
    }

    return AccInfo(mid, name, sex, face,
        sign, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAccountCard")
public fun AccountCard?.orDefault(): bilibili.web.interfaces.v1.AccountCard = this ?: AccountCard.defaultInstance

private fun AccountCard.protoMergeImpl(plus: pbandk.Message?): AccountCard = (plus as? AccountCard)?.let {
    it.copy(
        levelInfo = levelInfo?.plus(plus.levelInfo) ?: plus.levelInfo,
        pendant = pendant?.plus(plus.pendant) ?: plus.pendant,
        nameplate = nameplate?.plus(plus.nameplate) ?: plus.nameplate,
        official = official?.plus(plus.official) ?: plus.official,
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AccountCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AccountCard {
    var mid = ""
    var name = ""
    var sex = ""
    var rank = ""
    var face = ""
    var spacesta = 0
    var sign = ""
    var levelInfo: bilibili.web.interfaces.v1.CardLevelInfo? = null
    var pendant: bilibili.web.interfaces.v1.PendantInfo? = null
    var nameplate: bilibili.web.interfaces.v1.NameplateInfo? = null
    var official: bilibili.web.interfaces.v1.OfficialInfo? = null
    var officialVerify: bilibili.web.interfaces.v1.OfficialVerify? = null
    var vip: bilibili.web.interfaces.v1.CardVip? = null
    var fans = 0L
    var friend = 0L
    var attention = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as String
            2 -> name = _fieldValue as String
            3 -> sex = _fieldValue as String
            4 -> rank = _fieldValue as String
            5 -> face = _fieldValue as String
            6 -> spacesta = _fieldValue as Int
            7 -> sign = _fieldValue as String
            8 -> levelInfo = _fieldValue as bilibili.web.interfaces.v1.CardLevelInfo
            9 -> pendant = _fieldValue as bilibili.web.interfaces.v1.PendantInfo
            10 -> nameplate = _fieldValue as bilibili.web.interfaces.v1.NameplateInfo
            11 -> official = _fieldValue as bilibili.web.interfaces.v1.OfficialInfo
            12 -> officialVerify = _fieldValue as bilibili.web.interfaces.v1.OfficialVerify
            13 -> vip = _fieldValue as bilibili.web.interfaces.v1.CardVip
            14 -> fans = _fieldValue as Long
            15 -> friend = _fieldValue as Long
            16 -> attention = _fieldValue as Long
        }
    }

    return AccountCard(mid, name, sex, rank,
        face, spacesta, sign, levelInfo,
        pendant, nameplate, official, officialVerify,
        vip, fans, friend, attention, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityArchiveReply")
public fun ActivityArchiveReply?.orDefault(): bilibili.web.interfaces.v1.ActivityArchiveReply = this ?: ActivityArchiveReply.defaultInstance

private fun ActivityArchiveReply.protoMergeImpl(plus: pbandk.Message?): ActivityArchiveReply = (plus as? ActivityArchiveReply)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        reqUser = reqUser?.plus(plus.reqUser) ?: plus.reqUser,
        staff = staff + plus.staff,
        rightRelate = rightRelate?.plus(plus.rightRelate) ?: plus.rightRelate,
        bottomRelate = bottomRelate?.plus(plus.bottomRelate) ?: plus.bottomRelate,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityArchiveReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityArchiveReply {
    var arc: bilibili.web.interfaces.v1.Arc? = null
    var bvid = ""
    var pages: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Page>? = null
    var reqUser: bilibili.web.interfaces.v1.ReqUser? = null
    var staff: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Staff>? = null
    var rightRelate: bilibili.web.interfaces.v1.OperationRelate? = null
    var bottomRelate: bilibili.web.interfaces.v1.OperationRelate? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.web.interfaces.v1.Arc
            2 -> bvid = _fieldValue as String
            3 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Page> }
            4 -> reqUser = _fieldValue as bilibili.web.interfaces.v1.ReqUser
            5 -> staff = (staff ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Staff> }
            6 -> rightRelate = _fieldValue as bilibili.web.interfaces.v1.OperationRelate
            7 -> bottomRelate = _fieldValue as bilibili.web.interfaces.v1.OperationRelate
        }
    }

    return ActivityArchiveReply(arc, bvid, pbandk.ListWithSize.Builder.fixed(pages), reqUser,
        pbandk.ListWithSize.Builder.fixed(staff), rightRelate, bottomRelate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityArchiveReq")
public fun ActivityArchiveReq?.orDefault(): bilibili.web.interfaces.v1.ActivityArchiveReq = this ?: ActivityArchiveReq.defaultInstance

private fun ActivityArchiveReq.protoMergeImpl(plus: pbandk.Message?): ActivityArchiveReq = (plus as? ActivityArchiveReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityArchiveReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityArchiveReq {
    var aid = 0L
    var bvid = ""
    var activityKey = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> activityKey = _fieldValue as String
        }
    }

    return ActivityArchiveReq(aid, bvid, activityKey, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityEpisode")
public fun ActivityEpisode?.orDefault(): bilibili.web.interfaces.v1.ActivityEpisode = this ?: ActivityEpisode.defaultInstance

private fun ActivityEpisode.protoMergeImpl(plus: pbandk.Message?): ActivityEpisode = (plus as? ActivityEpisode)?.let {
    it.copy(
        author = author?.plus(plus.author) ?: plus.author,
        rights = rights?.plus(plus.rights) ?: plus.rights,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityEpisode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityEpisode {
    var id = 0L
    var aid = 0L
    var bvid = ""
    var cid = 0L
    var title = ""
    var cover = ""
    var author: bilibili.web.interfaces.v1.Author? = null
    var rights: bilibili.web.interfaces.v1.Rights? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> aid = _fieldValue as Long
            3 -> bvid = _fieldValue as String
            4 -> cid = _fieldValue as Long
            5 -> title = _fieldValue as String
            6 -> cover = _fieldValue as String
            7 -> author = _fieldValue as bilibili.web.interfaces.v1.Author
            8 -> rights = _fieldValue as bilibili.web.interfaces.v1.Rights
        }
    }

    return ActivityEpisode(id, aid, bvid, cid,
        title, cover, author, rights, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityGame")
public fun ActivityGame?.orDefault(): bilibili.web.interfaces.v1.ActivityGame = this ?: ActivityGame.defaultInstance

private fun ActivityGame.protoMergeImpl(plus: pbandk.Message?): ActivityGame = (plus as? ActivityGame)?.let {
    it.copy(
        iframes = iframes + plus.iframes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityGame.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityGame {
    var iframes: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.ActivityGameIframe>? = null
    var disclaimer = ""
    var disclaimerUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iframes = (iframes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.ActivityGameIframe> }
            2 -> disclaimer = _fieldValue as String
            3 -> disclaimerUrl = _fieldValue as String
        }
    }

    return ActivityGame(pbandk.ListWithSize.Builder.fixed(iframes), disclaimer, disclaimerUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityGameIframe")
public fun ActivityGameIframe?.orDefault(): bilibili.web.interfaces.v1.ActivityGameIframe = this ?: ActivityGameIframe.defaultInstance

private fun ActivityGameIframe.protoMergeImpl(plus: pbandk.Message?): ActivityGameIframe = (plus as? ActivityGameIframe)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityGameIframe.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityGameIframe {
    var url = ""
    var height = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> height = _fieldValue as Long
        }
    }

    return ActivityGameIframe(url, height, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityLive")
public fun ActivityLive?.orDefault(): bilibili.web.interfaces.v1.ActivityLive = this ?: ActivityLive.defaultInstance

private fun ActivityLive.protoMergeImpl(plus: pbandk.Message?): ActivityLive = (plus as? ActivityLive)?.let {
    it.copy(
        timeline = timeline + plus.timeline,
        operationRelate = operationRelate?.plus(plus.operationRelate) ?: plus.operationRelate,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityLive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityLive {
    var roomId = 0L
    var nowTime = 0L
    var startTime = 0L
    var endTime = 0L
    var hoverPic = ""
    var hoverJumpUrl = ""
    var breakCycle = 0L
    var timeline: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.LiveTimeline>? = null
    var operationRelate: bilibili.web.interfaces.v1.OperationRelate? = null
    var replyType = 0L
    var replyId = 0L
    var hoverPicClose = ""
    var giftDisclaimer = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> roomId = _fieldValue as Long
            2 -> nowTime = _fieldValue as Long
            3 -> startTime = _fieldValue as Long
            4 -> endTime = _fieldValue as Long
            5 -> hoverPic = _fieldValue as String
            6 -> hoverJumpUrl = _fieldValue as String
            7 -> breakCycle = _fieldValue as Long
            8 -> timeline = (timeline ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.LiveTimeline> }
            9 -> operationRelate = _fieldValue as bilibili.web.interfaces.v1.OperationRelate
            10 -> replyType = _fieldValue as Long
            11 -> replyId = _fieldValue as Long
            12 -> hoverPicClose = _fieldValue as String
            13 -> giftDisclaimer = _fieldValue as String
        }
    }

    return ActivityLive(roomId, nowTime, startTime, endTime,
        hoverPic, hoverJumpUrl, breakCycle, pbandk.ListWithSize.Builder.fixed(timeline),
        operationRelate, replyType, replyId, hoverPicClose,
        giftDisclaimer, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityLiveTimeInfoReply")
public fun ActivityLiveTimeInfoReply?.orDefault(): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReply = this ?: ActivityLiveTimeInfoReply.defaultInstance

private fun ActivityLiveTimeInfoReply.protoMergeImpl(plus: pbandk.Message?): ActivityLiveTimeInfoReply = (plus as? ActivityLiveTimeInfoReply)?.let {
    it.copy(
        timeline = timeline + plus.timeline,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityLiveTimeInfoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityLiveTimeInfoReply {
    var nowTime = 0L
    var startTime = 0L
    var endTime = 0L
    var timeline: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.LiveTimeline>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nowTime = _fieldValue as Long
            2 -> startTime = _fieldValue as Long
            3 -> endTime = _fieldValue as Long
            4 -> timeline = (timeline ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.LiveTimeline> }
        }
    }

    return ActivityLiveTimeInfoReply(nowTime, startTime, endTime, pbandk.ListWithSize.Builder.fixed(timeline), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityLiveTimeInfoReq")
public fun ActivityLiveTimeInfoReq?.orDefault(): bilibili.web.interfaces.v1.ActivityLiveTimeInfoReq = this ?: ActivityLiveTimeInfoReq.defaultInstance

private fun ActivityLiveTimeInfoReq.protoMergeImpl(plus: pbandk.Message?): ActivityLiveTimeInfoReq = (plus as? ActivityLiveTimeInfoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityLiveTimeInfoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityLiveTimeInfoReq {
    var activityKey = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activityKey = _fieldValue as String
        }
    }

    return ActivityLiveTimeInfoReq(activityKey, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivitySeasonReply")
public fun ActivitySeasonReply?.orDefault(): bilibili.web.interfaces.v1.ActivitySeasonReply = this ?: ActivitySeasonReply.defaultInstance

private fun ActivitySeasonReply.protoMergeImpl(plus: pbandk.Message?): ActivitySeasonReply = (plus as? ActivitySeasonReply)?.let {
    it.copy(
        live = live?.plus(plus.live) ?: plus.live,
        subscribe = subscribe?.plus(plus.subscribe) ?: plus.subscribe,
        game = game?.plus(plus.game) ?: plus.game,
        view = view?.plus(plus.view) ?: plus.view,
        theme = theme?.plus(plus.theme) ?: plus.theme,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivitySeasonReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivitySeasonReply {
    var status: bilibili.web.interfaces.v1.ActivitySeasonStatus = bilibili.web.interfaces.v1.ActivitySeasonStatus.fromValue(0)
    var title = ""
    var live: bilibili.web.interfaces.v1.ActivityLive? = null
    var subscribe: bilibili.web.interfaces.v1.ActivitySubscribe? = null
    var game: bilibili.web.interfaces.v1.ActivityGame? = null
    var view: bilibili.web.interfaces.v1.ActivityView? = null
    var theme: bilibili.web.interfaces.v1.ActivityTheme? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as bilibili.web.interfaces.v1.ActivitySeasonStatus
            2 -> title = _fieldValue as String
            3 -> live = _fieldValue as bilibili.web.interfaces.v1.ActivityLive
            4 -> subscribe = _fieldValue as bilibili.web.interfaces.v1.ActivitySubscribe
            5 -> game = _fieldValue as bilibili.web.interfaces.v1.ActivityGame
            6 -> view = _fieldValue as bilibili.web.interfaces.v1.ActivityView
            7 -> theme = _fieldValue as bilibili.web.interfaces.v1.ActivityTheme
        }
    }

    return ActivitySeasonReply(status, title, live, subscribe,
        game, view, theme, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivitySeasonReq")
public fun ActivitySeasonReq?.orDefault(): bilibili.web.interfaces.v1.ActivitySeasonReq = this ?: ActivitySeasonReq.defaultInstance

private fun ActivitySeasonReq.protoMergeImpl(plus: pbandk.Message?): ActivitySeasonReq = (plus as? ActivitySeasonReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivitySeasonReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivitySeasonReq {
    var aid = 0L
    var bvid = ""
    var activityKey = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> activityKey = _fieldValue as String
        }
    }

    return ActivitySeasonReq(aid, bvid, activityKey, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivitySeasonSection")
public fun ActivitySeasonSection?.orDefault(): bilibili.web.interfaces.v1.ActivitySeasonSection = this ?: ActivitySeasonSection.defaultInstance

private fun ActivitySeasonSection.protoMergeImpl(plus: pbandk.Message?): ActivitySeasonSection = (plus as? ActivitySeasonSection)?.let {
    it.copy(
        episodes = episodes + plus.episodes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivitySeasonSection.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivitySeasonSection {
    var id = 0L
    var title = ""
    var type = 0L
    var episodes: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.ActivityEpisode>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> type = _fieldValue as Long
            4 -> episodes = (episodes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.ActivityEpisode> }
        }
    }

    return ActivitySeasonSection(id, title, type, pbandk.ListWithSize.Builder.fixed(episodes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivitySubscribe")
public fun ActivitySubscribe?.orDefault(): bilibili.web.interfaces.v1.ActivitySubscribe = this ?: ActivitySubscribe.defaultInstance

private fun ActivitySubscribe.protoMergeImpl(plus: pbandk.Message?): ActivitySubscribe = (plus as? ActivitySubscribe)?.let {
    it.copy(
        param = when {
            param is ActivitySubscribe.Param.ReserveActivityParam && plus.param is ActivitySubscribe.Param.ReserveActivityParam ->
                ActivitySubscribe.Param.ReserveActivityParam(param.value + plus.param.value)
            param is ActivitySubscribe.Param.FavSeasonParam && plus.param is ActivitySubscribe.Param.FavSeasonParam ->
                ActivitySubscribe.Param.FavSeasonParam(param.value + plus.param.value)
            param is ActivitySubscribe.Param.JumpURLParam && plus.param is ActivitySubscribe.Param.JumpURLParam ->
                ActivitySubscribe.Param.JumpURLParam(param.value + plus.param.value)
            else ->
                plus.param ?: param
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivitySubscribe.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivitySubscribe {
    var status = false
    var title = ""
    var buttonTitle = ""
    var buttonSelectedTitle = ""
    var seasonStatView = 0L
    var seasonStatDanmaku = 0L
    var orderType: bilibili.web.interfaces.v1.OrderType = bilibili.web.interfaces.v1.OrderType.fromValue(0)
    var param: ActivitySubscribe.Param<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Boolean
            2 -> title = _fieldValue as String
            3 -> buttonTitle = _fieldValue as String
            4 -> buttonSelectedTitle = _fieldValue as String
            5 -> seasonStatView = _fieldValue as Long
            6 -> seasonStatDanmaku = _fieldValue as Long
            7 -> orderType = _fieldValue as bilibili.web.interfaces.v1.OrderType
            8 -> param = ActivitySubscribe.Param.ReserveActivityParam(_fieldValue as bilibili.web.interfaces.v1.ReserveActivityParam)
            9 -> param = ActivitySubscribe.Param.FavSeasonParam(_fieldValue as bilibili.web.interfaces.v1.FavSeasonParam)
            10 -> param = ActivitySubscribe.Param.JumpURLParam(_fieldValue as bilibili.web.interfaces.v1.JumpURLParam)
        }
    }

    return ActivitySubscribe(status, title, buttonTitle, buttonSelectedTitle,
        seasonStatView, seasonStatDanmaku, orderType, param, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityTheme")
public fun ActivityTheme?.orDefault(): bilibili.web.interfaces.v1.ActivityTheme = this ?: ActivityTheme.defaultInstance

private fun ActivityTheme.protoMergeImpl(plus: pbandk.Message?): ActivityTheme = (plus as? ActivityTheme)?.let {
    it.copy(
        kvColor = kvColor + plus.kvColor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityTheme.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityTheme {
    var baseColor = ""
    var loadingBgColor = ""
    var operatedBgColor = ""
    var defaultElementColor = ""
    var hoverElementColor = ""
    var selectedElementColor = ""
    var baseFontColor = ""
    var infoFontColor = ""
    var maskBgColor = ""
    var pageBgColor = ""
    var centerLogoImg = ""
    var pageBgImg = ""
    var decorations2233Img = ""
    var mainBannerBgImg = ""
    var mainBannerTitleImg = ""
    var likeAnimationImg = ""
    var comboLikeImg = ""
    var comboCoinImg = ""
    var comboFavImg = ""
    var arrowBtnImg = ""
    var shareIconBgImg = ""
    var liveListLocationImg = ""
    var liveListLocationImgActive = ""
    var playerLoadingImg = ""
    var shareImg = ""
    var kvColor: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> baseColor = _fieldValue as String
            2 -> loadingBgColor = _fieldValue as String
            3 -> operatedBgColor = _fieldValue as String
            4 -> defaultElementColor = _fieldValue as String
            5 -> hoverElementColor = _fieldValue as String
            6 -> selectedElementColor = _fieldValue as String
            7 -> baseFontColor = _fieldValue as String
            8 -> infoFontColor = _fieldValue as String
            9 -> maskBgColor = _fieldValue as String
            10 -> pageBgColor = _fieldValue as String
            11 -> centerLogoImg = _fieldValue as String
            12 -> pageBgImg = _fieldValue as String
            13 -> decorations2233Img = _fieldValue as String
            14 -> mainBannerBgImg = _fieldValue as String
            15 -> mainBannerTitleImg = _fieldValue as String
            16 -> likeAnimationImg = _fieldValue as String
            17 -> comboLikeImg = _fieldValue as String
            18 -> comboCoinImg = _fieldValue as String
            19 -> comboFavImg = _fieldValue as String
            20 -> arrowBtnImg = _fieldValue as String
            21 -> shareIconBgImg = _fieldValue as String
            22 -> liveListLocationImg = _fieldValue as String
            23 -> liveListLocationImgActive = _fieldValue as String
            24 -> playerLoadingImg = _fieldValue as String
            25 -> shareImg = _fieldValue as String
            26 -> kvColor = (kvColor ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return ActivityTheme(baseColor, loadingBgColor, operatedBgColor, defaultElementColor,
        hoverElementColor, selectedElementColor, baseFontColor, infoFontColor,
        maskBgColor, pageBgColor, centerLogoImg, pageBgImg,
        decorations2233Img, mainBannerBgImg, mainBannerTitleImg, likeAnimationImg,
        comboLikeImg, comboCoinImg, comboFavImg, arrowBtnImg,
        shareIconBgImg, liveListLocationImg, liveListLocationImgActive, playerLoadingImg,
        shareImg, pbandk.MessageMap.Builder.fixed(kvColor), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityThemeKvColorEntry")
public fun ActivityTheme.KvColorEntry?.orDefault(): bilibili.web.interfaces.v1.ActivityTheme.KvColorEntry = this ?: ActivityTheme.KvColorEntry.defaultInstance

private fun ActivityTheme.KvColorEntry.protoMergeImpl(plus: pbandk.Message?): ActivityTheme.KvColorEntry = (plus as? ActivityTheme.KvColorEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityTheme.KvColorEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityTheme.KvColorEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return ActivityTheme.KvColorEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityView")
public fun ActivityView?.orDefault(): bilibili.web.interfaces.v1.ActivityView = this ?: ActivityView.defaultInstance

private fun ActivityView.protoMergeImpl(plus: pbandk.Message?): ActivityView = (plus as? ActivityView)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        staff = staff + plus.staff,
        reqUser = reqUser?.plus(plus.reqUser) ?: plus.reqUser,
        rightRelate = rightRelate?.plus(plus.rightRelate) ?: plus.rightRelate,
        bottomRelate = bottomRelate?.plus(plus.bottomRelate) ?: plus.bottomRelate,
        sections = sections + plus.sections,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityView.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityView {
    var arc: bilibili.web.interfaces.v1.Arc? = null
    var bvid = ""
    var pages: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Page>? = null
    var staff: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Staff>? = null
    var reqUser: bilibili.web.interfaces.v1.ReqUser? = null
    var rightRelate: bilibili.web.interfaces.v1.OperationRelate? = null
    var bottomRelate: bilibili.web.interfaces.v1.OperationRelate? = null
    var sections: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.ActivitySeasonSection>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.web.interfaces.v1.Arc
            2 -> bvid = _fieldValue as String
            3 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Page> }
            4 -> staff = (staff ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Staff> }
            5 -> reqUser = _fieldValue as bilibili.web.interfaces.v1.ReqUser
            6 -> rightRelate = _fieldValue as bilibili.web.interfaces.v1.OperationRelate
            7 -> bottomRelate = _fieldValue as bilibili.web.interfaces.v1.OperationRelate
            8 -> sections = (sections ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.ActivitySeasonSection> }
        }
    }

    return ActivityView(arc, bvid, pbandk.ListWithSize.Builder.fixed(pages), pbandk.ListWithSize.Builder.fixed(staff),
        reqUser, rightRelate, bottomRelate, pbandk.ListWithSize.Builder.fixed(sections), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArc")
public fun Arc?.orDefault(): bilibili.web.interfaces.v1.Arc = this ?: Arc.defaultInstance

private fun Arc.protoMergeImpl(plus: pbandk.Message?): Arc = (plus as? Arc)?.let {
    it.copy(
        tags = tags + plus.tags,
        rights = rights?.plus(plus.rights) ?: plus.rights,
        author = author?.plus(plus.author) ?: plus.author,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        staffInfo = staffInfo + plus.staffInfo,
        descV2 = descV2 + plus.descV2,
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
    var rights: bilibili.web.interfaces.v1.Rights? = null
    var author: bilibili.web.interfaces.v1.Author? = null
    var stat: bilibili.web.interfaces.v1.Stat? = null
    var reportResult = ""
    var dynamic = ""
    var firstCid = 0L
    var dimension: bilibili.web.interfaces.v1.Dimension? = null
    var staffInfo: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.StaffInfo>? = null
    var seasonId = 0L
    var descV2: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.DescV2>? = null
    var isChargeableSeason = false
    var isBlooper = false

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
            21 -> rights = _fieldValue as bilibili.web.interfaces.v1.Rights
            22 -> author = _fieldValue as bilibili.web.interfaces.v1.Author
            23 -> stat = _fieldValue as bilibili.web.interfaces.v1.Stat
            24 -> reportResult = _fieldValue as String
            25 -> dynamic = _fieldValue as String
            26 -> firstCid = _fieldValue as Long
            27 -> dimension = _fieldValue as bilibili.web.interfaces.v1.Dimension
            28 -> staffInfo = (staffInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.StaffInfo> }
            29 -> seasonId = _fieldValue as Long
            30 -> descV2 = (descV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.DescV2> }
            31 -> isChargeableSeason = _fieldValue as Boolean
            32 -> isBlooper = _fieldValue as Boolean
        }
    }

    return Arc(aid, videos, typeId, typeName,
        copyright, pic, title, pubdate,
        ctime, desc, state, access,
        attribute, tag, pbandk.ListWithSize.Builder.fixed(tags), duration,
        missionId, orderId, redirectUrl, forward,
        rights, author, stat, reportResult,
        dynamic, firstCid, dimension, pbandk.ListWithSize.Builder.fixed(staffInfo),
        seasonId, pbandk.ListWithSize.Builder.fixed(descV2), isChargeableSeason, isBlooper, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAuthor")
public fun Author?.orDefault(): bilibili.web.interfaces.v1.Author = this ?: Author.defaultInstance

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
@pbandk.JsName("orDefaultForCard")
public fun Card?.orDefault(): bilibili.web.interfaces.v1.Card = this ?: Card.defaultInstance

private fun Card.protoMergeImpl(plus: pbandk.Message?): Card = (plus as? Card)?.let {
    it.copy(
        card = card?.plus(plus.card) ?: plus.card,
        space = space?.plus(plus.space) ?: plus.space,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Card.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Card {
    var card: bilibili.web.interfaces.v1.AccountCard? = null
    var space: bilibili.web.interfaces.v1.Space? = null
    var following = false
    var archiveCount = 0L
    var articleCount = 0
    var follower = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> card = _fieldValue as bilibili.web.interfaces.v1.AccountCard
            2 -> space = _fieldValue as bilibili.web.interfaces.v1.Space
            3 -> following = _fieldValue as Boolean
            4 -> archiveCount = _fieldValue as Long
            5 -> articleCount = _fieldValue as Int
            6 -> follower = _fieldValue as Long
        }
    }

    return Card(card, space, following, archiveCount,
        articleCount, follower, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardLevelInfo")
public fun CardLevelInfo?.orDefault(): bilibili.web.interfaces.v1.CardLevelInfo = this ?: CardLevelInfo.defaultInstance

private fun CardLevelInfo.protoMergeImpl(plus: pbandk.Message?): CardLevelInfo = (plus as? CardLevelInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardLevelInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardLevelInfo {
    var cur = 0
    var min = 0
    var nowExp = 0
    var nextExp = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cur = _fieldValue as Int
            2 -> min = _fieldValue as Int
            3 -> nowExp = _fieldValue as Int
            4 -> nextExp = _fieldValue as Int
        }
    }

    return CardLevelInfo(cur, min, nowExp, nextExp, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardVip")
public fun CardVip?.orDefault(): bilibili.web.interfaces.v1.CardVip = this ?: CardVip.defaultInstance

private fun CardVip.protoMergeImpl(plus: pbandk.Message?): CardVip = (plus as? CardVip)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardVip.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardVip {
    var type = 0
    var dueRemark = ""
    var accessStatus = 0
    var vipStatus = 0
    var vipStatusWarn = ""
    var themeType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> dueRemark = _fieldValue as String
            3 -> accessStatus = _fieldValue as Int
            4 -> vipStatus = _fieldValue as Int
            5 -> vipStatusWarn = _fieldValue as String
            6 -> themeType = _fieldValue as Int
        }
    }

    return CardVip(type, dueRemark, accessStatus, vipStatus,
        vipStatusWarn, themeType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickActivitySeasonReq")
public fun ClickActivitySeasonReq?.orDefault(): bilibili.web.interfaces.v1.ClickActivitySeasonReq = this ?: ClickActivitySeasonReq.defaultInstance

private fun ClickActivitySeasonReq.protoMergeImpl(plus: pbandk.Message?): ClickActivitySeasonReq = (plus as? ClickActivitySeasonReq)?.let {
    it.copy(
        param = when {
            param is ClickActivitySeasonReq.Param.ReserveActivityParam && plus.param is ClickActivitySeasonReq.Param.ReserveActivityParam ->
                ClickActivitySeasonReq.Param.ReserveActivityParam(param.value + plus.param.value)
            param is ClickActivitySeasonReq.Param.FavSeasonParam && plus.param is ClickActivitySeasonReq.Param.FavSeasonParam ->
                ClickActivitySeasonReq.Param.FavSeasonParam(param.value + plus.param.value)
            param is ClickActivitySeasonReq.Param.JumpURLParam && plus.param is ClickActivitySeasonReq.Param.JumpURLParam ->
                ClickActivitySeasonReq.Param.JumpURLParam(param.value + plus.param.value)
            else ->
                plus.param ?: param
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickActivitySeasonReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickActivitySeasonReq {
    var orderType: bilibili.web.interfaces.v1.OrderType = bilibili.web.interfaces.v1.OrderType.fromValue(0)
    var spmid = ""
    var action = 0L
    var param: ClickActivitySeasonReq.Param<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> orderType = _fieldValue as bilibili.web.interfaces.v1.OrderType
            2 -> param = ClickActivitySeasonReq.Param.ReserveActivityParam(_fieldValue as bilibili.web.interfaces.v1.ReserveActivityParam)
            3 -> param = ClickActivitySeasonReq.Param.FavSeasonParam(_fieldValue as bilibili.web.interfaces.v1.FavSeasonParam)
            4 -> param = ClickActivitySeasonReq.Param.JumpURLParam(_fieldValue as bilibili.web.interfaces.v1.JumpURLParam)
            5 -> spmid = _fieldValue as String
            6 -> action = _fieldValue as Long
        }
    }

    return ClickActivitySeasonReq(orderType, spmid, action, param, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDescV2")
public fun DescV2?.orDefault(): bilibili.web.interfaces.v1.DescV2 = this ?: DescV2.defaultInstance

private fun DescV2.protoMergeImpl(plus: pbandk.Message?): DescV2 = (plus as? DescV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DescV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DescV2 {
    var rawText = ""
    var type = 0L
    var bizId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rawText = _fieldValue as String
            2 -> type = _fieldValue as Long
            3 -> bizId = _fieldValue as Long
        }
    }

    return DescV2(rawText, type, bizId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDimension")
public fun Dimension?.orDefault(): bilibili.web.interfaces.v1.Dimension = this ?: Dimension.defaultInstance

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
@pbandk.JsName("orDefaultForFavSeasonParam")
public fun FavSeasonParam?.orDefault(): bilibili.web.interfaces.v1.FavSeasonParam = this ?: FavSeasonParam.defaultInstance

private fun FavSeasonParam.protoMergeImpl(plus: pbandk.Message?): FavSeasonParam = (plus as? FavSeasonParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavSeasonParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavSeasonParam {
    var seasonId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
        }
    }

    return FavSeasonParam(seasonId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotReply")
public fun HotReply?.orDefault(): bilibili.web.interfaces.v1.HotReply = this ?: HotReply.defaultInstance

private fun HotReply.protoMergeImpl(plus: pbandk.Message?): HotReply = (plus as? HotReply)?.let {
    it.copy(
        page = page?.plus(plus.page) ?: plus.page,
        replies = replies + plus.replies,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotReply {
    var page: bilibili.web.interfaces.v1.ReplyPage? = null
    var replies: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Reply>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> page = _fieldValue as bilibili.web.interfaces.v1.ReplyPage
            2 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Reply> }
        }
    }

    return HotReply(page, pbandk.ListWithSize.Builder.fixed(replies), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForJumpURLParam")
public fun JumpURLParam?.orDefault(): bilibili.web.interfaces.v1.JumpURLParam = this ?: JumpURLParam.defaultInstance

private fun JumpURLParam.protoMergeImpl(plus: pbandk.Message?): JumpURLParam = (plus as? JumpURLParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun JumpURLParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): JumpURLParam {
    var jumpUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> jumpUrl = _fieldValue as String
        }
    }

    return JumpURLParam(jumpUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveTimeline")
public fun LiveTimeline?.orDefault(): bilibili.web.interfaces.v1.LiveTimeline = this ?: LiveTimeline.defaultInstance

private fun LiveTimeline.protoMergeImpl(plus: pbandk.Message?): LiveTimeline = (plus as? LiveTimeline)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveTimeline.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveTimeline {
    var name = ""
    var startTime = 0L
    var endTime = 0L
    var cover = ""
    var subtitle = ""
    var h5Cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> startTime = _fieldValue as Long
            3 -> endTime = _fieldValue as Long
            4 -> cover = _fieldValue as String
            5 -> subtitle = _fieldValue as String
            6 -> h5Cover = _fieldValue as String
        }
    }

    return LiveTimeline(name, startTime, endTime, cover,
        subtitle, h5Cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNameplateInfo")
public fun NameplateInfo?.orDefault(): bilibili.web.interfaces.v1.NameplateInfo = this ?: NameplateInfo.defaultInstance

private fun NameplateInfo.protoMergeImpl(plus: pbandk.Message?): NameplateInfo = (plus as? NameplateInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NameplateInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NameplateInfo {
    var nid = 0
    var name = ""
    var image = ""
    var imageSmall = ""
    var level = ""
    var condition = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nid = _fieldValue as Int
            2 -> name = _fieldValue as String
            3 -> image = _fieldValue as String
            4 -> imageSmall = _fieldValue as String
            5 -> level = _fieldValue as String
            6 -> condition = _fieldValue as String
        }
    }

    return NameplateInfo(nid, name, image, imageSmall,
        level, condition, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.web.interfaces.v1.NoReply = this ?: NoReply.defaultInstance

private fun NoReply.protoMergeImpl(plus: pbandk.Message?): NoReply = (plus as? NoReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NoReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return NoReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialInfo")
public fun OfficialInfo?.orDefault(): bilibili.web.interfaces.v1.OfficialInfo = this ?: OfficialInfo.defaultInstance

private fun OfficialInfo.protoMergeImpl(plus: pbandk.Message?): OfficialInfo = (plus as? OfficialInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OfficialInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OfficialInfo {
    var role = 0
    var title = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> role = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> desc = _fieldValue as String
        }
    }

    return OfficialInfo(role, title, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.web.interfaces.v1.OfficialVerify = this ?: OfficialVerify.defaultInstance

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
@pbandk.JsName("orDefaultForOperationRelate")
public fun OperationRelate?.orDefault(): bilibili.web.interfaces.v1.OperationRelate = this ?: OperationRelate.defaultInstance

private fun OperationRelate.protoMergeImpl(plus: pbandk.Message?): OperationRelate = (plus as? OperationRelate)?.let {
    it.copy(
        relateItem = relateItem + plus.relateItem,
        aiRelateItem = aiRelateItem + plus.aiRelateItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationRelate.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationRelate {
    var title = ""
    var relateItem: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.RelateItem>? = null
    var aiRelateItem: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Relate>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> relateItem = (relateItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.RelateItem> }
            3 -> aiRelateItem = (aiRelateItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Relate> }
        }
    }

    return OperationRelate(title, pbandk.ListWithSize.Builder.fixed(relateItem), pbandk.ListWithSize.Builder.fixed(aiRelateItem), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPage")
public fun Page?.orDefault(): bilibili.web.interfaces.v1.Page = this ?: Page.defaultInstance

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
    var weblink = ""
    var dimension: bilibili.web.interfaces.v1.Dimension? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> page = _fieldValue as Int
            3 -> from = _fieldValue as String
            4 -> part = _fieldValue as String
            5 -> duration = _fieldValue as Long
            6 -> vid = _fieldValue as String
            7 -> desc = _fieldValue as String
            8 -> weblink = _fieldValue as String
            9 -> dimension = _fieldValue as bilibili.web.interfaces.v1.Dimension
        }
    }

    return Page(cid, page, from, part,
        duration, vid, desc, weblink,
        dimension, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPendantInfo")
public fun PendantInfo?.orDefault(): bilibili.web.interfaces.v1.PendantInfo = this ?: PendantInfo.defaultInstance

private fun PendantInfo.protoMergeImpl(plus: pbandk.Message?): PendantInfo = (plus as? PendantInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PendantInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PendantInfo {
    var pid = 0
    var name = ""
    var image = ""
    var expire = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Int
            2 -> name = _fieldValue as String
            3 -> image = _fieldValue as String
            4 -> expire = _fieldValue as Long
        }
    }

    return PendantInfo(pid, name, image, expire, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReasonStyle")
public fun ReasonStyle?.orDefault(): bilibili.web.interfaces.v1.ReasonStyle = this ?: ReasonStyle.defaultInstance

private fun ReasonStyle.protoMergeImpl(plus: pbandk.Message?): ReasonStyle = (plus as? ReasonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReasonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReasonStyle {
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
        }
    }

    return ReasonStyle(text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelate")
public fun Relate?.orDefault(): bilibili.web.interfaces.v1.Relate = this ?: Relate.defaultInstance

private fun Relate.protoMergeImpl(plus: pbandk.Message?): Relate = (plus as? Relate)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relate.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relate {
    var arc: bilibili.web.interfaces.v1.Arc? = null
    var bvid = ""
    var seasonType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.web.interfaces.v1.Arc
            2 -> bvid = _fieldValue as String
            3 -> seasonType = _fieldValue as Long
        }
    }

    return Relate(arc, bvid, seasonType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelateItem")
public fun RelateItem?.orDefault(): bilibili.web.interfaces.v1.RelateItem = this ?: RelateItem.defaultInstance

private fun RelateItem.protoMergeImpl(plus: pbandk.Message?): RelateItem = (plus as? RelateItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RelateItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RelateItem {
    var url = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> cover = _fieldValue as String
        }
    }

    return RelateItem(url, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.web.interfaces.v1.Relation = this ?: Relation.defaultInstance

private fun Relation.protoMergeImpl(plus: pbandk.Message?): Relation = (plus as? Relation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relation {
    var attribute = 0L
    var special = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> attribute = _fieldValue as Long
            3 -> special = _fieldValue as Long
        }
    }

    return Relation(attribute, special, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReply")
public fun Reply?.orDefault(): bilibili.web.interfaces.v1.Reply = this ?: Reply.defaultInstance

private fun Reply.protoMergeImpl(plus: pbandk.Message?): Reply = (plus as? Reply)?.let {
    it.copy(
        member = member?.plus(plus.member) ?: plus.member,
        content = content?.plus(plus.content) ?: plus.content,
        replies = replies + plus.replies,
        folder = folder?.plus(plus.folder) ?: plus.folder,
        upAction = upAction?.plus(plus.upAction) ?: plus.upAction,
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Reply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Reply {
    var rpid = 0L
    var oid = 0L
    var type = 0
    var mid = 0L
    var root = 0L
    var parent = 0L
    var dialog = 0L
    var count = 0
    var rcount = 0
    var floor = 0
    var state = 0
    var fansGrade = 0
    var attr = 0
    var ctime = 0L
    var rpidStr = ""
    var rootStr = ""
    var parentStr = ""
    var dialogStr = ""
    var like = 0
    var hate = 0
    var action = 0
    var member: bilibili.web.interfaces.v1.ReplyMember? = null
    var content: bilibili.web.interfaces.v1.ReplyContent? = null
    var replies: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Reply>? = null
    var assist = 0
    var folder: bilibili.web.interfaces.v1.ReplyFolder? = null
    var upAction: bilibili.web.interfaces.v1.ReplyUpAction? = null
    var label: bilibili.web.interfaces.v1.ReplyLabel? = null
    var rawInput = ""
    var showFollow = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rpid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> mid = _fieldValue as Long
            5 -> root = _fieldValue as Long
            6 -> parent = _fieldValue as Long
            7 -> dialog = _fieldValue as Long
            8 -> count = _fieldValue as Int
            9 -> rcount = _fieldValue as Int
            10 -> floor = _fieldValue as Int
            11 -> state = _fieldValue as Int
            12 -> fansGrade = _fieldValue as Int
            13 -> attr = _fieldValue as Int
            14 -> ctime = _fieldValue as Long
            15 -> rpidStr = _fieldValue as String
            16 -> rootStr = _fieldValue as String
            17 -> parentStr = _fieldValue as String
            18 -> dialogStr = _fieldValue as String
            19 -> like = _fieldValue as Int
            20 -> hate = _fieldValue as Int
            21 -> action = _fieldValue as Int
            22 -> member = _fieldValue as bilibili.web.interfaces.v1.ReplyMember
            23 -> content = _fieldValue as bilibili.web.interfaces.v1.ReplyContent
            24 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Reply> }
            25 -> assist = _fieldValue as Int
            26 -> folder = _fieldValue as bilibili.web.interfaces.v1.ReplyFolder
            27 -> upAction = _fieldValue as bilibili.web.interfaces.v1.ReplyUpAction
            28 -> label = _fieldValue as bilibili.web.interfaces.v1.ReplyLabel
            29 -> rawInput = _fieldValue as String
            30 -> showFollow = _fieldValue as Boolean
        }
    }

    return Reply(rpid, oid, type, mid,
        root, parent, dialog, count,
        rcount, floor, state, fansGrade,
        attr, ctime, rpidStr, rootStr,
        parentStr, dialogStr, like, hate,
        action, member, content, pbandk.ListWithSize.Builder.fixed(replies),
        assist, folder, upAction, label,
        rawInput, showFollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyContent")
public fun ReplyContent?.orDefault(): bilibili.web.interfaces.v1.ReplyContent = this ?: ReplyContent.defaultInstance

private fun ReplyContent.protoMergeImpl(plus: pbandk.Message?): ReplyContent = (plus as? ReplyContent)?.let {
    it.copy(
        vote = vote?.plus(plus.vote) ?: plus.vote,
        topics = topics + plus.topics,
        members = members + plus.members,
        emote = emote + plus.emote,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyContent {
    var rpId = 0L
    var message = ""
    var vote: bilibili.web.interfaces.v1.ReplyVote? = null
    var topics: pbandk.ListWithSize.Builder<String>? = null
    var ip = 0
    var plat = 0
    var device = ""
    var version = ""
    var members: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.ReplyMemberInfo>? = null
    var emote: pbandk.MessageMap.Builder<String, bilibili.web.interfaces.v1.ReplyEmote?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rpId = _fieldValue as Long
            2 -> message = _fieldValue as String
            3 -> vote = _fieldValue as bilibili.web.interfaces.v1.ReplyVote
            5 -> topics = (topics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            6 -> ip = _fieldValue as Int
            7 -> plat = _fieldValue as Int
            8 -> device = _fieldValue as String
            9 -> version = _fieldValue as String
            10 -> members = (members ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.ReplyMemberInfo> }
            11 -> emote = (emote ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.web.interfaces.v1.ReplyEmote?>> }
        }
    }

    return ReplyContent(rpId, message, vote, pbandk.ListWithSize.Builder.fixed(topics),
        ip, plat, device, version,
        pbandk.ListWithSize.Builder.fixed(members), pbandk.MessageMap.Builder.fixed(emote), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyContentEmoteEntry")
public fun ReplyContent.EmoteEntry?.orDefault(): bilibili.web.interfaces.v1.ReplyContent.EmoteEntry = this ?: ReplyContent.EmoteEntry.defaultInstance

private fun ReplyContent.EmoteEntry.protoMergeImpl(plus: pbandk.Message?): ReplyContent.EmoteEntry = (plus as? ReplyContent.EmoteEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyContent.EmoteEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyContent.EmoteEntry {
    var key = ""
    var value: bilibili.web.interfaces.v1.ReplyEmote? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.web.interfaces.v1.ReplyEmote
        }
    }

    return ReplyContent.EmoteEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyEmote")
public fun ReplyEmote?.orDefault(): bilibili.web.interfaces.v1.ReplyEmote = this ?: ReplyEmote.defaultInstance

private fun ReplyEmote.protoMergeImpl(plus: pbandk.Message?): ReplyEmote = (plus as? ReplyEmote)?.let {
    it.copy(
        meta = meta?.plus(plus.meta) ?: plus.meta,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyEmote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyEmote {
    var id = 0L
    var packageId = 0L
    var state = 0L
    var type = 0L
    var attr = 0L
    var text = ""
    var url = ""
    var meta: bilibili.web.interfaces.v1.ReplyEmoteMeta? = null
    var ctime = 0L
    var mtime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> packageId = _fieldValue as Long
            3 -> state = _fieldValue as Long
            4 -> type = _fieldValue as Long
            5 -> attr = _fieldValue as Long
            6 -> text = _fieldValue as String
            7 -> url = _fieldValue as String
            8 -> meta = _fieldValue as bilibili.web.interfaces.v1.ReplyEmoteMeta
            9 -> ctime = _fieldValue as Long
            10 -> mtime = _fieldValue as Long
        }
    }

    return ReplyEmote(id, packageId, state, type,
        attr, text, url, meta,
        ctime, mtime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyEmoteMeta")
public fun ReplyEmoteMeta?.orDefault(): bilibili.web.interfaces.v1.ReplyEmoteMeta = this ?: ReplyEmoteMeta.defaultInstance

private fun ReplyEmoteMeta.protoMergeImpl(plus: pbandk.Message?): ReplyEmoteMeta = (plus as? ReplyEmoteMeta)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyEmoteMeta.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyEmoteMeta {
    var size: bilibili.web.interfaces.v1.ReplyEmoteMetaSize = bilibili.web.interfaces.v1.ReplyEmoteMetaSize.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> size = _fieldValue as bilibili.web.interfaces.v1.ReplyEmoteMetaSize
        }
    }

    return ReplyEmoteMeta(size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyFansDetail")
public fun ReplyFansDetail?.orDefault(): bilibili.web.interfaces.v1.ReplyFansDetail = this ?: ReplyFansDetail.defaultInstance

private fun ReplyFansDetail.protoMergeImpl(plus: pbandk.Message?): ReplyFansDetail = (plus as? ReplyFansDetail)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyFansDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyFansDetail {
    var uid = 0L
    var medalId = 0
    var medalName = ""
    var score = 0
    var level = 0
    var intimacy = 0
    var status = 0
    var received = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> medalId = _fieldValue as Int
            3 -> medalName = _fieldValue as String
            4 -> score = _fieldValue as Int
            5 -> level = _fieldValue as Int
            6 -> intimacy = _fieldValue as Int
            7 -> status = _fieldValue as Int
            8 -> received = _fieldValue as Int
        }
    }

    return ReplyFansDetail(uid, medalId, medalName, score,
        level, intimacy, status, received, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyFolder")
public fun ReplyFolder?.orDefault(): bilibili.web.interfaces.v1.ReplyFolder = this ?: ReplyFolder.defaultInstance

private fun ReplyFolder.protoMergeImpl(plus: pbandk.Message?): ReplyFolder = (plus as? ReplyFolder)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyFolder.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyFolder {
    var hasFolded = false
    var isFolded = false
    var rule = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasFolded = _fieldValue as Boolean
            2 -> isFolded = _fieldValue as Boolean
            3 -> rule = _fieldValue as String
        }
    }

    return ReplyFolder(hasFolded, isFolded, rule, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyLabel")
public fun ReplyLabel?.orDefault(): bilibili.web.interfaces.v1.ReplyLabel = this ?: ReplyLabel.defaultInstance

private fun ReplyLabel.protoMergeImpl(plus: pbandk.Message?): ReplyLabel = (plus as? ReplyLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyLabel {
    var rpid = 0L
    var content = ""
    var textColor = ""
    var textColorNightMode = ""
    var bgColor = ""
    var bgColorNightMode = ""
    var link = ""
    var position = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rpid = _fieldValue as Long
            2 -> content = _fieldValue as String
            3 -> textColor = _fieldValue as String
            4 -> textColorNightMode = _fieldValue as String
            5 -> bgColor = _fieldValue as String
            6 -> bgColorNightMode = _fieldValue as String
            7 -> link = _fieldValue as String
            8 -> position = _fieldValue as String
        }
    }

    return ReplyLabel(rpid, content, textColor, textColorNightMode,
        bgColor, bgColorNightMode, link, position, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyLevelInfo")
public fun ReplyLevelInfo?.orDefault(): bilibili.web.interfaces.v1.ReplyLevelInfo = this ?: ReplyLevelInfo.defaultInstance

private fun ReplyLevelInfo.protoMergeImpl(plus: pbandk.Message?): ReplyLevelInfo = (plus as? ReplyLevelInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyLevelInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyLevelInfo {
    var cur = 0
    var min = 0
    var nowExp = 0
    var nextExp = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cur = _fieldValue as Int
            2 -> min = _fieldValue as Int
            3 -> nowExp = _fieldValue as Int
            4 -> nextExp = _fieldValue as Int
        }
    }

    return ReplyLevelInfo(cur, min, nowExp, nextExp, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyMember")
public fun ReplyMember?.orDefault(): bilibili.web.interfaces.v1.ReplyMember = this ?: ReplyMember.defaultInstance

private fun ReplyMember.protoMergeImpl(plus: pbandk.Message?): ReplyMember = (plus as? ReplyMember)?.let {
    it.copy(
        info = info?.plus(plus.info) ?: plus.info,
        fansDetail = fansDetail?.plus(plus.fansDetail) ?: plus.fansDetail,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyMember.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyMember {
    var info: bilibili.web.interfaces.v1.ReplyMemberInfo? = null
    var fansDetail: bilibili.web.interfaces.v1.ReplyFansDetail? = null
    var following = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> info = _fieldValue as bilibili.web.interfaces.v1.ReplyMemberInfo
            2 -> fansDetail = _fieldValue as bilibili.web.interfaces.v1.ReplyFansDetail
            3 -> following = _fieldValue as Int
        }
    }

    return ReplyMember(info, fansDetail, following, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyMemberInfo")
public fun ReplyMemberInfo?.orDefault(): bilibili.web.interfaces.v1.ReplyMemberInfo = this ?: ReplyMemberInfo.defaultInstance

private fun ReplyMemberInfo.protoMergeImpl(plus: pbandk.Message?): ReplyMemberInfo = (plus as? ReplyMemberInfo)?.let {
    it.copy(
        levelInfo = levelInfo?.plus(plus.levelInfo) ?: plus.levelInfo,
        pendant = pendant?.plus(plus.pendant) ?: plus.pendant,
        nameplate = nameplate?.plus(plus.nameplate) ?: plus.nameplate,
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyMemberInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyMemberInfo {
    var role = 0
    var mid = ""
    var name = ""
    var sex = ""
    var sign = ""
    var avatar = ""
    var rank = ""
    var displayRank = ""
    var levelInfo: bilibili.web.interfaces.v1.ReplyLevelInfo? = null
    var pendant: bilibili.web.interfaces.v1.PendantInfo? = null
    var nameplate: bilibili.web.interfaces.v1.NameplateInfo? = null
    var officialVerify: bilibili.web.interfaces.v1.OfficialVerify? = null
    var vip: bilibili.web.interfaces.v1.ReplyVip? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> role = _fieldValue as Int
            2 -> mid = _fieldValue as String
            3 -> name = _fieldValue as String
            4 -> sex = _fieldValue as String
            5 -> sign = _fieldValue as String
            6 -> avatar = _fieldValue as String
            7 -> rank = _fieldValue as String
            8 -> displayRank = _fieldValue as String
            9 -> levelInfo = _fieldValue as bilibili.web.interfaces.v1.ReplyLevelInfo
            10 -> pendant = _fieldValue as bilibili.web.interfaces.v1.PendantInfo
            11 -> nameplate = _fieldValue as bilibili.web.interfaces.v1.NameplateInfo
            12 -> officialVerify = _fieldValue as bilibili.web.interfaces.v1.OfficialVerify
            13 -> vip = _fieldValue as bilibili.web.interfaces.v1.ReplyVip
        }
    }

    return ReplyMemberInfo(role, mid, name, sex,
        sign, avatar, rank, displayRank,
        levelInfo, pendant, nameplate, officialVerify,
        vip, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyPage")
public fun ReplyPage?.orDefault(): bilibili.web.interfaces.v1.ReplyPage = this ?: ReplyPage.defaultInstance

private fun ReplyPage.protoMergeImpl(plus: pbandk.Message?): ReplyPage = (plus as? ReplyPage)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyPage.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyPage {
    var acount = 0L
    var count = 0L
    var num = 0L
    var size = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> acount = _fieldValue as Long
            2 -> count = _fieldValue as Long
            3 -> num = _fieldValue as Long
            4 -> size = _fieldValue as Long
        }
    }

    return ReplyPage(acount, count, num, size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyUpAction")
public fun ReplyUpAction?.orDefault(): bilibili.web.interfaces.v1.ReplyUpAction = this ?: ReplyUpAction.defaultInstance

private fun ReplyUpAction.protoMergeImpl(plus: pbandk.Message?): ReplyUpAction = (plus as? ReplyUpAction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyUpAction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyUpAction {
    var like = false
    var reply = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> like = _fieldValue as Boolean
            2 -> reply = _fieldValue as Boolean
        }
    }

    return ReplyUpAction(like, reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyVip")
public fun ReplyVip?.orDefault(): bilibili.web.interfaces.v1.ReplyVip = this ?: ReplyVip.defaultInstance

private fun ReplyVip.protoMergeImpl(plus: pbandk.Message?): ReplyVip = (plus as? ReplyVip)?.let {
    it.copy(
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyVip.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyVip {
    var type = 0
    var dueDate = 0L
    var dueRemark = ""
    var accessStatus = 0
    var vipStatus = 0
    var vipStatusWarn = ""
    var themeType = 0
    var label: bilibili.web.interfaces.v1.VipLabel? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> dueDate = _fieldValue as Long
            3 -> dueRemark = _fieldValue as String
            4 -> accessStatus = _fieldValue as Int
            5 -> vipStatus = _fieldValue as Int
            6 -> vipStatusWarn = _fieldValue as String
            7 -> themeType = _fieldValue as Int
            8 -> label = _fieldValue as bilibili.web.interfaces.v1.VipLabel
        }
    }

    return ReplyVip(type, dueDate, dueRemark, accessStatus,
        vipStatus, vipStatusWarn, themeType, label, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyVote")
public fun ReplyVote?.orDefault(): bilibili.web.interfaces.v1.ReplyVote = this ?: ReplyVote.defaultInstance

private fun ReplyVote.protoMergeImpl(plus: pbandk.Message?): ReplyVote = (plus as? ReplyVote)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyVote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyVote {
    var id = 0L
    var title = ""
    var cnt = 0
    var desc = ""
    var deleted = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cnt = _fieldValue as Int
            4 -> desc = _fieldValue as String
            5 -> deleted = _fieldValue as Boolean
        }
    }

    return ReplyVote(id, title, cnt, desc,
        deleted, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqUser")
public fun ReqUser?.orDefault(): bilibili.web.interfaces.v1.ReqUser = this ?: ReqUser.defaultInstance

private fun ReqUser.protoMergeImpl(plus: pbandk.Message?): ReqUser = (plus as? ReqUser)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqUser {
    var favorite = false
    var like = false
    var dislike = false
    var multiply = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> favorite = _fieldValue as Boolean
            2 -> like = _fieldValue as Boolean
            3 -> dislike = _fieldValue as Boolean
            4 -> multiply = _fieldValue as Long
        }
    }

    return ReqUser(favorite, like, dislike, multiply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveActivityParam")
public fun ReserveActivityParam?.orDefault(): bilibili.web.interfaces.v1.ReserveActivityParam = this ?: ReserveActivityParam.defaultInstance

private fun ReserveActivityParam.protoMergeImpl(plus: pbandk.Message?): ReserveActivityParam = (plus as? ReserveActivityParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveActivityParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveActivityParam {
    var reserveId = 0L
    var from = ""
    var type = ""
    var oid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> reserveId = _fieldValue as Long
            2 -> from = _fieldValue as String
            3 -> type = _fieldValue as String
            4 -> oid = _fieldValue as Long
        }
    }

    return ReserveActivityParam(reserveId, from, type, oid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRights")
public fun Rights?.orDefault(): bilibili.web.interfaces.v1.Rights = this ?: Rights.defaultInstance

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
    var arcPay = 0
    var freeWatch = 0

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
            12 -> arcPay = _fieldValue as Int
            13 -> freeWatch = _fieldValue as Int
        }
    }

    return Rights(bp, elec, download, movie,
        pay, hd5, noReprint, autoplay,
        ugcPay, isCooperation, ugcPayPreview, arcPay,
        freeWatch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonEpisode")
public fun SeasonEpisode?.orDefault(): bilibili.web.interfaces.v1.SeasonEpisode = this ?: SeasonEpisode.defaultInstance

private fun SeasonEpisode.protoMergeImpl(plus: pbandk.Message?): SeasonEpisode = (plus as? SeasonEpisode)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        page = page?.plus(plus.page) ?: plus.page,
        badgeStyle = badgeStyle?.plus(plus.badgeStyle) ?: plus.badgeStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonEpisode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonEpisode {
    var seasonId = 0L
    var sectionId = 0L
    var id = 0L
    var aid = 0L
    var cid = 0L
    var title = ""
    var attribute = 0L
    var arc: bilibili.web.interfaces.v1.Arc? = null
    var page: bilibili.web.interfaces.v1.Page? = null
    var bvid = ""
    var badgeStyle: bilibili.web.interfaces.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> sectionId = _fieldValue as Long
            3 -> id = _fieldValue as Long
            4 -> aid = _fieldValue as Long
            5 -> cid = _fieldValue as Long
            6 -> title = _fieldValue as String
            7 -> attribute = _fieldValue as Long
            8 -> arc = _fieldValue as bilibili.web.interfaces.v1.Arc
            9 -> page = _fieldValue as bilibili.web.interfaces.v1.Page
            10 -> bvid = _fieldValue as String
            11 -> badgeStyle = _fieldValue as bilibili.web.interfaces.v1.ReasonStyle
        }
    }

    return SeasonEpisode(seasonId, sectionId, id, aid,
        cid, title, attribute, arc,
        page, bvid, badgeStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonSection")
public fun SeasonSection?.orDefault(): bilibili.web.interfaces.v1.SeasonSection = this ?: SeasonSection.defaultInstance

private fun SeasonSection.protoMergeImpl(plus: pbandk.Message?): SeasonSection = (plus as? SeasonSection)?.let {
    it.copy(
        episodes = episodes + plus.episodes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonSection.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonSection {
    var seasonId = 0L
    var id = 0L
    var title = ""
    var type = 0L
    var episodes: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.SeasonEpisode>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> id = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> type = _fieldValue as Long
            5 -> episodes = (episodes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.SeasonEpisode> }
        }
    }

    return SeasonSection(seasonId, id, title, type,
        pbandk.ListWithSize.Builder.fixed(episodes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonStat")
public fun SeasonStat?.orDefault(): bilibili.web.interfaces.v1.SeasonStat = this ?: SeasonStat.defaultInstance

private fun SeasonStat.protoMergeImpl(plus: pbandk.Message?): SeasonStat = (plus as? SeasonStat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonStat {
    var seasonId = 0L
    var view = 0
    var danmaku = 0
    var reply = 0
    var fav = 0
    var coin = 0
    var share = 0
    var nowRank = 0
    var hisRank = 0
    var like = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> view = _fieldValue as Int
            3 -> danmaku = _fieldValue as Int
            4 -> reply = _fieldValue as Int
            5 -> fav = _fieldValue as Int
            6 -> coin = _fieldValue as Int
            7 -> share = _fieldValue as Int
            8 -> nowRank = _fieldValue as Int
            9 -> hisRank = _fieldValue as Int
            10 -> like = _fieldValue as Int
        }
    }

    return SeasonStat(seasonId, view, danmaku, reply,
        fav, coin, share, nowRank,
        hisRank, like, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSpace")
public fun Space?.orDefault(): bilibili.web.interfaces.v1.Space = this ?: Space.defaultInstance

private fun Space.protoMergeImpl(plus: pbandk.Message?): Space = (plus as? Space)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Space.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Space {
    var sImg = ""
    var lImg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sImg = _fieldValue as String
            2 -> lImg = _fieldValue as String
        }
    }

    return Space(sImg, lImg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStaff")
public fun Staff?.orDefault(): bilibili.web.interfaces.v1.Staff = this ?: Staff.defaultInstance

private fun Staff.protoMergeImpl(plus: pbandk.Message?): Staff = (plus as? Staff)?.let {
    it.copy(
        vip = vip?.plus(plus.vip) ?: plus.vip,
        official = official?.plus(plus.official) ?: plus.official,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Staff.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Staff {
    var mid = 0L
    var title = ""
    var name = ""
    var face = ""
    var vip: bilibili.web.interfaces.v1.VipInfo? = null
    var official: bilibili.web.interfaces.v1.OfficialInfo? = null
    var follower = 0L
    var labelStyle = 0
    var relation: bilibili.web.interfaces.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> name = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> vip = _fieldValue as bilibili.web.interfaces.v1.VipInfo
            6 -> official = _fieldValue as bilibili.web.interfaces.v1.OfficialInfo
            7 -> follower = _fieldValue as Long
            8 -> labelStyle = _fieldValue as Int
            9 -> relation = _fieldValue as bilibili.web.interfaces.v1.Relation
        }
    }

    return Staff(mid, title, name, face,
        vip, official, follower, labelStyle,
        relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStaffInfo")
public fun StaffInfo?.orDefault(): bilibili.web.interfaces.v1.StaffInfo = this ?: StaffInfo.defaultInstance

private fun StaffInfo.protoMergeImpl(plus: pbandk.Message?): StaffInfo = (plus as? StaffInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StaffInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StaffInfo {
    var mid = 0L
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> title = _fieldValue as String
        }
    }

    return StaffInfo(mid, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStat")
public fun Stat?.orDefault(): bilibili.web.interfaces.v1.Stat = this ?: Stat.defaultInstance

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
    var evaluation = ""
    var argueMsg = ""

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
            12 -> evaluation = _fieldValue as String
            13 -> argueMsg = _fieldValue as String
        }
    }

    return Stat(aid, view, danmaku, reply,
        fav, coin, share, nowRank,
        hisRank, like, dislike, evaluation,
        argueMsg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubtitle")
public fun Subtitle?.orDefault(): bilibili.web.interfaces.v1.Subtitle = this ?: Subtitle.defaultInstance

private fun Subtitle.protoMergeImpl(plus: pbandk.Message?): Subtitle = (plus as? Subtitle)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Subtitle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Subtitle {
    var allowSubmit = false
    var list: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.SubtitleItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> allowSubmit = _fieldValue as Boolean
            2 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.SubtitleItem> }
        }
    }

    return Subtitle(allowSubmit, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubtitleItem")
public fun SubtitleItem?.orDefault(): bilibili.web.interfaces.v1.SubtitleItem = this ?: SubtitleItem.defaultInstance

private fun SubtitleItem.protoMergeImpl(plus: pbandk.Message?): SubtitleItem = (plus as? SubtitleItem)?.let {
    it.copy(
        author = author?.plus(plus.author) ?: plus.author,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubtitleItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubtitleItem {
    var id = 0L
    var lan = ""
    var lanDoc = ""
    var isLock = false
    var authorMid = 0L
    var subtitleUrl = ""
    var author: bilibili.web.interfaces.v1.AccInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> lan = _fieldValue as String
            3 -> lanDoc = _fieldValue as String
            4 -> isLock = _fieldValue as Boolean
            5 -> authorMid = _fieldValue as Long
            6 -> subtitleUrl = _fieldValue as String
            7 -> author = _fieldValue as bilibili.web.interfaces.v1.AccInfo
        }
    }

    return SubtitleItem(id, lan, lanDoc, isLock,
        authorMid, subtitleUrl, author, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTag")
public fun Tag?.orDefault(): bilibili.web.interfaces.v1.Tag = this ?: Tag.defaultInstance

private fun Tag.protoMergeImpl(plus: pbandk.Message?): Tag = (plus as? Tag)?.let {
    it.copy(
        tagCount = tagCount?.plus(plus.tagCount) ?: plus.tagCount,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Tag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Tag {
    var id = 0L
    var name = ""
    var cover = ""
    var headCover = ""
    var content = ""
    var shortContent = ""
    var type = 0
    var state = 0
    var ctime = 0L
    var tagCount: bilibili.web.interfaces.v1.TagCount? = null
    var isAtten = 0
    var likes = 0L
    var hates = 0L
    var attribute = 0
    var liked = 0
    var hated = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> headCover = _fieldValue as String
            5 -> content = _fieldValue as String
            6 -> shortContent = _fieldValue as String
            7 -> type = _fieldValue as Int
            8 -> state = _fieldValue as Int
            9 -> ctime = _fieldValue as Long
            10 -> tagCount = _fieldValue as bilibili.web.interfaces.v1.TagCount
            11 -> isAtten = _fieldValue as Int
            12 -> likes = _fieldValue as Long
            13 -> hates = _fieldValue as Long
            14 -> attribute = _fieldValue as Int
            15 -> liked = _fieldValue as Int
            16 -> hated = _fieldValue as Int
        }
    }

    return Tag(id, name, cover, headCover,
        content, shortContent, type, state,
        ctime, tagCount, isAtten, likes,
        hates, attribute, liked, hated, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTagCount")
public fun TagCount?.orDefault(): bilibili.web.interfaces.v1.TagCount = this ?: TagCount.defaultInstance

private fun TagCount.protoMergeImpl(plus: pbandk.Message?): TagCount = (plus as? TagCount)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TagCount.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TagCount {
    var view = 0L
    var use = 0L
    var atten = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> view = _fieldValue as Long
            2 -> use = _fieldValue as Long
            3 -> atten = _fieldValue as Long
        }
    }

    return TagCount(view, use, atten, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUGCPayAsset")
public fun UGCPayAsset?.orDefault(): bilibili.web.interfaces.v1.UGCPayAsset = this ?: UGCPayAsset.defaultInstance

private fun UGCPayAsset.protoMergeImpl(plus: pbandk.Message?): UGCPayAsset = (plus as? UGCPayAsset)?.let {
    it.copy(
        platformPrice = platformPrice + plus.platformPrice,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UGCPayAsset.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UGCPayAsset {
    var price = 0L
    var platformPrice: pbandk.MessageMap.Builder<String, Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> price = _fieldValue as Long
            2 -> platformPrice = (platformPrice ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Long>> }
        }
    }

    return UGCPayAsset(price, pbandk.MessageMap.Builder.fixed(platformPrice), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUGCPayAssetPlatformPriceEntry")
public fun UGCPayAsset.PlatformPriceEntry?.orDefault(): bilibili.web.interfaces.v1.UGCPayAsset.PlatformPriceEntry = this ?: UGCPayAsset.PlatformPriceEntry.defaultInstance

private fun UGCPayAsset.PlatformPriceEntry.protoMergeImpl(plus: pbandk.Message?): UGCPayAsset.PlatformPriceEntry = (plus as? UGCPayAsset.PlatformPriceEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UGCPayAsset.PlatformPriceEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UGCPayAsset.PlatformPriceEntry {
    var key = ""
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Long
        }
    }

    return UGCPayAsset.PlatformPriceEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUGCSeason")
public fun UGCSeason?.orDefault(): bilibili.web.interfaces.v1.UGCSeason = this ?: UGCSeason.defaultInstance

private fun UGCSeason.protoMergeImpl(plus: pbandk.Message?): UGCSeason = (plus as? UGCSeason)?.let {
    it.copy(
        sections = sections + plus.sections,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UGCSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UGCSeason {
    var id = 0L
    var title = ""
    var cover = ""
    var mid = 0L
    var intro = ""
    var signState = 0
    var attribute = 0L
    var sections: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.SeasonSection>? = null
    var stat: bilibili.web.interfaces.v1.SeasonStat? = null
    var epCount = 0L
    var seasonType = 0L
    var isPaySeason = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> mid = _fieldValue as Long
            5 -> intro = _fieldValue as String
            6 -> signState = _fieldValue as Int
            7 -> attribute = _fieldValue as Long
            8 -> sections = (sections ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.SeasonSection> }
            9 -> stat = _fieldValue as bilibili.web.interfaces.v1.SeasonStat
            10 -> epCount = _fieldValue as Long
            11 -> seasonType = _fieldValue as Long
            12 -> isPaySeason = _fieldValue as Boolean
        }
    }

    return UGCSeason(id, title, cover, mid,
        intro, signState, attribute, pbandk.ListWithSize.Builder.fixed(sections),
        stat, epCount, seasonType, isPaySeason, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForView")
public fun View?.orDefault(): bilibili.web.interfaces.v1.View = this ?: View.defaultInstance

private fun View.protoMergeImpl(plus: pbandk.Message?): View = (plus as? View)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        asset = asset?.plus(plus.asset) ?: plus.asset,
        label = label?.plus(plus.label) ?: plus.label,
        staff = staff + plus.staff,
        ugcSeason = ugcSeason?.plus(plus.ugcSeason) ?: plus.ugcSeason,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun View.Companion.decodeWithImpl(u: pbandk.MessageDecoder): View {
    var arc: bilibili.web.interfaces.v1.Arc? = null
    var noCache = false
    var pages: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Page>? = null
    var subtitle: bilibili.web.interfaces.v1.Subtitle? = null
    var asset: bilibili.web.interfaces.v1.UGCPayAsset? = null
    var label: bilibili.web.interfaces.v1.ViewLabel? = null
    var staff: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Staff>? = null
    var ugcSeason: bilibili.web.interfaces.v1.UGCSeason? = null
    var steinGuideCid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.web.interfaces.v1.Arc
            2 -> noCache = _fieldValue as Boolean
            3 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Page> }
            4 -> subtitle = _fieldValue as bilibili.web.interfaces.v1.Subtitle
            5 -> asset = _fieldValue as bilibili.web.interfaces.v1.UGCPayAsset
            6 -> label = _fieldValue as bilibili.web.interfaces.v1.ViewLabel
            7 -> staff = (staff ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Staff> }
            8 -> ugcSeason = _fieldValue as bilibili.web.interfaces.v1.UGCSeason
            9 -> steinGuideCid = _fieldValue as Long
        }
    }

    return View(arc, noCache, pbandk.ListWithSize.Builder.fixed(pages), subtitle,
        asset, label, pbandk.ListWithSize.Builder.fixed(staff), ugcSeason,
        steinGuideCid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewDetailReply")
public fun ViewDetailReply?.orDefault(): bilibili.web.interfaces.v1.ViewDetailReply = this ?: ViewDetailReply.defaultInstance

private fun ViewDetailReply.protoMergeImpl(plus: pbandk.Message?): ViewDetailReply = (plus as? ViewDetailReply)?.let {
    it.copy(
        view = view?.plus(plus.view) ?: plus.view,
        card = card?.plus(plus.card) ?: plus.card,
        tags = tags + plus.tags,
        reply = reply?.plus(plus.reply) ?: plus.reply,
        related = related + plus.related,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewDetailReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewDetailReply {
    var view: bilibili.web.interfaces.v1.View? = null
    var card: bilibili.web.interfaces.v1.Card? = null
    var tags: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Tag>? = null
    var reply: bilibili.web.interfaces.v1.HotReply? = null
    var related: pbandk.ListWithSize.Builder<bilibili.web.interfaces.v1.Arc>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> view = _fieldValue as bilibili.web.interfaces.v1.View
            2 -> card = _fieldValue as bilibili.web.interfaces.v1.Card
            3 -> tags = (tags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Tag> }
            4 -> reply = _fieldValue as bilibili.web.interfaces.v1.HotReply
            5 -> related = (related ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.interfaces.v1.Arc> }
        }
    }

    return ViewDetailReply(view, card, pbandk.ListWithSize.Builder.fixed(tags), reply,
        pbandk.ListWithSize.Builder.fixed(related), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewDetailReq")
public fun ViewDetailReq?.orDefault(): bilibili.web.interfaces.v1.ViewDetailReq = this ?: ViewDetailReq.defaultInstance

private fun ViewDetailReq.protoMergeImpl(plus: pbandk.Message?): ViewDetailReq = (plus as? ViewDetailReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewDetailReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewDetailReq {
    var aid = 0L
    var bvid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
        }
    }

    return ViewDetailReq(aid, bvid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewLabel")
public fun ViewLabel?.orDefault(): bilibili.web.interfaces.v1.ViewLabel = this ?: ViewLabel.defaultInstance

private fun ViewLabel.protoMergeImpl(plus: pbandk.Message?): ViewLabel = (plus as? ViewLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewLabel {
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Long
        }
    }

    return ViewLabel(type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipInfo")
public fun VipInfo?.orDefault(): bilibili.web.interfaces.v1.VipInfo = this ?: VipInfo.defaultInstance

private fun VipInfo.protoMergeImpl(plus: pbandk.Message?): VipInfo = (plus as? VipInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VipInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VipInfo {
    var type = 0
    var status = 0
    var vipPayType = 0
    var themeType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> status = _fieldValue as Int
            3 -> vipPayType = _fieldValue as Int
            4 -> themeType = _fieldValue as Int
        }
    }

    return VipInfo(type, status, vipPayType, themeType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipLabel")
public fun VipLabel?.orDefault(): bilibili.web.interfaces.v1.VipLabel = this ?: VipLabel.defaultInstance

private fun VipLabel.protoMergeImpl(plus: pbandk.Message?): VipLabel = (plus as? VipLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VipLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VipLabel {
    var path = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> path = _fieldValue as String
        }
    }

    return VipLabel(path, unknownFields)
}
