@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.main.community.reply.v1

@pbandk.Export
public sealed class DetailListScene(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.DetailListScene && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DetailListScene.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object REPLY : DetailListScene(0, "REPLY")
    public object MSG_FEED : DetailListScene(1, "MSG_FEED")
    public object NOTIFY : DetailListScene(2, "NOTIFY")
    public class UNRECOGNIZED(value: Int) : DetailListScene(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.DetailListScene> {
        public val values: List<bilibili.main.community.reply.v1.DetailListScene> by lazy { listOf(REPLY, MSG_FEED, NOTIFY) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.DetailListScene = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.DetailListScene = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DetailListScene with name: $name")
    }
}

@pbandk.Export
public sealed class Mode(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.Mode && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Mode.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : Mode(0, "DEFAULT")
    public object UNSPECIFIED : Mode(1, "UNSPECIFIED")
    public object MAIN_LIST_TIME : Mode(2, "MAIN_LIST_TIME")
    public object MAIN_LIST_HOT : Mode(3, "MAIN_LIST_HOT")
    public class UNRECOGNIZED(value: Int) : Mode(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.Mode> {
        public val values: List<bilibili.main.community.reply.v1.Mode> by lazy { listOf(DEFAULT, UNSPECIFIED, MAIN_LIST_TIME, MAIN_LIST_HOT) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.Mode = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.Mode = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Mode with name: $name")
    }
}

@pbandk.Export
public sealed class SearchItemType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.SearchItemType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SearchItemType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT_ITEM_TYPE : SearchItemType(0, "DEFAULT_ITEM_TYPE")
    public object GOODS : SearchItemType(1, "GOODS")
    public object VIDEO : SearchItemType(2, "VIDEO")
    public object ARTICLE : SearchItemType(3, "ARTICLE")
    public class UNRECOGNIZED(value: Int) : SearchItemType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.SearchItemType> {
        public val values: List<bilibili.main.community.reply.v1.SearchItemType> by lazy { listOf(DEFAULT_ITEM_TYPE, GOODS, VIDEO, ARTICLE) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.SearchItemType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.SearchItemType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SearchItemType with name: $name")
    }
}

@pbandk.Export
public sealed class SearchItemVideoSubType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.SearchItemVideoSubType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SearchItemVideoSubType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UGC : SearchItemVideoSubType(0, "UGC")
    public object PGC : SearchItemVideoSubType(1, "PGC")
    public class UNRECOGNIZED(value: Int) : SearchItemVideoSubType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.SearchItemVideoSubType> {
        public val values: List<bilibili.main.community.reply.v1.SearchItemVideoSubType> by lazy { listOf(UGC, PGC) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.SearchItemVideoSubType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.SearchItemVideoSubType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SearchItemVideoSubType with name: $name")
    }
}

@pbandk.Export
public sealed class UserCallbackAction(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.UserCallbackAction && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UserCallbackAction.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DISMISS : UserCallbackAction(0, "Dismiss")
    public class UNRECOGNIZED(value: Int) : UserCallbackAction(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.UserCallbackAction> {
        public val values: List<bilibili.main.community.reply.v1.UserCallbackAction> by lazy { listOf(DISMISS) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.UserCallbackAction = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.UserCallbackAction = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserCallbackAction with name: $name")
    }
}

@pbandk.Export
public sealed class UserCallbackScene(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.UserCallbackScene && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UserCallbackScene.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INSERT : UserCallbackScene(0, "Insert")
    public class UNRECOGNIZED(value: Int) : UserCallbackScene(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.UserCallbackScene> {
        public val values: List<bilibili.main.community.reply.v1.UserCallbackScene> by lazy { listOf(INSERT) }
        override fun fromValue(value: Int): bilibili.main.community.reply.v1.UserCallbackScene = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.main.community.reply.v1.UserCallbackScene = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserCallbackScene with name: $name")
    }
}

@pbandk.Export
public data class Activity(
    val activityId: Long = 0L,
    val activityState: Long = 0L,
    val activityPlaceholder: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Activity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Activity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Activity> {
        public val defaultInstance: bilibili.main.community.reply.v1.Activity by lazy { bilibili.main.community.reply.v1.Activity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Activity = bilibili.main.community.reply.v1.Activity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Activity> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Activity",
            messageClass = bilibili.main.community.reply.v1.Activity::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.main.community.reply.v1.Activity::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityState",
                        value = bilibili.main.community.reply.v1.Activity::activityState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_placeholder",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityPlaceholder",
                        value = bilibili.main.community.reply.v1.Activity::activityPlaceholder
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ArticleSearchItem(
    val title: String = "",
    val upNickname: String = "",
    val covers: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ArticleSearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ArticleSearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ArticleSearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.ArticleSearchItem by lazy { bilibili.main.community.reply.v1.ArticleSearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ArticleSearchItem = bilibili.main.community.reply.v1.ArticleSearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ArticleSearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ArticleSearchItem",
            messageClass = bilibili.main.community.reply.v1.ArticleSearchItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.ArticleSearchItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_nickname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upNickname",
                        value = bilibili.main.community.reply.v1.ArticleSearchItem::upNickname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "covers",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "covers",
                        value = bilibili.main.community.reply.v1.ArticleSearchItem::covers
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtGroup(
    val groupType: Int = 0,
    val groupName: String = "",
    val items: List<bilibili.main.community.reply.v1.AtItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.AtGroup = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtGroup> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.AtGroup> {
        public val defaultInstance: bilibili.main.community.reply.v1.AtGroup by lazy { bilibili.main.community.reply.v1.AtGroup() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.AtGroup = bilibili.main.community.reply.v1.AtGroup.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtGroup> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.AtGroup",
            messageClass = bilibili.main.community.reply.v1.AtGroup::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "groupType",
                        value = bilibili.main.community.reply.v1.AtGroup::groupType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupName",
                        value = bilibili.main.community.reply.v1.AtGroup::groupName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.AtItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.AtItem.Companion)),
                        jsonName = "items",
                        value = bilibili.main.community.reply.v1.AtGroup::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtItem(
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val fans: Int = 0,
    val officialVerifyType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.AtItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.AtItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.AtItem by lazy { bilibili.main.community.reply.v1.AtItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.AtItem = bilibili.main.community.reply.v1.AtItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.AtItem",
            messageClass = bilibili.main.community.reply.v1.AtItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.main.community.reply.v1.AtItem::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.main.community.reply.v1.AtItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.main.community.reply.v1.AtItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.main.community.reply.v1.AtItem::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialVerifyType",
                        value = bilibili.main.community.reply.v1.AtItem::officialVerifyType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtSearchReply(
    val groups: List<bilibili.main.community.reply.v1.AtGroup> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.AtSearchReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtSearchReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.AtSearchReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.AtSearchReply by lazy { bilibili.main.community.reply.v1.AtSearchReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.AtSearchReply = bilibili.main.community.reply.v1.AtSearchReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtSearchReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.AtSearchReply",
            messageClass = bilibili.main.community.reply.v1.AtSearchReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "groups",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.AtGroup>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.AtGroup.Companion)),
                        jsonName = "groups",
                        value = bilibili.main.community.reply.v1.AtSearchReply::groups
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtSearchReq(
    val mid: Long = 0L,
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.AtSearchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtSearchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.AtSearchReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.AtSearchReq by lazy { bilibili.main.community.reply.v1.AtSearchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.AtSearchReq = bilibili.main.community.reply.v1.AtSearchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.AtSearchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.AtSearchReq",
            messageClass = bilibili.main.community.reply.v1.AtSearchReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.main.community.reply.v1.AtSearchReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.main.community.reply.v1.AtSearchReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CM(
    val sourceContent: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.CM = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CM> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.CM> {
        public val defaultInstance: bilibili.main.community.reply.v1.CM by lazy { bilibili.main.community.reply.v1.CM() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.CM = bilibili.main.community.reply.v1.CM.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CM> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.CM",
            messageClass = bilibili.main.community.reply.v1.CM::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "sourceContent",
                        value = bilibili.main.community.reply.v1.CM::sourceContent
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Content(
    val message: String = "",
    val menber: Map<String, bilibili.main.community.reply.v1.Member?> = emptyMap(),
    val emote: Map<String, bilibili.main.community.reply.v1.Emote?> = emptyMap(),
    val topic: Map<String, bilibili.main.community.reply.v1.Topic?> = emptyMap(),
    val url: Map<String, bilibili.main.community.reply.v1.Url?> = emptyMap(),
    val vote: bilibili.main.community.reply.v1.Vote? = null,
    val atNameToMid: Map<String, Long> = emptyMap(),
    val richText: bilibili.main.community.reply.v1.RichText? = null,
    val pictures: List<bilibili.main.community.reply.v1.Picture> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content> {
        public val defaultInstance: bilibili.main.community.reply.v1.Content by lazy { bilibili.main.community.reply.v1.Content() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content = bilibili.main.community.reply.v1.Content.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Content",
            messageClass = bilibili.main.community.reply.v1.Content::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.main.community.reply.v1.Content::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "menber",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.main.community.reply.v1.Member?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion)),
                        jsonName = "menber",
                        value = bilibili.main.community.reply.v1.Content::menber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "emote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.main.community.reply.v1.Emote?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Emote.Companion)),
                        jsonName = "emote",
                        value = bilibili.main.community.reply.v1.Content::emote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.main.community.reply.v1.Topic?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Topic.Companion)),
                        jsonName = "topic",
                        value = bilibili.main.community.reply.v1.Content::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.main.community.reply.v1.Url?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Url.Companion)),
                        jsonName = "url",
                        value = bilibili.main.community.reply.v1.Content::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Vote.Companion),
                        jsonName = "vote",
                        value = bilibili.main.community.reply.v1.Content::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "at_name_to_mid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Map<String, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "atNameToMid",
                        value = bilibili.main.community.reply.v1.Content::atNameToMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rich_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.RichText.Companion),
                        jsonName = "richText",
                        value = bilibili.main.community.reply.v1.Content::richText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pictures",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.Picture>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Picture.Companion)),
                        jsonName = "pictures",
                        value = bilibili.main.community.reply.v1.Content::pictures
                    )
                )
            }
        )
    }

    public data class MenberEntry(
        override val key: String = "",
        override val value: bilibili.main.community.reply.v1.Member? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.main.community.reply.v1.Member?> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content.MenberEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.MenberEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content.MenberEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.Content.MenberEntry by lazy { bilibili.main.community.reply.v1.Content.MenberEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content.MenberEntry = bilibili.main.community.reply.v1.Content.MenberEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.MenberEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Content.MenberEntry",
                messageClass = bilibili.main.community.reply.v1.Content.MenberEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.Content.MenberEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.Content.MenberEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class EmoteEntry(
        override val key: String = "",
        override val value: bilibili.main.community.reply.v1.Emote? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.main.community.reply.v1.Emote?> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content.EmoteEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.EmoteEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content.EmoteEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.Content.EmoteEntry by lazy { bilibili.main.community.reply.v1.Content.EmoteEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content.EmoteEntry = bilibili.main.community.reply.v1.Content.EmoteEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.EmoteEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Content.EmoteEntry",
                messageClass = bilibili.main.community.reply.v1.Content.EmoteEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.Content.EmoteEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Emote.Companion),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.Content.EmoteEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class TopicEntry(
        override val key: String = "",
        override val value: bilibili.main.community.reply.v1.Topic? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.main.community.reply.v1.Topic?> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content.TopicEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.TopicEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content.TopicEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.Content.TopicEntry by lazy { bilibili.main.community.reply.v1.Content.TopicEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content.TopicEntry = bilibili.main.community.reply.v1.Content.TopicEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.TopicEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Content.TopicEntry",
                messageClass = bilibili.main.community.reply.v1.Content.TopicEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.Content.TopicEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Topic.Companion),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.Content.TopicEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class UrlEntry(
        override val key: String = "",
        override val value: bilibili.main.community.reply.v1.Url? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.main.community.reply.v1.Url?> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content.UrlEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.UrlEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content.UrlEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.Content.UrlEntry by lazy { bilibili.main.community.reply.v1.Content.UrlEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content.UrlEntry = bilibili.main.community.reply.v1.Content.UrlEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.UrlEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Content.UrlEntry",
                messageClass = bilibili.main.community.reply.v1.Content.UrlEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.Content.UrlEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Url.Companion),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.Content.UrlEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class AtNameToMidEntry(
        override val key: String = "",
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Content.AtNameToMidEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.AtNameToMidEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Content.AtNameToMidEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.Content.AtNameToMidEntry by lazy { bilibili.main.community.reply.v1.Content.AtNameToMidEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Content.AtNameToMidEntry = bilibili.main.community.reply.v1.Content.AtNameToMidEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Content.AtNameToMidEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Content.AtNameToMidEntry",
                messageClass = bilibili.main.community.reply.v1.Content.AtNameToMidEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.Content.AtNameToMidEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.Content.AtNameToMidEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Picture(
    val imgSrc: String = "",
    val imgWidth: Double = 0.0,
    val imgHeight: Double = 0.0,
    val imgSize: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Picture = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Picture> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Picture> {
        public val defaultInstance: bilibili.main.community.reply.v1.Picture by lazy { bilibili.main.community.reply.v1.Picture() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Picture = bilibili.main.community.reply.v1.Picture.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Picture> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Picture",
            messageClass = bilibili.main.community.reply.v1.Picture::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgSrc",
                        value = bilibili.main.community.reply.v1.Picture::imgSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgWidth",
                        value = bilibili.main.community.reply.v1.Picture::imgWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgHeight",
                        value = bilibili.main.community.reply.v1.Picture::imgHeight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgSize",
                        value = bilibili.main.community.reply.v1.Picture::imgSize
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorReply(
    val next: Long = 0L,
    val prev: Long = 0L,
    val isBegin: Boolean = false,
    val isEnd: Boolean = false,
    val mode: bilibili.main.community.reply.v1.Mode = bilibili.main.community.reply.v1.Mode.fromValue(0),
    val modeText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.CursorReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CursorReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.CursorReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.CursorReply by lazy { bilibili.main.community.reply.v1.CursorReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.CursorReply = bilibili.main.community.reply.v1.CursorReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CursorReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.CursorReply",
            messageClass = bilibili.main.community.reply.v1.CursorReply::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "next",
                        value = bilibili.main.community.reply.v1.CursorReply::next
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prev",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "prev",
                        value = bilibili.main.community.reply.v1.CursorReply::prev
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isBegin",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isBegin",
                        value = bilibili.main.community.reply.v1.CursorReply::isBegin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isEnd",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isEnd",
                        value = bilibili.main.community.reply.v1.CursorReply::isEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.Mode.Companion),
                        jsonName = "mode",
                        value = bilibili.main.community.reply.v1.CursorReply::mode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "modeText",
                        value = bilibili.main.community.reply.v1.CursorReply::modeText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorReq(
    val next: Long = 0L,
    val prev: Long = 0L,
    val mode: bilibili.main.community.reply.v1.Mode = bilibili.main.community.reply.v1.Mode.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.CursorReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CursorReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.CursorReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.CursorReq by lazy { bilibili.main.community.reply.v1.CursorReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.CursorReq = bilibili.main.community.reply.v1.CursorReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.CursorReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.CursorReq",
            messageClass = bilibili.main.community.reply.v1.CursorReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "next",
                        value = bilibili.main.community.reply.v1.CursorReq::next
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prev",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "prev",
                        value = bilibili.main.community.reply.v1.CursorReq::prev
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.Mode.Companion),
                        jsonName = "mode",
                        value = bilibili.main.community.reply.v1.CursorReq::mode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DetailListReply(
    val cursor: bilibili.main.community.reply.v1.CursorReply? = null,
    val subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null,
    val root: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val activity: bilibili.main.community.reply.v1.Activity? = null,
    val likes: bilibili.main.community.reply.v1.LikeInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.DetailListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DetailListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.DetailListReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.DetailListReply by lazy { bilibili.main.community.reply.v1.DetailListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.DetailListReply = bilibili.main.community.reply.v1.DetailListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DetailListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.DetailListReply",
            messageClass = bilibili.main.community.reply.v1.DetailListReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReply.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.DetailListReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subject_control",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SubjectControl.Companion),
                        jsonName = "subjectControl",
                        value = bilibili.main.community.reply.v1.DetailListReply::subjectControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "root",
                        value = bilibili.main.community.reply.v1.DetailListReply::root
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Activity.Companion),
                        jsonName = "activity",
                        value = bilibili.main.community.reply.v1.DetailListReply::activity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "likes",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.LikeInfo.Companion),
                        jsonName = "likes",
                        value = bilibili.main.community.reply.v1.DetailListReply::likes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DetailListReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    val root: Long = 0L,
    val rpid: Long = 0L,
    val cursor: bilibili.main.community.reply.v1.CursorReq? = null,
    val scene: bilibili.main.community.reply.v1.DetailListScene = bilibili.main.community.reply.v1.DetailListScene.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.DetailListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DetailListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.DetailListReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.DetailListReq by lazy { bilibili.main.community.reply.v1.DetailListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.DetailListReq = bilibili.main.community.reply.v1.DetailListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DetailListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.DetailListReq",
            messageClass = bilibili.main.community.reply.v1.DetailListReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.DetailListReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.DetailListReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "root",
                        value = bilibili.main.community.reply.v1.DetailListReq::root
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.main.community.reply.v1.DetailListReq::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReq.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.DetailListReq::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.DetailListScene.Companion),
                        jsonName = "scene",
                        value = bilibili.main.community.reply.v1.DetailListReq::scene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DialogListReply(
    val cursor: bilibili.main.community.reply.v1.CursorReply? = null,
    val subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null,
    val replies: List<bilibili.main.community.reply.v1.ReplyInfo> = emptyList(),
    val activity: bilibili.main.community.reply.v1.Activity? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.DialogListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DialogListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.DialogListReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.DialogListReply by lazy { bilibili.main.community.reply.v1.DialogListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.DialogListReply = bilibili.main.community.reply.v1.DialogListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DialogListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.DialogListReply",
            messageClass = bilibili.main.community.reply.v1.DialogListReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReply.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.DialogListReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subject_control",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SubjectControl.Companion),
                        jsonName = "subjectControl",
                        value = bilibili.main.community.reply.v1.DialogListReply::subjectControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion)),
                        jsonName = "replies",
                        value = bilibili.main.community.reply.v1.DialogListReply::replies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Activity.Companion),
                        jsonName = "activity",
                        value = bilibili.main.community.reply.v1.DialogListReply::activity
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DialogListReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    val root: Long = 0L,
    val rpid: Long = 0L,
    val cursor: bilibili.main.community.reply.v1.CursorReq? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.DialogListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DialogListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.DialogListReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.DialogListReq by lazy { bilibili.main.community.reply.v1.DialogListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.DialogListReq = bilibili.main.community.reply.v1.DialogListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.DialogListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.DialogListReq",
            messageClass = bilibili.main.community.reply.v1.DialogListReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.DialogListReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.DialogListReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "root",
                        value = bilibili.main.community.reply.v1.DialogListReq::root
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.main.community.reply.v1.DialogListReq::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReq.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.DialogListReq::cursor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Effects(
    val preloading: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Effects = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Effects> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Effects> {
        public val defaultInstance: bilibili.main.community.reply.v1.Effects by lazy { bilibili.main.community.reply.v1.Effects() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Effects = bilibili.main.community.reply.v1.Effects.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Effects> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Effects",
            messageClass = bilibili.main.community.reply.v1.Effects::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "preloading",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "preloading",
                        value = bilibili.main.community.reply.v1.Effects::preloading
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Emote(
    val size: Long = 0L,
    val url: String = "",
    val jumpUrl: String = "",
    val jumpTitle: String = "",
    val id: Long = 0L,
    val packageId: Long = 0L,
    val gifUrl: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Emote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Emote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Emote> {
        public val defaultInstance: bilibili.main.community.reply.v1.Emote by lazy { bilibili.main.community.reply.v1.Emote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Emote = bilibili.main.community.reply.v1.Emote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Emote> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Emote",
            messageClass = bilibili.main.community.reply.v1.Emote::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "size",
                        value = bilibili.main.community.reply.v1.Emote::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.main.community.reply.v1.Emote::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.main.community.reply.v1.Emote::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpTitle",
                        value = bilibili.main.community.reply.v1.Emote::jumpTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.Emote::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "package_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "packageId",
                        value = bilibili.main.community.reply.v1.Emote::packageId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gif_url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "gifUrl",
                        value = bilibili.main.community.reply.v1.Emote::gifUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.main.community.reply.v1.Emote::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GoodsSearchItem(
    val id: Long = 0L,
    val name: String = "",
    val price: String = "",
    val income: String = "",
    val img: String = "",
    val label: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.GoodsSearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.GoodsSearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.GoodsSearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.GoodsSearchItem by lazy { bilibili.main.community.reply.v1.GoodsSearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.GoodsSearchItem = bilibili.main.community.reply.v1.GoodsSearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.GoodsSearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.GoodsSearchItem",
            messageClass = bilibili.main.community.reply.v1.GoodsSearchItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "price",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "income",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "income",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::income
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.main.community.reply.v1.GoodsSearchItem::label
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeInfo(
    val items: List<bilibili.main.community.reply.v1.LikeInfo.Item> = emptyList(),
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.LikeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.LikeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.LikeInfo> {
        public val defaultInstance: bilibili.main.community.reply.v1.LikeInfo by lazy { bilibili.main.community.reply.v1.LikeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.LikeInfo = bilibili.main.community.reply.v1.LikeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.LikeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.LikeInfo",
            messageClass = bilibili.main.community.reply.v1.LikeInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.LikeInfo.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.LikeInfo.Item.Companion)),
                        jsonName = "items",
                        value = bilibili.main.community.reply.v1.LikeInfo::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.LikeInfo::title
                    )
                )
            }
        )
    }

    public data class Item(
        val member: bilibili.main.community.reply.v1.Member? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.LikeInfo.Item = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.LikeInfo.Item> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.LikeInfo.Item> {
            public val defaultInstance: bilibili.main.community.reply.v1.LikeInfo.Item by lazy { bilibili.main.community.reply.v1.LikeInfo.Item() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.LikeInfo.Item = bilibili.main.community.reply.v1.LikeInfo.Item.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.LikeInfo.Item> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.LikeInfo.Item",
                messageClass = bilibili.main.community.reply.v1.LikeInfo.Item::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "member",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion),
                            jsonName = "member",
                            value = bilibili.main.community.reply.v1.LikeInfo.Item::member
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Lottery(
    val lotteryId: Long = 0L,
    val lotteryStatus: Long = 0L,
    val lotteryMid: Long = 0L,
    val lotteryTime: Long = 0L,
    val oid: Long = 0L,
    val type: Long = 0L,
    val ctime: Long = 0L,
    val content: bilibili.main.community.reply.v1.Content? = null,
    val member: bilibili.main.community.reply.v1.Member? = null,
    val replyControl: bilibili.main.community.reply.v1.ReplyControl? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Lottery = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Lottery> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Lottery> {
        public val defaultInstance: bilibili.main.community.reply.v1.Lottery by lazy { bilibili.main.community.reply.v1.Lottery() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Lottery = bilibili.main.community.reply.v1.Lottery.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Lottery> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Lottery",
            messageClass = bilibili.main.community.reply.v1.Lottery::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lotteryId",
                        value = bilibili.main.community.reply.v1.Lottery::lotteryId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery_status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lotteryStatus",
                        value = bilibili.main.community.reply.v1.Lottery::lotteryStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lotteryMid",
                        value = bilibili.main.community.reply.v1.Lottery::lotteryMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery_time",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lotteryTime",
                        value = bilibili.main.community.reply.v1.Lottery::lotteryTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.Lottery::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.Lottery::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.main.community.reply.v1.Lottery::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Content.Companion),
                        jsonName = "content",
                        value = bilibili.main.community.reply.v1.Lottery::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion),
                        jsonName = "member",
                        value = bilibili.main.community.reply.v1.Lottery::member
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_control",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyControl.Companion),
                        jsonName = "replyControl",
                        value = bilibili.main.community.reply.v1.Lottery::replyControl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MainListReply(
    val cursor: bilibili.main.community.reply.v1.CursorReply? = null,
    val replies: List<bilibili.main.community.reply.v1.ReplyInfo> = emptyList(),
    val subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null,
    val upTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val adminTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val voteTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val notice: bilibili.main.community.reply.v1.Notice? = null,
    val lottery: bilibili.main.community.reply.v1.Lottery? = null,
    val activity: bilibili.main.community.reply.v1.Activity? = null,
    val upSelection: bilibili.main.community.reply.v1.UpSelection? = null,
    val cm: bilibili.main.community.reply.v1.CM? = null,
    val effects: bilibili.main.community.reply.v1.Effects? = null,
    val operation: bilibili.main.community.reply.v1.Operation? = null,
    val topReplies: List<bilibili.main.community.reply.v1.ReplyInfo> = emptyList(),
    val qoe: bilibili.main.community.reply.v1.QoeInfo? = null,
    val callbacks: Map<String, Int> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MainListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MainListReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.MainListReply by lazy { bilibili.main.community.reply.v1.MainListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MainListReply = bilibili.main.community.reply.v1.MainListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.MainListReply",
            messageClass = bilibili.main.community.reply.v1.MainListReply::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReply.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.MainListReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion)),
                        jsonName = "replies",
                        value = bilibili.main.community.reply.v1.MainListReply::replies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subject_control",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SubjectControl.Companion),
                        jsonName = "subjectControl",
                        value = bilibili.main.community.reply.v1.MainListReply::subjectControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_top",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "upTop",
                        value = bilibili.main.community.reply.v1.MainListReply::upTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "admin_top",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "adminTop",
                        value = bilibili.main.community.reply.v1.MainListReply::adminTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_top",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "voteTop",
                        value = bilibili.main.community.reply.v1.MainListReply::voteTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Notice.Companion),
                        jsonName = "notice",
                        value = bilibili.main.community.reply.v1.MainListReply::notice
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Lottery.Companion),
                        jsonName = "lottery",
                        value = bilibili.main.community.reply.v1.MainListReply::lottery
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Activity.Companion),
                        jsonName = "activity",
                        value = bilibili.main.community.reply.v1.MainListReply::activity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_selection",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.UpSelection.Companion),
                        jsonName = "upSelection",
                        value = bilibili.main.community.reply.v1.MainListReply::upSelection
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CM.Companion),
                        jsonName = "cm",
                        value = bilibili.main.community.reply.v1.MainListReply::cm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "effects",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Effects.Companion),
                        jsonName = "effects",
                        value = bilibili.main.community.reply.v1.MainListReply::effects
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operation",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Operation.Companion),
                        jsonName = "operation",
                        value = bilibili.main.community.reply.v1.MainListReply::operation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_replies",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion)),
                        jsonName = "topReplies",
                        value = bilibili.main.community.reply.v1.MainListReply::topReplies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qoe",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.QoeInfo.Companion),
                        jsonName = "qoe",
                        value = bilibili.main.community.reply.v1.MainListReply::qoe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "callbacks",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Map<String, Int>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int32()),
                        jsonName = "callbacks",
                        value = bilibili.main.community.reply.v1.MainListReply::callbacks
                    )
                )
            }
        )
    }

    public data class CallbacksEntry(
        override val key: String = "",
        override val value: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Int> {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MainListReply.CallbacksEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReply.CallbacksEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MainListReply.CallbacksEntry> {
            public val defaultInstance: bilibili.main.community.reply.v1.MainListReply.CallbacksEntry by lazy { bilibili.main.community.reply.v1.MainListReply.CallbacksEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MainListReply.CallbacksEntry = bilibili.main.community.reply.v1.MainListReply.CallbacksEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReply.CallbacksEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MainListReply.CallbacksEntry",
                messageClass = bilibili.main.community.reply.v1.MainListReply.CallbacksEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.main.community.reply.v1.MainListReply.CallbacksEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "value",
                            value = bilibili.main.community.reply.v1.MainListReply.CallbacksEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class MainListReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    val cursor: bilibili.main.community.reply.v1.CursorReq? = null,
    val extra: String = "",
    val adExtra: String = "",
    val rpid: Long = 0L,
    val seekRpid: Long = 0L,
    val filterTagName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MainListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MainListReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.MainListReq by lazy { bilibili.main.community.reply.v1.MainListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MainListReq = bilibili.main.community.reply.v1.MainListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MainListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.MainListReq",
            messageClass = bilibili.main.community.reply.v1.MainListReq::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.MainListReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.MainListReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReq.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.MainListReq::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extra",
                        value = bilibili.main.community.reply.v1.MainListReq::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.main.community.reply.v1.MainListReq::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.main.community.reply.v1.MainListReq::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "seek_rpid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seekRpid",
                        value = bilibili.main.community.reply.v1.MainListReq::seekRpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "filter_tag_name",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "filterTagName",
                        value = bilibili.main.community.reply.v1.MainListReq::filterTagName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Member(
    val mid: Long = 0L,
    val name: String = "",
    val sex: String = "",
    val face: String = "",
    val level: Long = 0L,
    val officialVerifyType: Long = 0L,
    val vipType: Long = 0L,
    val vipStatus: Long = 0L,
    val vipThemeType: Long = 0L,
    val vipLabelPath: String = "",
    val garbPendantImage: String = "",
    val garbCardImage: String = "",
    val garbCardImageWithFocus: String = "",
    val garbCardJumpUrl: String = "",
    val garbCardNumber: String = "",
    val garbCardFanColor: String = "",
    val garbCardIsFan: Boolean = false,
    val fansMedalName: String = "",
    val fansMedalLevel: Long = 0L,
    val fansMedalColor: Long = 0L,
    val vipNicknameColor: String = "",
    val vipAvatarSubscript: Int = 0,
    val vipLabelText: String = "",
    val vipLabelTheme: String = "",
    val fansMedalColorEnd: Long = 0L,
    val fansMedalColorBorder: Long = 0L,
    val fansMedalColorName: Long = 0L,
    val fansMedalColorLevel: Long = 0L,
    val fansGuardLevel: Long = 0L,
    val faceNft: Int = 0,
    val faceNftNew: Int = 0,
    val isSeniorMember: Int = 0,
    val nftInteraction: bilibili.main.community.reply.v1.Member.NftInteraction? = null,
    val fansGuardIcon: String = "",
    val fansHonorIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Member = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Member> {
        public val defaultInstance: bilibili.main.community.reply.v1.Member by lazy { bilibili.main.community.reply.v1.Member() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Member = bilibili.main.community.reply.v1.Member.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Member",
            messageClass = bilibili.main.community.reply.v1.Member::class,
            messageCompanion = this,
            fields = buildList(35) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.main.community.reply.v1.Member::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.main.community.reply.v1.Member::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.main.community.reply.v1.Member::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.main.community.reply.v1.Member::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "level",
                        value = bilibili.main.community.reply.v1.Member::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "officialVerifyType",
                        value = bilibili.main.community.reply.v1.Member::officialVerifyType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "vipType",
                        value = bilibili.main.community.reply.v1.Member::vipType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "vipStatus",
                        value = bilibili.main.community.reply.v1.Member::vipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_theme_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "vipThemeType",
                        value = bilibili.main.community.reply.v1.Member::vipThemeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_label_path",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipLabelPath",
                        value = bilibili.main.community.reply.v1.Member::vipLabelPath
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_pendant_image",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbPendantImage",
                        value = bilibili.main.community.reply.v1.Member::garbPendantImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_image",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbCardImage",
                        value = bilibili.main.community.reply.v1.Member::garbCardImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_image_with_focus",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbCardImageWithFocus",
                        value = bilibili.main.community.reply.v1.Member::garbCardImageWithFocus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_jump_url",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbCardJumpUrl",
                        value = bilibili.main.community.reply.v1.Member::garbCardJumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_number",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbCardNumber",
                        value = bilibili.main.community.reply.v1.Member::garbCardNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_fan_color",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "garbCardFanColor",
                        value = bilibili.main.community.reply.v1.Member::garbCardFanColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb_card_is_fan",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "garbCardIsFan",
                        value = bilibili.main.community.reply.v1.Member::garbCardIsFan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_name",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fansMedalName",
                        value = bilibili.main.community.reply.v1.Member::fansMedalName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_level",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalLevel",
                        value = bilibili.main.community.reply.v1.Member::fansMedalLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_color",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalColor",
                        value = bilibili.main.community.reply.v1.Member::fansMedalColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_nickname_color",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipNicknameColor",
                        value = bilibili.main.community.reply.v1.Member::vipNicknameColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_avatar_subscript",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipAvatarSubscript",
                        value = bilibili.main.community.reply.v1.Member::vipAvatarSubscript
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_label_text",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipLabelText",
                        value = bilibili.main.community.reply.v1.Member::vipLabelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_label_theme",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipLabelTheme",
                        value = bilibili.main.community.reply.v1.Member::vipLabelTheme
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_color_end",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalColorEnd",
                        value = bilibili.main.community.reply.v1.Member::fansMedalColorEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_color_border",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalColorBorder",
                        value = bilibili.main.community.reply.v1.Member::fansMedalColorBorder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_color_name",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalColorName",
                        value = bilibili.main.community.reply.v1.Member::fansMedalColorName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_color_level",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansMedalColorLevel",
                        value = bilibili.main.community.reply.v1.Member::fansMedalColorLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_guard_level",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansGuardLevel",
                        value = bilibili.main.community.reply.v1.Member::fansGuardLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNft",
                        value = bilibili.main.community.reply.v1.Member::faceNft
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.main.community.reply.v1.Member::faceNftNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_senior_member",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isSeniorMember",
                        value = bilibili.main.community.reply.v1.Member::isSeniorMember
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_interaction",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.NftInteraction.Companion),
                        jsonName = "nftInteraction",
                        value = bilibili.main.community.reply.v1.Member::nftInteraction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_guard_icon",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fansGuardIcon",
                        value = bilibili.main.community.reply.v1.Member::fansGuardIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_honor_icon",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fansHonorIcon",
                        value = bilibili.main.community.reply.v1.Member::fansHonorIcon
                    )
                )
            }
        )
    }

    public sealed class RegionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.Member.RegionType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "Member.RegionType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : RegionType(0, "DEFAULT")
        public object MAINLAND : RegionType(1, "MAINLAND")
        public object GAT : RegionType(2, "GAT")
        public class UNRECOGNIZED(value: Int) : RegionType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.Member.RegionType> {
            public val values: List<bilibili.main.community.reply.v1.Member.RegionType> by lazy { listOf(DEFAULT, MAINLAND, GAT) }
            override fun fromValue(value: Int): bilibili.main.community.reply.v1.Member.RegionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.main.community.reply.v1.Member.RegionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RegionType with name: $name")
        }
    }

    public sealed class ShowStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.Member.ShowStatus && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "Member.ShowStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object SHOWDEFAULT : ShowStatus(0, "SHOWDEFAULT")
        public object ZOOMINMAINLAND : ShowStatus(1, "ZOOMINMAINLAND")
        public object RAW : ShowStatus(2, "RAW")
        public class UNRECOGNIZED(value: Int) : ShowStatus(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.Member.ShowStatus> {
            public val values: List<bilibili.main.community.reply.v1.Member.ShowStatus> by lazy { listOf(SHOWDEFAULT, ZOOMINMAINLAND, RAW) }
            override fun fromValue(value: Int): bilibili.main.community.reply.v1.Member.ShowStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.main.community.reply.v1.Member.ShowStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ShowStatus with name: $name")
        }
    }

    public data class Region(
        val type: bilibili.main.community.reply.v1.Member.RegionType = bilibili.main.community.reply.v1.Member.RegionType.fromValue(0),
        val icon: String = "",
        val showStatus: bilibili.main.community.reply.v1.Member.ShowStatus = bilibili.main.community.reply.v1.Member.ShowStatus.fromValue(0),
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Member.Region = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member.Region> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Member.Region> {
            public val defaultInstance: bilibili.main.community.reply.v1.Member.Region by lazy { bilibili.main.community.reply.v1.Member.Region() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Member.Region = bilibili.main.community.reply.v1.Member.Region.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member.Region> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Member.Region",
                messageClass = bilibili.main.community.reply.v1.Member.Region::class,
                messageCompanion = this,
                fields = buildList(3) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "type",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.Member.RegionType.Companion),
                            jsonName = "type",
                            value = bilibili.main.community.reply.v1.Member.Region::type
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "icon",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "icon",
                            value = bilibili.main.community.reply.v1.Member.Region::icon
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "show_status",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.Member.ShowStatus.Companion),
                            jsonName = "showStatus",
                            value = bilibili.main.community.reply.v1.Member.Region::showStatus
                        )
                    )
                }
            )
        }
    }

    public data class NftInteraction(
        val itype: String = "",
        val metadataUrl: String = "",
        val nftId: String = "",
        val region: bilibili.main.community.reply.v1.Member.Region? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Member.NftInteraction = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member.NftInteraction> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Member.NftInteraction> {
            public val defaultInstance: bilibili.main.community.reply.v1.Member.NftInteraction by lazy { bilibili.main.community.reply.v1.Member.NftInteraction() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Member.NftInteraction = bilibili.main.community.reply.v1.Member.NftInteraction.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Member.NftInteraction> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Member.NftInteraction",
                messageClass = bilibili.main.community.reply.v1.Member.NftInteraction::class,
                messageCompanion = this,
                fields = buildList(4) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "itype",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "itype",
                            value = bilibili.main.community.reply.v1.Member.NftInteraction::itype
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "metadata_url",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "metadataUrl",
                            value = bilibili.main.community.reply.v1.Member.NftInteraction::metadataUrl
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "nft_id",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "nftId",
                            value = bilibili.main.community.reply.v1.Member.NftInteraction::nftId
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "region",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Region.Companion),
                            jsonName = "region",
                            value = bilibili.main.community.reply.v1.Member.NftInteraction::region
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class MemberV2(
    val basic: bilibili.main.community.reply.v1.MemberV2.Basic? = null,
    val official: bilibili.main.community.reply.v1.MemberV2.Official? = null,
    val vip: bilibili.main.community.reply.v1.MemberV2.Vip? = null,
    val garb: bilibili.main.community.reply.v1.MemberV2.Garb? = null,
    val medal: bilibili.main.community.reply.v1.MemberV2.Medal? = null,
    val nft: bilibili.main.community.reply.v1.MemberV2.Nft? = null,
    val senior: bilibili.main.community.reply.v1.MemberV2.Senior? = null,
    val contractor: bilibili.main.community.reply.v1.MemberV2.Contractor? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2> {
        public val defaultInstance: bilibili.main.community.reply.v1.MemberV2 by lazy { bilibili.main.community.reply.v1.MemberV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2 = bilibili.main.community.reply.v1.MemberV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.MemberV2",
            messageClass = bilibili.main.community.reply.v1.MemberV2::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "basic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Basic.Companion),
                        jsonName = "basic",
                        value = bilibili.main.community.reply.v1.MemberV2::basic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Official.Companion),
                        jsonName = "official",
                        value = bilibili.main.community.reply.v1.MemberV2::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Vip.Companion),
                        jsonName = "vip",
                        value = bilibili.main.community.reply.v1.MemberV2::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "garb",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Garb.Companion),
                        jsonName = "garb",
                        value = bilibili.main.community.reply.v1.MemberV2::garb
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Medal.Companion),
                        jsonName = "medal",
                        value = bilibili.main.community.reply.v1.MemberV2::medal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Nft.Companion),
                        jsonName = "nft",
                        value = bilibili.main.community.reply.v1.MemberV2::nft
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "senior",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Senior.Companion),
                        jsonName = "senior",
                        value = bilibili.main.community.reply.v1.MemberV2::senior
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "contractor",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Contractor.Companion),
                        jsonName = "contractor",
                        value = bilibili.main.community.reply.v1.MemberV2::contractor
                    )
                )
            }
        )
    }

    public sealed class RegionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.MemberV2.RegionType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "MemberV2.RegionType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : RegionType(0, "DEFAULT")
        public object MAINLAND : RegionType(1, "MAINLAND")
        public object GAT : RegionType(2, "GAT")
        public class UNRECOGNIZED(value: Int) : RegionType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.MemberV2.RegionType> {
            public val values: List<bilibili.main.community.reply.v1.MemberV2.RegionType> by lazy { listOf(DEFAULT, MAINLAND, GAT) }
            override fun fromValue(value: Int): bilibili.main.community.reply.v1.MemberV2.RegionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.main.community.reply.v1.MemberV2.RegionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RegionType with name: $name")
        }
    }

    public sealed class ShowStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.main.community.reply.v1.MemberV2.ShowStatus && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "MemberV2.ShowStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object SHOWDEFAULT : ShowStatus(0, "SHOWDEFAULT")
        public object ZOOMINMAINLAND : ShowStatus(1, "ZOOMINMAINLAND")
        public object RAW : ShowStatus(2, "RAW")
        public class UNRECOGNIZED(value: Int) : ShowStatus(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.main.community.reply.v1.MemberV2.ShowStatus> {
            public val values: List<bilibili.main.community.reply.v1.MemberV2.ShowStatus> by lazy { listOf(SHOWDEFAULT, ZOOMINMAINLAND, RAW) }
            override fun fromValue(value: Int): bilibili.main.community.reply.v1.MemberV2.ShowStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.main.community.reply.v1.MemberV2.ShowStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ShowStatus with name: $name")
        }
    }

    public data class Basic(
        val mid: Long = 0L,
        val name: String = "",
        val sex: String = "",
        val face: String = "",
        val level: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Basic = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Basic> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Basic> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Basic by lazy { bilibili.main.community.reply.v1.MemberV2.Basic() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Basic = bilibili.main.community.reply.v1.MemberV2.Basic.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Basic> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Basic",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Basic::class,
                messageCompanion = this,
                fields = buildList(5) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "mid",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "mid",
                            value = bilibili.main.community.reply.v1.MemberV2.Basic::mid
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "name",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "name",
                            value = bilibili.main.community.reply.v1.MemberV2.Basic::name
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "sex",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "sex",
                            value = bilibili.main.community.reply.v1.MemberV2.Basic::sex
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "face",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "face",
                            value = bilibili.main.community.reply.v1.MemberV2.Basic::face
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "level",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "level",
                            value = bilibili.main.community.reply.v1.MemberV2.Basic::level
                        )
                    )
                }
            )
        }
    }

    public data class Official(
        val verifyType: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Official = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Official> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Official> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Official by lazy { bilibili.main.community.reply.v1.MemberV2.Official() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Official = bilibili.main.community.reply.v1.MemberV2.Official.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Official> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Official",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Official::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "verify_type",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "verifyType",
                            value = bilibili.main.community.reply.v1.MemberV2.Official::verifyType
                        )
                    )
                }
            )
        }
    }

    public data class Vip(
        val type: Long = 0L,
        val status: Long = 0L,
        val themeType: Long = 0L,
        val labelPath: String = "",
        val nicknameColor: String = "",
        val avatarSubscript: Int = 0,
        val labelText: String = "",
        val vipLabelTheme: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Vip = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Vip> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Vip> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Vip by lazy { bilibili.main.community.reply.v1.MemberV2.Vip() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Vip = bilibili.main.community.reply.v1.MemberV2.Vip.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Vip> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Vip",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Vip::class,
                messageCompanion = this,
                fields = buildList(8) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "type",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "type",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::type
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "status",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "status",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::status
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "theme_type",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "themeType",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::themeType
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "label_path",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "labelPath",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::labelPath
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "nickname_color",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "nicknameColor",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::nicknameColor
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "avatar_subscript",
                            number = 6,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "avatarSubscript",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::avatarSubscript
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "label_text",
                            number = 7,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "labelText",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::labelText
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "vip_label_theme",
                            number = 8,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "vipLabelTheme",
                            value = bilibili.main.community.reply.v1.MemberV2.Vip::vipLabelTheme
                        )
                    )
                }
            )
        }
    }

    public data class Garb(
        val pendantImage: String = "",
        val cardImage: String = "",
        val cardImageWithFocus: String = "",
        val cardJumpUrl: String = "",
        val cardNumber: String = "",
        val cardFanColor: String = "",
        val cardIsFan: Boolean = false,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Garb = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Garb> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Garb> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Garb by lazy { bilibili.main.community.reply.v1.MemberV2.Garb() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Garb = bilibili.main.community.reply.v1.MemberV2.Garb.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Garb> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Garb",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Garb::class,
                messageCompanion = this,
                fields = buildList(7) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "pendant_image",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "pendantImage",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::pendantImage
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_image",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "cardImage",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardImage
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_image_with_focus",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "cardImageWithFocus",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardImageWithFocus
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_jump_url",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "cardJumpUrl",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardJumpUrl
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_number",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "cardNumber",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardNumber
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_fan_color",
                            number = 6,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "cardFanColor",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardFanColor
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "card_is_fan",
                            number = 7,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "cardIsFan",
                            value = bilibili.main.community.reply.v1.MemberV2.Garb::cardIsFan
                        )
                    )
                }
            )
        }
    }

    public data class Medal(
        val name: String = "",
        val level: Long = 0L,
        val colorStart: Long = 0L,
        val colorEnd: Long = 0L,
        val colorBorder: Long = 0L,
        val colorName: Long = 0L,
        val colorLevel: Long = 0L,
        val guardLevel: Long = 0L,
        val firstIcon: String = "",
        val levelBgColor: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Medal = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Medal> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Medal> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Medal by lazy { bilibili.main.community.reply.v1.MemberV2.Medal() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Medal = bilibili.main.community.reply.v1.MemberV2.Medal.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Medal> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Medal",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Medal::class,
                messageCompanion = this,
                fields = buildList(10) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "name",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "name",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::name
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "level",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "level",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::level
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "color_start",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "colorStart",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::colorStart
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "color_end",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "colorEnd",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::colorEnd
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "color_border",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "colorBorder",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::colorBorder
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "color_name",
                            number = 6,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "colorName",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::colorName
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "color_level",
                            number = 7,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "colorLevel",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::colorLevel
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "guard_level",
                            number = 8,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "guardLevel",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::guardLevel
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "first_icon",
                            number = 9,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "firstIcon",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::firstIcon
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "level_bg_color",
                            number = 11,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "levelBgColor",
                            value = bilibili.main.community.reply.v1.MemberV2.Medal::levelBgColor
                        )
                    )
                }
            )
        }
    }

    public data class Region(
        val type: bilibili.main.community.reply.v1.MemberV2.RegionType = bilibili.main.community.reply.v1.MemberV2.RegionType.fromValue(0),
        val icon: String = "",
        val showStatus: bilibili.main.community.reply.v1.MemberV2.ShowStatus = bilibili.main.community.reply.v1.MemberV2.ShowStatus.fromValue(0),
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Region = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Region> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Region> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Region by lazy { bilibili.main.community.reply.v1.MemberV2.Region() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Region = bilibili.main.community.reply.v1.MemberV2.Region.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Region> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Region",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Region::class,
                messageCompanion = this,
                fields = buildList(3) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "type",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.MemberV2.RegionType.Companion),
                            jsonName = "type",
                            value = bilibili.main.community.reply.v1.MemberV2.Region::type
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "icon",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "icon",
                            value = bilibili.main.community.reply.v1.MemberV2.Region::icon
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "show_status",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.MemberV2.ShowStatus.Companion),
                            jsonName = "showStatus",
                            value = bilibili.main.community.reply.v1.MemberV2.Region::showStatus
                        )
                    )
                }
            )
        }
    }

    public data class Interaction(
        val itype: String = "",
        val metadataUrl: String = "",
        val nftId: String = "",
        val region: bilibili.main.community.reply.v1.MemberV2.Region? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Interaction = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Interaction> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Interaction> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Interaction by lazy { bilibili.main.community.reply.v1.MemberV2.Interaction() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Interaction = bilibili.main.community.reply.v1.MemberV2.Interaction.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Interaction> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Interaction",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Interaction::class,
                messageCompanion = this,
                fields = buildList(4) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "itype",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "itype",
                            value = bilibili.main.community.reply.v1.MemberV2.Interaction::itype
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "metadata_url",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "metadataUrl",
                            value = bilibili.main.community.reply.v1.MemberV2.Interaction::metadataUrl
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "nft_id",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "nftId",
                            value = bilibili.main.community.reply.v1.MemberV2.Interaction::nftId
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "region",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Region.Companion),
                            jsonName = "region",
                            value = bilibili.main.community.reply.v1.MemberV2.Interaction::region
                        )
                    )
                }
            )
        }
    }

    public data class Nft(
        val face: Int = 0,
        val interaction: bilibili.main.community.reply.v1.MemberV2.Interaction? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Nft = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Nft> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Nft> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Nft by lazy { bilibili.main.community.reply.v1.MemberV2.Nft() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Nft = bilibili.main.community.reply.v1.MemberV2.Nft.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Nft> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Nft",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Nft::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "face",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "face",
                            value = bilibili.main.community.reply.v1.MemberV2.Nft::face
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "interaction",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Interaction.Companion),
                            jsonName = "interaction",
                            value = bilibili.main.community.reply.v1.MemberV2.Nft::interaction
                        )
                    )
                }
            )
        }
    }

    public data class Senior(
        val isSeniorMember: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Senior = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Senior> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Senior> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Senior by lazy { bilibili.main.community.reply.v1.MemberV2.Senior() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Senior = bilibili.main.community.reply.v1.MemberV2.Senior.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Senior> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Senior",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Senior::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "is_senior_member",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "isSeniorMember",
                            value = bilibili.main.community.reply.v1.MemberV2.Senior::isSeniorMember
                        )
                    )
                }
            )
        }
    }

    public data class Contractor(
        val isContractor: Boolean = false,
        val contractDesc: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.MemberV2.Contractor = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Contractor> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.MemberV2.Contractor> {
            public val defaultInstance: bilibili.main.community.reply.v1.MemberV2.Contractor by lazy { bilibili.main.community.reply.v1.MemberV2.Contractor() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.MemberV2.Contractor = bilibili.main.community.reply.v1.MemberV2.Contractor.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.MemberV2.Contractor> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.MemberV2.Contractor",
                messageClass = bilibili.main.community.reply.v1.MemberV2.Contractor::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "is_contractor",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "isContractor",
                            value = bilibili.main.community.reply.v1.MemberV2.Contractor::isContractor
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "contract_desc",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "contractDesc",
                            value = bilibili.main.community.reply.v1.MemberV2.Contractor::contractDesc
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Notice(
    val id: Long = 0L,
    val content: String = "",
    val link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Notice = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Notice> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Notice> {
        public val defaultInstance: bilibili.main.community.reply.v1.Notice by lazy { bilibili.main.community.reply.v1.Notice() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Notice = bilibili.main.community.reply.v1.Notice.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Notice> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Notice",
            messageClass = bilibili.main.community.reply.v1.Notice::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.Notice::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.main.community.reply.v1.Notice::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.main.community.reply.v1.Notice::link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Operation(
    val type: Int = 0,
    val id: Long = 0L,
    val title: bilibili.main.community.reply.v1.OperationTitle? = null,
    val subtitle: bilibili.main.community.reply.v1.OperationTitle? = null,
    val link: String = "",
    val reportExtra: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Operation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Operation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Operation> {
        public val defaultInstance: bilibili.main.community.reply.v1.Operation by lazy { bilibili.main.community.reply.v1.Operation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Operation = bilibili.main.community.reply.v1.Operation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Operation> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Operation",
            messageClass = bilibili.main.community.reply.v1.Operation::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.Operation::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.Operation::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.OperationTitle.Companion),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.Operation::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.OperationTitle.Companion),
                        jsonName = "subtitle",
                        value = bilibili.main.community.reply.v1.Operation::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.main.community.reply.v1.Operation::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_extra",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reportExtra",
                        value = bilibili.main.community.reply.v1.Operation::reportExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.main.community.reply.v1.Operation::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationTitle(
    val content: String = "",
    val isHighlight: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.OperationTitle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.OperationTitle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.OperationTitle> {
        public val defaultInstance: bilibili.main.community.reply.v1.OperationTitle by lazy { bilibili.main.community.reply.v1.OperationTitle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.OperationTitle = bilibili.main.community.reply.v1.OperationTitle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.OperationTitle> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.OperationTitle",
            messageClass = bilibili.main.community.reply.v1.OperationTitle::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.main.community.reply.v1.OperationTitle::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_highlight",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isHighlight",
                        value = bilibili.main.community.reply.v1.OperationTitle::isHighlight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PGCVideoSearchItem(
    val title: String = "",
    val category: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.PGCVideoSearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PGCVideoSearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.PGCVideoSearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.PGCVideoSearchItem by lazy { bilibili.main.community.reply.v1.PGCVideoSearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.PGCVideoSearchItem = bilibili.main.community.reply.v1.PGCVideoSearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PGCVideoSearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.PGCVideoSearchItem",
            messageClass = bilibili.main.community.reply.v1.PGCVideoSearchItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.PGCVideoSearchItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "category",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "category",
                        value = bilibili.main.community.reply.v1.PGCVideoSearchItem::category
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.main.community.reply.v1.PGCVideoSearchItem::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PreviewListReply(
    val cursor: bilibili.main.community.reply.v1.CursorReply? = null,
    val replies: List<bilibili.main.community.reply.v1.ReplyInfo> = emptyList(),
    val subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null,
    val upTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val adminTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    val voteTop: bilibili.main.community.reply.v1.ReplyInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.PreviewListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PreviewListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.PreviewListReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.PreviewListReply by lazy { bilibili.main.community.reply.v1.PreviewListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.PreviewListReply = bilibili.main.community.reply.v1.PreviewListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PreviewListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.PreviewListReply",
            messageClass = bilibili.main.community.reply.v1.PreviewListReply::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReply.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.PreviewListReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion)),
                        jsonName = "replies",
                        value = bilibili.main.community.reply.v1.PreviewListReply::replies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subject_control",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SubjectControl.Companion),
                        jsonName = "subjectControl",
                        value = bilibili.main.community.reply.v1.PreviewListReply::subjectControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upTop",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "upTop",
                        value = bilibili.main.community.reply.v1.PreviewListReply::upTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "admin_top",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "adminTop",
                        value = bilibili.main.community.reply.v1.PreviewListReply::adminTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_top",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "voteTop",
                        value = bilibili.main.community.reply.v1.PreviewListReply::voteTop
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PreviewListReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    val cursor: bilibili.main.community.reply.v1.CursorReq? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.PreviewListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PreviewListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.PreviewListReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.PreviewListReq by lazy { bilibili.main.community.reply.v1.PreviewListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.PreviewListReq = bilibili.main.community.reply.v1.PreviewListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.PreviewListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.PreviewListReq",
            messageClass = bilibili.main.community.reply.v1.PreviewListReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.PreviewListReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.PreviewListReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.CursorReq.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.PreviewListReq::cursor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class QoeInfo(
    val id: Long = 0L,
    val type: Int = 0,
    val style: Int = 0,
    val title: String = "",
    val feedbackTitle: String = "",
    val scoreItems: List<bilibili.main.community.reply.v1.QoeScoreItem> = emptyList(),
    val displayRank: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.QoeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.QoeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.QoeInfo> {
        public val defaultInstance: bilibili.main.community.reply.v1.QoeInfo by lazy { bilibili.main.community.reply.v1.QoeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.QoeInfo = bilibili.main.community.reply.v1.QoeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.QoeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.QoeInfo",
            messageClass = bilibili.main.community.reply.v1.QoeInfo::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.QoeInfo::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.QoeInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "style",
                        value = bilibili.main.community.reply.v1.QoeInfo::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.QoeInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedback_title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "feedbackTitle",
                        value = bilibili.main.community.reply.v1.QoeInfo::feedbackTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score_items",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.QoeScoreItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.QoeScoreItem.Companion)),
                        jsonName = "scoreItems",
                        value = bilibili.main.community.reply.v1.QoeInfo::scoreItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_rank",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "displayRank",
                        value = bilibili.main.community.reply.v1.QoeInfo::displayRank
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class QoeScoreItem(
    val title: String = "",
    val url: String = "",
    val score: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.QoeScoreItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.QoeScoreItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.QoeScoreItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.QoeScoreItem by lazy { bilibili.main.community.reply.v1.QoeScoreItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.QoeScoreItem = bilibili.main.community.reply.v1.QoeScoreItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.QoeScoreItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.QoeScoreItem",
            messageClass = bilibili.main.community.reply.v1.QoeScoreItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.QoeScoreItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.main.community.reply.v1.QoeScoreItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "score",
                        value = bilibili.main.community.reply.v1.QoeScoreItem::score
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyCardLabel(
    val textContent: String = "",
    val textColorDay: String = "",
    val textColorNight: String = "",
    val labelColorDay: String = "",
    val labelColorNight: String = "",
    val image: String = "",
    val type: Int = 0,
    val background: String = "",
    val backgroundWidth: Double = 0.0,
    val backgroundHeight: Double = 0.0,
    val jumpUrl: String = "",
    val effect: Long = 0L,
    val effectStartTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyCardLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyCardLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyCardLabel> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyCardLabel by lazy { bilibili.main.community.reply.v1.ReplyCardLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyCardLabel = bilibili.main.community.reply.v1.ReplyCardLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyCardLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyCardLabel",
            messageClass = bilibili.main.community.reply.v1.ReplyCardLabel::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textContent",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::textContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_day",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorDay",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::textColorDay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_color_day",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelColorDay",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::labelColorDay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelColorNight",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::labelColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "background",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::background
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_width",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "backgroundWidth",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::backgroundWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_height",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "backgroundHeight",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::backgroundHeight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "effect",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "effect",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::effect
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "effect_start_time",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "effectStartTime",
                        value = bilibili.main.community.reply.v1.ReplyCardLabel::effectStartTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyControl(
    val action: Long = 0L,
    val upLike: Boolean = false,
    val upReply: Boolean = false,
    val showFollowBtn: Boolean = false,
    val isAssist: Boolean = false,
    val labelText: String = "",
    val following: Boolean = false,
    val followed: Boolean = false,
    val blocked: Boolean = false,
    val hasFoldedReply: Boolean = false,
    val isFoldedReply: Boolean = false,
    val isUpTop: Boolean = false,
    val isAdminTop: Boolean = false,
    val isVoteTop: Boolean = false,
    val maxLine: Long = 0L,
    val invisible: Boolean = false,
    val isContractor: Boolean = false,
    val isNote: Boolean = false,
    val cardLabels: List<bilibili.main.community.reply.v1.ReplyCardLabel> = emptyList(),
    val subReplyEntryText: String = "",
    val subReplyTitleText: String = "",
    val contractDesc: String = "",
    val timeDesc: String = "",
    val bizScene: String = "",
    val location: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyControl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyControl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyControl> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyControl by lazy { bilibili.main.community.reply.v1.ReplyControl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyControl = bilibili.main.community.reply.v1.ReplyControl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyControl> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyControl",
            messageClass = bilibili.main.community.reply.v1.ReplyControl::class,
            messageCompanion = this,
            fields = buildList(25) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "action",
                        value = bilibili.main.community.reply.v1.ReplyControl::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_like",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upLike",
                        value = bilibili.main.community.reply.v1.ReplyControl::upLike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_reply",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upReply",
                        value = bilibili.main.community.reply.v1.ReplyControl::upReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_follow_btn",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showFollowBtn",
                        value = bilibili.main.community.reply.v1.ReplyControl::showFollowBtn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_assist",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAssist",
                        value = bilibili.main.community.reply.v1.ReplyControl::isAssist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelText",
                        value = bilibili.main.community.reply.v1.ReplyControl::labelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "following",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "following",
                        value = bilibili.main.community.reply.v1.ReplyControl::following
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "followed",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "followed",
                        value = bilibili.main.community.reply.v1.ReplyControl::followed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blocked",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blocked",
                        value = bilibili.main.community.reply.v1.ReplyControl::blocked
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_folded_reply",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasFoldedReply",
                        value = bilibili.main.community.reply.v1.ReplyControl::hasFoldedReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_folded_reply",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFoldedReply",
                        value = bilibili.main.community.reply.v1.ReplyControl::isFoldedReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_up_top",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isUpTop",
                        value = bilibili.main.community.reply.v1.ReplyControl::isUpTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_admin_top",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAdminTop",
                        value = bilibili.main.community.reply.v1.ReplyControl::isAdminTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_vote_top",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isVoteTop",
                        value = bilibili.main.community.reply.v1.ReplyControl::isVoteTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_line",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "maxLine",
                        value = bilibili.main.community.reply.v1.ReplyControl::maxLine
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "invisible",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "invisible",
                        value = bilibili.main.community.reply.v1.ReplyControl::invisible
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_contractor",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isContractor",
                        value = bilibili.main.community.reply.v1.ReplyControl::isContractor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_note",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isNote",
                        value = bilibili.main.community.reply.v1.ReplyControl::isNote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_labels",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyCardLabel>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyCardLabel.Companion)),
                        jsonName = "cardLabels",
                        value = bilibili.main.community.reply.v1.ReplyControl::cardLabels
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_reply_entry_text",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subReplyEntryText",
                        value = bilibili.main.community.reply.v1.ReplyControl::subReplyEntryText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_reply_title_text",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subReplyTitleText",
                        value = bilibili.main.community.reply.v1.ReplyControl::subReplyTitleText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "contract_desc",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "contractDesc",
                        value = bilibili.main.community.reply.v1.ReplyControl::contractDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_desc",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "timeDesc",
                        value = bilibili.main.community.reply.v1.ReplyControl::timeDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_scene",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bizScene",
                        value = bilibili.main.community.reply.v1.ReplyControl::bizScene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "location",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "location",
                        value = bilibili.main.community.reply.v1.ReplyControl::location
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyExtra(
    val seasonId: Long = 0L,
    val seasonType: Long = 0L,
    val epId: Long = 0L,
    val isStory: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyExtra = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyExtra> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyExtra> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyExtra by lazy { bilibili.main.community.reply.v1.ReplyExtra() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyExtra = bilibili.main.community.reply.v1.ReplyExtra.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyExtra> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyExtra",
            messageClass = bilibili.main.community.reply.v1.ReplyExtra::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.main.community.reply.v1.ReplyExtra::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonType",
                        value = bilibili.main.community.reply.v1.ReplyExtra::seasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epId",
                        value = bilibili.main.community.reply.v1.ReplyExtra::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_story",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isStory",
                        value = bilibili.main.community.reply.v1.ReplyExtra::isStory
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyInfo(
    val replies: List<bilibili.main.community.reply.v1.ReplyInfo> = emptyList(),
    val id: Long = 0L,
    val oid: Long = 0L,
    val type: Long = 0L,
    val mid: Long = 0L,
    val root: Long = 0L,
    val parent: Long = 0L,
    val dialog: Long = 0L,
    val like: Long = 0L,
    val ctime: Long = 0L,
    val count: Long = 0L,
    val content: bilibili.main.community.reply.v1.Content? = null,
    val member: bilibili.main.community.reply.v1.Member? = null,
    val replyControl: bilibili.main.community.reply.v1.ReplyControl? = null,
    val memberV2: bilibili.main.community.reply.v1.MemberV2? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyInfo> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyInfo by lazy { bilibili.main.community.reply.v1.ReplyInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyInfo = bilibili.main.community.reply.v1.ReplyInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyInfo",
            messageClass = bilibili.main.community.reply.v1.ReplyInfo::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "replies",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion)),
                        jsonName = "replies",
                        value = bilibili.main.community.reply.v1.ReplyInfo::replies
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.ReplyInfo::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.ReplyInfo::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.ReplyInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.main.community.reply.v1.ReplyInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "root",
                        value = bilibili.main.community.reply.v1.ReplyInfo::root
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parent",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "parent",
                        value = bilibili.main.community.reply.v1.ReplyInfo::parent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dialog",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dialog",
                        value = bilibili.main.community.reply.v1.ReplyInfo::dialog
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "like",
                        value = bilibili.main.community.reply.v1.ReplyInfo::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.main.community.reply.v1.ReplyInfo::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.main.community.reply.v1.ReplyInfo::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Content.Companion),
                        jsonName = "content",
                        value = bilibili.main.community.reply.v1.ReplyInfo::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion),
                        jsonName = "member",
                        value = bilibili.main.community.reply.v1.ReplyInfo::member
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_control",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyControl.Companion),
                        jsonName = "replyControl",
                        value = bilibili.main.community.reply.v1.ReplyInfo::replyControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member_v2",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.MemberV2.Companion),
                        jsonName = "memberV2",
                        value = bilibili.main.community.reply.v1.ReplyInfo::memberV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyInfoReply(
    val reply: bilibili.main.community.reply.v1.ReplyInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyInfoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyInfoReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyInfoReply by lazy { bilibili.main.community.reply.v1.ReplyInfoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyInfoReply = bilibili.main.community.reply.v1.ReplyInfoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyInfoReply",
            messageClass = bilibili.main.community.reply.v1.ReplyInfoReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ReplyInfo.Companion),
                        jsonName = "reply",
                        value = bilibili.main.community.reply.v1.ReplyInfoReply::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyInfoReq(
    val rpid: Long = 0L,
    val scene: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ReplyInfoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ReplyInfoReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.ReplyInfoReq by lazy { bilibili.main.community.reply.v1.ReplyInfoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ReplyInfoReq = bilibili.main.community.reply.v1.ReplyInfoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ReplyInfoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ReplyInfoReq",
            messageClass = bilibili.main.community.reply.v1.ReplyInfoReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rpid",
                        value = bilibili.main.community.reply.v1.ReplyInfoReq::rpid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "scene",
                        value = bilibili.main.community.reply.v1.ReplyInfoReq::scene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RichText(
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Note(note: bilibili.main.community.reply.v1.RichTextNote) : Item<bilibili.main.community.reply.v1.RichTextNote>(note)
    }

    val note: bilibili.main.community.reply.v1.RichTextNote?
        get() = (item as? Item.Note)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.RichText = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.RichText> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.RichText> {
        public val defaultInstance: bilibili.main.community.reply.v1.RichText by lazy { bilibili.main.community.reply.v1.RichText() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.RichText = bilibili.main.community.reply.v1.RichText.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.RichText> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.RichText",
            messageClass = bilibili.main.community.reply.v1.RichText::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "note",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.RichTextNote.Companion),
                        oneofMember = true,
                        jsonName = "note",
                        value = bilibili.main.community.reply.v1.RichText::note
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RichTextNote(
    val summary: String = "",
    val images: List<String> = emptyList(),
    val clickUrl: String = "",
    val lastMtimeText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.RichTextNote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.RichTextNote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.RichTextNote> {
        public val defaultInstance: bilibili.main.community.reply.v1.RichTextNote by lazy { bilibili.main.community.reply.v1.RichTextNote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.RichTextNote = bilibili.main.community.reply.v1.RichTextNote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.RichTextNote> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.RichTextNote",
            messageClass = bilibili.main.community.reply.v1.RichTextNote::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "summary",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "summary",
                        value = bilibili.main.community.reply.v1.RichTextNote::summary
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "images",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "images",
                        value = bilibili.main.community.reply.v1.RichTextNote::images
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickUrl",
                        value = bilibili.main.community.reply.v1.RichTextNote::clickUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_mtime_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lastMtimeText",
                        value = bilibili.main.community.reply.v1.RichTextNote::lastMtimeText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItem(
    val url: String = "",
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Goods(goods: bilibili.main.community.reply.v1.GoodsSearchItem) : Item<bilibili.main.community.reply.v1.GoodsSearchItem>(goods)
        public class Video(video: bilibili.main.community.reply.v1.VideoSearchItem) : Item<bilibili.main.community.reply.v1.VideoSearchItem>(video)
        public class Article(article: bilibili.main.community.reply.v1.ArticleSearchItem) : Item<bilibili.main.community.reply.v1.ArticleSearchItem>(article)
    }

    val goods: bilibili.main.community.reply.v1.GoodsSearchItem?
        get() = (item as? Item.Goods)?.value
    val video: bilibili.main.community.reply.v1.VideoSearchItem?
        get() = (item as? Item.Video)?.value
    val article: bilibili.main.community.reply.v1.ArticleSearchItem?
        get() = (item as? Item.Article)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItem by lazy { bilibili.main.community.reply.v1.SearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItem = bilibili.main.community.reply.v1.SearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItem",
            messageClass = bilibili.main.community.reply.v1.SearchItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.main.community.reply.v1.SearchItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.GoodsSearchItem.Companion),
                        oneofMember = true,
                        jsonName = "goods",
                        value = bilibili.main.community.reply.v1.SearchItem::goods
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.VideoSearchItem.Companion),
                        oneofMember = true,
                        jsonName = "video",
                        value = bilibili.main.community.reply.v1.SearchItem::video
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "article",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ArticleSearchItem.Companion),
                        oneofMember = true,
                        jsonName = "article",
                        value = bilibili.main.community.reply.v1.SearchItem::article
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemCursorReply(
    val hasNext: Boolean = false,
    val next: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemCursorReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemCursorReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemCursorReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemCursorReply by lazy { bilibili.main.community.reply.v1.SearchItemCursorReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemCursorReply = bilibili.main.community.reply.v1.SearchItemCursorReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemCursorReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemCursorReply",
            messageClass = bilibili.main.community.reply.v1.SearchItemCursorReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_next",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasNext",
                        value = bilibili.main.community.reply.v1.SearchItemCursorReply::hasNext
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "next",
                        value = bilibili.main.community.reply.v1.SearchItemCursorReply::next
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemCursorReq(
    val next: Long = 0L,
    val itemType: bilibili.main.community.reply.v1.SearchItemType = bilibili.main.community.reply.v1.SearchItemType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemCursorReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemCursorReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemCursorReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemCursorReq by lazy { bilibili.main.community.reply.v1.SearchItemCursorReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemCursorReq = bilibili.main.community.reply.v1.SearchItemCursorReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemCursorReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemCursorReq",
            messageClass = bilibili.main.community.reply.v1.SearchItemCursorReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "next",
                        value = bilibili.main.community.reply.v1.SearchItemCursorReq::next
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.SearchItemType.Companion),
                        jsonName = "itemType",
                        value = bilibili.main.community.reply.v1.SearchItemCursorReq::itemType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemPreHookReply(
    val placeholderText: String = "",
    val backgroundText: String = "",
    val orderedType: List<bilibili.main.community.reply.v1.SearchItemType> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemPreHookReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemPreHookReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemPreHookReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemPreHookReply by lazy { bilibili.main.community.reply.v1.SearchItemPreHookReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemPreHookReply = bilibili.main.community.reply.v1.SearchItemPreHookReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemPreHookReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemPreHookReply",
            messageClass = bilibili.main.community.reply.v1.SearchItemPreHookReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "placeholder_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "placeholderText",
                        value = bilibili.main.community.reply.v1.SearchItemPreHookReply::placeholderText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundText",
                        value = bilibili.main.community.reply.v1.SearchItemPreHookReply::backgroundText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ordered_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.SearchItemType>(valueType = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.SearchItemType.Companion), packed = true),
                        jsonName = "orderedType",
                        value = bilibili.main.community.reply.v1.SearchItemPreHookReply::orderedType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemPreHookReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemPreHookReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemPreHookReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemPreHookReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemPreHookReq by lazy { bilibili.main.community.reply.v1.SearchItemPreHookReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemPreHookReq = bilibili.main.community.reply.v1.SearchItemPreHookReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemPreHookReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemPreHookReq",
            messageClass = bilibili.main.community.reply.v1.SearchItemPreHookReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.SearchItemPreHookReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.SearchItemPreHookReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemReply(
    val cursor: bilibili.main.community.reply.v1.SearchItemCursorReply? = null,
    val items: List<bilibili.main.community.reply.v1.SearchItem> = emptyList(),
    val extra: bilibili.main.community.reply.v1.SearchItemReplyExtraInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemReply by lazy { bilibili.main.community.reply.v1.SearchItemReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemReply = bilibili.main.community.reply.v1.SearchItemReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemReply",
            messageClass = bilibili.main.community.reply.v1.SearchItemReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SearchItemCursorReply.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.SearchItemReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.SearchItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SearchItem.Companion)),
                        jsonName = "items",
                        value = bilibili.main.community.reply.v1.SearchItemReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SearchItemReplyExtraInfo.Companion),
                        jsonName = "extra",
                        value = bilibili.main.community.reply.v1.SearchItemReply::extra
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemReplyExtraInfo(
    val eventId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemReplyExtraInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReplyExtraInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemReplyExtraInfo> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemReplyExtraInfo by lazy { bilibili.main.community.reply.v1.SearchItemReplyExtraInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemReplyExtraInfo = bilibili.main.community.reply.v1.SearchItemReplyExtraInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReplyExtraInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemReplyExtraInfo",
            messageClass = bilibili.main.community.reply.v1.SearchItemReplyExtraInfo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventId",
                        value = bilibili.main.community.reply.v1.SearchItemReplyExtraInfo::eventId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchItemReq(
    val cursor: bilibili.main.community.reply.v1.SearchItemCursorReq? = null,
    val oid: Long = 0L,
    val type: Long = 0L,
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SearchItemReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SearchItemReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.SearchItemReq by lazy { bilibili.main.community.reply.v1.SearchItemReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SearchItemReq = bilibili.main.community.reply.v1.SearchItemReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SearchItemReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SearchItemReq",
            messageClass = bilibili.main.community.reply.v1.SearchItemReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SearchItemCursorReq.Companion),
                        jsonName = "cursor",
                        value = bilibili.main.community.reply.v1.SearchItemReq::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.SearchItemReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.SearchItemReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.main.community.reply.v1.SearchItemReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareRepliesInfoReq(
    val rpids: List<Long> = emptyList(),
    val oid: Long = 0L,
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ShareRepliesInfoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ShareRepliesInfoReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.ShareRepliesInfoReq by lazy { bilibili.main.community.reply.v1.ShareRepliesInfoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ShareRepliesInfoReq = bilibili.main.community.reply.v1.ShareRepliesInfoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ShareRepliesInfoReq",
            messageClass = bilibili.main.community.reply.v1.ShareRepliesInfoReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rpids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "rpids",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoReq::rpids
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareRepliesInfoResp(
    val infos: List<bilibili.main.community.reply.v1.ShareReplyInfo> = emptyList(),
    val fromTitle: String = "",
    val fromUp: String = "",
    val fromPic: String = "",
    val url: String = "",
    val sloganPic: String = "",
    val sloganText: String = "",
    val topic: bilibili.main.community.reply.v1.ShareReplyTopic? = null,
    val extra: bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ShareRepliesInfoResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ShareRepliesInfoResp> {
        public val defaultInstance: bilibili.main.community.reply.v1.ShareRepliesInfoResp by lazy { bilibili.main.community.reply.v1.ShareRepliesInfoResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ShareRepliesInfoResp = bilibili.main.community.reply.v1.ShareRepliesInfoResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ShareRepliesInfoResp",
            messageClass = bilibili.main.community.reply.v1.ShareRepliesInfoResp::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "infos",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.ShareReplyInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ShareReplyInfo.Companion)),
                        jsonName = "infos",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::infos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromTitle",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::fromTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_up",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromUp",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::fromUp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_pic",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromPic",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::fromPic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "slogan_pic",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sloganPic",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::sloganPic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "slogan_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sloganText",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::sloganText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ShareReplyTopic.Companion),
                        jsonName = "topic",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra.Companion),
                        jsonName = "extra",
                        value = bilibili.main.community.reply.v1.ShareRepliesInfoResp::extra
                    )
                )
            }
        )
    }

    public data class ShareExtra(
        val isPgc: Boolean = false,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra> {
            public val defaultInstance: bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra by lazy { bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra = bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra",
                messageClass = bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "is_pgc",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "isPgc",
                            value = bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra::isPgc
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ShareReplyInfo(
    val member: bilibili.main.community.reply.v1.Member? = null,
    val content: bilibili.main.community.reply.v1.Content? = null,
    val title: String = "",
    val subTitle: String = "",
    val achievementText: String = "",
    val labelUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ShareReplyInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareReplyInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ShareReplyInfo> {
        public val defaultInstance: bilibili.main.community.reply.v1.ShareReplyInfo by lazy { bilibili.main.community.reply.v1.ShareReplyInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ShareReplyInfo = bilibili.main.community.reply.v1.ShareReplyInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareReplyInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ShareReplyInfo",
            messageClass = bilibili.main.community.reply.v1.ShareReplyInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Member.Companion),
                        jsonName = "member",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::member
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Content.Companion),
                        jsonName = "content",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "achievement_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "achievementText",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::achievementText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelUrl",
                        value = bilibili.main.community.reply.v1.ShareReplyInfo::labelUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareReplyTopic(
    val topic: bilibili.main.community.reply.v1.Topic? = null,
    val originText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.ShareReplyTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareReplyTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.ShareReplyTopic> {
        public val defaultInstance: bilibili.main.community.reply.v1.ShareReplyTopic by lazy { bilibili.main.community.reply.v1.ShareReplyTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.ShareReplyTopic = bilibili.main.community.reply.v1.ShareReplyTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.ShareReplyTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.ShareReplyTopic",
            messageClass = bilibili.main.community.reply.v1.ShareReplyTopic::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Topic.Companion),
                        jsonName = "topic",
                        value = bilibili.main.community.reply.v1.ShareReplyTopic::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "origin_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "originText",
                        value = bilibili.main.community.reply.v1.ShareReplyTopic::originText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubjectControl(
    val upMid: Long = 0L,
    val isAssist: Boolean = false,
    val readOnly: Boolean = false,
    val hasVoteAccess: Boolean = false,
    val hasLotteryAccess: Boolean = false,
    val hasFoldedReply: Boolean = false,
    val bgText: String = "",
    val upBlocked: Boolean = false,
    val hasActivityAccess: Boolean = false,
    val showTitle: Boolean = false,
    val showUpAction: Boolean = false,
    val switcherType: Long = 0L,
    val inputDisable: Boolean = false,
    val rootText: String = "",
    val childText: String = "",
    val count: Long = 0L,
    val title: String = "",
    val giveupText: String = "",
    val hasNoteAccess: Boolean = false,
    val disableJumpEmote: Boolean = false,
    val emptyBackgroundTextPlain: String = "",
    val emptyBackgroundTextHighlight: String = "",
    val emptyBackgroundUri: String = "",
    val supportFilterTags: List<bilibili.main.community.reply.v1.SubjectControl.FilterTag> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SubjectControl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SubjectControl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SubjectControl> {
        public val defaultInstance: bilibili.main.community.reply.v1.SubjectControl by lazy { bilibili.main.community.reply.v1.SubjectControl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SubjectControl = bilibili.main.community.reply.v1.SubjectControl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SubjectControl> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SubjectControl",
            messageClass = bilibili.main.community.reply.v1.SubjectControl::class,
            messageCompanion = this,
            fields = buildList(24) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.main.community.reply.v1.SubjectControl::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_assist",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAssist",
                        value = bilibili.main.community.reply.v1.SubjectControl::isAssist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_only",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "readOnly",
                        value = bilibili.main.community.reply.v1.SubjectControl::readOnly
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_vote_access",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasVoteAccess",
                        value = bilibili.main.community.reply.v1.SubjectControl::hasVoteAccess
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_lottery_access",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasLotteryAccess",
                        value = bilibili.main.community.reply.v1.SubjectControl::hasLotteryAccess
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_folded_reply",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasFoldedReply",
                        value = bilibili.main.community.reply.v1.SubjectControl::hasFoldedReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgText",
                        value = bilibili.main.community.reply.v1.SubjectControl::bgText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_blocked",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upBlocked",
                        value = bilibili.main.community.reply.v1.SubjectControl::upBlocked
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_activity_access",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasActivityAccess",
                        value = bilibili.main.community.reply.v1.SubjectControl::hasActivityAccess
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_title",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showTitle",
                        value = bilibili.main.community.reply.v1.SubjectControl::showTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_up_action",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showUpAction",
                        value = bilibili.main.community.reply.v1.SubjectControl::showUpAction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switcher_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "switcherType",
                        value = bilibili.main.community.reply.v1.SubjectControl::switcherType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "input_disable",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "inputDisable",
                        value = bilibili.main.community.reply.v1.SubjectControl::inputDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "root_text",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rootText",
                        value = bilibili.main.community.reply.v1.SubjectControl::rootText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "child_text",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "childText",
                        value = bilibili.main.community.reply.v1.SubjectControl::childText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.main.community.reply.v1.SubjectControl::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.SubjectControl::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "giveup_text",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "giveupText",
                        value = bilibili.main.community.reply.v1.SubjectControl::giveupText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_note_access",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasNoteAccess",
                        value = bilibili.main.community.reply.v1.SubjectControl::hasNoteAccess
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_jump_emote",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "disableJumpEmote",
                        value = bilibili.main.community.reply.v1.SubjectControl::disableJumpEmote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "empty_background_text_plain",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "emptyBackgroundTextPlain",
                        value = bilibili.main.community.reply.v1.SubjectControl::emptyBackgroundTextPlain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "empty_background_text_highlight",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "emptyBackgroundTextHighlight",
                        value = bilibili.main.community.reply.v1.SubjectControl::emptyBackgroundTextHighlight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "empty_background_uri",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "emptyBackgroundUri",
                        value = bilibili.main.community.reply.v1.SubjectControl::emptyBackgroundUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "support_filter_tags",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.SubjectControl.FilterTag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.SubjectControl.FilterTag.Companion)),
                        jsonName = "supportFilterTags",
                        value = bilibili.main.community.reply.v1.SubjectControl::supportFilterTags
                    )
                )
            }
        )
    }

    public data class FilterTag(
        val name: String = "",
        val eventId: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SubjectControl.FilterTag = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SubjectControl.FilterTag> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SubjectControl.FilterTag> {
            public val defaultInstance: bilibili.main.community.reply.v1.SubjectControl.FilterTag by lazy { bilibili.main.community.reply.v1.SubjectControl.FilterTag() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SubjectControl.FilterTag = bilibili.main.community.reply.v1.SubjectControl.FilterTag.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SubjectControl.FilterTag> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.SubjectControl.FilterTag",
                messageClass = bilibili.main.community.reply.v1.SubjectControl.FilterTag::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "name",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "name",
                            value = bilibili.main.community.reply.v1.SubjectControl.FilterTag::name
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "event_id",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "eventId",
                            value = bilibili.main.community.reply.v1.SubjectControl.FilterTag::eventId
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class SuggestEmotesReq(
    val oid: Long = 0L,
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SuggestEmotesReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SuggestEmotesReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SuggestEmotesReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.SuggestEmotesReq by lazy { bilibili.main.community.reply.v1.SuggestEmotesReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SuggestEmotesReq = bilibili.main.community.reply.v1.SuggestEmotesReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SuggestEmotesReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SuggestEmotesReq",
            messageClass = bilibili.main.community.reply.v1.SuggestEmotesReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.SuggestEmotesReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.SuggestEmotesReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SuggestEmotesResp(
    val emotes: List<bilibili.main.community.reply.v1.Emote> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.SuggestEmotesResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SuggestEmotesResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.SuggestEmotesResp> {
        public val defaultInstance: bilibili.main.community.reply.v1.SuggestEmotesResp by lazy { bilibili.main.community.reply.v1.SuggestEmotesResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.SuggestEmotesResp = bilibili.main.community.reply.v1.SuggestEmotesResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.SuggestEmotesResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.SuggestEmotesResp",
            messageClass = bilibili.main.community.reply.v1.SuggestEmotesResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "emotes",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.main.community.reply.v1.Emote>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Emote.Companion)),
                        jsonName = "emotes",
                        value = bilibili.main.community.reply.v1.SuggestEmotesResp::emotes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Topic(
    val link: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Topic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Topic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Topic> {
        public val defaultInstance: bilibili.main.community.reply.v1.Topic by lazy { bilibili.main.community.reply.v1.Topic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Topic = bilibili.main.community.reply.v1.Topic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Topic> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Topic",
            messageClass = bilibili.main.community.reply.v1.Topic::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.main.community.reply.v1.Topic::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.Topic::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UGCVideoSearchItem(
    val title: String = "",
    val upNickname: String = "",
    val duration: Long = 0L,
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.UGCVideoSearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UGCVideoSearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.UGCVideoSearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.UGCVideoSearchItem by lazy { bilibili.main.community.reply.v1.UGCVideoSearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.UGCVideoSearchItem = bilibili.main.community.reply.v1.UGCVideoSearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UGCVideoSearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.UGCVideoSearchItem",
            messageClass = bilibili.main.community.reply.v1.UGCVideoSearchItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.UGCVideoSearchItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_nickname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upNickname",
                        value = bilibili.main.community.reply.v1.UGCVideoSearchItem::upNickname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.main.community.reply.v1.UGCVideoSearchItem::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.main.community.reply.v1.UGCVideoSearchItem::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpSelection(
    val pendingCount: Long = 0L,
    val ignoreCount: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.UpSelection = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UpSelection> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.UpSelection> {
        public val defaultInstance: bilibili.main.community.reply.v1.UpSelection by lazy { bilibili.main.community.reply.v1.UpSelection() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.UpSelection = bilibili.main.community.reply.v1.UpSelection.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UpSelection> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.UpSelection",
            messageClass = bilibili.main.community.reply.v1.UpSelection::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pending_count",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pendingCount",
                        value = bilibili.main.community.reply.v1.UpSelection::pendingCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ignore_count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ignoreCount",
                        value = bilibili.main.community.reply.v1.UpSelection::ignoreCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Url(
    val title: String = "",
    val state: Long = 0L,
    val prefixIcon: String = "",
    val appUrlSchema: String = "",
    val appName: String = "",
    val appPackageName: String = "",
    val clickReport: String = "",
    val isHalfScreen: Boolean = false,
    val exposureReport: String = "",
    val extra: bilibili.main.community.reply.v1.Url.Extra? = null,
    val underline: Boolean = false,
    val matchOnce: Boolean = false,
    val pcUrl: String = "",
    val iconPosition: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Url = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Url> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Url> {
        public val defaultInstance: bilibili.main.community.reply.v1.Url by lazy { bilibili.main.community.reply.v1.Url() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Url = bilibili.main.community.reply.v1.Url.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Url> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Url",
            messageClass = bilibili.main.community.reply.v1.Url::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.Url::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.main.community.reply.v1.Url::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prefix_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "prefixIcon",
                        value = bilibili.main.community.reply.v1.Url::prefixIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_url_schema",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "appUrlSchema",
                        value = bilibili.main.community.reply.v1.Url::appUrlSchema
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "appName",
                        value = bilibili.main.community.reply.v1.Url::appName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_package_name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "appPackageName",
                        value = bilibili.main.community.reply.v1.Url::appPackageName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_report",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickReport",
                        value = bilibili.main.community.reply.v1.Url::clickReport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_half_screen",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isHalfScreen",
                        value = bilibili.main.community.reply.v1.Url::isHalfScreen
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_report",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "exposureReport",
                        value = bilibili.main.community.reply.v1.Url::exposureReport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.Url.Extra.Companion),
                        jsonName = "extra",
                        value = bilibili.main.community.reply.v1.Url::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "underline",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "underline",
                        value = bilibili.main.community.reply.v1.Url::underline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_once",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "matchOnce",
                        value = bilibili.main.community.reply.v1.Url::matchOnce
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pc_url",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pcUrl",
                        value = bilibili.main.community.reply.v1.Url::pcUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_position",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "iconPosition",
                        value = bilibili.main.community.reply.v1.Url::iconPosition
                    )
                )
            }
        )
    }

    public data class Extra(
        val goodsItemId: Long = 0L,
        val goodsPrefetchedCache: String = "",
        val goodsShowType: Int = 0,
        val isWordSearch: Boolean = false,
        val goodsCmControl: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Url.Extra = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Url.Extra> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Url.Extra> {
            public val defaultInstance: bilibili.main.community.reply.v1.Url.Extra by lazy { bilibili.main.community.reply.v1.Url.Extra() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Url.Extra = bilibili.main.community.reply.v1.Url.Extra.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Url.Extra> = pbandk.MessageDescriptor(
                fullName = "bilibili.main.community.reply.v1.Url.Extra",
                messageClass = bilibili.main.community.reply.v1.Url.Extra::class,
                messageCompanion = this,
                fields = buildList(5) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "goods_item_id",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "goodsItemId",
                            value = bilibili.main.community.reply.v1.Url.Extra::goodsItemId
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "goods_prefetched_cache",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "goodsPrefetchedCache",
                            value = bilibili.main.community.reply.v1.Url.Extra::goodsPrefetchedCache
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "goods_show_type",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "goodsShowType",
                            value = bilibili.main.community.reply.v1.Url.Extra::goodsShowType
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "is_word_search",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "isWordSearch",
                            value = bilibili.main.community.reply.v1.Url.Extra::isWordSearch
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "goods_cm_control",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "goodsCmControl",
                            value = bilibili.main.community.reply.v1.Url.Extra::goodsCmControl
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class UserCallbackReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.UserCallbackReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UserCallbackReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.UserCallbackReply> {
        public val defaultInstance: bilibili.main.community.reply.v1.UserCallbackReply by lazy { bilibili.main.community.reply.v1.UserCallbackReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.UserCallbackReply = bilibili.main.community.reply.v1.UserCallbackReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UserCallbackReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.UserCallbackReply",
            messageClass = bilibili.main.community.reply.v1.UserCallbackReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class UserCallbackReq(
    val mid: Long = 0L,
    val scene: bilibili.main.community.reply.v1.UserCallbackScene = bilibili.main.community.reply.v1.UserCallbackScene.fromValue(0),
    val action: bilibili.main.community.reply.v1.UserCallbackAction = bilibili.main.community.reply.v1.UserCallbackAction.fromValue(0),
    val oid: Long = 0L,
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.UserCallbackReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UserCallbackReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.UserCallbackReq> {
        public val defaultInstance: bilibili.main.community.reply.v1.UserCallbackReq by lazy { bilibili.main.community.reply.v1.UserCallbackReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.UserCallbackReq = bilibili.main.community.reply.v1.UserCallbackReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.UserCallbackReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.UserCallbackReq",
            messageClass = bilibili.main.community.reply.v1.UserCallbackReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.main.community.reply.v1.UserCallbackReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.UserCallbackScene.Companion),
                        jsonName = "scene",
                        value = bilibili.main.community.reply.v1.UserCallbackReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.UserCallbackAction.Companion),
                        jsonName = "action",
                        value = bilibili.main.community.reply.v1.UserCallbackReq::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.main.community.reply.v1.UserCallbackReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.UserCallbackReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoSearchItem(
    val type: bilibili.main.community.reply.v1.SearchItemVideoSubType = bilibili.main.community.reply.v1.SearchItemVideoSubType.fromValue(0),
    val videoItem: VideoItem<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class VideoItem<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Ugc(ugc: bilibili.main.community.reply.v1.UGCVideoSearchItem) : VideoItem<bilibili.main.community.reply.v1.UGCVideoSearchItem>(ugc)
        public class Pgc(pgc: bilibili.main.community.reply.v1.PGCVideoSearchItem) : VideoItem<bilibili.main.community.reply.v1.PGCVideoSearchItem>(pgc)
    }

    val ugc: bilibili.main.community.reply.v1.UGCVideoSearchItem?
        get() = (videoItem as? VideoItem.Ugc)?.value
    val pgc: bilibili.main.community.reply.v1.PGCVideoSearchItem?
        get() = (videoItem as? VideoItem.Pgc)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.VideoSearchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.VideoSearchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.VideoSearchItem> {
        public val defaultInstance: bilibili.main.community.reply.v1.VideoSearchItem by lazy { bilibili.main.community.reply.v1.VideoSearchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.VideoSearchItem = bilibili.main.community.reply.v1.VideoSearchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.VideoSearchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.VideoSearchItem",
            messageClass = bilibili.main.community.reply.v1.VideoSearchItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.main.community.reply.v1.SearchItemVideoSubType.Companion),
                        jsonName = "type",
                        value = bilibili.main.community.reply.v1.VideoSearchItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.UGCVideoSearchItem.Companion),
                        oneofMember = true,
                        jsonName = "ugc",
                        value = bilibili.main.community.reply.v1.VideoSearchItem::ugc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pgc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.main.community.reply.v1.PGCVideoSearchItem.Companion),
                        oneofMember = true,
                        jsonName = "pgc",
                        value = bilibili.main.community.reply.v1.VideoSearchItem::pgc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Vote(
    val id: Long = 0L,
    val title: String = "",
    val count: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.main.community.reply.v1.Vote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Vote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.main.community.reply.v1.Vote> {
        public val defaultInstance: bilibili.main.community.reply.v1.Vote by lazy { bilibili.main.community.reply.v1.Vote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.main.community.reply.v1.Vote = bilibili.main.community.reply.v1.Vote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.main.community.reply.v1.Vote> = pbandk.MessageDescriptor(
            fullName = "bilibili.main.community.reply.v1.Vote",
            messageClass = bilibili.main.community.reply.v1.Vote::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.main.community.reply.v1.Vote::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.main.community.reply.v1.Vote::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.main.community.reply.v1.Vote::count
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivity")
public fun Activity?.orDefault(): bilibili.main.community.reply.v1.Activity = this ?: Activity.defaultInstance

private fun Activity.protoMergeImpl(plus: pbandk.Message?): Activity = (plus as? Activity)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Activity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Activity {
    var activityId = 0L
    var activityState = 0L
    var activityPlaceholder = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activityId = _fieldValue as Long
            2 -> activityState = _fieldValue as Long
            3 -> activityPlaceholder = _fieldValue as String
        }
    }

    return Activity(activityId, activityState, activityPlaceholder, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArticleSearchItem")
public fun ArticleSearchItem?.orDefault(): bilibili.main.community.reply.v1.ArticleSearchItem = this ?: ArticleSearchItem.defaultInstance

private fun ArticleSearchItem.protoMergeImpl(plus: pbandk.Message?): ArticleSearchItem = (plus as? ArticleSearchItem)?.let {
    it.copy(
        covers = covers + plus.covers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArticleSearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArticleSearchItem {
    var title = ""
    var upNickname = ""
    var covers: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> upNickname = _fieldValue as String
            3 -> covers = (covers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return ArticleSearchItem(title, upNickname, pbandk.ListWithSize.Builder.fixed(covers), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtGroup")
public fun AtGroup?.orDefault(): bilibili.main.community.reply.v1.AtGroup = this ?: AtGroup.defaultInstance

private fun AtGroup.protoMergeImpl(plus: pbandk.Message?): AtGroup = (plus as? AtGroup)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtGroup.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtGroup {
    var groupType = 0
    var groupName = ""
    var items: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.AtItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groupType = _fieldValue as Int
            2 -> groupName = _fieldValue as String
            3 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.AtItem> }
        }
    }

    return AtGroup(groupType, groupName, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtItem")
public fun AtItem?.orDefault(): bilibili.main.community.reply.v1.AtItem = this ?: AtItem.defaultInstance

private fun AtItem.protoMergeImpl(plus: pbandk.Message?): AtItem = (plus as? AtItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtItem {
    var mid = 0L
    var name = ""
    var face = ""
    var fans = 0
    var officialVerifyType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> fans = _fieldValue as Int
            5 -> officialVerifyType = _fieldValue as Int
        }
    }

    return AtItem(mid, name, face, fans,
        officialVerifyType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtSearchReply")
public fun AtSearchReply?.orDefault(): bilibili.main.community.reply.v1.AtSearchReply = this ?: AtSearchReply.defaultInstance

private fun AtSearchReply.protoMergeImpl(plus: pbandk.Message?): AtSearchReply = (plus as? AtSearchReply)?.let {
    it.copy(
        groups = groups + plus.groups,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtSearchReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtSearchReply {
    var groups: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.AtGroup>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groups = (groups ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.AtGroup> }
        }
    }

    return AtSearchReply(pbandk.ListWithSize.Builder.fixed(groups), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtSearchReq")
public fun AtSearchReq?.orDefault(): bilibili.main.community.reply.v1.AtSearchReq = this ?: AtSearchReq.defaultInstance

private fun AtSearchReq.protoMergeImpl(plus: pbandk.Message?): AtSearchReq = (plus as? AtSearchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtSearchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtSearchReq {
    var mid = 0L
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> keyword = _fieldValue as String
        }
    }

    return AtSearchReq(mid, keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCM")
public fun CM?.orDefault(): bilibili.main.community.reply.v1.CM = this ?: CM.defaultInstance

private fun CM.protoMergeImpl(plus: pbandk.Message?): CM = (plus as? CM)?.let {
    it.copy(
        sourceContent = sourceContent?.plus(plus.sourceContent) ?: plus.sourceContent,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CM.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CM {
    var sourceContent: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sourceContent = _fieldValue as com.google.protobuf.Any
        }
    }

    return CM(sourceContent, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContent")
public fun Content?.orDefault(): bilibili.main.community.reply.v1.Content = this ?: Content.defaultInstance

private fun Content.protoMergeImpl(plus: pbandk.Message?): Content = (plus as? Content)?.let {
    it.copy(
        menber = menber + plus.menber,
        emote = emote + plus.emote,
        topic = topic + plus.topic,
        url = url + plus.url,
        vote = vote?.plus(plus.vote) ?: plus.vote,
        atNameToMid = atNameToMid + plus.atNameToMid,
        richText = richText?.plus(plus.richText) ?: plus.richText,
        pictures = pictures + plus.pictures,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content {
    var message = ""
    var menber: pbandk.MessageMap.Builder<String, bilibili.main.community.reply.v1.Member?>? = null
    var emote: pbandk.MessageMap.Builder<String, bilibili.main.community.reply.v1.Emote?>? = null
    var topic: pbandk.MessageMap.Builder<String, bilibili.main.community.reply.v1.Topic?>? = null
    var url: pbandk.MessageMap.Builder<String, bilibili.main.community.reply.v1.Url?>? = null
    var vote: bilibili.main.community.reply.v1.Vote? = null
    var atNameToMid: pbandk.MessageMap.Builder<String, Long>? = null
    var richText: bilibili.main.community.reply.v1.RichText? = null
    var pictures: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.Picture>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
            2 -> menber = (menber ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.main.community.reply.v1.Member?>> }
            3 -> emote = (emote ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.main.community.reply.v1.Emote?>> }
            4 -> topic = (topic ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.main.community.reply.v1.Topic?>> }
            5 -> url = (url ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.main.community.reply.v1.Url?>> }
            6 -> vote = _fieldValue as bilibili.main.community.reply.v1.Vote
            7 -> atNameToMid = (atNameToMid ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Long>> }
            8 -> richText = _fieldValue as bilibili.main.community.reply.v1.RichText
            9 -> pictures = (pictures ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.Picture> }
        }
    }

    return Content(message, pbandk.MessageMap.Builder.fixed(menber), pbandk.MessageMap.Builder.fixed(emote), pbandk.MessageMap.Builder.fixed(topic),
        pbandk.MessageMap.Builder.fixed(url), vote, pbandk.MessageMap.Builder.fixed(atNameToMid), richText,
        pbandk.ListWithSize.Builder.fixed(pictures), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContentMenberEntry")
public fun Content.MenberEntry?.orDefault(): bilibili.main.community.reply.v1.Content.MenberEntry = this ?: Content.MenberEntry.defaultInstance

private fun Content.MenberEntry.protoMergeImpl(plus: pbandk.Message?): Content.MenberEntry = (plus as? Content.MenberEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.MenberEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content.MenberEntry {
    var key = ""
    var value: bilibili.main.community.reply.v1.Member? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.main.community.reply.v1.Member
        }
    }

    return Content.MenberEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContentEmoteEntry")
public fun Content.EmoteEntry?.orDefault(): bilibili.main.community.reply.v1.Content.EmoteEntry = this ?: Content.EmoteEntry.defaultInstance

private fun Content.EmoteEntry.protoMergeImpl(plus: pbandk.Message?): Content.EmoteEntry = (plus as? Content.EmoteEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.EmoteEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content.EmoteEntry {
    var key = ""
    var value: bilibili.main.community.reply.v1.Emote? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.main.community.reply.v1.Emote
        }
    }

    return Content.EmoteEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContentTopicEntry")
public fun Content.TopicEntry?.orDefault(): bilibili.main.community.reply.v1.Content.TopicEntry = this ?: Content.TopicEntry.defaultInstance

private fun Content.TopicEntry.protoMergeImpl(plus: pbandk.Message?): Content.TopicEntry = (plus as? Content.TopicEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.TopicEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content.TopicEntry {
    var key = ""
    var value: bilibili.main.community.reply.v1.Topic? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.main.community.reply.v1.Topic
        }
    }

    return Content.TopicEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContentUrlEntry")
public fun Content.UrlEntry?.orDefault(): bilibili.main.community.reply.v1.Content.UrlEntry = this ?: Content.UrlEntry.defaultInstance

private fun Content.UrlEntry.protoMergeImpl(plus: pbandk.Message?): Content.UrlEntry = (plus as? Content.UrlEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.UrlEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content.UrlEntry {
    var key = ""
    var value: bilibili.main.community.reply.v1.Url? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.main.community.reply.v1.Url
        }
    }

    return Content.UrlEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContentAtNameToMidEntry")
public fun Content.AtNameToMidEntry?.orDefault(): bilibili.main.community.reply.v1.Content.AtNameToMidEntry = this ?: Content.AtNameToMidEntry.defaultInstance

private fun Content.AtNameToMidEntry.protoMergeImpl(plus: pbandk.Message?): Content.AtNameToMidEntry = (plus as? Content.AtNameToMidEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Content.AtNameToMidEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Content.AtNameToMidEntry {
    var key = ""
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Long
        }
    }

    return Content.AtNameToMidEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPicture")
public fun Picture?.orDefault(): bilibili.main.community.reply.v1.Picture = this ?: Picture.defaultInstance

private fun Picture.protoMergeImpl(plus: pbandk.Message?): Picture = (plus as? Picture)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Picture.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Picture {
    var imgSrc = ""
    var imgWidth = 0.0
    var imgHeight = 0.0
    var imgSize = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> imgSrc = _fieldValue as String
            2 -> imgWidth = _fieldValue as Double
            3 -> imgHeight = _fieldValue as Double
            4 -> imgSize = _fieldValue as Double
        }
    }

    return Picture(imgSrc, imgWidth, imgHeight, imgSize, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorReply")
public fun CursorReply?.orDefault(): bilibili.main.community.reply.v1.CursorReply = this ?: CursorReply.defaultInstance

private fun CursorReply.protoMergeImpl(plus: pbandk.Message?): CursorReply = (plus as? CursorReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorReply {
    var next = 0L
    var prev = 0L
    var isBegin = false
    var isEnd = false
    var mode: bilibili.main.community.reply.v1.Mode = bilibili.main.community.reply.v1.Mode.fromValue(0)
    var modeText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> next = _fieldValue as Long
            2 -> prev = _fieldValue as Long
            3 -> isBegin = _fieldValue as Boolean
            4 -> isEnd = _fieldValue as Boolean
            5 -> mode = _fieldValue as bilibili.main.community.reply.v1.Mode
            6 -> modeText = _fieldValue as String
        }
    }

    return CursorReply(next, prev, isBegin, isEnd,
        mode, modeText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorReq")
public fun CursorReq?.orDefault(): bilibili.main.community.reply.v1.CursorReq = this ?: CursorReq.defaultInstance

private fun CursorReq.protoMergeImpl(plus: pbandk.Message?): CursorReq = (plus as? CursorReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorReq {
    var next = 0L
    var prev = 0L
    var mode: bilibili.main.community.reply.v1.Mode = bilibili.main.community.reply.v1.Mode.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> next = _fieldValue as Long
            2 -> prev = _fieldValue as Long
            4 -> mode = _fieldValue as bilibili.main.community.reply.v1.Mode
        }
    }

    return CursorReq(next, prev, mode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDetailListReply")
public fun DetailListReply?.orDefault(): bilibili.main.community.reply.v1.DetailListReply = this ?: DetailListReply.defaultInstance

private fun DetailListReply.protoMergeImpl(plus: pbandk.Message?): DetailListReply = (plus as? DetailListReply)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        subjectControl = subjectControl?.plus(plus.subjectControl) ?: plus.subjectControl,
        root = root?.plus(plus.root) ?: plus.root,
        activity = activity?.plus(plus.activity) ?: plus.activity,
        likes = likes?.plus(plus.likes) ?: plus.likes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DetailListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DetailListReply {
    var cursor: bilibili.main.community.reply.v1.CursorReply? = null
    var subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null
    var root: bilibili.main.community.reply.v1.ReplyInfo? = null
    var activity: bilibili.main.community.reply.v1.Activity? = null
    var likes: bilibili.main.community.reply.v1.LikeInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReply
            2 -> subjectControl = _fieldValue as bilibili.main.community.reply.v1.SubjectControl
            3 -> root = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            4 -> activity = _fieldValue as bilibili.main.community.reply.v1.Activity
            5 -> likes = _fieldValue as bilibili.main.community.reply.v1.LikeInfo
        }
    }

    return DetailListReply(cursor, subjectControl, root, activity,
        likes, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDetailListReq")
public fun DetailListReq?.orDefault(): bilibili.main.community.reply.v1.DetailListReq = this ?: DetailListReq.defaultInstance

private fun DetailListReq.protoMergeImpl(plus: pbandk.Message?): DetailListReq = (plus as? DetailListReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DetailListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DetailListReq {
    var oid = 0L
    var type = 0L
    var root = 0L
    var rpid = 0L
    var cursor: bilibili.main.community.reply.v1.CursorReq? = null
    var scene: bilibili.main.community.reply.v1.DetailListScene = bilibili.main.community.reply.v1.DetailListScene.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
            3 -> root = _fieldValue as Long
            4 -> rpid = _fieldValue as Long
            5 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReq
            6 -> scene = _fieldValue as bilibili.main.community.reply.v1.DetailListScene
        }
    }

    return DetailListReq(oid, type, root, rpid,
        cursor, scene, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDialogListReply")
public fun DialogListReply?.orDefault(): bilibili.main.community.reply.v1.DialogListReply = this ?: DialogListReply.defaultInstance

private fun DialogListReply.protoMergeImpl(plus: pbandk.Message?): DialogListReply = (plus as? DialogListReply)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        subjectControl = subjectControl?.plus(plus.subjectControl) ?: plus.subjectControl,
        replies = replies + plus.replies,
        activity = activity?.plus(plus.activity) ?: plus.activity,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DialogListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DialogListReply {
    var cursor: bilibili.main.community.reply.v1.CursorReply? = null
    var subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null
    var replies: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyInfo>? = null
    var activity: bilibili.main.community.reply.v1.Activity? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReply
            2 -> subjectControl = _fieldValue as bilibili.main.community.reply.v1.SubjectControl
            3 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyInfo> }
            4 -> activity = _fieldValue as bilibili.main.community.reply.v1.Activity
        }
    }

    return DialogListReply(cursor, subjectControl, pbandk.ListWithSize.Builder.fixed(replies), activity, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDialogListReq")
public fun DialogListReq?.orDefault(): bilibili.main.community.reply.v1.DialogListReq = this ?: DialogListReq.defaultInstance

private fun DialogListReq.protoMergeImpl(plus: pbandk.Message?): DialogListReq = (plus as? DialogListReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DialogListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DialogListReq {
    var oid = 0L
    var type = 0L
    var root = 0L
    var rpid = 0L
    var cursor: bilibili.main.community.reply.v1.CursorReq? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
            3 -> root = _fieldValue as Long
            4 -> rpid = _fieldValue as Long
            5 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReq
        }
    }

    return DialogListReq(oid, type, root, rpid,
        cursor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEffects")
public fun Effects?.orDefault(): bilibili.main.community.reply.v1.Effects = this ?: Effects.defaultInstance

private fun Effects.protoMergeImpl(plus: pbandk.Message?): Effects = (plus as? Effects)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Effects.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Effects {
    var preloading = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> preloading = _fieldValue as String
        }
    }

    return Effects(preloading, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEmote")
public fun Emote?.orDefault(): bilibili.main.community.reply.v1.Emote = this ?: Emote.defaultInstance

private fun Emote.protoMergeImpl(plus: pbandk.Message?): Emote = (plus as? Emote)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Emote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Emote {
    var size = 0L
    var url = ""
    var jumpUrl = ""
    var jumpTitle = ""
    var id = 0L
    var packageId = 0L
    var gifUrl = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> size = _fieldValue as Long
            2 -> url = _fieldValue as String
            3 -> jumpUrl = _fieldValue as String
            4 -> jumpTitle = _fieldValue as String
            5 -> id = _fieldValue as Long
            6 -> packageId = _fieldValue as Long
            7 -> gifUrl = _fieldValue as String
            8 -> text = _fieldValue as String
        }
    }

    return Emote(size, url, jumpUrl, jumpTitle,
        id, packageId, gifUrl, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsSearchItem")
public fun GoodsSearchItem?.orDefault(): bilibili.main.community.reply.v1.GoodsSearchItem = this ?: GoodsSearchItem.defaultInstance

private fun GoodsSearchItem.protoMergeImpl(plus: pbandk.Message?): GoodsSearchItem = (plus as? GoodsSearchItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsSearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsSearchItem {
    var id = 0L
    var name = ""
    var price = ""
    var income = ""
    var img = ""
    var label = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> price = _fieldValue as String
            4 -> income = _fieldValue as String
            5 -> img = _fieldValue as String
            6 -> label = _fieldValue as String
        }
    }

    return GoodsSearchItem(id, name, price, income,
        img, label, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeInfo")
public fun LikeInfo?.orDefault(): bilibili.main.community.reply.v1.LikeInfo = this ?: LikeInfo.defaultInstance

private fun LikeInfo.protoMergeImpl(plus: pbandk.Message?): LikeInfo = (plus as? LikeInfo)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeInfo {
    var items: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.LikeInfo.Item>? = null
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.LikeInfo.Item> }
            2 -> title = _fieldValue as String
        }
    }

    return LikeInfo(pbandk.ListWithSize.Builder.fixed(items), title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeInfoItem")
public fun LikeInfo.Item?.orDefault(): bilibili.main.community.reply.v1.LikeInfo.Item = this ?: LikeInfo.Item.defaultInstance

private fun LikeInfo.Item.protoMergeImpl(plus: pbandk.Message?): LikeInfo.Item = (plus as? LikeInfo.Item)?.let {
    it.copy(
        member = member?.plus(plus.member) ?: plus.member,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeInfo.Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeInfo.Item {
    var member: bilibili.main.community.reply.v1.Member? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> member = _fieldValue as bilibili.main.community.reply.v1.Member
        }
    }

    return LikeInfo.Item(member, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLottery")
public fun Lottery?.orDefault(): bilibili.main.community.reply.v1.Lottery = this ?: Lottery.defaultInstance

private fun Lottery.protoMergeImpl(plus: pbandk.Message?): Lottery = (plus as? Lottery)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        member = member?.plus(plus.member) ?: plus.member,
        replyControl = replyControl?.plus(plus.replyControl) ?: plus.replyControl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Lottery.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Lottery {
    var lotteryId = 0L
    var lotteryStatus = 0L
    var lotteryMid = 0L
    var lotteryTime = 0L
    var oid = 0L
    var type = 0L
    var ctime = 0L
    var content: bilibili.main.community.reply.v1.Content? = null
    var member: bilibili.main.community.reply.v1.Member? = null
    var replyControl: bilibili.main.community.reply.v1.ReplyControl? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lotteryId = _fieldValue as Long
            2 -> lotteryStatus = _fieldValue as Long
            3 -> lotteryMid = _fieldValue as Long
            4 -> lotteryTime = _fieldValue as Long
            5 -> oid = _fieldValue as Long
            6 -> type = _fieldValue as Long
            7 -> ctime = _fieldValue as Long
            8 -> content = _fieldValue as bilibili.main.community.reply.v1.Content
            9 -> member = _fieldValue as bilibili.main.community.reply.v1.Member
            10 -> replyControl = _fieldValue as bilibili.main.community.reply.v1.ReplyControl
        }
    }

    return Lottery(lotteryId, lotteryStatus, lotteryMid, lotteryTime,
        oid, type, ctime, content,
        member, replyControl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainListReply")
public fun MainListReply?.orDefault(): bilibili.main.community.reply.v1.MainListReply = this ?: MainListReply.defaultInstance

private fun MainListReply.protoMergeImpl(plus: pbandk.Message?): MainListReply = (plus as? MainListReply)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        replies = replies + plus.replies,
        subjectControl = subjectControl?.plus(plus.subjectControl) ?: plus.subjectControl,
        upTop = upTop?.plus(plus.upTop) ?: plus.upTop,
        adminTop = adminTop?.plus(plus.adminTop) ?: plus.adminTop,
        voteTop = voteTop?.plus(plus.voteTop) ?: plus.voteTop,
        notice = notice?.plus(plus.notice) ?: plus.notice,
        lottery = lottery?.plus(plus.lottery) ?: plus.lottery,
        activity = activity?.plus(plus.activity) ?: plus.activity,
        upSelection = upSelection?.plus(plus.upSelection) ?: plus.upSelection,
        cm = cm?.plus(plus.cm) ?: plus.cm,
        effects = effects?.plus(plus.effects) ?: plus.effects,
        operation = operation?.plus(plus.operation) ?: plus.operation,
        topReplies = topReplies + plus.topReplies,
        qoe = qoe?.plus(plus.qoe) ?: plus.qoe,
        callbacks = callbacks + plus.callbacks,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainListReply {
    var cursor: bilibili.main.community.reply.v1.CursorReply? = null
    var replies: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyInfo>? = null
    var subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null
    var upTop: bilibili.main.community.reply.v1.ReplyInfo? = null
    var adminTop: bilibili.main.community.reply.v1.ReplyInfo? = null
    var voteTop: bilibili.main.community.reply.v1.ReplyInfo? = null
    var notice: bilibili.main.community.reply.v1.Notice? = null
    var lottery: bilibili.main.community.reply.v1.Lottery? = null
    var activity: bilibili.main.community.reply.v1.Activity? = null
    var upSelection: bilibili.main.community.reply.v1.UpSelection? = null
    var cm: bilibili.main.community.reply.v1.CM? = null
    var effects: bilibili.main.community.reply.v1.Effects? = null
    var operation: bilibili.main.community.reply.v1.Operation? = null
    var topReplies: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyInfo>? = null
    var qoe: bilibili.main.community.reply.v1.QoeInfo? = null
    var callbacks: pbandk.MessageMap.Builder<String, Int>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReply
            2 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyInfo> }
            3 -> subjectControl = _fieldValue as bilibili.main.community.reply.v1.SubjectControl
            4 -> upTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            5 -> adminTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            6 -> voteTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            7 -> notice = _fieldValue as bilibili.main.community.reply.v1.Notice
            8 -> lottery = _fieldValue as bilibili.main.community.reply.v1.Lottery
            9 -> activity = _fieldValue as bilibili.main.community.reply.v1.Activity
            10 -> upSelection = _fieldValue as bilibili.main.community.reply.v1.UpSelection
            11 -> cm = _fieldValue as bilibili.main.community.reply.v1.CM
            12 -> effects = _fieldValue as bilibili.main.community.reply.v1.Effects
            13 -> operation = _fieldValue as bilibili.main.community.reply.v1.Operation
            14 -> topReplies = (topReplies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyInfo> }
            15 -> qoe = _fieldValue as bilibili.main.community.reply.v1.QoeInfo
            16 -> callbacks = (callbacks ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Int>> }
        }
    }

    return MainListReply(cursor, pbandk.ListWithSize.Builder.fixed(replies), subjectControl, upTop,
        adminTop, voteTop, notice, lottery,
        activity, upSelection, cm, effects,
        operation, pbandk.ListWithSize.Builder.fixed(topReplies), qoe, pbandk.MessageMap.Builder.fixed(callbacks), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainListReplyCallbacksEntry")
public fun MainListReply.CallbacksEntry?.orDefault(): bilibili.main.community.reply.v1.MainListReply.CallbacksEntry = this ?: MainListReply.CallbacksEntry.defaultInstance

private fun MainListReply.CallbacksEntry.protoMergeImpl(plus: pbandk.Message?): MainListReply.CallbacksEntry = (plus as? MainListReply.CallbacksEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainListReply.CallbacksEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainListReply.CallbacksEntry {
    var key = ""
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Int
        }
    }

    return MainListReply.CallbacksEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainListReq")
public fun MainListReq?.orDefault(): bilibili.main.community.reply.v1.MainListReq = this ?: MainListReq.defaultInstance

private fun MainListReq.protoMergeImpl(plus: pbandk.Message?): MainListReq = (plus as? MainListReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainListReq {
    var oid = 0L
    var type = 0L
    var cursor: bilibili.main.community.reply.v1.CursorReq? = null
    var extra = ""
    var adExtra = ""
    var rpid = 0L
    var seekRpid = 0L
    var filterTagName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
            3 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReq
            4 -> extra = _fieldValue as String
            5 -> adExtra = _fieldValue as String
            6 -> rpid = _fieldValue as Long
            7 -> seekRpid = _fieldValue as Long
            8 -> filterTagName = _fieldValue as String
        }
    }

    return MainListReq(oid, type, cursor, extra,
        adExtra, rpid, seekRpid, filterTagName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMember")
public fun Member?.orDefault(): bilibili.main.community.reply.v1.Member = this ?: Member.defaultInstance

private fun Member.protoMergeImpl(plus: pbandk.Message?): Member = (plus as? Member)?.let {
    it.copy(
        nftInteraction = nftInteraction?.plus(plus.nftInteraction) ?: plus.nftInteraction,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Member.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Member {
    var mid = 0L
    var name = ""
    var sex = ""
    var face = ""
    var level = 0L
    var officialVerifyType = 0L
    var vipType = 0L
    var vipStatus = 0L
    var vipThemeType = 0L
    var vipLabelPath = ""
    var garbPendantImage = ""
    var garbCardImage = ""
    var garbCardImageWithFocus = ""
    var garbCardJumpUrl = ""
    var garbCardNumber = ""
    var garbCardFanColor = ""
    var garbCardIsFan = false
    var fansMedalName = ""
    var fansMedalLevel = 0L
    var fansMedalColor = 0L
    var vipNicknameColor = ""
    var vipAvatarSubscript = 0
    var vipLabelText = ""
    var vipLabelTheme = ""
    var fansMedalColorEnd = 0L
    var fansMedalColorBorder = 0L
    var fansMedalColorName = 0L
    var fansMedalColorLevel = 0L
    var fansGuardLevel = 0L
    var faceNft = 0
    var faceNftNew = 0
    var isSeniorMember = 0
    var nftInteraction: bilibili.main.community.reply.v1.Member.NftInteraction? = null
    var fansGuardIcon = ""
    var fansHonorIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> sex = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> level = _fieldValue as Long
            6 -> officialVerifyType = _fieldValue as Long
            7 -> vipType = _fieldValue as Long
            8 -> vipStatus = _fieldValue as Long
            9 -> vipThemeType = _fieldValue as Long
            10 -> vipLabelPath = _fieldValue as String
            11 -> garbPendantImage = _fieldValue as String
            12 -> garbCardImage = _fieldValue as String
            13 -> garbCardImageWithFocus = _fieldValue as String
            14 -> garbCardJumpUrl = _fieldValue as String
            15 -> garbCardNumber = _fieldValue as String
            16 -> garbCardFanColor = _fieldValue as String
            17 -> garbCardIsFan = _fieldValue as Boolean
            18 -> fansMedalName = _fieldValue as String
            19 -> fansMedalLevel = _fieldValue as Long
            20 -> fansMedalColor = _fieldValue as Long
            21 -> vipNicknameColor = _fieldValue as String
            22 -> vipAvatarSubscript = _fieldValue as Int
            23 -> vipLabelText = _fieldValue as String
            24 -> vipLabelTheme = _fieldValue as String
            25 -> fansMedalColorEnd = _fieldValue as Long
            26 -> fansMedalColorBorder = _fieldValue as Long
            27 -> fansMedalColorName = _fieldValue as Long
            28 -> fansMedalColorLevel = _fieldValue as Long
            29 -> fansGuardLevel = _fieldValue as Long
            30 -> faceNft = _fieldValue as Int
            31 -> faceNftNew = _fieldValue as Int
            32 -> isSeniorMember = _fieldValue as Int
            33 -> nftInteraction = _fieldValue as bilibili.main.community.reply.v1.Member.NftInteraction
            34 -> fansGuardIcon = _fieldValue as String
            35 -> fansHonorIcon = _fieldValue as String
        }
    }

    return Member(mid, name, sex, face,
        level, officialVerifyType, vipType, vipStatus,
        vipThemeType, vipLabelPath, garbPendantImage, garbCardImage,
        garbCardImageWithFocus, garbCardJumpUrl, garbCardNumber, garbCardFanColor,
        garbCardIsFan, fansMedalName, fansMedalLevel, fansMedalColor,
        vipNicknameColor, vipAvatarSubscript, vipLabelText, vipLabelTheme,
        fansMedalColorEnd, fansMedalColorBorder, fansMedalColorName, fansMedalColorLevel,
        fansGuardLevel, faceNft, faceNftNew, isSeniorMember,
        nftInteraction, fansGuardIcon, fansHonorIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberRegion")
public fun Member.Region?.orDefault(): bilibili.main.community.reply.v1.Member.Region = this ?: Member.Region.defaultInstance

private fun Member.Region.protoMergeImpl(plus: pbandk.Message?): Member.Region = (plus as? Member.Region)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Member.Region.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Member.Region {
    var type: bilibili.main.community.reply.v1.Member.RegionType = bilibili.main.community.reply.v1.Member.RegionType.fromValue(0)
    var icon = ""
    var showStatus: bilibili.main.community.reply.v1.Member.ShowStatus = bilibili.main.community.reply.v1.Member.ShowStatus.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.main.community.reply.v1.Member.RegionType
            2 -> icon = _fieldValue as String
            3 -> showStatus = _fieldValue as bilibili.main.community.reply.v1.Member.ShowStatus
        }
    }

    return Member.Region(type, icon, showStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberNftInteraction")
public fun Member.NftInteraction?.orDefault(): bilibili.main.community.reply.v1.Member.NftInteraction = this ?: Member.NftInteraction.defaultInstance

private fun Member.NftInteraction.protoMergeImpl(plus: pbandk.Message?): Member.NftInteraction = (plus as? Member.NftInteraction)?.let {
    it.copy(
        region = region?.plus(plus.region) ?: plus.region,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Member.NftInteraction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Member.NftInteraction {
    var itype = ""
    var metadataUrl = ""
    var nftId = ""
    var region: bilibili.main.community.reply.v1.Member.Region? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itype = _fieldValue as String
            2 -> metadataUrl = _fieldValue as String
            3 -> nftId = _fieldValue as String
            4 -> region = _fieldValue as bilibili.main.community.reply.v1.Member.Region
        }
    }

    return Member.NftInteraction(itype, metadataUrl, nftId, region, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2")
public fun MemberV2?.orDefault(): bilibili.main.community.reply.v1.MemberV2 = this ?: MemberV2.defaultInstance

private fun MemberV2.protoMergeImpl(plus: pbandk.Message?): MemberV2 = (plus as? MemberV2)?.let {
    it.copy(
        basic = basic?.plus(plus.basic) ?: plus.basic,
        official = official?.plus(plus.official) ?: plus.official,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        garb = garb?.plus(plus.garb) ?: plus.garb,
        medal = medal?.plus(plus.medal) ?: plus.medal,
        nft = nft?.plus(plus.nft) ?: plus.nft,
        senior = senior?.plus(plus.senior) ?: plus.senior,
        contractor = contractor?.plus(plus.contractor) ?: plus.contractor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2 {
    var basic: bilibili.main.community.reply.v1.MemberV2.Basic? = null
    var official: bilibili.main.community.reply.v1.MemberV2.Official? = null
    var vip: bilibili.main.community.reply.v1.MemberV2.Vip? = null
    var garb: bilibili.main.community.reply.v1.MemberV2.Garb? = null
    var medal: bilibili.main.community.reply.v1.MemberV2.Medal? = null
    var nft: bilibili.main.community.reply.v1.MemberV2.Nft? = null
    var senior: bilibili.main.community.reply.v1.MemberV2.Senior? = null
    var contractor: bilibili.main.community.reply.v1.MemberV2.Contractor? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> basic = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Basic
            2 -> official = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Official
            3 -> vip = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Vip
            4 -> garb = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Garb
            5 -> medal = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Medal
            6 -> nft = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Nft
            7 -> senior = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Senior
            8 -> contractor = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Contractor
        }
    }

    return MemberV2(basic, official, vip, garb,
        medal, nft, senior, contractor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Basic")
public fun MemberV2.Basic?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Basic = this ?: MemberV2.Basic.defaultInstance

private fun MemberV2.Basic.protoMergeImpl(plus: pbandk.Message?): MemberV2.Basic = (plus as? MemberV2.Basic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Basic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Basic {
    var mid = 0L
    var name = ""
    var sex = ""
    var face = ""
    var level = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> sex = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> level = _fieldValue as Long
        }
    }

    return MemberV2.Basic(mid, name, sex, face,
        level, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Official")
public fun MemberV2.Official?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Official = this ?: MemberV2.Official.defaultInstance

private fun MemberV2.Official.protoMergeImpl(plus: pbandk.Message?): MemberV2.Official = (plus as? MemberV2.Official)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Official.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Official {
    var verifyType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> verifyType = _fieldValue as Long
        }
    }

    return MemberV2.Official(verifyType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Vip")
public fun MemberV2.Vip?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Vip = this ?: MemberV2.Vip.defaultInstance

private fun MemberV2.Vip.protoMergeImpl(plus: pbandk.Message?): MemberV2.Vip = (plus as? MemberV2.Vip)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Vip.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Vip {
    var type = 0L
    var status = 0L
    var themeType = 0L
    var labelPath = ""
    var nicknameColor = ""
    var avatarSubscript = 0
    var labelText = ""
    var vipLabelTheme = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Long
            2 -> status = _fieldValue as Long
            3 -> themeType = _fieldValue as Long
            4 -> labelPath = _fieldValue as String
            5 -> nicknameColor = _fieldValue as String
            6 -> avatarSubscript = _fieldValue as Int
            7 -> labelText = _fieldValue as String
            8 -> vipLabelTheme = _fieldValue as String
        }
    }

    return MemberV2.Vip(type, status, themeType, labelPath,
        nicknameColor, avatarSubscript, labelText, vipLabelTheme, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Garb")
public fun MemberV2.Garb?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Garb = this ?: MemberV2.Garb.defaultInstance

private fun MemberV2.Garb.protoMergeImpl(plus: pbandk.Message?): MemberV2.Garb = (plus as? MemberV2.Garb)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Garb.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Garb {
    var pendantImage = ""
    var cardImage = ""
    var cardImageWithFocus = ""
    var cardJumpUrl = ""
    var cardNumber = ""
    var cardFanColor = ""
    var cardIsFan = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pendantImage = _fieldValue as String
            2 -> cardImage = _fieldValue as String
            3 -> cardImageWithFocus = _fieldValue as String
            4 -> cardJumpUrl = _fieldValue as String
            5 -> cardNumber = _fieldValue as String
            6 -> cardFanColor = _fieldValue as String
            7 -> cardIsFan = _fieldValue as Boolean
        }
    }

    return MemberV2.Garb(pendantImage, cardImage, cardImageWithFocus, cardJumpUrl,
        cardNumber, cardFanColor, cardIsFan, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Medal")
public fun MemberV2.Medal?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Medal = this ?: MemberV2.Medal.defaultInstance

private fun MemberV2.Medal.protoMergeImpl(plus: pbandk.Message?): MemberV2.Medal = (plus as? MemberV2.Medal)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Medal.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Medal {
    var name = ""
    var level = 0L
    var colorStart = 0L
    var colorEnd = 0L
    var colorBorder = 0L
    var colorName = 0L
    var colorLevel = 0L
    var guardLevel = 0L
    var firstIcon = ""
    var levelBgColor = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> level = _fieldValue as Long
            3 -> colorStart = _fieldValue as Long
            4 -> colorEnd = _fieldValue as Long
            5 -> colorBorder = _fieldValue as Long
            6 -> colorName = _fieldValue as Long
            7 -> colorLevel = _fieldValue as Long
            8 -> guardLevel = _fieldValue as Long
            9 -> firstIcon = _fieldValue as String
            11 -> levelBgColor = _fieldValue as Long
        }
    }

    return MemberV2.Medal(name, level, colorStart, colorEnd,
        colorBorder, colorName, colorLevel, guardLevel,
        firstIcon, levelBgColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Region")
public fun MemberV2.Region?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Region = this ?: MemberV2.Region.defaultInstance

private fun MemberV2.Region.protoMergeImpl(plus: pbandk.Message?): MemberV2.Region = (plus as? MemberV2.Region)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Region.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Region {
    var type: bilibili.main.community.reply.v1.MemberV2.RegionType = bilibili.main.community.reply.v1.MemberV2.RegionType.fromValue(0)
    var icon = ""
    var showStatus: bilibili.main.community.reply.v1.MemberV2.ShowStatus = bilibili.main.community.reply.v1.MemberV2.ShowStatus.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.main.community.reply.v1.MemberV2.RegionType
            2 -> icon = _fieldValue as String
            3 -> showStatus = _fieldValue as bilibili.main.community.reply.v1.MemberV2.ShowStatus
        }
    }

    return MemberV2.Region(type, icon, showStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Interaction")
public fun MemberV2.Interaction?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Interaction = this ?: MemberV2.Interaction.defaultInstance

private fun MemberV2.Interaction.protoMergeImpl(plus: pbandk.Message?): MemberV2.Interaction = (plus as? MemberV2.Interaction)?.let {
    it.copy(
        region = region?.plus(plus.region) ?: plus.region,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Interaction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Interaction {
    var itype = ""
    var metadataUrl = ""
    var nftId = ""
    var region: bilibili.main.community.reply.v1.MemberV2.Region? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itype = _fieldValue as String
            2 -> metadataUrl = _fieldValue as String
            3 -> nftId = _fieldValue as String
            4 -> region = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Region
        }
    }

    return MemberV2.Interaction(itype, metadataUrl, nftId, region, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Nft")
public fun MemberV2.Nft?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Nft = this ?: MemberV2.Nft.defaultInstance

private fun MemberV2.Nft.protoMergeImpl(plus: pbandk.Message?): MemberV2.Nft = (plus as? MemberV2.Nft)?.let {
    it.copy(
        interaction = interaction?.plus(plus.interaction) ?: plus.interaction,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Nft.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Nft {
    var face = 0
    var interaction: bilibili.main.community.reply.v1.MemberV2.Interaction? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> face = _fieldValue as Int
            2 -> interaction = _fieldValue as bilibili.main.community.reply.v1.MemberV2.Interaction
        }
    }

    return MemberV2.Nft(face, interaction, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Senior")
public fun MemberV2.Senior?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Senior = this ?: MemberV2.Senior.defaultInstance

private fun MemberV2.Senior.protoMergeImpl(plus: pbandk.Message?): MemberV2.Senior = (plus as? MemberV2.Senior)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Senior.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Senior {
    var isSeniorMember = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isSeniorMember = _fieldValue as Int
        }
    }

    return MemberV2.Senior(isSeniorMember, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMemberV2Contractor")
public fun MemberV2.Contractor?.orDefault(): bilibili.main.community.reply.v1.MemberV2.Contractor = this ?: MemberV2.Contractor.defaultInstance

private fun MemberV2.Contractor.protoMergeImpl(plus: pbandk.Message?): MemberV2.Contractor = (plus as? MemberV2.Contractor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MemberV2.Contractor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MemberV2.Contractor {
    var isContractor = false
    var contractDesc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isContractor = _fieldValue as Boolean
            2 -> contractDesc = _fieldValue as String
        }
    }

    return MemberV2.Contractor(isContractor, contractDesc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNotice")
public fun Notice?.orDefault(): bilibili.main.community.reply.v1.Notice = this ?: Notice.defaultInstance

private fun Notice.protoMergeImpl(plus: pbandk.Message?): Notice = (plus as? Notice)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Notice.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Notice {
    var id = 0L
    var content = ""
    var link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> content = _fieldValue as String
            3 -> link = _fieldValue as String
        }
    }

    return Notice(id, content, link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperation")
public fun Operation?.orDefault(): bilibili.main.community.reply.v1.Operation = this ?: Operation.defaultInstance

private fun Operation.protoMergeImpl(plus: pbandk.Message?): Operation = (plus as? Operation)?.let {
    it.copy(
        title = title?.plus(plus.title) ?: plus.title,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Operation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Operation {
    var type = 0
    var id = 0L
    var title: bilibili.main.community.reply.v1.OperationTitle? = null
    var subtitle: bilibili.main.community.reply.v1.OperationTitle? = null
    var link = ""
    var reportExtra = ""
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> id = _fieldValue as Long
            3 -> title = _fieldValue as bilibili.main.community.reply.v1.OperationTitle
            4 -> subtitle = _fieldValue as bilibili.main.community.reply.v1.OperationTitle
            5 -> link = _fieldValue as String
            6 -> reportExtra = _fieldValue as String
            7 -> icon = _fieldValue as String
        }
    }

    return Operation(type, id, title, subtitle,
        link, reportExtra, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationTitle")
public fun OperationTitle?.orDefault(): bilibili.main.community.reply.v1.OperationTitle = this ?: OperationTitle.defaultInstance

private fun OperationTitle.protoMergeImpl(plus: pbandk.Message?): OperationTitle = (plus as? OperationTitle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationTitle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationTitle {
    var content = ""
    var isHighlight = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
            2 -> isHighlight = _fieldValue as Boolean
        }
    }

    return OperationTitle(content, isHighlight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPGCVideoSearchItem")
public fun PGCVideoSearchItem?.orDefault(): bilibili.main.community.reply.v1.PGCVideoSearchItem = this ?: PGCVideoSearchItem.defaultInstance

private fun PGCVideoSearchItem.protoMergeImpl(plus: pbandk.Message?): PGCVideoSearchItem = (plus as? PGCVideoSearchItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PGCVideoSearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PGCVideoSearchItem {
    var title = ""
    var category = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> category = _fieldValue as String
            3 -> cover = _fieldValue as String
        }
    }

    return PGCVideoSearchItem(title, category, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPreviewListReply")
public fun PreviewListReply?.orDefault(): bilibili.main.community.reply.v1.PreviewListReply = this ?: PreviewListReply.defaultInstance

private fun PreviewListReply.protoMergeImpl(plus: pbandk.Message?): PreviewListReply = (plus as? PreviewListReply)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        replies = replies + plus.replies,
        subjectControl = subjectControl?.plus(plus.subjectControl) ?: plus.subjectControl,
        upTop = upTop?.plus(plus.upTop) ?: plus.upTop,
        adminTop = adminTop?.plus(plus.adminTop) ?: plus.adminTop,
        voteTop = voteTop?.plus(plus.voteTop) ?: plus.voteTop,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PreviewListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PreviewListReply {
    var cursor: bilibili.main.community.reply.v1.CursorReply? = null
    var replies: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyInfo>? = null
    var subjectControl: bilibili.main.community.reply.v1.SubjectControl? = null
    var upTop: bilibili.main.community.reply.v1.ReplyInfo? = null
    var adminTop: bilibili.main.community.reply.v1.ReplyInfo? = null
    var voteTop: bilibili.main.community.reply.v1.ReplyInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReply
            2 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyInfo> }
            3 -> subjectControl = _fieldValue as bilibili.main.community.reply.v1.SubjectControl
            4 -> upTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            5 -> adminTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
            6 -> voteTop = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
        }
    }

    return PreviewListReply(cursor, pbandk.ListWithSize.Builder.fixed(replies), subjectControl, upTop,
        adminTop, voteTop, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPreviewListReq")
public fun PreviewListReq?.orDefault(): bilibili.main.community.reply.v1.PreviewListReq = this ?: PreviewListReq.defaultInstance

private fun PreviewListReq.protoMergeImpl(plus: pbandk.Message?): PreviewListReq = (plus as? PreviewListReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PreviewListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PreviewListReq {
    var oid = 0L
    var type = 0L
    var cursor: bilibili.main.community.reply.v1.CursorReq? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
            3 -> cursor = _fieldValue as bilibili.main.community.reply.v1.CursorReq
        }
    }

    return PreviewListReq(oid, type, cursor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForQoeInfo")
public fun QoeInfo?.orDefault(): bilibili.main.community.reply.v1.QoeInfo = this ?: QoeInfo.defaultInstance

private fun QoeInfo.protoMergeImpl(plus: pbandk.Message?): QoeInfo = (plus as? QoeInfo)?.let {
    it.copy(
        scoreItems = scoreItems + plus.scoreItems,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun QoeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): QoeInfo {
    var id = 0L
    var type = 0
    var style = 0
    var title = ""
    var feedbackTitle = ""
    var scoreItems: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.QoeScoreItem>? = null
    var displayRank = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> type = _fieldValue as Int
            3 -> style = _fieldValue as Int
            4 -> title = _fieldValue as String
            5 -> feedbackTitle = _fieldValue as String
            6 -> scoreItems = (scoreItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.QoeScoreItem> }
            7 -> displayRank = _fieldValue as Long
        }
    }

    return QoeInfo(id, type, style, title,
        feedbackTitle, pbandk.ListWithSize.Builder.fixed(scoreItems), displayRank, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForQoeScoreItem")
public fun QoeScoreItem?.orDefault(): bilibili.main.community.reply.v1.QoeScoreItem = this ?: QoeScoreItem.defaultInstance

private fun QoeScoreItem.protoMergeImpl(plus: pbandk.Message?): QoeScoreItem = (plus as? QoeScoreItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun QoeScoreItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): QoeScoreItem {
    var title = ""
    var url = ""
    var score = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> score = _fieldValue as Float
        }
    }

    return QoeScoreItem(title, url, score, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyCardLabel")
public fun ReplyCardLabel?.orDefault(): bilibili.main.community.reply.v1.ReplyCardLabel = this ?: ReplyCardLabel.defaultInstance

private fun ReplyCardLabel.protoMergeImpl(plus: pbandk.Message?): ReplyCardLabel = (plus as? ReplyCardLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyCardLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyCardLabel {
    var textContent = ""
    var textColorDay = ""
    var textColorNight = ""
    var labelColorDay = ""
    var labelColorNight = ""
    var image = ""
    var type = 0
    var background = ""
    var backgroundWidth = 0.0
    var backgroundHeight = 0.0
    var jumpUrl = ""
    var effect = 0L
    var effectStartTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> textContent = _fieldValue as String
            2 -> textColorDay = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
            4 -> labelColorDay = _fieldValue as String
            5 -> labelColorNight = _fieldValue as String
            6 -> image = _fieldValue as String
            7 -> type = _fieldValue as Int
            8 -> background = _fieldValue as String
            9 -> backgroundWidth = _fieldValue as Double
            10 -> backgroundHeight = _fieldValue as Double
            11 -> jumpUrl = _fieldValue as String
            12 -> effect = _fieldValue as Long
            13 -> effectStartTime = _fieldValue as Long
        }
    }

    return ReplyCardLabel(textContent, textColorDay, textColorNight, labelColorDay,
        labelColorNight, image, type, background,
        backgroundWidth, backgroundHeight, jumpUrl, effect,
        effectStartTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyControl")
public fun ReplyControl?.orDefault(): bilibili.main.community.reply.v1.ReplyControl = this ?: ReplyControl.defaultInstance

private fun ReplyControl.protoMergeImpl(plus: pbandk.Message?): ReplyControl = (plus as? ReplyControl)?.let {
    it.copy(
        cardLabels = cardLabels + plus.cardLabels,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyControl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyControl {
    var action = 0L
    var upLike = false
    var upReply = false
    var showFollowBtn = false
    var isAssist = false
    var labelText = ""
    var following = false
    var followed = false
    var blocked = false
    var hasFoldedReply = false
    var isFoldedReply = false
    var isUpTop = false
    var isAdminTop = false
    var isVoteTop = false
    var maxLine = 0L
    var invisible = false
    var isContractor = false
    var isNote = false
    var cardLabels: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyCardLabel>? = null
    var subReplyEntryText = ""
    var subReplyTitleText = ""
    var contractDesc = ""
    var timeDesc = ""
    var bizScene = ""
    var location = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> action = _fieldValue as Long
            2 -> upLike = _fieldValue as Boolean
            3 -> upReply = _fieldValue as Boolean
            4 -> showFollowBtn = _fieldValue as Boolean
            5 -> isAssist = _fieldValue as Boolean
            6 -> labelText = _fieldValue as String
            7 -> following = _fieldValue as Boolean
            8 -> followed = _fieldValue as Boolean
            9 -> blocked = _fieldValue as Boolean
            10 -> hasFoldedReply = _fieldValue as Boolean
            11 -> isFoldedReply = _fieldValue as Boolean
            12 -> isUpTop = _fieldValue as Boolean
            13 -> isAdminTop = _fieldValue as Boolean
            14 -> isVoteTop = _fieldValue as Boolean
            15 -> maxLine = _fieldValue as Long
            16 -> invisible = _fieldValue as Boolean
            17 -> isContractor = _fieldValue as Boolean
            18 -> isNote = _fieldValue as Boolean
            19 -> cardLabels = (cardLabels ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyCardLabel> }
            20 -> subReplyEntryText = _fieldValue as String
            21 -> subReplyTitleText = _fieldValue as String
            22 -> contractDesc = _fieldValue as String
            23 -> timeDesc = _fieldValue as String
            24 -> bizScene = _fieldValue as String
            25 -> location = _fieldValue as String
        }
    }

    return ReplyControl(action, upLike, upReply, showFollowBtn,
        isAssist, labelText, following, followed,
        blocked, hasFoldedReply, isFoldedReply, isUpTop,
        isAdminTop, isVoteTop, maxLine, invisible,
        isContractor, isNote, pbandk.ListWithSize.Builder.fixed(cardLabels), subReplyEntryText,
        subReplyTitleText, contractDesc, timeDesc, bizScene,
        location, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyExtra")
public fun ReplyExtra?.orDefault(): bilibili.main.community.reply.v1.ReplyExtra = this ?: ReplyExtra.defaultInstance

private fun ReplyExtra.protoMergeImpl(plus: pbandk.Message?): ReplyExtra = (plus as? ReplyExtra)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyExtra.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyExtra {
    var seasonId = 0L
    var seasonType = 0L
    var epId = 0L
    var isStory = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> seasonType = _fieldValue as Long
            3 -> epId = _fieldValue as Long
            4 -> isStory = _fieldValue as Boolean
        }
    }

    return ReplyExtra(seasonId, seasonType, epId, isStory, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyInfo")
public fun ReplyInfo?.orDefault(): bilibili.main.community.reply.v1.ReplyInfo = this ?: ReplyInfo.defaultInstance

private fun ReplyInfo.protoMergeImpl(plus: pbandk.Message?): ReplyInfo = (plus as? ReplyInfo)?.let {
    it.copy(
        replies = replies + plus.replies,
        content = content?.plus(plus.content) ?: plus.content,
        member = member?.plus(plus.member) ?: plus.member,
        replyControl = replyControl?.plus(plus.replyControl) ?: plus.replyControl,
        memberV2 = memberV2?.plus(plus.memberV2) ?: plus.memberV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyInfo {
    var replies: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ReplyInfo>? = null
    var id = 0L
    var oid = 0L
    var type = 0L
    var mid = 0L
    var root = 0L
    var parent = 0L
    var dialog = 0L
    var like = 0L
    var ctime = 0L
    var count = 0L
    var content: bilibili.main.community.reply.v1.Content? = null
    var member: bilibili.main.community.reply.v1.Member? = null
    var replyControl: bilibili.main.community.reply.v1.ReplyControl? = null
    var memberV2: bilibili.main.community.reply.v1.MemberV2? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> replies = (replies ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ReplyInfo> }
            2 -> id = _fieldValue as Long
            3 -> oid = _fieldValue as Long
            4 -> type = _fieldValue as Long
            5 -> mid = _fieldValue as Long
            6 -> root = _fieldValue as Long
            7 -> parent = _fieldValue as Long
            8 -> dialog = _fieldValue as Long
            9 -> like = _fieldValue as Long
            10 -> ctime = _fieldValue as Long
            11 -> count = _fieldValue as Long
            12 -> content = _fieldValue as bilibili.main.community.reply.v1.Content
            13 -> member = _fieldValue as bilibili.main.community.reply.v1.Member
            14 -> replyControl = _fieldValue as bilibili.main.community.reply.v1.ReplyControl
            15 -> memberV2 = _fieldValue as bilibili.main.community.reply.v1.MemberV2
        }
    }

    return ReplyInfo(pbandk.ListWithSize.Builder.fixed(replies), id, oid, type,
        mid, root, parent, dialog,
        like, ctime, count, content,
        member, replyControl, memberV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyInfoReply")
public fun ReplyInfoReply?.orDefault(): bilibili.main.community.reply.v1.ReplyInfoReply = this ?: ReplyInfoReply.defaultInstance

private fun ReplyInfoReply.protoMergeImpl(plus: pbandk.Message?): ReplyInfoReply = (plus as? ReplyInfoReply)?.let {
    it.copy(
        reply = reply?.plus(plus.reply) ?: plus.reply,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyInfoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyInfoReply {
    var reply: bilibili.main.community.reply.v1.ReplyInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> reply = _fieldValue as bilibili.main.community.reply.v1.ReplyInfo
        }
    }

    return ReplyInfoReply(reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyInfoReq")
public fun ReplyInfoReq?.orDefault(): bilibili.main.community.reply.v1.ReplyInfoReq = this ?: ReplyInfoReq.defaultInstance

private fun ReplyInfoReq.protoMergeImpl(plus: pbandk.Message?): ReplyInfoReq = (plus as? ReplyInfoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyInfoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyInfoReq {
    var rpid = 0L
    var scene = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rpid = _fieldValue as Long
            2 -> scene = _fieldValue as Int
        }
    }

    return ReplyInfoReq(rpid, scene, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRichText")
public fun RichText?.orDefault(): bilibili.main.community.reply.v1.RichText = this ?: RichText.defaultInstance

private fun RichText.protoMergeImpl(plus: pbandk.Message?): RichText = (plus as? RichText)?.let {
    it.copy(
        item = when {
            item is RichText.Item.Note && plus.item is RichText.Item.Note ->
                RichText.Item.Note(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RichText.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RichText {
    var item: RichText.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = RichText.Item.Note(_fieldValue as bilibili.main.community.reply.v1.RichTextNote)
        }
    }

    return RichText(item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRichTextNote")
public fun RichTextNote?.orDefault(): bilibili.main.community.reply.v1.RichTextNote = this ?: RichTextNote.defaultInstance

private fun RichTextNote.protoMergeImpl(plus: pbandk.Message?): RichTextNote = (plus as? RichTextNote)?.let {
    it.copy(
        images = images + plus.images,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RichTextNote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RichTextNote {
    var summary = ""
    var images: pbandk.ListWithSize.Builder<String>? = null
    var clickUrl = ""
    var lastMtimeText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> summary = _fieldValue as String
            2 -> images = (images ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> clickUrl = _fieldValue as String
            4 -> lastMtimeText = _fieldValue as String
        }
    }

    return RichTextNote(summary, pbandk.ListWithSize.Builder.fixed(images), clickUrl, lastMtimeText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItem")
public fun SearchItem?.orDefault(): bilibili.main.community.reply.v1.SearchItem = this ?: SearchItem.defaultInstance

private fun SearchItem.protoMergeImpl(plus: pbandk.Message?): SearchItem = (plus as? SearchItem)?.let {
    it.copy(
        item = when {
            item is SearchItem.Item.Goods && plus.item is SearchItem.Item.Goods ->
                SearchItem.Item.Goods(item.value + plus.item.value)
            item is SearchItem.Item.Video && plus.item is SearchItem.Item.Video ->
                SearchItem.Item.Video(item.value + plus.item.value)
            item is SearchItem.Item.Article && plus.item is SearchItem.Item.Article ->
                SearchItem.Item.Article(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItem {
    var url = ""
    var item: SearchItem.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> item = SearchItem.Item.Goods(_fieldValue as bilibili.main.community.reply.v1.GoodsSearchItem)
            3 -> item = SearchItem.Item.Video(_fieldValue as bilibili.main.community.reply.v1.VideoSearchItem)
            4 -> item = SearchItem.Item.Article(_fieldValue as bilibili.main.community.reply.v1.ArticleSearchItem)
        }
    }

    return SearchItem(url, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemCursorReply")
public fun SearchItemCursorReply?.orDefault(): bilibili.main.community.reply.v1.SearchItemCursorReply = this ?: SearchItemCursorReply.defaultInstance

private fun SearchItemCursorReply.protoMergeImpl(plus: pbandk.Message?): SearchItemCursorReply = (plus as? SearchItemCursorReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemCursorReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemCursorReply {
    var hasNext = false
    var next = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasNext = _fieldValue as Boolean
            2 -> next = _fieldValue as Long
        }
    }

    return SearchItemCursorReply(hasNext, next, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemCursorReq")
public fun SearchItemCursorReq?.orDefault(): bilibili.main.community.reply.v1.SearchItemCursorReq = this ?: SearchItemCursorReq.defaultInstance

private fun SearchItemCursorReq.protoMergeImpl(plus: pbandk.Message?): SearchItemCursorReq = (plus as? SearchItemCursorReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemCursorReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemCursorReq {
    var next = 0L
    var itemType: bilibili.main.community.reply.v1.SearchItemType = bilibili.main.community.reply.v1.SearchItemType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> next = _fieldValue as Long
            2 -> itemType = _fieldValue as bilibili.main.community.reply.v1.SearchItemType
        }
    }

    return SearchItemCursorReq(next, itemType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemPreHookReply")
public fun SearchItemPreHookReply?.orDefault(): bilibili.main.community.reply.v1.SearchItemPreHookReply = this ?: SearchItemPreHookReply.defaultInstance

private fun SearchItemPreHookReply.protoMergeImpl(plus: pbandk.Message?): SearchItemPreHookReply = (plus as? SearchItemPreHookReply)?.let {
    it.copy(
        orderedType = orderedType + plus.orderedType,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemPreHookReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemPreHookReply {
    var placeholderText = ""
    var backgroundText = ""
    var orderedType: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.SearchItemType>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> placeholderText = _fieldValue as String
            2 -> backgroundText = _fieldValue as String
            3 -> orderedType = (orderedType ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.SearchItemType> }
        }
    }

    return SearchItemPreHookReply(placeholderText, backgroundText, pbandk.ListWithSize.Builder.fixed(orderedType), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemPreHookReq")
public fun SearchItemPreHookReq?.orDefault(): bilibili.main.community.reply.v1.SearchItemPreHookReq = this ?: SearchItemPreHookReq.defaultInstance

private fun SearchItemPreHookReq.protoMergeImpl(plus: pbandk.Message?): SearchItemPreHookReq = (plus as? SearchItemPreHookReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemPreHookReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemPreHookReq {
    var oid = 0L
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
        }
    }

    return SearchItemPreHookReq(oid, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemReply")
public fun SearchItemReply?.orDefault(): bilibili.main.community.reply.v1.SearchItemReply = this ?: SearchItemReply.defaultInstance

private fun SearchItemReply.protoMergeImpl(plus: pbandk.Message?): SearchItemReply = (plus as? SearchItemReply)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        items = items + plus.items,
        extra = extra?.plus(plus.extra) ?: plus.extra,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemReply {
    var cursor: bilibili.main.community.reply.v1.SearchItemCursorReply? = null
    var items: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.SearchItem>? = null
    var extra: bilibili.main.community.reply.v1.SearchItemReplyExtraInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.SearchItemCursorReply
            2 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.SearchItem> }
            3 -> extra = _fieldValue as bilibili.main.community.reply.v1.SearchItemReplyExtraInfo
        }
    }

    return SearchItemReply(cursor, pbandk.ListWithSize.Builder.fixed(items), extra, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemReplyExtraInfo")
public fun SearchItemReplyExtraInfo?.orDefault(): bilibili.main.community.reply.v1.SearchItemReplyExtraInfo = this ?: SearchItemReplyExtraInfo.defaultInstance

private fun SearchItemReplyExtraInfo.protoMergeImpl(plus: pbandk.Message?): SearchItemReplyExtraInfo = (plus as? SearchItemReplyExtraInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemReplyExtraInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemReplyExtraInfo {
    var eventId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> eventId = _fieldValue as String
        }
    }

    return SearchItemReplyExtraInfo(eventId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchItemReq")
public fun SearchItemReq?.orDefault(): bilibili.main.community.reply.v1.SearchItemReq = this ?: SearchItemReq.defaultInstance

private fun SearchItemReq.protoMergeImpl(plus: pbandk.Message?): SearchItemReq = (plus as? SearchItemReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchItemReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchItemReq {
    var cursor: bilibili.main.community.reply.v1.SearchItemCursorReq? = null
    var oid = 0L
    var type = 0L
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.main.community.reply.v1.SearchItemCursorReq
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Long
            4 -> keyword = _fieldValue as String
        }
    }

    return SearchItemReq(cursor, oid, type, keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareRepliesInfoReq")
public fun ShareRepliesInfoReq?.orDefault(): bilibili.main.community.reply.v1.ShareRepliesInfoReq = this ?: ShareRepliesInfoReq.defaultInstance

private fun ShareRepliesInfoReq.protoMergeImpl(plus: pbandk.Message?): ShareRepliesInfoReq = (plus as? ShareRepliesInfoReq)?.let {
    it.copy(
        rpids = rpids + plus.rpids,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareRepliesInfoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareRepliesInfoReq {
    var rpids: pbandk.ListWithSize.Builder<Long>? = null
    var oid = 0L
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rpids = (rpids ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Long
        }
    }

    return ShareRepliesInfoReq(pbandk.ListWithSize.Builder.fixed(rpids), oid, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareRepliesInfoResp")
public fun ShareRepliesInfoResp?.orDefault(): bilibili.main.community.reply.v1.ShareRepliesInfoResp = this ?: ShareRepliesInfoResp.defaultInstance

private fun ShareRepliesInfoResp.protoMergeImpl(plus: pbandk.Message?): ShareRepliesInfoResp = (plus as? ShareRepliesInfoResp)?.let {
    it.copy(
        infos = infos + plus.infos,
        topic = topic?.plus(plus.topic) ?: plus.topic,
        extra = extra?.plus(plus.extra) ?: plus.extra,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareRepliesInfoResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareRepliesInfoResp {
    var infos: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.ShareReplyInfo>? = null
    var fromTitle = ""
    var fromUp = ""
    var fromPic = ""
    var url = ""
    var sloganPic = ""
    var sloganText = ""
    var topic: bilibili.main.community.reply.v1.ShareReplyTopic? = null
    var extra: bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> infos = (infos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.ShareReplyInfo> }
            2 -> fromTitle = _fieldValue as String
            3 -> fromUp = _fieldValue as String
            4 -> fromPic = _fieldValue as String
            5 -> url = _fieldValue as String
            6 -> sloganPic = _fieldValue as String
            7 -> sloganText = _fieldValue as String
            8 -> topic = _fieldValue as bilibili.main.community.reply.v1.ShareReplyTopic
            9 -> extra = _fieldValue as bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra
        }
    }

    return ShareRepliesInfoResp(pbandk.ListWithSize.Builder.fixed(infos), fromTitle, fromUp, fromPic,
        url, sloganPic, sloganText, topic,
        extra, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareRepliesInfoRespShareExtra")
public fun ShareRepliesInfoResp.ShareExtra?.orDefault(): bilibili.main.community.reply.v1.ShareRepliesInfoResp.ShareExtra = this ?: ShareRepliesInfoResp.ShareExtra.defaultInstance

private fun ShareRepliesInfoResp.ShareExtra.protoMergeImpl(plus: pbandk.Message?): ShareRepliesInfoResp.ShareExtra = (plus as? ShareRepliesInfoResp.ShareExtra)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareRepliesInfoResp.ShareExtra.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareRepliesInfoResp.ShareExtra {
    var isPgc = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isPgc = _fieldValue as Boolean
        }
    }

    return ShareRepliesInfoResp.ShareExtra(isPgc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareReplyInfo")
public fun ShareReplyInfo?.orDefault(): bilibili.main.community.reply.v1.ShareReplyInfo = this ?: ShareReplyInfo.defaultInstance

private fun ShareReplyInfo.protoMergeImpl(plus: pbandk.Message?): ShareReplyInfo = (plus as? ShareReplyInfo)?.let {
    it.copy(
        member = member?.plus(plus.member) ?: plus.member,
        content = content?.plus(plus.content) ?: plus.content,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareReplyInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareReplyInfo {
    var member: bilibili.main.community.reply.v1.Member? = null
    var content: bilibili.main.community.reply.v1.Content? = null
    var title = ""
    var subTitle = ""
    var achievementText = ""
    var labelUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> member = _fieldValue as bilibili.main.community.reply.v1.Member
            2 -> content = _fieldValue as bilibili.main.community.reply.v1.Content
            3 -> title = _fieldValue as String
            4 -> subTitle = _fieldValue as String
            5 -> achievementText = _fieldValue as String
            6 -> labelUrl = _fieldValue as String
        }
    }

    return ShareReplyInfo(member, content, title, subTitle,
        achievementText, labelUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareReplyTopic")
public fun ShareReplyTopic?.orDefault(): bilibili.main.community.reply.v1.ShareReplyTopic = this ?: ShareReplyTopic.defaultInstance

private fun ShareReplyTopic.protoMergeImpl(plus: pbandk.Message?): ShareReplyTopic = (plus as? ShareReplyTopic)?.let {
    it.copy(
        topic = topic?.plus(plus.topic) ?: plus.topic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareReplyTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareReplyTopic {
    var topic: bilibili.main.community.reply.v1.Topic? = null
    var originText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> topic = _fieldValue as bilibili.main.community.reply.v1.Topic
            2 -> originText = _fieldValue as String
        }
    }

    return ShareReplyTopic(topic, originText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubjectControl")
public fun SubjectControl?.orDefault(): bilibili.main.community.reply.v1.SubjectControl = this ?: SubjectControl.defaultInstance

private fun SubjectControl.protoMergeImpl(plus: pbandk.Message?): SubjectControl = (plus as? SubjectControl)?.let {
    it.copy(
        supportFilterTags = supportFilterTags + plus.supportFilterTags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubjectControl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubjectControl {
    var upMid = 0L
    var isAssist = false
    var readOnly = false
    var hasVoteAccess = false
    var hasLotteryAccess = false
    var hasFoldedReply = false
    var bgText = ""
    var upBlocked = false
    var hasActivityAccess = false
    var showTitle = false
    var showUpAction = false
    var switcherType = 0L
    var inputDisable = false
    var rootText = ""
    var childText = ""
    var count = 0L
    var title = ""
    var giveupText = ""
    var hasNoteAccess = false
    var disableJumpEmote = false
    var emptyBackgroundTextPlain = ""
    var emptyBackgroundTextHighlight = ""
    var emptyBackgroundUri = ""
    var supportFilterTags: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.SubjectControl.FilterTag>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upMid = _fieldValue as Long
            2 -> isAssist = _fieldValue as Boolean
            3 -> readOnly = _fieldValue as Boolean
            4 -> hasVoteAccess = _fieldValue as Boolean
            5 -> hasLotteryAccess = _fieldValue as Boolean
            6 -> hasFoldedReply = _fieldValue as Boolean
            7 -> bgText = _fieldValue as String
            8 -> upBlocked = _fieldValue as Boolean
            9 -> hasActivityAccess = _fieldValue as Boolean
            10 -> showTitle = _fieldValue as Boolean
            11 -> showUpAction = _fieldValue as Boolean
            12 -> switcherType = _fieldValue as Long
            13 -> inputDisable = _fieldValue as Boolean
            14 -> rootText = _fieldValue as String
            15 -> childText = _fieldValue as String
            16 -> count = _fieldValue as Long
            17 -> title = _fieldValue as String
            18 -> giveupText = _fieldValue as String
            19 -> hasNoteAccess = _fieldValue as Boolean
            20 -> disableJumpEmote = _fieldValue as Boolean
            21 -> emptyBackgroundTextPlain = _fieldValue as String
            22 -> emptyBackgroundTextHighlight = _fieldValue as String
            23 -> emptyBackgroundUri = _fieldValue as String
            24 -> supportFilterTags = (supportFilterTags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.SubjectControl.FilterTag> }
        }
    }

    return SubjectControl(upMid, isAssist, readOnly, hasVoteAccess,
        hasLotteryAccess, hasFoldedReply, bgText, upBlocked,
        hasActivityAccess, showTitle, showUpAction, switcherType,
        inputDisable, rootText, childText, count,
        title, giveupText, hasNoteAccess, disableJumpEmote,
        emptyBackgroundTextPlain, emptyBackgroundTextHighlight, emptyBackgroundUri, pbandk.ListWithSize.Builder.fixed(supportFilterTags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubjectControlFilterTag")
public fun SubjectControl.FilterTag?.orDefault(): bilibili.main.community.reply.v1.SubjectControl.FilterTag = this ?: SubjectControl.FilterTag.defaultInstance

private fun SubjectControl.FilterTag.protoMergeImpl(plus: pbandk.Message?): SubjectControl.FilterTag = (plus as? SubjectControl.FilterTag)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubjectControl.FilterTag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubjectControl.FilterTag {
    var name = ""
    var eventId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> eventId = _fieldValue as String
        }
    }

    return SubjectControl.FilterTag(name, eventId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestEmotesReq")
public fun SuggestEmotesReq?.orDefault(): bilibili.main.community.reply.v1.SuggestEmotesReq = this ?: SuggestEmotesReq.defaultInstance

private fun SuggestEmotesReq.protoMergeImpl(plus: pbandk.Message?): SuggestEmotesReq = (plus as? SuggestEmotesReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestEmotesReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestEmotesReq {
    var oid = 0L
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> type = _fieldValue as Long
        }
    }

    return SuggestEmotesReq(oid, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestEmotesResp")
public fun SuggestEmotesResp?.orDefault(): bilibili.main.community.reply.v1.SuggestEmotesResp = this ?: SuggestEmotesResp.defaultInstance

private fun SuggestEmotesResp.protoMergeImpl(plus: pbandk.Message?): SuggestEmotesResp = (plus as? SuggestEmotesResp)?.let {
    it.copy(
        emotes = emotes + plus.emotes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestEmotesResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestEmotesResp {
    var emotes: pbandk.ListWithSize.Builder<bilibili.main.community.reply.v1.Emote>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> emotes = (emotes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.main.community.reply.v1.Emote> }
        }
    }

    return SuggestEmotesResp(pbandk.ListWithSize.Builder.fixed(emotes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopic")
public fun Topic?.orDefault(): bilibili.main.community.reply.v1.Topic = this ?: Topic.defaultInstance

private fun Topic.protoMergeImpl(plus: pbandk.Message?): Topic = (plus as? Topic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Topic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Topic {
    var link = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> link = _fieldValue as String
            2 -> id = _fieldValue as Long
        }
    }

    return Topic(link, id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUGCVideoSearchItem")
public fun UGCVideoSearchItem?.orDefault(): bilibili.main.community.reply.v1.UGCVideoSearchItem = this ?: UGCVideoSearchItem.defaultInstance

private fun UGCVideoSearchItem.protoMergeImpl(plus: pbandk.Message?): UGCVideoSearchItem = (plus as? UGCVideoSearchItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UGCVideoSearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UGCVideoSearchItem {
    var title = ""
    var upNickname = ""
    var duration = 0L
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> upNickname = _fieldValue as String
            3 -> duration = _fieldValue as Long
            4 -> cover = _fieldValue as String
        }
    }

    return UGCVideoSearchItem(title, upNickname, duration, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpSelection")
public fun UpSelection?.orDefault(): bilibili.main.community.reply.v1.UpSelection = this ?: UpSelection.defaultInstance

private fun UpSelection.protoMergeImpl(plus: pbandk.Message?): UpSelection = (plus as? UpSelection)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpSelection.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpSelection {
    var pendingCount = 0L
    var ignoreCount = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pendingCount = _fieldValue as Long
            2 -> ignoreCount = _fieldValue as Long
        }
    }

    return UpSelection(pendingCount, ignoreCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUrl")
public fun Url?.orDefault(): bilibili.main.community.reply.v1.Url = this ?: Url.defaultInstance

private fun Url.protoMergeImpl(plus: pbandk.Message?): Url = (plus as? Url)?.let {
    it.copy(
        extra = extra?.plus(plus.extra) ?: plus.extra,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Url.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Url {
    var title = ""
    var state = 0L
    var prefixIcon = ""
    var appUrlSchema = ""
    var appName = ""
    var appPackageName = ""
    var clickReport = ""
    var isHalfScreen = false
    var exposureReport = ""
    var extra: bilibili.main.community.reply.v1.Url.Extra? = null
    var underline = false
    var matchOnce = false
    var pcUrl = ""
    var iconPosition = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> state = _fieldValue as Long
            3 -> prefixIcon = _fieldValue as String
            4 -> appUrlSchema = _fieldValue as String
            5 -> appName = _fieldValue as String
            6 -> appPackageName = _fieldValue as String
            7 -> clickReport = _fieldValue as String
            8 -> isHalfScreen = _fieldValue as Boolean
            9 -> exposureReport = _fieldValue as String
            10 -> extra = _fieldValue as bilibili.main.community.reply.v1.Url.Extra
            11 -> underline = _fieldValue as Boolean
            12 -> matchOnce = _fieldValue as Boolean
            13 -> pcUrl = _fieldValue as String
            14 -> iconPosition = _fieldValue as Int
        }
    }

    return Url(title, state, prefixIcon, appUrlSchema,
        appName, appPackageName, clickReport, isHalfScreen,
        exposureReport, extra, underline, matchOnce,
        pcUrl, iconPosition, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUrlExtra")
public fun Url.Extra?.orDefault(): bilibili.main.community.reply.v1.Url.Extra = this ?: Url.Extra.defaultInstance

private fun Url.Extra.protoMergeImpl(plus: pbandk.Message?): Url.Extra = (plus as? Url.Extra)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Url.Extra.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Url.Extra {
    var goodsItemId = 0L
    var goodsPrefetchedCache = ""
    var goodsShowType = 0
    var isWordSearch = false
    var goodsCmControl = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> goodsItemId = _fieldValue as Long
            2 -> goodsPrefetchedCache = _fieldValue as String
            3 -> goodsShowType = _fieldValue as Int
            4 -> isWordSearch = _fieldValue as Boolean
            5 -> goodsCmControl = _fieldValue as Long
        }
    }

    return Url.Extra(goodsItemId, goodsPrefetchedCache, goodsShowType, isWordSearch,
        goodsCmControl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserCallbackReply")
public fun UserCallbackReply?.orDefault(): bilibili.main.community.reply.v1.UserCallbackReply = this ?: UserCallbackReply.defaultInstance

private fun UserCallbackReply.protoMergeImpl(plus: pbandk.Message?): UserCallbackReply = (plus as? UserCallbackReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserCallbackReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserCallbackReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return UserCallbackReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserCallbackReq")
public fun UserCallbackReq?.orDefault(): bilibili.main.community.reply.v1.UserCallbackReq = this ?: UserCallbackReq.defaultInstance

private fun UserCallbackReq.protoMergeImpl(plus: pbandk.Message?): UserCallbackReq = (plus as? UserCallbackReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserCallbackReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserCallbackReq {
    var mid = 0L
    var scene: bilibili.main.community.reply.v1.UserCallbackScene = bilibili.main.community.reply.v1.UserCallbackScene.fromValue(0)
    var action: bilibili.main.community.reply.v1.UserCallbackAction = bilibili.main.community.reply.v1.UserCallbackAction.fromValue(0)
    var oid = 0L
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> scene = _fieldValue as bilibili.main.community.reply.v1.UserCallbackScene
            3 -> action = _fieldValue as bilibili.main.community.reply.v1.UserCallbackAction
            4 -> oid = _fieldValue as Long
            5 -> type = _fieldValue as Long
        }
    }

    return UserCallbackReq(mid, scene, action, oid,
        type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoSearchItem")
public fun VideoSearchItem?.orDefault(): bilibili.main.community.reply.v1.VideoSearchItem = this ?: VideoSearchItem.defaultInstance

private fun VideoSearchItem.protoMergeImpl(plus: pbandk.Message?): VideoSearchItem = (plus as? VideoSearchItem)?.let {
    it.copy(
        videoItem = when {
            videoItem is VideoSearchItem.VideoItem.Ugc && plus.videoItem is VideoSearchItem.VideoItem.Ugc ->
                VideoSearchItem.VideoItem.Ugc(videoItem.value + plus.videoItem.value)
            videoItem is VideoSearchItem.VideoItem.Pgc && plus.videoItem is VideoSearchItem.VideoItem.Pgc ->
                VideoSearchItem.VideoItem.Pgc(videoItem.value + plus.videoItem.value)
            else ->
                plus.videoItem ?: videoItem
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoSearchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoSearchItem {
    var type: bilibili.main.community.reply.v1.SearchItemVideoSubType = bilibili.main.community.reply.v1.SearchItemVideoSubType.fromValue(0)
    var videoItem: VideoSearchItem.VideoItem<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.main.community.reply.v1.SearchItemVideoSubType
            2 -> videoItem = VideoSearchItem.VideoItem.Ugc(_fieldValue as bilibili.main.community.reply.v1.UGCVideoSearchItem)
            3 -> videoItem = VideoSearchItem.VideoItem.Pgc(_fieldValue as bilibili.main.community.reply.v1.PGCVideoSearchItem)
        }
    }

    return VideoSearchItem(type, videoItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVote")
public fun Vote?.orDefault(): bilibili.main.community.reply.v1.Vote = this ?: Vote.defaultInstance

private fun Vote.protoMergeImpl(plus: pbandk.Message?): Vote = (plus as? Vote)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Vote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Vote {
    var id = 0L
    var title = ""
    var count = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> count = _fieldValue as Long
        }
    }

    return Vote(id, title, count, unknownFields)
}
