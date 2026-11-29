@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dynamic.common

@pbandk.Export
public sealed class AtGroupType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.AtGroupType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AtGroupType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : AtGroupType(0, "AT_GROUP_TYPE_DEFAULT")
    public object RECENT : AtGroupType(1, "AT_GROUP_TYPE_RECENT")
    public object FOLLOW : AtGroupType(2, "AT_GROUP_TYPE_FOLLOW")
    public object FANS : AtGroupType(3, "AT_GROUP_TYPE_FANS")
    public object OTHERS : AtGroupType(4, "AT_GROUP_TYPE_OTHERS")
    public class UNRECOGNIZED(value: Int) : AtGroupType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.AtGroupType> {
        public val values: List<bilibili.dynamic.common.AtGroupType> by lazy { listOf(DEFAULT, RECENT, FOLLOW, FANS, OTHERS) }
        override fun fromValue(value: Int): bilibili.dynamic.common.AtGroupType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.AtGroupType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AtGroupType with name: $name")
    }
}

@pbandk.Export
public sealed class AttachCardType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.AttachCardType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AttachCardType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ATTACH_CARD_NONE : AttachCardType(0, "ATTACH_CARD_NONE")
    public object ATTACH_CARD_GOODS : AttachCardType(1, "ATTACH_CARD_GOODS")
    public object ATTACH_CARD_VOTE : AttachCardType(2, "ATTACH_CARD_VOTE")
    public object ATTACH_CARD_UGC : AttachCardType(3, "ATTACH_CARD_UGC")
    public object ATTACH_CARD_ACTIVITY : AttachCardType(4, "ATTACH_CARD_ACTIVITY")
    public object ATTACH_CARD_OFFICIAL_ACTIVITY : AttachCardType(5, "ATTACH_CARD_OFFICIAL_ACTIVITY")
    public object ATTACH_CARD_TOPIC : AttachCardType(6, "ATTACH_CARD_TOPIC")
    public object ATTACH_CARD_OGV : AttachCardType(7, "ATTACH_CARD_OGV")
    public object ATTACH_CARD_AUTO_OGV : AttachCardType(8, "ATTACH_CARD_AUTO_OGV")
    public object ATTACH_CARD_GAME : AttachCardType(9, "ATTACH_CARD_GAME")
    public object ATTACH_CARD_MANGA : AttachCardType(10, "ATTACH_CARD_MANGA")
    public object ATTACH_CARD_DECORATION : AttachCardType(11, "ATTACH_CARD_DECORATION")
    public object ATTACH_CARD_MATCH : AttachCardType(12, "ATTACH_CARD_MATCH")
    public object ATTACH_CARD_PUGV : AttachCardType(13, "ATTACH_CARD_PUGV")
    public object ATTACH_CARD_RESERVE : AttachCardType(14, "ATTACH_CARD_RESERVE")
    public object ATTACH_CARD_UP_TOPIC : AttachCardType(15, "ATTACH_CARD_UP_TOPIC")
    public object ATTACH_CARD_UP_ACTIVITY : AttachCardType(16, "ATTACH_CARD_UP_ACTIVITY")
    public object ATTACH_CARD_UP_MAOER : AttachCardType(17, "ATTACH_CARD_UP_MAOER")
    public object ATTACH_CARD_MEMBER_GOODS : AttachCardType(18, "ATTACH_CARD_MEMBER_GOODS")
    public object ATTACH_CARD_MAN_TIAN_XING : AttachCardType(19, "ATTACH_CARD_MAN_TIAN_XING")
    public object ATTACH_CARD_LOTTERY : AttachCardType(20, "ATTACH_CARD_LOTTERY")
    public class UNRECOGNIZED(value: Int) : AttachCardType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.AttachCardType> {
        public val values: List<bilibili.dynamic.common.AttachCardType> by lazy { listOf(ATTACH_CARD_NONE, ATTACH_CARD_GOODS, ATTACH_CARD_VOTE, ATTACH_CARD_UGC, ATTACH_CARD_ACTIVITY, ATTACH_CARD_OFFICIAL_ACTIVITY, ATTACH_CARD_TOPIC, ATTACH_CARD_OGV, ATTACH_CARD_AUTO_OGV, ATTACH_CARD_GAME, ATTACH_CARD_MANGA, ATTACH_CARD_DECORATION, ATTACH_CARD_MATCH, ATTACH_CARD_PUGV, ATTACH_CARD_RESERVE, ATTACH_CARD_UP_TOPIC, ATTACH_CARD_UP_ACTIVITY, ATTACH_CARD_UP_MAOER, ATTACH_CARD_MEMBER_GOODS, ATTACH_CARD_MAN_TIAN_XING, ATTACH_CARD_LOTTERY) }
        override fun fromValue(value: Int): bilibili.dynamic.common.AttachCardType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.AttachCardType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AttachCardType with name: $name")
    }
}

@pbandk.Export
public sealed class ContentType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.ContentType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ContentType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ContentType(0, "CONTENT_TYPE_NONE")
    public object TEXT : ContentType(1, "TEXT")
    public object AT : ContentType(2, "AT")
    public object LOTTERY : ContentType(3, "LOTTERY")
    public object VOTE : ContentType(4, "VOTE")
    public object TOPIC : ContentType(5, "TOPIC")
    public object GOODS : ContentType(6, "GOODS")
    public object BV : ContentType(7, "BV")
    public object AV : ContentType(8, "AV")
    public object EMOJI : ContentType(9, "EMOJI")
    public object USER : ContentType(10, "USER")
    public object CV : ContentType(11, "CV")
    public object VC : ContentType(12, "VC")
    public object WEB : ContentType(13, "WEB")
    public object TAOBAO : ContentType(14, "TAOBAO")
    public object MAIL : ContentType(15, "MAIL")
    public object OGV_SEASON : ContentType(16, "OGV_SEASON")
    public object OGV_EP : ContentType(17, "OGV_EP")
    public class UNRECOGNIZED(value: Int) : ContentType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.ContentType> {
        public val values: List<bilibili.dynamic.common.ContentType> by lazy { listOf(NONE, TEXT, AT, LOTTERY, VOTE, TOPIC, GOODS, BV, AV, EMOJI, USER, CV, VC, WEB, TAOBAO, MAIL, OGV_SEASON, OGV_EP) }
        override fun fromValue(value: Int): bilibili.dynamic.common.ContentType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.ContentType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ContentType with name: $name")
    }
}

@pbandk.Export
public sealed class CreateInitCheckScene(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.CreateInitCheckScene && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CreateInitCheckScene.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INVALID : CreateInitCheckScene(0, "CREATE_INIT_CHECK_SCENE_INVALID")
    public object NORMAL : CreateInitCheckScene(1, "CREATE_INIT_CHECK_SCENE_NORMAL")
    public object REPOST : CreateInitCheckScene(2, "CREATE_INIT_CHECK_SCENE_REPOST")
    public object SHARE : CreateInitCheckScene(3, "CREATE_INIT_CHECK_SCENE_SHARE")
    public object RESERVE_SHARE : CreateInitCheckScene(4, "CREATE_INIT_CHECK_SCENE_RESERVE_SHARE")
    public object ARTICLE : CreateInitCheckScene(5, "CREATE_INIT_CHECK_SCENE_ARTICLE")
    public class UNRECOGNIZED(value: Int) : CreateInitCheckScene(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.CreateInitCheckScene> {
        public val values: List<bilibili.dynamic.common.CreateInitCheckScene> by lazy { listOf(INVALID, NORMAL, REPOST, SHARE, RESERVE_SHARE, ARTICLE) }
        override fun fromValue(value: Int): bilibili.dynamic.common.CreateInitCheckScene = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.CreateInitCheckScene = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CreateInitCheckScene with name: $name")
    }
}

@pbandk.Export
public sealed class CreateScene(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.CreateScene && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CreateScene.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INVALID : CreateScene(0, "CREATE_SCENE_INVALID")
    public object CREATE_WORD : CreateScene(1, "CREATE_SCENE_CREATE_WORD")
    public object CREATE_DRAW : CreateScene(2, "CREATE_SCENE_CREATE_DRAW")
    public object CREATE_DYN_VIDEO : CreateScene(3, "CREATE_SCENE_CREATE_DYN_VIDEO")
    public object REPOST : CreateScene(4, "CREATE_SCENE_REPOST")
    public object SHARE_BIZ : CreateScene(5, "CREATE_SCENE_SHARE_BIZ")
    public object SHARE_PAGE : CreateScene(6, "CREATE_SCENE_SHARE_PAGE")
    public object SHARE_PROGRAM : CreateScene(7, "CREATE_SCENE_SHARE_PROGRAM")
    public object REPLY_SYNC : CreateScene(8, "CREATE_SCENE_REPLY_SYNC")
    public object REPLY_CREATE_ACTIVITY : CreateScene(9, "CREATE_SCENE_REPLY_CREATE_ACTIVITY")
    public object CREATE_AD : CreateScene(10, "CREATE_SCENE_CREATE_AD")
    public object CREATE_LIVE_RCMD : CreateScene(11, "CREATE_SCENE_CREATE_LIVE_RCMD")
    public object CREATE_ARTICLE : CreateScene(12, "CREATE_SCENE_CREATE_ARTICLE")
    public class UNRECOGNIZED(value: Int) : CreateScene(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.CreateScene> {
        public val values: List<bilibili.dynamic.common.CreateScene> by lazy { listOf(INVALID, CREATE_WORD, CREATE_DRAW, CREATE_DYN_VIDEO, REPOST, SHARE_BIZ, SHARE_PAGE, SHARE_PROGRAM, REPLY_SYNC, REPLY_CREATE_ACTIVITY, CREATE_AD, CREATE_LIVE_RCMD, CREATE_ARTICLE) }
        override fun fromValue(value: Int): bilibili.dynamic.common.CreateScene = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.CreateScene = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CreateScene with name: $name")
    }
}

@pbandk.Export
public sealed class OnlyFansOptionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.OnlyFansOptionType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OnlyFansOptionType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ONLY_FANS_OPTION_NONE : OnlyFansOptionType(0, "ONLY_FANS_OPTION_NONE")
    public object ONLY_FANS_OPTION_UPOWER : OnlyFansOptionType(1, "ONLY_FANS_OPTION_UPOWER")
    public object ONLY_FANS_OPTION_HIGH_UPOWER : OnlyFansOptionType(2, "ONLY_FANS_OPTION_HIGH_UPOWER")
    public class UNRECOGNIZED(value: Int) : OnlyFansOptionType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.OnlyFansOptionType> {
        public val values: List<bilibili.dynamic.common.OnlyFansOptionType> by lazy { listOf(ONLY_FANS_OPTION_NONE, ONLY_FANS_OPTION_UPOWER, ONLY_FANS_OPTION_HIGH_UPOWER) }
        override fun fromValue(value: Int): bilibili.dynamic.common.OnlyFansOptionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.OnlyFansOptionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OnlyFansOptionType with name: $name")
    }
}

@pbandk.Export
public sealed class OpusBizType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.OpusBizType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OpusBizType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : OpusBizType(0, "DEFAULT")
    public object VIDEO : OpusBizType(1, "VIDEO")
    public object RESERVE : OpusBizType(2, "RESERVE")
    public object BIZ_VOTE : OpusBizType(3, "BIZ_VOTE")
    public object LIVE : OpusBizType(4, "LIVE")
    public object BIZ_LOTTERY : OpusBizType(5, "BIZ_LOTTERY")
    public object MATCH : OpusBizType(6, "MATCH")
    public object BIZ_GOODS : OpusBizType(7, "BIZ_GOODS")
    public object OGV_SS : OpusBizType(8, "OGV_SS")
    public object BIZ_OGV_EP : OpusBizType(9, "BIZ_OGV_EP")
    public object MANGA : OpusBizType(10, "MANGA")
    public object CHEESE : OpusBizType(11, "CHEESE")
    public object VIDEO_TS : OpusBizType(12, "VIDEO_TS")
    public object BIZ_AT : OpusBizType(13, "BIZ_AT")
    public object HASH_TAG : OpusBizType(14, "HASH_TAG")
    public object BIZ_CV : OpusBizType(15, "BIZ_CV")
    public object URL : OpusBizType(16, "URL")
    public object BIZ_MAIL : OpusBizType(17, "BIZ_MAIL")
    public object LBS : OpusBizType(18, "LBS")
    public object ACTIVITY : OpusBizType(19, "ACTIVITY")
    public object BIZ_ATTACH_CARD_OFFICIAL_ACTIVITY : OpusBizType(20, "BIZ_ATTACH_CARD_OFFICIAL_ACTIVITY")
    public object GAME : OpusBizType(21, "GAME")
    public object DECORATION : OpusBizType(22, "DECORATION")
    public object UP_TOPIC : OpusBizType(23, "UP_TOPIC")
    public object UP_ACTIVITY : OpusBizType(24, "UP_ACTIVITY")
    public object UP_MAOER : OpusBizType(25, "UP_MAOER")
    public object MEMBER_GOODS : OpusBizType(26, "MEMBER_GOODS")
    public object OPENMALL_UP_ITEMS : OpusBizType(27, "OPENMALL_UP_ITEMS")
    public object MUSIC : OpusBizType(29, "MUSIC")
    public class UNRECOGNIZED(value: Int) : OpusBizType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.OpusBizType> {
        public val values: List<bilibili.dynamic.common.OpusBizType> by lazy { listOf(DEFAULT, VIDEO, RESERVE, BIZ_VOTE, LIVE, BIZ_LOTTERY, MATCH, BIZ_GOODS, OGV_SS, BIZ_OGV_EP, MANGA, CHEESE, VIDEO_TS, BIZ_AT, HASH_TAG, BIZ_CV, URL, BIZ_MAIL, LBS, ACTIVITY, BIZ_ATTACH_CARD_OFFICIAL_ACTIVITY, GAME, DECORATION, UP_TOPIC, UP_ACTIVITY, UP_MAOER, MEMBER_GOODS, OPENMALL_UP_ITEMS, MUSIC) }
        override fun fromValue(value: Int): bilibili.dynamic.common.OpusBizType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.OpusBizType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OpusBizType with name: $name")
    }
}

@pbandk.Export
public sealed class OpusSource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.OpusSource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OpusSource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT_SOURCE : OpusSource(0, "DEFAULT_SOURCE")
    public object ALBUM : OpusSource(1, "ALBUM")
    public object ARTICLE : OpusSource(2, "ARTICLE")
    public object NOTE : OpusSource(3, "NOTE")
    public object OGV_COMMENT : OpusSource(4, "OGV_COMMENT")
    public object ARTICLE_H5 : OpusSource(5, "ARTICLE_H5")
    public object WORD : OpusSource(6, "WORD")
    public class UNRECOGNIZED(value: Int) : OpusSource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.OpusSource> {
        public val values: List<bilibili.dynamic.common.OpusSource> by lazy { listOf(DEFAULT_SOURCE, ALBUM, ARTICLE, NOTE, OGV_COMMENT, ARTICLE_H5, WORD) }
        override fun fromValue(value: Int): bilibili.dynamic.common.OpusSource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.OpusSource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OpusSource with name: $name")
    }
}

@pbandk.Export
public sealed class ReserveSource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.ReserveSource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ReserveSource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NEW : ReserveSource(0, "RESERVE_SOURCE_NEW")
    public object ASSOCIATED : ReserveSource(1, "RESERVE_SOURCE_ASSOCIATED")
    public class UNRECOGNIZED(value: Int) : ReserveSource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.ReserveSource> {
        public val values: List<bilibili.dynamic.common.ReserveSource> by lazy { listOf(NEW, ASSOCIATED) }
        override fun fromValue(value: Int): bilibili.dynamic.common.ReserveSource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.ReserveSource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ReserveSource with name: $name")
    }
}

@pbandk.Export
public sealed class UpPermissionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.UpPermissionType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UpPermissionType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : UpPermissionType(0, "UP_PERMISSION_TYPE_NONE")
    public object LOTTERY : UpPermissionType(1, "UP_PERMISSION_TYPE_LOTTERY")
    public object CLIP_PUBLISHED : UpPermissionType(2, "UP_PERMISSION_TYPE_CLIP_PUBLISHED")
    public object UGC_ATTACH_CARD : UpPermissionType(3, "UP_PERMISSION_TYPE_UGC_ATTACH_CARD")
    public object GOODS_ATTACH_CARD : UpPermissionType(4, "UP_PERMISSION_TYPE_GOODS_ATTACH_CARD")
    public object CHOOSE_COMMENT : UpPermissionType(5, "UP_PERMISSION_TYPE_CHOOSE_COMMENT")
    public object CONTROL_COMMENT : UpPermissionType(6, "UP_PERMISSION_TYPE_CONTROL_COMMENT")
    public object CONTROL_DANMU : UpPermissionType(7, "UP_PERMISSION_TYPE_CONTROL_DANMU")
    public object VIDEO_RESERVE : UpPermissionType(8, "UP_PERMISSION_TYPE_VIDEO_RESERVE")
    public object LIVE_RESERVE : UpPermissionType(9, "UP_PERMISSION_TYPE_LIVE_RESERVE")
    public object BIZ_LINK : UpPermissionType(10, "UP_PERMISSION_TYPE_BIZ_LINK")
    public object COMMERCIAL : UpPermissionType(11, "UP_PERMISSION_TYPE_COMMERCIAL")
    public object BIG_COVER : UpPermissionType(12, "UP_PERMISSION_TYPE_BIG_COVER")
    public class UNRECOGNIZED(value: Int) : UpPermissionType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.UpPermissionType> {
        public val values: List<bilibili.dynamic.common.UpPermissionType> by lazy { listOf(NONE, LOTTERY, CLIP_PUBLISHED, UGC_ATTACH_CARD, GOODS_ATTACH_CARD, CHOOSE_COMMENT, CONTROL_COMMENT, CONTROL_DANMU, VIDEO_RESERVE, LIVE_RESERVE, BIZ_LINK, COMMERCIAL, BIG_COVER) }
        override fun fromValue(value: Int): bilibili.dynamic.common.UpPermissionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.common.UpPermissionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UpPermissionType with name: $name")
    }
}

@pbandk.Export
public data class Article(
    val categoryId: Long = 0L,
    val listId: Long = 0L,
    val originality: Int = 0,
    val reproduced: Int = 0,
    val cover: List<bilibili.dynamic.common.Pic> = emptyList(),
    val bizTags: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Article = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Article> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Article> {
        public val defaultInstance: bilibili.dynamic.common.Article by lazy { bilibili.dynamic.common.Article() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Article = bilibili.dynamic.common.Article.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Article> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Article",
            messageClass = bilibili.dynamic.common.Article::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "category_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "categoryId",
                        value = bilibili.dynamic.common.Article::categoryId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "listId",
                        value = bilibili.dynamic.common.Article::listId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "originality",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "originality",
                        value = bilibili.dynamic.common.Article::originality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reproduced",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reproduced",
                        value = bilibili.dynamic.common.Article::reproduced
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.Pic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Pic.Companion)),
                        jsonName = "cover",
                        value = bilibili.dynamic.common.Article::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_tags",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "bizTags",
                        value = bilibili.dynamic.common.Article::bizTags
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtGroup(
    val groupType: bilibili.dynamic.common.AtGroupType = bilibili.dynamic.common.AtGroupType.fromValue(0),
    val groupName: String = "",
    val items: List<bilibili.dynamic.common.AtItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.AtGroup = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtGroup> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.AtGroup> {
        public val defaultInstance: bilibili.dynamic.common.AtGroup by lazy { bilibili.dynamic.common.AtGroup() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.AtGroup = bilibili.dynamic.common.AtGroup.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtGroup> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.AtGroup",
            messageClass = bilibili.dynamic.common.AtGroup::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.AtGroupType.Companion),
                        jsonName = "groupType",
                        value = bilibili.dynamic.common.AtGroup::groupType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupName",
                        value = bilibili.dynamic.common.AtGroup::groupName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.AtItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.AtItem.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.common.AtGroup::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtItem(
    val uid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val fans: Int = 0,
    val officialVerifyType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.AtItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.AtItem> {
        public val defaultInstance: bilibili.dynamic.common.AtItem by lazy { bilibili.dynamic.common.AtItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.AtItem = bilibili.dynamic.common.AtItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.AtItem",
            messageClass = bilibili.dynamic.common.AtItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.common.AtItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.common.AtItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.common.AtItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.dynamic.common.AtItem::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialVerifyType",
                        value = bilibili.dynamic.common.AtItem::officialVerifyType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtListReq(
    val uid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.AtListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.AtListReq> {
        public val defaultInstance: bilibili.dynamic.common.AtListReq by lazy { bilibili.dynamic.common.AtListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.AtListReq = bilibili.dynamic.common.AtListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.AtListReq",
            messageClass = bilibili.dynamic.common.AtListReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.common.AtListReq::uid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtListRsp(
    val groups: List<bilibili.dynamic.common.AtGroup> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.AtListRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtListRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.AtListRsp> {
        public val defaultInstance: bilibili.dynamic.common.AtListRsp by lazy { bilibili.dynamic.common.AtListRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.AtListRsp = bilibili.dynamic.common.AtListRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtListRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.AtListRsp",
            messageClass = bilibili.dynamic.common.AtListRsp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "groups",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.AtGroup>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.AtGroup.Companion)),
                        jsonName = "groups",
                        value = bilibili.dynamic.common.AtListRsp::groups
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtSearchReq(
    val uid: Long = 0L,
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.AtSearchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtSearchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.AtSearchReq> {
        public val defaultInstance: bilibili.dynamic.common.AtSearchReq by lazy { bilibili.dynamic.common.AtSearchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.AtSearchReq = bilibili.dynamic.common.AtSearchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.AtSearchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.AtSearchReq",
            messageClass = bilibili.dynamic.common.AtSearchReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.common.AtSearchReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.dynamic.common.AtSearchReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BottomBusiness(
    val rid: Long = 0L,
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.BottomBusiness = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.BottomBusiness> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.BottomBusiness> {
        public val defaultInstance: bilibili.dynamic.common.BottomBusiness by lazy { bilibili.dynamic.common.BottomBusiness() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.BottomBusiness = bilibili.dynamic.common.BottomBusiness.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.BottomBusiness> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.BottomBusiness",
            messageClass = bilibili.dynamic.common.BottomBusiness::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.dynamic.common.BottomBusiness::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.dynamic.common.BottomBusiness::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardParagraph(
    val card: bilibili.dynamic.common.LinkNode? = null,
    val defaultText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CardParagraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CardParagraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CardParagraph> {
        public val defaultInstance: bilibili.dynamic.common.CardParagraph by lazy { bilibili.dynamic.common.CardParagraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CardParagraph = bilibili.dynamic.common.CardParagraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CardParagraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CardParagraph",
            messageClass = bilibili.dynamic.common.CardParagraph::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LinkNode.Companion),
                        jsonName = "card",
                        value = bilibili.dynamic.common.CardParagraph::card
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "defaultText",
                        value = bilibili.dynamic.common.CardParagraph::defaultText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CodeParagraph(
    val lang: String = "",
    val content: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CodeParagraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CodeParagraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CodeParagraph> {
        public val defaultInstance: bilibili.dynamic.common.CodeParagraph by lazy { bilibili.dynamic.common.CodeParagraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CodeParagraph = bilibili.dynamic.common.CodeParagraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CodeParagraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CodeParagraph",
            messageClass = bilibili.dynamic.common.CodeParagraph::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lang",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lang",
                        value = bilibili.dynamic.common.CodeParagraph::lang
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.dynamic.common.CodeParagraph::content
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Colors(
    val colorDay: String = "",
    val colorNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Colors = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Colors> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Colors> {
        public val defaultInstance: bilibili.dynamic.common.Colors by lazy { bilibili.dynamic.common.Colors() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Colors = bilibili.dynamic.common.Colors.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Colors> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Colors",
            messageClass = bilibili.dynamic.common.Colors::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_day",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "colorDay",
                        value = bilibili.dynamic.common.Colors::colorDay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_night",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "colorNight",
                        value = bilibili.dynamic.common.Colors::colorNight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateActivity(
    val activityId: Long = 0L,
    val activityState: Int = 0,
    val isNewActivity: Int = 0,
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateActivity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateActivity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateActivity> {
        public val defaultInstance: bilibili.dynamic.common.CreateActivity by lazy { bilibili.dynamic.common.CreateActivity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateActivity = bilibili.dynamic.common.CreateActivity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateActivity> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateActivity",
            messageClass = bilibili.dynamic.common.CreateActivity::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.dynamic.common.CreateActivity::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "activityState",
                        value = bilibili.dynamic.common.CreateActivity::activityState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_new_activity",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isNewActivity",
                        value = bilibili.dynamic.common.CreateActivity::isNewActivity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.dynamic.common.CreateActivity::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateAttachCard(
    val goods: bilibili.dynamic.common.CreateGoodsCard? = null,
    val commonCard: bilibili.dynamic.common.CreateCommonAttachCard? = null,
    val commercial: bilibili.dynamic.common.CreateCommercialCard? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateAttachCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateAttachCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateAttachCard> {
        public val defaultInstance: bilibili.dynamic.common.CreateAttachCard by lazy { bilibili.dynamic.common.CreateAttachCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateAttachCard = bilibili.dynamic.common.CreateAttachCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateAttachCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateAttachCard",
            messageClass = bilibili.dynamic.common.CreateAttachCard::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateGoodsCard.Companion),
                        jsonName = "goods",
                        value = bilibili.dynamic.common.CreateAttachCard::goods
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "common_card",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateCommonAttachCard.Companion),
                        jsonName = "commonCard",
                        value = bilibili.dynamic.common.CreateAttachCard::commonCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateCommercialCard.Companion),
                        jsonName = "commercial",
                        value = bilibili.dynamic.common.CreateAttachCard::commercial
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateCheckResp(
    val setting: bilibili.dynamic.common.PublishSetting? = null,
    val permission: bilibili.dynamic.common.UpPermission? = null,
    val shareInfo: bilibili.dynamic.common.ShareChannel? = null,
    val yellowBar: bilibili.dynamic.common.PublishYellowBar? = null,
    val plusRedDot: bilibili.dynamic.common.PlusRedDot? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateCheckResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCheckResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateCheckResp> {
        public val defaultInstance: bilibili.dynamic.common.CreateCheckResp by lazy { bilibili.dynamic.common.CreateCheckResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateCheckResp = bilibili.dynamic.common.CreateCheckResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCheckResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateCheckResp",
            messageClass = bilibili.dynamic.common.CreateCheckResp::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "setting",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PublishSetting.Companion),
                        jsonName = "setting",
                        value = bilibili.dynamic.common.CreateCheckResp::setting
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "permission",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.UpPermission.Companion),
                        jsonName = "permission",
                        value = bilibili.dynamic.common.CreateCheckResp::permission
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_info",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareChannel.Companion),
                        jsonName = "shareInfo",
                        value = bilibili.dynamic.common.CreateCheckResp::shareInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "yellow_bar",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PublishYellowBar.Companion),
                        jsonName = "yellowBar",
                        value = bilibili.dynamic.common.CreateCheckResp::yellowBar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plus_red_dot",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PlusRedDot.Companion),
                        jsonName = "plusRedDot",
                        value = bilibili.dynamic.common.CreateCheckResp::plusRedDot
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateCommercialCard(
    val commercialEntityType: Long = 0L,
    val commercialEntityId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateCommercialCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCommercialCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateCommercialCard> {
        public val defaultInstance: bilibili.dynamic.common.CreateCommercialCard by lazy { bilibili.dynamic.common.CreateCommercialCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateCommercialCard = bilibili.dynamic.common.CreateCommercialCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCommercialCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateCommercialCard",
            messageClass = bilibili.dynamic.common.CreateCommercialCard::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial_entity_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "commercialEntityType",
                        value = bilibili.dynamic.common.CreateCommercialCard::commercialEntityType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial_entity_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "commercialEntityId",
                        value = bilibili.dynamic.common.CreateCommercialCard::commercialEntityId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateCommonAttachCard(
    val type: bilibili.dynamic.common.AttachCardType = bilibili.dynamic.common.AttachCardType.fromValue(0),
    val bizId: Long = 0L,
    val reserveSource: Int = 0,
    val reserveLottery: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateCommonAttachCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCommonAttachCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateCommonAttachCard> {
        public val defaultInstance: bilibili.dynamic.common.CreateCommonAttachCard by lazy { bilibili.dynamic.common.CreateCommonAttachCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateCommonAttachCard = bilibili.dynamic.common.CreateCommonAttachCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateCommonAttachCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateCommonAttachCard",
            messageClass = bilibili.dynamic.common.CreateCommonAttachCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.AttachCardType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.common.CreateCommonAttachCard::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.dynamic.common.CreateCommonAttachCard::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_source",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reserveSource",
                        value = bilibili.dynamic.common.CreateCommonAttachCard::reserveSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_lottery",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reserveLottery",
                        value = bilibili.dynamic.common.CreateCommonAttachCard::reserveLottery
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateContent(
    val contents: List<bilibili.dynamic.common.CreateContentItem> = emptyList(),
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateContent> {
        public val defaultInstance: bilibili.dynamic.common.CreateContent by lazy { bilibili.dynamic.common.CreateContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateContent = bilibili.dynamic.common.CreateContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateContent",
            messageClass = bilibili.dynamic.common.CreateContent::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "contents",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreateContentItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContentItem.Companion)),
                        jsonName = "contents",
                        value = bilibili.dynamic.common.CreateContent::contents
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.CreateContent::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateContentItem(
    val rawText: String = "",
    val type: bilibili.dynamic.common.ContentType = bilibili.dynamic.common.ContentType.fromValue(0),
    val bizId: String = "",
    val goods: bilibili.dynamic.common.GoodsContent? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateContentItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateContentItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateContentItem> {
        public val defaultInstance: bilibili.dynamic.common.CreateContentItem by lazy { bilibili.dynamic.common.CreateContentItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateContentItem = bilibili.dynamic.common.CreateContentItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateContentItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateContentItem",
            messageClass = bilibili.dynamic.common.CreateContentItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "raw_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rawText",
                        value = bilibili.dynamic.common.CreateContentItem::rawText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.ContentType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.common.CreateContentItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bizId",
                        value = bilibili.dynamic.common.CreateContentItem::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.GoodsContent.Companion),
                        jsonName = "goods",
                        value = bilibili.dynamic.common.CreateContentItem::goods
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateDynVideo(
    val relationFrom: String = "",
    val bizFrom: Int = 0,
    val copyright: Int = 0,
    val noPublic: Int = 0,
    val noReprint: Int = 0,
    val source: String = "",
    val cover: String = "",
    val title: String = "",
    val tid: Long = 0L,
    val tag: String = "",
    val desc: String = "",
    val descFormatId: Long = 0L,
    val openElec: Int = 0,
    val dtime: Int = 0,
    val videos: List<bilibili.dynamic.common.DynVideoMultiP> = emptyList(),
    val watermark: bilibili.dynamic.common.DynVideoWatermark? = null,
    val missionId: Long = 0L,
    val dynamic: String = "",
    val dynamicExtension: String = "",
    val dynamicCtrl: String = "",
    val dynamicFrom: String = "",
    val lotteryId: Long = 0L,
    val vote: bilibili.dynamic.common.DynVideoVote? = null,
    val upSelectionReply: Boolean = false,
    val upCloseReply: Boolean = false,
    val upCloseDanmu: Boolean = false,
    val upFrom: Long = 0L,
    val duration: Long = 0L,
    val topicId: Long = 0L,
    val uploadId: String = "",
    val topicDetail: bilibili.dynamic.common.DynVideoTopic? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateDynVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateDynVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateDynVideo> {
        public val defaultInstance: bilibili.dynamic.common.CreateDynVideo by lazy { bilibili.dynamic.common.CreateDynVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateDynVideo = bilibili.dynamic.common.CreateDynVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateDynVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateDynVideo",
            messageClass = bilibili.dynamic.common.CreateDynVideo::class,
            messageCompanion = this,
            fields = buildList(31) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation_from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "relationFrom",
                        value = bilibili.dynamic.common.CreateDynVideo::relationFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizFrom",
                        value = bilibili.dynamic.common.CreateDynVideo::bizFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "copyright",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "copyright",
                        value = bilibili.dynamic.common.CreateDynVideo::copyright
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_public",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noPublic",
                        value = bilibili.dynamic.common.CreateDynVideo::noPublic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_reprint",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noReprint",
                        value = bilibili.dynamic.common.CreateDynVideo::noReprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "source",
                        value = bilibili.dynamic.common.CreateDynVideo::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.common.CreateDynVideo::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.CreateDynVideo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tid",
                        value = bilibili.dynamic.common.CreateDynVideo::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tag",
                        value = bilibili.dynamic.common.CreateDynVideo::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.common.CreateDynVideo::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_format_id",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "descFormatId",
                        value = bilibili.dynamic.common.CreateDynVideo::descFormatId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_elec",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "openElec",
                        value = bilibili.dynamic.common.CreateDynVideo::openElec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dtime",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dtime",
                        value = bilibili.dynamic.common.CreateDynVideo::dtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videos",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.DynVideoMultiP>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoMultiP.Companion)),
                        jsonName = "videos",
                        value = bilibili.dynamic.common.CreateDynVideo::videos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watermark",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoWatermark.Companion),
                        jsonName = "watermark",
                        value = bilibili.dynamic.common.CreateDynVideo::watermark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mission_id",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "missionId",
                        value = bilibili.dynamic.common.CreateDynVideo::missionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamic",
                        value = bilibili.dynamic.common.CreateDynVideo::dynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_extension",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicExtension",
                        value = bilibili.dynamic.common.CreateDynVideo::dynamicExtension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_ctrl",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicCtrl",
                        value = bilibili.dynamic.common.CreateDynVideo::dynamicCtrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_from",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicFrom",
                        value = bilibili.dynamic.common.CreateDynVideo::dynamicFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottery_id",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lotteryId",
                        value = bilibili.dynamic.common.CreateDynVideo::lotteryId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoVote.Companion),
                        jsonName = "vote",
                        value = bilibili.dynamic.common.CreateDynVideo::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_selection_reply",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upSelectionReply",
                        value = bilibili.dynamic.common.CreateDynVideo::upSelectionReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_close_reply",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upCloseReply",
                        value = bilibili.dynamic.common.CreateDynVideo::upCloseReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_close_danmu",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upCloseDanmu",
                        value = bilibili.dynamic.common.CreateDynVideo::upCloseDanmu
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_from",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upFrom",
                        value = bilibili.dynamic.common.CreateDynVideo::upFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.dynamic.common.CreateDynVideo::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_id",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "topicId",
                        value = bilibili.dynamic.common.CreateDynVideo::topicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upload_id",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uploadId",
                        value = bilibili.dynamic.common.CreateDynVideo::uploadId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_detail",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoTopic.Companion),
                        jsonName = "topicDetail",
                        value = bilibili.dynamic.common.CreateDynVideo::topicDetail
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateDynVideoResult(
    val aid: Long = 0L,
    val message: String = "",
    val submitactBanner: bilibili.dynamic.common.DynVideoSubmitActBanner? = null,
    val pushIntro: bilibili.dynamic.common.DynVideoPushIntro? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateDynVideoResult = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateDynVideoResult> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateDynVideoResult> {
        public val defaultInstance: bilibili.dynamic.common.CreateDynVideoResult by lazy { bilibili.dynamic.common.CreateDynVideoResult() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateDynVideoResult = bilibili.dynamic.common.CreateDynVideoResult.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateDynVideoResult> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateDynVideoResult",
            messageClass = bilibili.dynamic.common.CreateDynVideoResult::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.dynamic.common.CreateDynVideoResult::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.dynamic.common.CreateDynVideoResult::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "submitact_banner",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoSubmitActBanner.Companion),
                        jsonName = "submitactBanner",
                        value = bilibili.dynamic.common.CreateDynVideoResult::submitactBanner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "push_intro",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoPushIntro.Companion),
                        jsonName = "pushIntro",
                        value = bilibili.dynamic.common.CreateDynVideoResult::pushIntro
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateGoodsCard(
    val itemId: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateGoodsCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateGoodsCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateGoodsCard> {
        public val defaultInstance: bilibili.dynamic.common.CreateGoodsCard by lazy { bilibili.dynamic.common.CreateGoodsCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateGoodsCard = bilibili.dynamic.common.CreateGoodsCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateGoodsCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateGoodsCard",
            messageClass = bilibili.dynamic.common.CreateGoodsCard::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "itemId",
                        value = bilibili.dynamic.common.CreateGoodsCard::itemId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateOption(
    val upChooseComment: Int = 0,
    val closeComment: Int = 0,
    val foldExclude: Int = 0,
    val auditLevel: Int = 0,
    val syncToComment: Int = 0,
    val videoShareInfo: bilibili.dynamic.common.VideoShareInfo? = null,
    val activity: bilibili.dynamic.common.CreateActivity? = null,
    val picMode: Int = 0,
    val onlyFans: Long = 0L,
    val limitPegasus: Int = 0,
    val limitSearch: Int = 0,
    val timerPubTime: Long = 0L,
    val onlyFansDnd: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateOption> {
        public val defaultInstance: bilibili.dynamic.common.CreateOption by lazy { bilibili.dynamic.common.CreateOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateOption = bilibili.dynamic.common.CreateOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateOption",
            messageClass = bilibili.dynamic.common.CreateOption::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_choose_comment",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "upChooseComment",
                        value = bilibili.dynamic.common.CreateOption::upChooseComment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_comment",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "closeComment",
                        value = bilibili.dynamic.common.CreateOption::closeComment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fold_exclude",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "foldExclude",
                        value = bilibili.dynamic.common.CreateOption::foldExclude
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audit_level",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "auditLevel",
                        value = bilibili.dynamic.common.CreateOption::auditLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sync_to_comment",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "syncToComment",
                        value = bilibili.dynamic.common.CreateOption::syncToComment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_share_info",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.VideoShareInfo.Companion),
                        jsonName = "videoShareInfo",
                        value = bilibili.dynamic.common.CreateOption::videoShareInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateActivity.Companion),
                        jsonName = "activity",
                        value = bilibili.dynamic.common.CreateOption::activity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic_mode",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "picMode",
                        value = bilibili.dynamic.common.CreateOption::picMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlyFans",
                        value = bilibili.dynamic.common.CreateOption::onlyFans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit_pegasus",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "limitPegasus",
                        value = bilibili.dynamic.common.CreateOption::limitPegasus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit_search",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "limitSearch",
                        value = bilibili.dynamic.common.CreateOption::limitSearch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timer_pub_time",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "timerPubTime",
                        value = bilibili.dynamic.common.CreateOption::timerPubTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans_dnd",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlyFansDnd",
                        value = bilibili.dynamic.common.CreateOption::onlyFansDnd
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePic(
    val imgSrc: String = "",
    val imgWidth: Double = 0.0,
    val imgHeight: Double = 0.0,
    val imgSize: Double = 0.0,
    val imgTags: List<bilibili.dynamic.common.CreatePicTag> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreatePic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreatePic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreatePic> {
        public val defaultInstance: bilibili.dynamic.common.CreatePic by lazy { bilibili.dynamic.common.CreatePic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreatePic = bilibili.dynamic.common.CreatePic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreatePic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreatePic",
            messageClass = bilibili.dynamic.common.CreatePic::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgSrc",
                        value = bilibili.dynamic.common.CreatePic::imgSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgWidth",
                        value = bilibili.dynamic.common.CreatePic::imgWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgHeight",
                        value = bilibili.dynamic.common.CreatePic::imgHeight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "imgSize",
                        value = bilibili.dynamic.common.CreatePic::imgSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_tags",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePicTag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePicTag.Companion)),
                        jsonName = "imgTags",
                        value = bilibili.dynamic.common.CreatePic::imgTags
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePicTag(
    val itemId: Long = 0L,
    val tid: Long = 0L,
    val mid: Long = 0L,
    val text: String = "",
    val textString: String = "",
    val type: Long = 0L,
    val sourceType: Long = 0L,
    val url: String = "",
    val schemaUrl: String = "",
    val jumpUrl: String = "",
    val orientation: Long = 0L,
    val x: Long = 0L,
    val y: Long = 0L,
    val poi: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreatePicTag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreatePicTag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreatePicTag> {
        public val defaultInstance: bilibili.dynamic.common.CreatePicTag by lazy { bilibili.dynamic.common.CreatePicTag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreatePicTag = bilibili.dynamic.common.CreatePicTag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreatePicTag> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreatePicTag",
            messageClass = bilibili.dynamic.common.CreatePicTag::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemId",
                        value = bilibili.dynamic.common.CreatePicTag::itemId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tid",
                        value = bilibili.dynamic.common.CreatePicTag::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dynamic.common.CreatePicTag::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.common.CreatePicTag::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_string",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textString",
                        value = bilibili.dynamic.common.CreatePicTag::textString
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.dynamic.common.CreatePicTag::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sourceType",
                        value = bilibili.dynamic.common.CreatePicTag::sourceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.common.CreatePicTag::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_url",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaUrl",
                        value = bilibili.dynamic.common.CreatePicTag::schemaUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.common.CreatePicTag::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orientation",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "orientation",
                        value = bilibili.dynamic.common.CreatePicTag::orientation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "x",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "x",
                        value = bilibili.dynamic.common.CreatePicTag::x
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "y",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "y",
                        value = bilibili.dynamic.common.CreatePicTag::y
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.common.CreatePicTag::poi
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateResp(
    val dynId: Long = 0L,
    val dynIdStr: String = "",
    val dynType: Long = 0L,
    val dynRid: Long = 0L,
    val fakeCard: bilibili.app.dynamic.v2.DynamicItem? = null,
    val videoResult: bilibili.dynamic.common.CreateDynVideoResult? = null,
    val shareWindow: bilibili.dynamic.common.ShareDynWindow? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateResp> {
        public val defaultInstance: bilibili.dynamic.common.CreateResp by lazy { bilibili.dynamic.common.CreateResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateResp = bilibili.dynamic.common.CreateResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateResp",
            messageClass = bilibili.dynamic.common.CreateResp::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.common.CreateResp::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id_str",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynIdStr",
                        value = bilibili.dynamic.common.CreateResp::dynIdStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.common.CreateResp::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_rid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynRid",
                        value = bilibili.dynamic.common.CreateResp::dynRid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fake_card",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.DynamicItem.Companion),
                        jsonName = "fakeCard",
                        value = bilibili.dynamic.common.CreateResp::fakeCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_result",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateDynVideoResult.Companion),
                        jsonName = "videoResult",
                        value = bilibili.dynamic.common.CreateResp::videoResult
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_window",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareDynWindow.Companion),
                        jsonName = "shareWindow",
                        value = bilibili.dynamic.common.CreateResp::shareWindow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateTag(
    val lbs: bilibili.dynamic.common.ExtLbs? = null,
    val sdkGame: bilibili.dynamic.common.BottomBusiness? = null,
    val diversion: bilibili.dynamic.common.BottomBusiness? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateTag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateTag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateTag> {
        public val defaultInstance: bilibili.dynamic.common.CreateTag by lazy { bilibili.dynamic.common.CreateTag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateTag = bilibili.dynamic.common.CreateTag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateTag> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateTag",
            messageClass = bilibili.dynamic.common.CreateTag::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lbs",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ExtLbs.Companion),
                        jsonName = "lbs",
                        value = bilibili.dynamic.common.CreateTag::lbs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sdk_game",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.BottomBusiness.Companion),
                        jsonName = "sdkGame",
                        value = bilibili.dynamic.common.CreateTag::sdkGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "diversion",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.BottomBusiness.Companion),
                        jsonName = "diversion",
                        value = bilibili.dynamic.common.CreateTag::diversion
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateTopic(
    val id: Long = 0L,
    val name: String = "",
    val fromSource: String = "",
    val fromTopicId: Long = 0L,
    val superTopicId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.CreateTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.CreateTopic> {
        public val defaultInstance: bilibili.dynamic.common.CreateTopic by lazy { bilibili.dynamic.common.CreateTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.CreateTopic = bilibili.dynamic.common.CreateTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.CreateTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.CreateTopic",
            messageClass = bilibili.dynamic.common.CreateTopic::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.common.CreateTopic::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.common.CreateTopic::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSource",
                        value = bilibili.dynamic.common.CreateTopic::fromSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_topic_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fromTopicId",
                        value = bilibili.dynamic.common.CreateTopic::fromTopicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "super_topic_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "superTopicId",
                        value = bilibili.dynamic.common.CreateTopic::superTopicId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynIdentity(
    val dynId: Long = 0L,
    val revsId: bilibili.dynamic.common.DynRevsId? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynIdentity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynIdentity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynIdentity> {
        public val defaultInstance: bilibili.dynamic.common.DynIdentity by lazy { bilibili.dynamic.common.DynIdentity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynIdentity = bilibili.dynamic.common.DynIdentity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynIdentity> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynIdentity",
            messageClass = bilibili.dynamic.common.DynIdentity::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.common.DynIdentity::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "revs_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynRevsId.Companion),
                        jsonName = "revsId",
                        value = bilibili.dynamic.common.DynIdentity::revsId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynRevsId(
    val dynType: Long = 0L,
    val rid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynRevsId = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynRevsId> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynRevsId> {
        public val defaultInstance: bilibili.dynamic.common.DynRevsId by lazy { bilibili.dynamic.common.DynRevsId() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynRevsId = bilibili.dynamic.common.DynRevsId.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynRevsId> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynRevsId",
            messageClass = bilibili.dynamic.common.DynRevsId::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.common.DynRevsId::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.dynamic.common.DynRevsId::rid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoEditor(
    val cid: Long = 0L,
    val upfrom: Int = 0,
    val filters: String = "",
    val fonts: String = "",
    val subtitles: String = "",
    val bgms: String = "",
    val stickers: String = "",
    val videoupStickers: String = "",
    val trans: String = "",
    val makeups: String = "",
    val surgerys: String = "",
    val videofxs: String = "",
    val themes: String = "",
    val cooperates: String = "",
    val rhythms: String = "",
    val effects: String = "",
    val backgrounds: String = "",
    val videos: String = "",
    val sounds: String = "",
    val flowers: String = "",
    val coverTemplates: String = "",
    val tts: String = "",
    val openings: String = "",
    val recordText: Boolean = false,
    val vupers: String = "",
    val features: String = "",
    val bcutFeatures: String = "",
    val audioRecord: Int = 0,
    val camera: Int = 0,
    val speed: Int = 0,
    val cameraRotate: Int = 0,
    val screenRecord: Int = 0,
    val defaultEnd: Int = 0,
    val duration: Int = 0,
    val picCount: Int = 0,
    val videoCount: Int = 0,
    val shotDuration: Int = 0,
    val shotGame: String = "",
    val highlight: Boolean = false,
    val highlightCnt: Int = 0,
    val pipCount: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoEditor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoEditor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoEditor> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoEditor by lazy { bilibili.dynamic.common.DynVideoEditor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoEditor = bilibili.dynamic.common.DynVideoEditor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoEditor> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoEditor",
            messageClass = bilibili.dynamic.common.DynVideoEditor::class,
            messageCompanion = this,
            fields = buildList(41) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.common.DynVideoEditor::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upfrom",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "upfrom",
                        value = bilibili.dynamic.common.DynVideoEditor::upfrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "filters",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "filters",
                        value = bilibili.dynamic.common.DynVideoEditor::filters
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fonts",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fonts",
                        value = bilibili.dynamic.common.DynVideoEditor::fonts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitles",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitles",
                        value = bilibili.dynamic.common.DynVideoEditor::subtitles
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bgms",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgms",
                        value = bilibili.dynamic.common.DynVideoEditor::bgms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stickers",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "stickers",
                        value = bilibili.dynamic.common.DynVideoEditor::stickers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videoup_stickers",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videoupStickers",
                        value = bilibili.dynamic.common.DynVideoEditor::videoupStickers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trans",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trans",
                        value = bilibili.dynamic.common.DynVideoEditor::trans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "makeups",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "makeups",
                        value = bilibili.dynamic.common.DynVideoEditor::makeups
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "surgerys",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "surgerys",
                        value = bilibili.dynamic.common.DynVideoEditor::surgerys
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videofxs",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videofxs",
                        value = bilibili.dynamic.common.DynVideoEditor::videofxs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "themes",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "themes",
                        value = bilibili.dynamic.common.DynVideoEditor::themes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cooperates",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cooperates",
                        value = bilibili.dynamic.common.DynVideoEditor::cooperates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rhythms",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rhythms",
                        value = bilibili.dynamic.common.DynVideoEditor::rhythms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "effects",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "effects",
                        value = bilibili.dynamic.common.DynVideoEditor::effects
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backgrounds",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgrounds",
                        value = bilibili.dynamic.common.DynVideoEditor::backgrounds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videos",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videos",
                        value = bilibili.dynamic.common.DynVideoEditor::videos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sounds",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sounds",
                        value = bilibili.dynamic.common.DynVideoEditor::sounds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flowers",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "flowers",
                        value = bilibili.dynamic.common.DynVideoEditor::flowers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_templates",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverTemplates",
                        value = bilibili.dynamic.common.DynVideoEditor::coverTemplates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tts",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tts",
                        value = bilibili.dynamic.common.DynVideoEditor::tts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "openings",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openings",
                        value = bilibili.dynamic.common.DynVideoEditor::openings
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "record_text",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "recordText",
                        value = bilibili.dynamic.common.DynVideoEditor::recordText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vupers",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vupers",
                        value = bilibili.dynamic.common.DynVideoEditor::vupers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "features",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "features",
                        value = bilibili.dynamic.common.DynVideoEditor::features
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bcut_features",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bcutFeatures",
                        value = bilibili.dynamic.common.DynVideoEditor::bcutFeatures
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio_record",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "audioRecord",
                        value = bilibili.dynamic.common.DynVideoEditor::audioRecord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "camera",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "camera",
                        value = bilibili.dynamic.common.DynVideoEditor::camera
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "speed",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "speed",
                        value = bilibili.dynamic.common.DynVideoEditor::speed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "camera_rotate",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cameraRotate",
                        value = bilibili.dynamic.common.DynVideoEditor::cameraRotate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_record",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "screenRecord",
                        value = bilibili.dynamic.common.DynVideoEditor::screenRecord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_end",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "defaultEnd",
                        value = bilibili.dynamic.common.DynVideoEditor::defaultEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.dynamic.common.DynVideoEditor::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic_count",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "picCount",
                        value = bilibili.dynamic.common.DynVideoEditor::picCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_count",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "videoCount",
                        value = bilibili.dynamic.common.DynVideoEditor::videoCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shot_duration",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "shotDuration",
                        value = bilibili.dynamic.common.DynVideoEditor::shotDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shot_game",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shotGame",
                        value = bilibili.dynamic.common.DynVideoEditor::shotGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "highlight",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "highlight",
                        value = bilibili.dynamic.common.DynVideoEditor::highlight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "highlight_cnt",
                        number = 40,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "highlightCnt",
                        value = bilibili.dynamic.common.DynVideoEditor::highlightCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pip_count",
                        number = 41,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pipCount",
                        value = bilibili.dynamic.common.DynVideoEditor::pipCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoHotAct(
    val actId: Long = 0L,
    val etime: Long = 0L,
    val id: Long = 0L,
    val pic: String = "",
    val stime: Long = 0L,
    val title: String = "",
    val link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoHotAct = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoHotAct> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoHotAct> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoHotAct by lazy { bilibili.dynamic.common.DynVideoHotAct() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoHotAct = bilibili.dynamic.common.DynVideoHotAct.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoHotAct> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoHotAct",
            messageClass = bilibili.dynamic.common.DynVideoHotAct::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "act_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "actId",
                        value = bilibili.dynamic.common.DynVideoHotAct::actId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "etime",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "etime",
                        value = bilibili.dynamic.common.DynVideoHotAct::etime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.common.DynVideoHotAct::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.dynamic.common.DynVideoHotAct::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.dynamic.common.DynVideoHotAct::stime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.DynVideoHotAct::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.dynamic.common.DynVideoHotAct::link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoMultiP(
    val title: String = "",
    val filename: String = "",
    val cid: Long = 0L,
    val editor: bilibili.dynamic.common.DynVideoEditor? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoMultiP = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoMultiP> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoMultiP> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoMultiP by lazy { bilibili.dynamic.common.DynVideoMultiP() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoMultiP = bilibili.dynamic.common.DynVideoMultiP.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoMultiP> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoMultiP",
            messageClass = bilibili.dynamic.common.DynVideoMultiP::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.DynVideoMultiP::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "filename",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "filename",
                        value = bilibili.dynamic.common.DynVideoMultiP::filename
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.common.DynVideoMultiP::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "editor",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoEditor.Companion),
                        jsonName = "editor",
                        value = bilibili.dynamic.common.DynVideoMultiP::editor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoPushIntro(
    val show: Int = 0,
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoPushIntro = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoPushIntro> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoPushIntro> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoPushIntro by lazy { bilibili.dynamic.common.DynVideoPushIntro() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoPushIntro = bilibili.dynamic.common.DynVideoPushIntro.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoPushIntro> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoPushIntro",
            messageClass = bilibili.dynamic.common.DynVideoPushIntro::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "show",
                        value = bilibili.dynamic.common.DynVideoPushIntro::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.common.DynVideoPushIntro::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoSubmitActBanner(
    val hotactText: String = "",
    val hotactUrl: String = "",
    val list: List<bilibili.dynamic.common.DynVideoHotAct> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoSubmitActBanner = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoSubmitActBanner> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoSubmitActBanner> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoSubmitActBanner by lazy { bilibili.dynamic.common.DynVideoSubmitActBanner() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoSubmitActBanner = bilibili.dynamic.common.DynVideoSubmitActBanner.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoSubmitActBanner> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoSubmitActBanner",
            messageClass = bilibili.dynamic.common.DynVideoSubmitActBanner::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hotact_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hotactText",
                        value = bilibili.dynamic.common.DynVideoSubmitActBanner::hotactText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hotact_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hotactUrl",
                        value = bilibili.dynamic.common.DynVideoSubmitActBanner::hotactUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.DynVideoHotAct>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynVideoHotAct.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.common.DynVideoSubmitActBanner::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoTopic(
    val fromSource: String = "",
    val fromTopicId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoTopic> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoTopic by lazy { bilibili.dynamic.common.DynVideoTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoTopic = bilibili.dynamic.common.DynVideoTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoTopic",
            messageClass = bilibili.dynamic.common.DynVideoTopic::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSource",
                        value = bilibili.dynamic.common.DynVideoTopic::fromSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_topic_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fromTopicId",
                        value = bilibili.dynamic.common.DynVideoTopic::fromTopicId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoVote(
    val voteId: Long = 0L,
    val voteTitle: String = "",
    val topForReply: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoVote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoVote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoVote> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoVote by lazy { bilibili.dynamic.common.DynVideoVote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoVote = bilibili.dynamic.common.DynVideoVote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoVote> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoVote",
            messageClass = bilibili.dynamic.common.DynVideoVote::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "voteId",
                        value = bilibili.dynamic.common.DynVideoVote::voteId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "voteTitle",
                        value = bilibili.dynamic.common.DynVideoVote::voteTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_for_reply",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "topForReply",
                        value = bilibili.dynamic.common.DynVideoVote::topForReply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoWatermark(
    val state: Int = 0,
    val type: Int = 0,
    val position: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.DynVideoWatermark = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoWatermark> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.DynVideoWatermark> {
        public val defaultInstance: bilibili.dynamic.common.DynVideoWatermark by lazy { bilibili.dynamic.common.DynVideoWatermark() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.DynVideoWatermark = bilibili.dynamic.common.DynVideoWatermark.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.DynVideoWatermark> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.DynVideoWatermark",
            messageClass = bilibili.dynamic.common.DynVideoWatermark::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.dynamic.common.DynVideoWatermark::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.common.DynVideoWatermark::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.dynamic.common.DynVideoWatermark::position
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EmoteNode(
    val rawText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.EmoteNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.EmoteNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.EmoteNode> {
        public val defaultInstance: bilibili.dynamic.common.EmoteNode by lazy { bilibili.dynamic.common.EmoteNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.EmoteNode = bilibili.dynamic.common.EmoteNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.EmoteNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.EmoteNode",
            messageClass = bilibili.dynamic.common.EmoteNode::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "raw_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rawText",
                        value = bilibili.dynamic.common.EmoteNode::rawText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtLbs(
    val address: String = "",
    val distance: Long = 0L,
    val type: Long = 0L,
    val poi: String = "",
    val location: bilibili.dynamic.common.LbsLoc? = null,
    val showTitle: String = "",
    val title: String = "",
    val showDistance: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ExtLbs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ExtLbs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ExtLbs> {
        public val defaultInstance: bilibili.dynamic.common.ExtLbs by lazy { bilibili.dynamic.common.ExtLbs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ExtLbs = bilibili.dynamic.common.ExtLbs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ExtLbs> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ExtLbs",
            messageClass = bilibili.dynamic.common.ExtLbs::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "address",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "address",
                        value = bilibili.dynamic.common.ExtLbs::address
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "distance",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "distance",
                        value = bilibili.dynamic.common.ExtLbs::distance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.dynamic.common.ExtLbs::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.common.ExtLbs::poi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "location",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LbsLoc.Companion),
                        jsonName = "location",
                        value = bilibili.dynamic.common.ExtLbs::location
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showTitle",
                        value = bilibili.dynamic.common.ExtLbs::showTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.ExtLbs::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_distance",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showDistance",
                        value = bilibili.dynamic.common.ExtLbs::showDistance
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FormulaNode(
    val latexContent: String = "",
    val imageSpec: bilibili.dynamic.common.ImgInlineCfg? = null,
    val pngImageData: pbandk.ByteArr = pbandk.ByteArr.empty,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.FormulaNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.FormulaNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.FormulaNode> {
        public val defaultInstance: bilibili.dynamic.common.FormulaNode by lazy { bilibili.dynamic.common.FormulaNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.FormulaNode = bilibili.dynamic.common.FormulaNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.FormulaNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.FormulaNode",
            messageClass = bilibili.dynamic.common.FormulaNode::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "latex_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "latexContent",
                        value = bilibili.dynamic.common.FormulaNode::latexContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_spec",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ImgInlineCfg.Companion),
                        jsonName = "imageSpec",
                        value = bilibili.dynamic.common.FormulaNode::imageSpec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "png_image_data",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bytes(),
                        jsonName = "pngImageData",
                        value = bilibili.dynamic.common.FormulaNode::pngImageData
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetUidByNameReq(
    val names: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.GetUidByNameReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.GetUidByNameReq> {
        public val defaultInstance: bilibili.dynamic.common.GetUidByNameReq by lazy { bilibili.dynamic.common.GetUidByNameReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.GetUidByNameReq = bilibili.dynamic.common.GetUidByNameReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.GetUidByNameReq",
            messageClass = bilibili.dynamic.common.GetUidByNameReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "names",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "names",
                        value = bilibili.dynamic.common.GetUidByNameReq::names
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetUidByNameRsp(
    val uids: Map<String, Long> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.GetUidByNameRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.GetUidByNameRsp> {
        public val defaultInstance: bilibili.dynamic.common.GetUidByNameRsp by lazy { bilibili.dynamic.common.GetUidByNameRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.GetUidByNameRsp = bilibili.dynamic.common.GetUidByNameRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.GetUidByNameRsp",
            messageClass = bilibili.dynamic.common.GetUidByNameRsp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "uids",
                        value = bilibili.dynamic.common.GetUidByNameRsp::uids
                    )
                )
            }
        )
    }

    public data class UidsEntry(
        override val key: String = "",
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.GetUidByNameRsp.UidsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameRsp.UidsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.common.GetUidByNameRsp.UidsEntry> {
            public val defaultInstance: bilibili.dynamic.common.GetUidByNameRsp.UidsEntry by lazy { bilibili.dynamic.common.GetUidByNameRsp.UidsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.GetUidByNameRsp.UidsEntry = bilibili.dynamic.common.GetUidByNameRsp.UidsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GetUidByNameRsp.UidsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.common.GetUidByNameRsp.UidsEntry",
                messageClass = bilibili.dynamic.common.GetUidByNameRsp.UidsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.dynamic.common.GetUidByNameRsp.UidsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.dynamic.common.GetUidByNameRsp.UidsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class GoodsContent(
    val sourceType: Int = 0,
    val itemId: Long = 0L,
    val shopId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.GoodsContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GoodsContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.GoodsContent> {
        public val defaultInstance: bilibili.dynamic.common.GoodsContent by lazy { bilibili.dynamic.common.GoodsContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.GoodsContent = bilibili.dynamic.common.GoodsContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.GoodsContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.GoodsContent",
            messageClass = bilibili.dynamic.common.GoodsContent::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceType",
                        value = bilibili.dynamic.common.GoodsContent::sourceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemId",
                        value = bilibili.dynamic.common.GoodsContent::itemId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shop_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "shopId",
                        value = bilibili.dynamic.common.GoodsContent::shopId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ImgInlineCfg(
    val width: Double = 0.0,
    val height: Double = 0.0,
    val color: bilibili.dynamic.common.Colors? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ImgInlineCfg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ImgInlineCfg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ImgInlineCfg> {
        public val defaultInstance: bilibili.dynamic.common.ImgInlineCfg by lazy { bilibili.dynamic.common.ImgInlineCfg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ImgInlineCfg = bilibili.dynamic.common.ImgInlineCfg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ImgInlineCfg> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ImgInlineCfg",
            messageClass = bilibili.dynamic.common.ImgInlineCfg::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "width",
                        value = bilibili.dynamic.common.ImgInlineCfg::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "height",
                        value = bilibili.dynamic.common.ImgInlineCfg::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Colors.Companion),
                        jsonName = "color",
                        value = bilibili.dynamic.common.ImgInlineCfg::color
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LaunchedActivity(
    val moduleTitle: String = "",
    val activities: List<bilibili.dynamic.common.LaunchedActivityItem> = emptyList(),
    val showMore: bilibili.dynamic.common.ShowMoreLaunchedActivity? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.LaunchedActivity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LaunchedActivity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.LaunchedActivity> {
        public val defaultInstance: bilibili.dynamic.common.LaunchedActivity by lazy { bilibili.dynamic.common.LaunchedActivity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.LaunchedActivity = bilibili.dynamic.common.LaunchedActivity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LaunchedActivity> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.LaunchedActivity",
            messageClass = bilibili.dynamic.common.LaunchedActivity::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleTitle",
                        value = bilibili.dynamic.common.LaunchedActivity::moduleTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activities",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.LaunchedActivityItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LaunchedActivityItem.Companion)),
                        jsonName = "activities",
                        value = bilibili.dynamic.common.LaunchedActivity::activities
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_more",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShowMoreLaunchedActivity.Companion),
                        jsonName = "showMore",
                        value = bilibili.dynamic.common.LaunchedActivity::showMore
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LaunchedActivityItem(
    val activityId: Long = 0L,
    val activityName: String = "",
    val activityState: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.LaunchedActivityItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LaunchedActivityItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.LaunchedActivityItem> {
        public val defaultInstance: bilibili.dynamic.common.LaunchedActivityItem by lazy { bilibili.dynamic.common.LaunchedActivityItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.LaunchedActivityItem = bilibili.dynamic.common.LaunchedActivityItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LaunchedActivityItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.LaunchedActivityItem",
            messageClass = bilibili.dynamic.common.LaunchedActivityItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.dynamic.common.LaunchedActivityItem::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityName",
                        value = bilibili.dynamic.common.LaunchedActivityItem::activityName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "activityState",
                        value = bilibili.dynamic.common.LaunchedActivityItem::activityState
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LbsLoc(
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.LbsLoc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LbsLoc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.LbsLoc> {
        public val defaultInstance: bilibili.dynamic.common.LbsLoc by lazy { bilibili.dynamic.common.LbsLoc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.LbsLoc = bilibili.dynamic.common.LbsLoc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LbsLoc> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.LbsLoc",
            messageClass = bilibili.dynamic.common.LbsLoc::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lat",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lat",
                        value = bilibili.dynamic.common.LbsLoc::lat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lng",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lng",
                        value = bilibili.dynamic.common.LbsLoc::lng
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LineParagraph(
    val pic: bilibili.dynamic.common.Pic? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.LineParagraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LineParagraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.LineParagraph> {
        public val defaultInstance: bilibili.dynamic.common.LineParagraph by lazy { bilibili.dynamic.common.LineParagraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.LineParagraph = bilibili.dynamic.common.LineParagraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LineParagraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.LineParagraph",
            messageClass = bilibili.dynamic.common.LineParagraph::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Pic.Companion),
                        jsonName = "pic",
                        value = bilibili.dynamic.common.LineParagraph::pic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LinkNode(
    val showText: bilibili.dynamic.common.WordNode? = null,
    val link: String = "",
    val icon: String = "",
    val iconSuffix: String = "",
    val linkType: Int = 0,
    val bizId: String = "",
    val videoTs: bilibili.dynamic.common.VideoTs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.LinkNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LinkNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.LinkNode> {
        public val defaultInstance: bilibili.dynamic.common.LinkNode by lazy { bilibili.dynamic.common.LinkNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.LinkNode = bilibili.dynamic.common.LinkNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.LinkNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.LinkNode",
            messageClass = bilibili.dynamic.common.LinkNode::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.WordNode.Companion),
                        jsonName = "showText",
                        value = bilibili.dynamic.common.LinkNode::showText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.dynamic.common.LinkNode::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.LinkNode::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_suffix",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconSuffix",
                        value = bilibili.dynamic.common.LinkNode::iconSuffix
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "linkType",
                        value = bilibili.dynamic.common.LinkNode::linkType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bizId",
                        value = bilibili.dynamic.common.LinkNode::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_ts",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.VideoTs.Companion),
                        jsonName = "videoTs",
                        value = bilibili.dynamic.common.LinkNode::videoTs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MetaDataCtrl(
    val platform: String = "",
    val build: String = "",
    val mobiApp: String = "",
    val buvid: String = "",
    val device: String = "",
    val fromSpmid: String = "",
    val from: String = "",
    val traceId: String = "",
    val teenagerMode: Int = 0,
    val coldStart: Int = 0,
    val version: String = "",
    val network: Int = 0,
    val ip: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.MetaDataCtrl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.MetaDataCtrl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.MetaDataCtrl> {
        public val defaultInstance: bilibili.dynamic.common.MetaDataCtrl by lazy { bilibili.dynamic.common.MetaDataCtrl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.MetaDataCtrl = bilibili.dynamic.common.MetaDataCtrl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.MetaDataCtrl> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.MetaDataCtrl",
            messageClass = bilibili.dynamic.common.MetaDataCtrl::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "platform",
                        value = bilibili.dynamic.common.MetaDataCtrl::platform
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "build",
                        value = bilibili.dynamic.common.MetaDataCtrl::build
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobi_app",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiApp",
                        value = bilibili.dynamic.common.MetaDataCtrl::mobiApp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buvid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buvid",
                        value = bilibili.dynamic.common.MetaDataCtrl::buvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.dynamic.common.MetaDataCtrl::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.dynamic.common.MetaDataCtrl::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.common.MetaDataCtrl::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trace_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "traceId",
                        value = bilibili.dynamic.common.MetaDataCtrl::traceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenager_mode",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagerMode",
                        value = bilibili.dynamic.common.MetaDataCtrl::teenagerMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cold_start",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coldStart",
                        value = bilibili.dynamic.common.MetaDataCtrl::coldStart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "version",
                        value = bilibili.dynamic.common.MetaDataCtrl::version
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "network",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "network",
                        value = bilibili.dynamic.common.MetaDataCtrl::network
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ip",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ip",
                        value = bilibili.dynamic.common.MetaDataCtrl::ip
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnlyFansDndSetting(
    val title: String = "",
    val popTitle: String = "",
    val popDesc: String = "",
    val popPicture: String = "",
    val popBtnText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OnlyFansDndSetting = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansDndSetting> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OnlyFansDndSetting> {
        public val defaultInstance: bilibili.dynamic.common.OnlyFansDndSetting by lazy { bilibili.dynamic.common.OnlyFansDndSetting() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OnlyFansDndSetting = bilibili.dynamic.common.OnlyFansDndSetting.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansDndSetting> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OnlyFansDndSetting",
            messageClass = bilibili.dynamic.common.OnlyFansDndSetting::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.OnlyFansDndSetting::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popTitle",
                        value = bilibili.dynamic.common.OnlyFansDndSetting::popTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popDesc",
                        value = bilibili.dynamic.common.OnlyFansDndSetting::popDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_picture",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popPicture",
                        value = bilibili.dynamic.common.OnlyFansDndSetting::popPicture
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_btn_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popBtnText",
                        value = bilibili.dynamic.common.OnlyFansDndSetting::popBtnText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnlyFansOption(
    val type: bilibili.dynamic.common.OnlyFansOptionType = bilibili.dynamic.common.OnlyFansOptionType.fromValue(0),
    val disabled: Int = 0,
    val title: String = "",
    val subtitle: String = "",
    val icon: String = "",
    val onlyFansName: String = "",
    val descSubtitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OnlyFansOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OnlyFansOption> {
        public val defaultInstance: bilibili.dynamic.common.OnlyFansOption by lazy { bilibili.dynamic.common.OnlyFansOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OnlyFansOption = bilibili.dynamic.common.OnlyFansOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OnlyFansOption",
            messageClass = bilibili.dynamic.common.OnlyFansOption::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.OnlyFansOptionType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.common.OnlyFansOption::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disabled",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "disabled",
                        value = bilibili.dynamic.common.OnlyFansOption::disabled
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.OnlyFansOption::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.dynamic.common.OnlyFansOption::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.OnlyFansOption::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans_name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlyFansName",
                        value = bilibili.dynamic.common.OnlyFansOption::onlyFansName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_subtitle",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descSubtitle",
                        value = bilibili.dynamic.common.OnlyFansOption::descSubtitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnlyFansPermission(
    val permission: Int = 0,
    val title: String = "",
    val subtitle: String = "",
    val icon: String = "",
    val toast: String = "",
    val options: List<bilibili.dynamic.common.OnlyFansOption> = emptyList(),
    val dndSetting: bilibili.dynamic.common.OnlyFansDndSetting? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OnlyFansPermission = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansPermission> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OnlyFansPermission> {
        public val defaultInstance: bilibili.dynamic.common.OnlyFansPermission by lazy { bilibili.dynamic.common.OnlyFansPermission() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OnlyFansPermission = bilibili.dynamic.common.OnlyFansPermission.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OnlyFansPermission> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OnlyFansPermission",
            messageClass = bilibili.dynamic.common.OnlyFansPermission::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "permission",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "permission",
                        value = bilibili.dynamic.common.OnlyFansPermission::permission
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.OnlyFansPermission::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.dynamic.common.OnlyFansPermission::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.OnlyFansPermission::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.common.OnlyFansPermission::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "options",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.OnlyFansOption>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OnlyFansOption.Companion)),
                        jsonName = "options",
                        value = bilibili.dynamic.common.OnlyFansPermission::options
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dnd_setting",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OnlyFansDndSetting.Companion),
                        jsonName = "dndSetting",
                        value = bilibili.dynamic.common.OnlyFansPermission::dndSetting
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Opus(
    val opusId: Long = 0L,
    val opusSource: Int = 0,
    val title: String = "",
    val coverAvid: Long = 0L,
    val h5Content: String = "",
    val content: bilibili.dynamic.common.OpusContent? = null,
    val tags: List<bilibili.dynamic.common.OpusTag> = emptyList(),
    val pubInfo: bilibili.dynamic.common.PubInfo? = null,
    val article: bilibili.dynamic.common.Article? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Opus = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Opus> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Opus> {
        public val defaultInstance: bilibili.dynamic.common.Opus by lazy { bilibili.dynamic.common.Opus() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Opus = bilibili.dynamic.common.Opus.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Opus> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Opus",
            messageClass = bilibili.dynamic.common.Opus::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "opusId",
                        value = bilibili.dynamic.common.Opus::opusId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_source",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "opusSource",
                        value = bilibili.dynamic.common.Opus::opusSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.Opus::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_avid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverAvid",
                        value = bilibili.dynamic.common.Opus::coverAvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "h5_content",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "h5Content",
                        value = bilibili.dynamic.common.Opus::h5Content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OpusContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.common.Opus::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.OpusTag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OpusTag.Companion)),
                        jsonName = "tags",
                        value = bilibili.dynamic.common.Opus::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_info",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PubInfo.Companion),
                        jsonName = "pubInfo",
                        value = bilibili.dynamic.common.Opus::pubInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "article",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Article.Companion),
                        jsonName = "article",
                        value = bilibili.dynamic.common.Opus::article
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusContent(
    val paragraphs: List<bilibili.dynamic.common.Paragraph> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OpusContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OpusContent> {
        public val defaultInstance: bilibili.dynamic.common.OpusContent by lazy { bilibili.dynamic.common.OpusContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OpusContent = bilibili.dynamic.common.OpusContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OpusContent",
            messageClass = bilibili.dynamic.common.OpusContent::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "paragraphs",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.Paragraph>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Paragraph.Companion)),
                        jsonName = "paragraphs",
                        value = bilibili.dynamic.common.OpusContent::paragraphs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusSummary(
    val opusSource: Int = 0,
    val title: String = "",
    val cover: List<bilibili.dynamic.common.Pic> = emptyList(),
    val summary: bilibili.dynamic.common.OpusContent? = null,
    val tags: List<bilibili.dynamic.common.OpusTag> = emptyList(),
    val pubInfo: bilibili.dynamic.common.PubInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OpusSummary = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusSummary> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OpusSummary> {
        public val defaultInstance: bilibili.dynamic.common.OpusSummary by lazy { bilibili.dynamic.common.OpusSummary() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OpusSummary = bilibili.dynamic.common.OpusSummary.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusSummary> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OpusSummary",
            messageClass = bilibili.dynamic.common.OpusSummary::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus_source",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "opusSource",
                        value = bilibili.dynamic.common.OpusSummary::opusSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.OpusSummary::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.Pic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Pic.Companion)),
                        jsonName = "cover",
                        value = bilibili.dynamic.common.OpusSummary::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "summary",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OpusContent.Companion),
                        jsonName = "summary",
                        value = bilibili.dynamic.common.OpusSummary::summary
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.OpusTag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OpusTag.Companion)),
                        jsonName = "tags",
                        value = bilibili.dynamic.common.OpusSummary::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_info",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PubInfo.Companion),
                        jsonName = "pubInfo",
                        value = bilibili.dynamic.common.OpusSummary::pubInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OpusTag(
    val tag: bilibili.dynamic.common.LinkNode? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.OpusTag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusTag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.OpusTag> {
        public val defaultInstance: bilibili.dynamic.common.OpusTag by lazy { bilibili.dynamic.common.OpusTag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.OpusTag = bilibili.dynamic.common.OpusTag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.OpusTag> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.OpusTag",
            messageClass = bilibili.dynamic.common.OpusTag::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LinkNode.Companion),
                        jsonName = "tag",
                        value = bilibili.dynamic.common.OpusTag::tag
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Paragraph(
    val paraType: bilibili.dynamic.common.Paragraph.ParagraphType = bilibili.dynamic.common.Paragraph.ParagraphType.fromValue(0),
    val format: bilibili.dynamic.common.Paragraph.ParagraphFormat? = null,
    val text: bilibili.dynamic.common.TextParagraph? = null,
    val pic: bilibili.dynamic.common.PicParagraph? = null,
    val line: bilibili.dynamic.common.LineParagraph? = null,
    val linkCard: bilibili.dynamic.common.CardParagraph? = null,
    val code: bilibili.dynamic.common.CodeParagraph? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Paragraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Paragraph> {
        public val defaultInstance: bilibili.dynamic.common.Paragraph by lazy { bilibili.dynamic.common.Paragraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Paragraph = bilibili.dynamic.common.Paragraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Paragraph",
            messageClass = bilibili.dynamic.common.Paragraph::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "para_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.Paragraph.ParagraphType.Companion),
                        jsonName = "paraType",
                        value = bilibili.dynamic.common.Paragraph::paraType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Paragraph.ParagraphFormat.Companion),
                        jsonName = "format",
                        value = bilibili.dynamic.common.Paragraph::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.TextParagraph.Companion),
                        jsonName = "text",
                        value = bilibili.dynamic.common.Paragraph::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PicParagraph.Companion),
                        jsonName = "pic",
                        value = bilibili.dynamic.common.Paragraph::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "line",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LineParagraph.Companion),
                        jsonName = "line",
                        value = bilibili.dynamic.common.Paragraph::line
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link_card",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CardParagraph.Companion),
                        jsonName = "linkCard",
                        value = bilibili.dynamic.common.Paragraph::linkCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CodeParagraph.Companion),
                        jsonName = "code",
                        value = bilibili.dynamic.common.Paragraph::code
                    )
                )
            }
        )
    }

    public sealed class ParagraphType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.Paragraph.ParagraphType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "Paragraph.ParagraphType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : ParagraphType(0, "DEFAULT")
        public object TEXT : ParagraphType(1, "TEXT")
        public object PICTURES : ParagraphType(2, "PICTURES")
        public object LINE : ParagraphType(3, "LINE")
        public object REFERENCE : ParagraphType(4, "REFERENCE")
        public object SORTED_LIST : ParagraphType(5, "SORTED_LIST")
        public object UNSORTED_LIST : ParagraphType(6, "UNSORTED_LIST")
        public object LINK_CARD : ParagraphType(7, "LINK_CARD")
        public class UNRECOGNIZED(value: Int) : ParagraphType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.Paragraph.ParagraphType> {
            public val values: List<bilibili.dynamic.common.Paragraph.ParagraphType> by lazy { listOf(DEFAULT, TEXT, PICTURES, LINE, REFERENCE, SORTED_LIST, UNSORTED_LIST, LINK_CARD) }
            override fun fromValue(value: Int): bilibili.dynamic.common.Paragraph.ParagraphType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.dynamic.common.Paragraph.ParagraphType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ParagraphType with name: $name")
        }
    }

    public data class ListFormat(
        val level: Int = 0,
        val order: Int = 0,
        val theme: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Paragraph.ListFormat = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph.ListFormat> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Paragraph.ListFormat> {
            public val defaultInstance: bilibili.dynamic.common.Paragraph.ListFormat by lazy { bilibili.dynamic.common.Paragraph.ListFormat() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Paragraph.ListFormat = bilibili.dynamic.common.Paragraph.ListFormat.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph.ListFormat> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.common.Paragraph.ListFormat",
                messageClass = bilibili.dynamic.common.Paragraph.ListFormat::class,
                messageCompanion = this,
                fields = buildList(3) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "level",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "level",
                            value = bilibili.dynamic.common.Paragraph.ListFormat::level
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "order",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "order",
                            value = bilibili.dynamic.common.Paragraph.ListFormat::order
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "theme",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "theme",
                            value = bilibili.dynamic.common.Paragraph.ListFormat::theme
                        )
                    )
                }
            )
        }
    }

    public data class ParagraphFormat(
        val align: Int = 0,
        val listFormat: bilibili.dynamic.common.Paragraph.ListFormat? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Paragraph.ParagraphFormat = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph.ParagraphFormat> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Paragraph.ParagraphFormat> {
            public val defaultInstance: bilibili.dynamic.common.Paragraph.ParagraphFormat by lazy { bilibili.dynamic.common.Paragraph.ParagraphFormat() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Paragraph.ParagraphFormat = bilibili.dynamic.common.Paragraph.ParagraphFormat.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Paragraph.ParagraphFormat> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.common.Paragraph.ParagraphFormat",
                messageClass = bilibili.dynamic.common.Paragraph.ParagraphFormat::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "align",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "align",
                            value = bilibili.dynamic.common.Paragraph.ParagraphFormat::align
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "list_format",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Paragraph.ListFormat.Companion),
                            jsonName = "listFormat",
                            value = bilibili.dynamic.common.Paragraph.ParagraphFormat::listFormat
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Pic(
    val url: String = "",
    val width: Double = 0.0,
    val height: Double = 0.0,
    val size: Double = 0.0,
    val comment: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Pic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Pic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Pic> {
        public val defaultInstance: bilibili.dynamic.common.Pic by lazy { bilibili.dynamic.common.Pic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Pic = bilibili.dynamic.common.Pic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Pic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Pic",
            messageClass = bilibili.dynamic.common.Pic::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.common.Pic::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "width",
                        value = bilibili.dynamic.common.Pic::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "height",
                        value = bilibili.dynamic.common.Pic::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "size",
                        value = bilibili.dynamic.common.Pic::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comment",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comment",
                        value = bilibili.dynamic.common.Pic::comment
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PicParagraph(
    val pics: List<bilibili.dynamic.common.Pic> = emptyList(),
    val style: bilibili.dynamic.common.PicParagraph.PicParagraphStyle = bilibili.dynamic.common.PicParagraph.PicParagraphStyle.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.PicParagraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PicParagraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.PicParagraph> {
        public val defaultInstance: bilibili.dynamic.common.PicParagraph by lazy { bilibili.dynamic.common.PicParagraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.PicParagraph = bilibili.dynamic.common.PicParagraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PicParagraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.PicParagraph",
            messageClass = bilibili.dynamic.common.PicParagraph::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.Pic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Pic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.common.PicParagraph::pics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.PicParagraph.PicParagraphStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.common.PicParagraph::style
                    )
                )
            }
        )
    }

    public sealed class PicParagraphStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.PicParagraph.PicParagraphStyle && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "PicParagraph.PicParagraphStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : PicParagraphStyle(0, "DEFAULT")
        public object NINE_CELL : PicParagraphStyle(1, "NINE_CELL")
        public object SCROLL : PicParagraphStyle(2, "SCROLL")
        public class UNRECOGNIZED(value: Int) : PicParagraphStyle(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.PicParagraph.PicParagraphStyle> {
            public val values: List<bilibili.dynamic.common.PicParagraph.PicParagraphStyle> by lazy { listOf(DEFAULT, NINE_CELL, SCROLL) }
            override fun fromValue(value: Int): bilibili.dynamic.common.PicParagraph.PicParagraphStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.dynamic.common.PicParagraph.PicParagraphStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PicParagraphStyle with name: $name")
        }
    }
}

@pbandk.Export
public data class PlusRedDot(
    val plusHasRedDot: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.PlusRedDot = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PlusRedDot> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.PlusRedDot> {
        public val defaultInstance: bilibili.dynamic.common.PlusRedDot by lazy { bilibili.dynamic.common.PlusRedDot() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.PlusRedDot = bilibili.dynamic.common.PlusRedDot.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PlusRedDot> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.PlusRedDot",
            messageClass = bilibili.dynamic.common.PlusRedDot::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plus_has_red_dot",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "plusHasRedDot",
                        value = bilibili.dynamic.common.PlusRedDot::plusHasRedDot
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Program(
    val title: String = "",
    val desc: String = "",
    val cover: String = "",
    val targetUrl: String = "",
    val icon: String = "",
    val programText: String = "",
    val jumpText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Program = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Program> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Program> {
        public val defaultInstance: bilibili.dynamic.common.Program by lazy { bilibili.dynamic.common.Program() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Program = bilibili.dynamic.common.Program.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Program> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Program",
            messageClass = bilibili.dynamic.common.Program::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.Program::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.common.Program::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.common.Program::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "targetUrl",
                        value = bilibili.dynamic.common.Program::targetUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.Program::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "program_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "programText",
                        value = bilibili.dynamic.common.Program::programText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpText",
                        value = bilibili.dynamic.common.Program::jumpText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PubInfo(
    val uid: Long = 0L,
    val pubTime: Long = 0L,
    val lastMtime: Long = 0L,
    val timerPubTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.PubInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PubInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.PubInfo> {
        public val defaultInstance: bilibili.dynamic.common.PubInfo by lazy { bilibili.dynamic.common.PubInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.PubInfo = bilibili.dynamic.common.PubInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PubInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.PubInfo",
            messageClass = bilibili.dynamic.common.PubInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.common.PubInfo::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pubTime",
                        value = bilibili.dynamic.common.PubInfo::pubTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_mtime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastMtime",
                        value = bilibili.dynamic.common.PubInfo::lastMtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timer_pub_time",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "timerPubTime",
                        value = bilibili.dynamic.common.PubInfo::timerPubTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PublishSetting(
    val minWordsToArticle: Int = 0,
    val maxWordsToArticle: Int = 0,
    val uploadSize: Int = 0,
    val maxAtCount: Int = 0,
    val maxDraftCount: Int = 0,
    val titleMaxLen: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.PublishSetting = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PublishSetting> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.PublishSetting> {
        public val defaultInstance: bilibili.dynamic.common.PublishSetting by lazy { bilibili.dynamic.common.PublishSetting() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.PublishSetting = bilibili.dynamic.common.PublishSetting.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PublishSetting> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.PublishSetting",
            messageClass = bilibili.dynamic.common.PublishSetting::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min_words_to_article",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "minWordsToArticle",
                        value = bilibili.dynamic.common.PublishSetting::minWordsToArticle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_words_to_article",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maxWordsToArticle",
                        value = bilibili.dynamic.common.PublishSetting::maxWordsToArticle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upload_size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "uploadSize",
                        value = bilibili.dynamic.common.PublishSetting::uploadSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_at_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maxAtCount",
                        value = bilibili.dynamic.common.PublishSetting::maxAtCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_draft_count",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maxDraftCount",
                        value = bilibili.dynamic.common.PublishSetting::maxDraftCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_max_len",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "titleMaxLen",
                        value = bilibili.dynamic.common.PublishSetting::titleMaxLen
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PublishYellowBar(
    val text: String = "",
    val url: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.PublishYellowBar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PublishYellowBar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.PublishYellowBar> {
        public val defaultInstance: bilibili.dynamic.common.PublishYellowBar by lazy { bilibili.dynamic.common.PublishYellowBar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.PublishYellowBar = bilibili.dynamic.common.PublishYellowBar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.PublishYellowBar> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.PublishYellowBar",
            messageClass = bilibili.dynamic.common.PublishYellowBar::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.common.PublishYellowBar::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.common.PublishYellowBar::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.PublishYellowBar::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RepostInitCheck(
    val repostSrc: bilibili.dynamic.common.DynIdentity? = null,
    val shareId: String = "",
    val shareMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.RepostInitCheck = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.RepostInitCheck> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.RepostInitCheck> {
        public val defaultInstance: bilibili.dynamic.common.RepostInitCheck by lazy { bilibili.dynamic.common.RepostInitCheck() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.RepostInitCheck = bilibili.dynamic.common.RepostInitCheck.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.RepostInitCheck> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.RepostInitCheck",
            messageClass = bilibili.dynamic.common.RepostInitCheck::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynIdentity.Companion),
                        jsonName = "repostSrc",
                        value = bilibili.dynamic.common.RepostInitCheck::repostSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareId",
                        value = bilibili.dynamic.common.RepostInitCheck::shareId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "shareMode",
                        value = bilibili.dynamic.common.RepostInitCheck::shareMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareChannel(
    val shareOrigin: String = "",
    val oid: String = "",
    val sid: String = "",
    val shareChannels: List<bilibili.dynamic.common.ShareChannelItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareChannel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareChannel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareChannel> {
        public val defaultInstance: bilibili.dynamic.common.ShareChannel by lazy { bilibili.dynamic.common.ShareChannel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareChannel = bilibili.dynamic.common.ShareChannel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareChannel> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareChannel",
            messageClass = bilibili.dynamic.common.ShareChannel::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_origin",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareOrigin",
                        value = bilibili.dynamic.common.ShareChannel::shareOrigin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "oid",
                        value = bilibili.dynamic.common.ShareChannel::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sid",
                        value = bilibili.dynamic.common.ShareChannel::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_channels",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.ShareChannelItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareChannelItem.Companion)),
                        jsonName = "shareChannels",
                        value = bilibili.dynamic.common.ShareChannel::shareChannels
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareChannelItem(
    val name: String = "",
    val picture: String = "",
    val shareChannel: String = "",
    val reserve: bilibili.dynamic.common.ShareReserve? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareChannelItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareChannelItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareChannelItem> {
        public val defaultInstance: bilibili.dynamic.common.ShareChannelItem by lazy { bilibili.dynamic.common.ShareChannelItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareChannelItem = bilibili.dynamic.common.ShareChannelItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareChannelItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareChannelItem",
            messageClass = bilibili.dynamic.common.ShareChannelItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.common.ShareChannelItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "picture",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "picture",
                        value = bilibili.dynamic.common.ShareChannelItem::picture
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_channel",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareChannel",
                        value = bilibili.dynamic.common.ShareChannelItem::shareChannel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareReserve.Companion),
                        jsonName = "reserve",
                        value = bilibili.dynamic.common.ShareChannelItem::reserve
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareDynWindow(
    val mainTitle: String = "",
    val subTitle: String = "",
    val dynItem: bilibili.app.dynamic.v2.DynamicItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareDynWindow = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareDynWindow> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareDynWindow> {
        public val defaultInstance: bilibili.dynamic.common.ShareDynWindow by lazy { bilibili.dynamic.common.ShareDynWindow() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareDynWindow = bilibili.dynamic.common.ShareDynWindow.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareDynWindow> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareDynWindow",
            messageClass = bilibili.dynamic.common.ShareDynWindow::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main_title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mainTitle",
                        value = bilibili.dynamic.common.ShareDynWindow::mainTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.dynamic.common.ShareDynWindow::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.DynamicItem.Companion),
                        jsonName = "dynItem",
                        value = bilibili.dynamic.common.ShareDynWindow::dynItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareReserve(
    val title: String = "",
    val desc: String = "",
    val qrCodeIcon: String = "",
    val qrCodeText: String = "",
    val qrCodeUrl: String = "",
    val name: String = "",
    val face: String = "",
    val poster: bilibili.dynamic.common.ShareReservePoster? = null,
    val reserveLottery: bilibili.dynamic.common.ShareReserveLottery? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareReserve = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReserve> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareReserve> {
        public val defaultInstance: bilibili.dynamic.common.ShareReserve by lazy { bilibili.dynamic.common.ShareReserve() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareReserve = bilibili.dynamic.common.ShareReserve.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReserve> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareReserve",
            messageClass = bilibili.dynamic.common.ShareReserve::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.ShareReserve::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.common.ShareReserve::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qr_code_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "qrCodeIcon",
                        value = bilibili.dynamic.common.ShareReserve::qrCodeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qr_code_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "qrCodeText",
                        value = bilibili.dynamic.common.ShareReserve::qrCodeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qr_code_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "qrCodeUrl",
                        value = bilibili.dynamic.common.ShareReserve::qrCodeUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.common.ShareReserve::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.common.ShareReserve::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poster",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareReservePoster.Companion),
                        jsonName = "poster",
                        value = bilibili.dynamic.common.ShareReserve::poster
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_lottery",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareReserveLottery.Companion),
                        jsonName = "reserveLottery",
                        value = bilibili.dynamic.common.ShareReserve::reserveLottery
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareReserveLottery(
    val icon: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareReserveLottery = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReserveLottery> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareReserveLottery> {
        public val defaultInstance: bilibili.dynamic.common.ShareReserveLottery by lazy { bilibili.dynamic.common.ShareReserveLottery() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareReserveLottery = bilibili.dynamic.common.ShareReserveLottery.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReserveLottery> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareReserveLottery",
            messageClass = bilibili.dynamic.common.ShareReserveLottery::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.ShareReserveLottery::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.common.ShareReserveLottery::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareReservePoster(
    val url: String = "",
    val width: Double = 0.0,
    val height: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareReservePoster = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReservePoster> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareReservePoster> {
        public val defaultInstance: bilibili.dynamic.common.ShareReservePoster by lazy { bilibili.dynamic.common.ShareReservePoster() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareReservePoster = bilibili.dynamic.common.ShareReservePoster.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareReservePoster> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareReservePoster",
            messageClass = bilibili.dynamic.common.ShareReservePoster::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.common.ShareReservePoster::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "width",
                        value = bilibili.dynamic.common.ShareReservePoster::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "height",
                        value = bilibili.dynamic.common.ShareReservePoster::height
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareResult(
    val shareEnable: Long = 0L,
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShareResult = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareResult> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShareResult> {
        public val defaultInstance: bilibili.dynamic.common.ShareResult by lazy { bilibili.dynamic.common.ShareResult() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShareResult = bilibili.dynamic.common.ShareResult.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShareResult> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShareResult",
            messageClass = bilibili.dynamic.common.ShareResult::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_enable",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "shareEnable",
                        value = bilibili.dynamic.common.ShareResult::shareEnable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.common.ShareResult::toast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShowMoreLaunchedActivity(
    val buttonText: String = "",
    val jumpUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.ShowMoreLaunchedActivity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShowMoreLaunchedActivity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.ShowMoreLaunchedActivity> {
        public val defaultInstance: bilibili.dynamic.common.ShowMoreLaunchedActivity by lazy { bilibili.dynamic.common.ShowMoreLaunchedActivity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.ShowMoreLaunchedActivity = bilibili.dynamic.common.ShowMoreLaunchedActivity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.ShowMoreLaunchedActivity> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.ShowMoreLaunchedActivity",
            messageClass = bilibili.dynamic.common.ShowMoreLaunchedActivity::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonText",
                        value = bilibili.dynamic.common.ShowMoreLaunchedActivity::buttonText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.common.ShowMoreLaunchedActivity::jumpUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Sketch(
    val title: String = "",
    val descText: String = "",
    val text: String = "",
    val bizId: Long = 0L,
    val bizType: Long = 0L,
    val coverUrl: String = "",
    val targetUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.Sketch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Sketch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.Sketch> {
        public val defaultInstance: bilibili.dynamic.common.Sketch by lazy { bilibili.dynamic.common.Sketch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.Sketch = bilibili.dynamic.common.Sketch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.Sketch> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.Sketch",
            messageClass = bilibili.dynamic.common.Sketch::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.Sketch::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText",
                        value = bilibili.dynamic.common.Sketch::descText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.common.Sketch::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.dynamic.common.Sketch::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizType",
                        value = bilibili.dynamic.common.Sketch::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverUrl",
                        value = bilibili.dynamic.common.Sketch::coverUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "targetUrl",
                        value = bilibili.dynamic.common.Sketch::targetUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextNode(
    val nodeType: bilibili.dynamic.common.TextNode.TextNodeType = bilibili.dynamic.common.TextNode.TextNodeType.fromValue(0),
    val word: bilibili.dynamic.common.WordNode? = null,
    val emote: bilibili.dynamic.common.EmoteNode? = null,
    val link: bilibili.dynamic.common.LinkNode? = null,
    val formula: bilibili.dynamic.common.FormulaNode? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.TextNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.TextNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.TextNode> {
        public val defaultInstance: bilibili.dynamic.common.TextNode by lazy { bilibili.dynamic.common.TextNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.TextNode = bilibili.dynamic.common.TextNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.TextNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.TextNode",
            messageClass = bilibili.dynamic.common.TextNode::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "node_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.TextNode.TextNodeType.Companion),
                        jsonName = "nodeType",
                        value = bilibili.dynamic.common.TextNode::nodeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "word",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.WordNode.Companion),
                        jsonName = "word",
                        value = bilibili.dynamic.common.TextNode::word
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "emote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.EmoteNode.Companion),
                        jsonName = "emote",
                        value = bilibili.dynamic.common.TextNode::emote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LinkNode.Companion),
                        jsonName = "link",
                        value = bilibili.dynamic.common.TextNode::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "formula",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.FormulaNode.Companion),
                        jsonName = "formula",
                        value = bilibili.dynamic.common.TextNode::formula
                    )
                )
            }
        )
    }

    public sealed class TextNodeType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.common.TextNode.TextNodeType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "TextNode.TextNodeType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : TextNodeType(0, "DEFAULT")
        public object WORDS : TextNodeType(1, "WORDS")
        public object EMOTE : TextNodeType(2, "EMOTE")
        public object AT : TextNodeType(3, "AT")
        public object BIZ_LINK : TextNodeType(4, "BIZ_LINK")
        public object FORMULA : TextNodeType(5, "FORMULA")
        public class UNRECOGNIZED(value: Int) : TextNodeType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.common.TextNode.TextNodeType> {
            public val values: List<bilibili.dynamic.common.TextNode.TextNodeType> by lazy { listOf(DEFAULT, WORDS, EMOTE, AT, BIZ_LINK, FORMULA) }
            override fun fromValue(value: Int): bilibili.dynamic.common.TextNode.TextNodeType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.dynamic.common.TextNode.TextNodeType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TextNodeType with name: $name")
        }
    }
}

@pbandk.Export
public data class TextParagraph(
    val nodes: List<bilibili.dynamic.common.TextNode> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.TextParagraph = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.TextParagraph> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.TextParagraph> {
        public val defaultInstance: bilibili.dynamic.common.TextParagraph by lazy { bilibili.dynamic.common.TextParagraph() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.TextParagraph = bilibili.dynamic.common.TextParagraph.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.TextParagraph> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.TextParagraph",
            messageClass = bilibili.dynamic.common.TextParagraph::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nodes",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.TextNode>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.TextNode.Companion)),
                        jsonName = "nodes",
                        value = bilibili.dynamic.common.TextParagraph::nodes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpPermission(
    val items: List<bilibili.dynamic.common.UpPermissionItem> = emptyList(),
    val launchedActivity: bilibili.dynamic.common.LaunchedActivity? = null,
    val shareResult: bilibili.dynamic.common.ShareResult? = null,
    val onlyFansPermission: bilibili.dynamic.common.OnlyFansPermission? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.UpPermission = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UpPermission> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.UpPermission> {
        public val defaultInstance: bilibili.dynamic.common.UpPermission by lazy { bilibili.dynamic.common.UpPermission() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.UpPermission = bilibili.dynamic.common.UpPermission.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UpPermission> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.UpPermission",
            messageClass = bilibili.dynamic.common.UpPermission::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.UpPermissionItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.UpPermissionItem.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.common.UpPermission::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "launched_activity",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LaunchedActivity.Companion),
                        jsonName = "launchedActivity",
                        value = bilibili.dynamic.common.UpPermission::launchedActivity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_result",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareResult.Companion),
                        jsonName = "shareResult",
                        value = bilibili.dynamic.common.UpPermission::shareResult
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans_permission",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.OnlyFansPermission.Companion),
                        jsonName = "onlyFansPermission",
                        value = bilibili.dynamic.common.UpPermission::onlyFansPermission
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpPermissionItem(
    val type: Int = 0,
    val permission: Int = 0,
    val title: String = "",
    val subtitle: String = "",
    val icon: String = "",
    val jumpUrl: String = "",
    val toast: String = "",
    val hasRedDot: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.UpPermissionItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UpPermissionItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.UpPermissionItem> {
        public val defaultInstance: bilibili.dynamic.common.UpPermissionItem by lazy { bilibili.dynamic.common.UpPermissionItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.UpPermissionItem = bilibili.dynamic.common.UpPermissionItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UpPermissionItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.UpPermissionItem",
            messageClass = bilibili.dynamic.common.UpPermissionItem::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.common.UpPermissionItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "permission",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "permission",
                        value = bilibili.dynamic.common.UpPermissionItem::permission
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.UpPermissionItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.dynamic.common.UpPermissionItem::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.common.UpPermissionItem::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.common.UpPermissionItem::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.common.UpPermissionItem::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_red_dot",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hasRedDot",
                        value = bilibili.dynamic.common.UpPermissionItem::hasRedDot
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserCreateMeta(
    val appMeta: bilibili.dynamic.common.MetaDataCtrl? = null,
    val loc: bilibili.dynamic.common.LbsLoc? = null,
    val repostMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.UserCreateMeta = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UserCreateMeta> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.UserCreateMeta> {
        public val defaultInstance: bilibili.dynamic.common.UserCreateMeta by lazy { bilibili.dynamic.common.UserCreateMeta() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.UserCreateMeta = bilibili.dynamic.common.UserCreateMeta.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.UserCreateMeta> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.UserCreateMeta",
            messageClass = bilibili.dynamic.common.UserCreateMeta::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_meta",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.MetaDataCtrl.Companion),
                        jsonName = "appMeta",
                        value = bilibili.dynamic.common.UserCreateMeta::appMeta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "loc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.LbsLoc.Companion),
                        jsonName = "loc",
                        value = bilibili.dynamic.common.UserCreateMeta::loc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost_mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "repostMode",
                        value = bilibili.dynamic.common.UserCreateMeta::repostMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoShareInfo(
    val cid: Long = 0L,
    val part: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.VideoShareInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.VideoShareInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.VideoShareInfo> {
        public val defaultInstance: bilibili.dynamic.common.VideoShareInfo by lazy { bilibili.dynamic.common.VideoShareInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.VideoShareInfo = bilibili.dynamic.common.VideoShareInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.VideoShareInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.VideoShareInfo",
            messageClass = bilibili.dynamic.common.VideoShareInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.common.VideoShareInfo::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "part",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "part",
                        value = bilibili.dynamic.common.VideoShareInfo::part
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoTs(
    val cid: Long = 0L,
    val oidType: Long = 0L,
    val status: Long = 0L,
    val index: Long = 0L,
    val seconds: Long = 0L,
    val cidcount: Long = 0L,
    val key: String = "",
    val title: String = "",
    val epid: Long = 0L,
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.VideoTs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.VideoTs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.VideoTs> {
        public val defaultInstance: bilibili.dynamic.common.VideoTs by lazy { bilibili.dynamic.common.VideoTs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.VideoTs = bilibili.dynamic.common.VideoTs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.VideoTs> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.VideoTs",
            messageClass = bilibili.dynamic.common.VideoTs::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.common.VideoTs::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oidType",
                        value = bilibili.dynamic.common.VideoTs::oidType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "status",
                        value = bilibili.dynamic.common.VideoTs::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "index",
                        value = bilibili.dynamic.common.VideoTs::index
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "seconds",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seconds",
                        value = bilibili.dynamic.common.VideoTs::seconds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cidcount",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cidcount",
                        value = bilibili.dynamic.common.VideoTs::cidcount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "key",
                        value = bilibili.dynamic.common.VideoTs::key
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.common.VideoTs::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epid",
                        value = bilibili.dynamic.common.VideoTs::epid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.common.VideoTs::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WordNode(
    val words: String = "",
    val fontSize: Double = 0.0,
    val color: String = "",
    val darkColor: String = "",
    val style: bilibili.dynamic.common.WordNode.WordNodeStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.WordNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.WordNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.common.WordNode> {
        public val defaultInstance: bilibili.dynamic.common.WordNode by lazy { bilibili.dynamic.common.WordNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.WordNode = bilibili.dynamic.common.WordNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.WordNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.common.WordNode",
            messageClass = bilibili.dynamic.common.WordNode::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "words",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "words",
                        value = bilibili.dynamic.common.WordNode::words
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "font_size",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "fontSize",
                        value = bilibili.dynamic.common.WordNode::fontSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "color",
                        value = bilibili.dynamic.common.WordNode::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dark_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "darkColor",
                        value = bilibili.dynamic.common.WordNode::darkColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.WordNode.WordNodeStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.common.WordNode::style
                    )
                )
            }
        )
    }

    public data class WordNodeStyle(
        val bold: Boolean = false,
        val italic: Boolean = false,
        val strikethrough: Boolean = false,
        val underline: Boolean = false,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.common.WordNode.WordNodeStyle = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.WordNode.WordNodeStyle> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.common.WordNode.WordNodeStyle> {
            public val defaultInstance: bilibili.dynamic.common.WordNode.WordNodeStyle by lazy { bilibili.dynamic.common.WordNode.WordNodeStyle() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.common.WordNode.WordNodeStyle = bilibili.dynamic.common.WordNode.WordNodeStyle.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.common.WordNode.WordNodeStyle> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.common.WordNode.WordNodeStyle",
                messageClass = bilibili.dynamic.common.WordNode.WordNodeStyle::class,
                messageCompanion = this,
                fields = buildList(4) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "bold",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "bold",
                            value = bilibili.dynamic.common.WordNode.WordNodeStyle::bold
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "italic",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "italic",
                            value = bilibili.dynamic.common.WordNode.WordNodeStyle::italic
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "strikethrough",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "strikethrough",
                            value = bilibili.dynamic.common.WordNode.WordNodeStyle::strikethrough
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "underline",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "underline",
                            value = bilibili.dynamic.common.WordNode.WordNodeStyle::underline
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArticle")
public fun Article?.orDefault(): bilibili.dynamic.common.Article = this ?: Article.defaultInstance

private fun Article.protoMergeImpl(plus: pbandk.Message?): Article = (plus as? Article)?.let {
    it.copy(
        cover = cover + plus.cover,
        bizTags = bizTags + plus.bizTags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Article.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Article {
    var categoryId = 0L
    var listId = 0L
    var originality = 0
    var reproduced = 0
    var cover: pbandk.ListWithSize.Builder<bilibili.dynamic.common.Pic>? = null
    var bizTags: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> categoryId = _fieldValue as Long
            2 -> listId = _fieldValue as Long
            3 -> originality = _fieldValue as Int
            4 -> reproduced = _fieldValue as Int
            5 -> cover = (cover ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.Pic> }
            6 -> bizTags = (bizTags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return Article(categoryId, listId, originality, reproduced,
        pbandk.ListWithSize.Builder.fixed(cover), pbandk.ListWithSize.Builder.fixed(bizTags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtGroup")
public fun AtGroup?.orDefault(): bilibili.dynamic.common.AtGroup = this ?: AtGroup.defaultInstance

private fun AtGroup.protoMergeImpl(plus: pbandk.Message?): AtGroup = (plus as? AtGroup)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtGroup.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtGroup {
    var groupType: bilibili.dynamic.common.AtGroupType = bilibili.dynamic.common.AtGroupType.fromValue(0)
    var groupName = ""
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.common.AtItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groupType = _fieldValue as bilibili.dynamic.common.AtGroupType
            2 -> groupName = _fieldValue as String
            3 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.AtItem> }
        }
    }

    return AtGroup(groupType, groupName, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtItem")
public fun AtItem?.orDefault(): bilibili.dynamic.common.AtItem = this ?: AtItem.defaultInstance

private fun AtItem.protoMergeImpl(plus: pbandk.Message?): AtItem = (plus as? AtItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtItem {
    var uid = 0L
    var name = ""
    var face = ""
    var fans = 0
    var officialVerifyType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> fans = _fieldValue as Int
            5 -> officialVerifyType = _fieldValue as Int
        }
    }

    return AtItem(uid, name, face, fans,
        officialVerifyType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtListReq")
public fun AtListReq?.orDefault(): bilibili.dynamic.common.AtListReq = this ?: AtListReq.defaultInstance

private fun AtListReq.protoMergeImpl(plus: pbandk.Message?): AtListReq = (plus as? AtListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtListReq {
    var uid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
        }
    }

    return AtListReq(uid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtListRsp")
public fun AtListRsp?.orDefault(): bilibili.dynamic.common.AtListRsp = this ?: AtListRsp.defaultInstance

private fun AtListRsp.protoMergeImpl(plus: pbandk.Message?): AtListRsp = (plus as? AtListRsp)?.let {
    it.copy(
        groups = groups + plus.groups,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtListRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtListRsp {
    var groups: pbandk.ListWithSize.Builder<bilibili.dynamic.common.AtGroup>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groups = (groups ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.AtGroup> }
        }
    }

    return AtListRsp(pbandk.ListWithSize.Builder.fixed(groups), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtSearchReq")
public fun AtSearchReq?.orDefault(): bilibili.dynamic.common.AtSearchReq = this ?: AtSearchReq.defaultInstance

private fun AtSearchReq.protoMergeImpl(plus: pbandk.Message?): AtSearchReq = (plus as? AtSearchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtSearchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtSearchReq {
    var uid = 0L
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> keyword = _fieldValue as String
        }
    }

    return AtSearchReq(uid, keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBottomBusiness")
public fun BottomBusiness?.orDefault(): bilibili.dynamic.common.BottomBusiness = this ?: BottomBusiness.defaultInstance

private fun BottomBusiness.protoMergeImpl(plus: pbandk.Message?): BottomBusiness = (plus as? BottomBusiness)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BottomBusiness.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BottomBusiness {
    var rid = 0L
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rid = _fieldValue as Long
            2 -> type = _fieldValue as Long
        }
    }

    return BottomBusiness(rid, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardParagraph")
public fun CardParagraph?.orDefault(): bilibili.dynamic.common.CardParagraph = this ?: CardParagraph.defaultInstance

private fun CardParagraph.protoMergeImpl(plus: pbandk.Message?): CardParagraph = (plus as? CardParagraph)?.let {
    it.copy(
        card = card?.plus(plus.card) ?: plus.card,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardParagraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardParagraph {
    var card: bilibili.dynamic.common.LinkNode? = null
    var defaultText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> card = _fieldValue as bilibili.dynamic.common.LinkNode
            2 -> defaultText = _fieldValue as String
        }
    }

    return CardParagraph(card, defaultText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCodeParagraph")
public fun CodeParagraph?.orDefault(): bilibili.dynamic.common.CodeParagraph = this ?: CodeParagraph.defaultInstance

private fun CodeParagraph.protoMergeImpl(plus: pbandk.Message?): CodeParagraph = (plus as? CodeParagraph)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CodeParagraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CodeParagraph {
    var lang = ""
    var content = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lang = _fieldValue as String
            2 -> content = _fieldValue as String
        }
    }

    return CodeParagraph(lang, content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForColors")
public fun Colors?.orDefault(): bilibili.dynamic.common.Colors = this ?: Colors.defaultInstance

private fun Colors.protoMergeImpl(plus: pbandk.Message?): Colors = (plus as? Colors)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Colors.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Colors {
    var colorDay = ""
    var colorNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> colorDay = _fieldValue as String
            2 -> colorNight = _fieldValue as String
        }
    }

    return Colors(colorDay, colorNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateActivity")
public fun CreateActivity?.orDefault(): bilibili.dynamic.common.CreateActivity = this ?: CreateActivity.defaultInstance

private fun CreateActivity.protoMergeImpl(plus: pbandk.Message?): CreateActivity = (plus as? CreateActivity)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateActivity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateActivity {
    var activityId = 0L
    var activityState = 0
    var isNewActivity = 0
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activityId = _fieldValue as Long
            2 -> activityState = _fieldValue as Int
            3 -> isNewActivity = _fieldValue as Int
            4 -> action = _fieldValue as Int
        }
    }

    return CreateActivity(activityId, activityState, isNewActivity, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateAttachCard")
public fun CreateAttachCard?.orDefault(): bilibili.dynamic.common.CreateAttachCard = this ?: CreateAttachCard.defaultInstance

private fun CreateAttachCard.protoMergeImpl(plus: pbandk.Message?): CreateAttachCard = (plus as? CreateAttachCard)?.let {
    it.copy(
        goods = goods?.plus(plus.goods) ?: plus.goods,
        commonCard = commonCard?.plus(plus.commonCard) ?: plus.commonCard,
        commercial = commercial?.plus(plus.commercial) ?: plus.commercial,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateAttachCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateAttachCard {
    var goods: bilibili.dynamic.common.CreateGoodsCard? = null
    var commonCard: bilibili.dynamic.common.CreateCommonAttachCard? = null
    var commercial: bilibili.dynamic.common.CreateCommercialCard? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> goods = _fieldValue as bilibili.dynamic.common.CreateGoodsCard
            2 -> commonCard = _fieldValue as bilibili.dynamic.common.CreateCommonAttachCard
            3 -> commercial = _fieldValue as bilibili.dynamic.common.CreateCommercialCard
        }
    }

    return CreateAttachCard(goods, commonCard, commercial, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateCheckResp")
public fun CreateCheckResp?.orDefault(): bilibili.dynamic.common.CreateCheckResp = this ?: CreateCheckResp.defaultInstance

private fun CreateCheckResp.protoMergeImpl(plus: pbandk.Message?): CreateCheckResp = (plus as? CreateCheckResp)?.let {
    it.copy(
        setting = setting?.plus(plus.setting) ?: plus.setting,
        permission = permission?.plus(plus.permission) ?: plus.permission,
        shareInfo = shareInfo?.plus(plus.shareInfo) ?: plus.shareInfo,
        yellowBar = yellowBar?.plus(plus.yellowBar) ?: plus.yellowBar,
        plusRedDot = plusRedDot?.plus(plus.plusRedDot) ?: plus.plusRedDot,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateCheckResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateCheckResp {
    var setting: bilibili.dynamic.common.PublishSetting? = null
    var permission: bilibili.dynamic.common.UpPermission? = null
    var shareInfo: bilibili.dynamic.common.ShareChannel? = null
    var yellowBar: bilibili.dynamic.common.PublishYellowBar? = null
    var plusRedDot: bilibili.dynamic.common.PlusRedDot? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> setting = _fieldValue as bilibili.dynamic.common.PublishSetting
            2 -> permission = _fieldValue as bilibili.dynamic.common.UpPermission
            3 -> shareInfo = _fieldValue as bilibili.dynamic.common.ShareChannel
            4 -> yellowBar = _fieldValue as bilibili.dynamic.common.PublishYellowBar
            5 -> plusRedDot = _fieldValue as bilibili.dynamic.common.PlusRedDot
        }
    }

    return CreateCheckResp(setting, permission, shareInfo, yellowBar,
        plusRedDot, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateCommercialCard")
public fun CreateCommercialCard?.orDefault(): bilibili.dynamic.common.CreateCommercialCard = this ?: CreateCommercialCard.defaultInstance

private fun CreateCommercialCard.protoMergeImpl(plus: pbandk.Message?): CreateCommercialCard = (plus as? CreateCommercialCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateCommercialCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateCommercialCard {
    var commercialEntityType = 0L
    var commercialEntityId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> commercialEntityType = _fieldValue as Long
            2 -> commercialEntityId = _fieldValue as Long
        }
    }

    return CreateCommercialCard(commercialEntityType, commercialEntityId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateCommonAttachCard")
public fun CreateCommonAttachCard?.orDefault(): bilibili.dynamic.common.CreateCommonAttachCard = this ?: CreateCommonAttachCard.defaultInstance

private fun CreateCommonAttachCard.protoMergeImpl(plus: pbandk.Message?): CreateCommonAttachCard = (plus as? CreateCommonAttachCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateCommonAttachCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateCommonAttachCard {
    var type: bilibili.dynamic.common.AttachCardType = bilibili.dynamic.common.AttachCardType.fromValue(0)
    var bizId = 0L
    var reserveSource = 0
    var reserveLottery = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.common.AttachCardType
            2 -> bizId = _fieldValue as Long
            3 -> reserveSource = _fieldValue as Int
            4 -> reserveLottery = _fieldValue as Int
        }
    }

    return CreateCommonAttachCard(type, bizId, reserveSource, reserveLottery, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateContent")
public fun CreateContent?.orDefault(): bilibili.dynamic.common.CreateContent = this ?: CreateContent.defaultInstance

private fun CreateContent.protoMergeImpl(plus: pbandk.Message?): CreateContent = (plus as? CreateContent)?.let {
    it.copy(
        contents = contents + plus.contents,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateContent {
    var contents: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreateContentItem>? = null
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> contents = (contents ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreateContentItem> }
            2 -> title = _fieldValue as String
        }
    }

    return CreateContent(pbandk.ListWithSize.Builder.fixed(contents), title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateContentItem")
public fun CreateContentItem?.orDefault(): bilibili.dynamic.common.CreateContentItem = this ?: CreateContentItem.defaultInstance

private fun CreateContentItem.protoMergeImpl(plus: pbandk.Message?): CreateContentItem = (plus as? CreateContentItem)?.let {
    it.copy(
        goods = goods?.plus(plus.goods) ?: plus.goods,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateContentItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateContentItem {
    var rawText = ""
    var type: bilibili.dynamic.common.ContentType = bilibili.dynamic.common.ContentType.fromValue(0)
    var bizId = ""
    var goods: bilibili.dynamic.common.GoodsContent? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rawText = _fieldValue as String
            2 -> type = _fieldValue as bilibili.dynamic.common.ContentType
            3 -> bizId = _fieldValue as String
            4 -> goods = _fieldValue as bilibili.dynamic.common.GoodsContent
        }
    }

    return CreateContentItem(rawText, type, bizId, goods, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateDynVideo")
public fun CreateDynVideo?.orDefault(): bilibili.dynamic.common.CreateDynVideo = this ?: CreateDynVideo.defaultInstance

private fun CreateDynVideo.protoMergeImpl(plus: pbandk.Message?): CreateDynVideo = (plus as? CreateDynVideo)?.let {
    it.copy(
        videos = videos + plus.videos,
        watermark = watermark?.plus(plus.watermark) ?: plus.watermark,
        vote = vote?.plus(plus.vote) ?: plus.vote,
        topicDetail = topicDetail?.plus(plus.topicDetail) ?: plus.topicDetail,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateDynVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateDynVideo {
    var relationFrom = ""
    var bizFrom = 0
    var copyright = 0
    var noPublic = 0
    var noReprint = 0
    var source = ""
    var cover = ""
    var title = ""
    var tid = 0L
    var tag = ""
    var desc = ""
    var descFormatId = 0L
    var openElec = 0
    var dtime = 0
    var videos: pbandk.ListWithSize.Builder<bilibili.dynamic.common.DynVideoMultiP>? = null
    var watermark: bilibili.dynamic.common.DynVideoWatermark? = null
    var missionId = 0L
    var dynamic = ""
    var dynamicExtension = ""
    var dynamicCtrl = ""
    var dynamicFrom = ""
    var lotteryId = 0L
    var vote: bilibili.dynamic.common.DynVideoVote? = null
    var upSelectionReply = false
    var upCloseReply = false
    var upCloseDanmu = false
    var upFrom = 0L
    var duration = 0L
    var topicId = 0L
    var uploadId = ""
    var topicDetail: bilibili.dynamic.common.DynVideoTopic? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> relationFrom = _fieldValue as String
            3 -> bizFrom = _fieldValue as Int
            4 -> copyright = _fieldValue as Int
            5 -> noPublic = _fieldValue as Int
            6 -> noReprint = _fieldValue as Int
            7 -> source = _fieldValue as String
            8 -> cover = _fieldValue as String
            9 -> title = _fieldValue as String
            10 -> tid = _fieldValue as Long
            11 -> tag = _fieldValue as String
            12 -> desc = _fieldValue as String
            13 -> descFormatId = _fieldValue as Long
            14 -> openElec = _fieldValue as Int
            15 -> dtime = _fieldValue as Int
            16 -> videos = (videos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.DynVideoMultiP> }
            17 -> watermark = _fieldValue as bilibili.dynamic.common.DynVideoWatermark
            18 -> missionId = _fieldValue as Long
            19 -> dynamic = _fieldValue as String
            20 -> dynamicExtension = _fieldValue as String
            21 -> dynamicCtrl = _fieldValue as String
            22 -> dynamicFrom = _fieldValue as String
            23 -> lotteryId = _fieldValue as Long
            24 -> vote = _fieldValue as bilibili.dynamic.common.DynVideoVote
            25 -> upSelectionReply = _fieldValue as Boolean
            26 -> upCloseReply = _fieldValue as Boolean
            27 -> upCloseDanmu = _fieldValue as Boolean
            28 -> upFrom = _fieldValue as Long
            29 -> duration = _fieldValue as Long
            30 -> topicId = _fieldValue as Long
            31 -> uploadId = _fieldValue as String
            32 -> topicDetail = _fieldValue as bilibili.dynamic.common.DynVideoTopic
        }
    }

    return CreateDynVideo(relationFrom, bizFrom, copyright, noPublic,
        noReprint, source, cover, title,
        tid, tag, desc, descFormatId,
        openElec, dtime, pbandk.ListWithSize.Builder.fixed(videos), watermark,
        missionId, dynamic, dynamicExtension, dynamicCtrl,
        dynamicFrom, lotteryId, vote, upSelectionReply,
        upCloseReply, upCloseDanmu, upFrom, duration,
        topicId, uploadId, topicDetail, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateDynVideoResult")
public fun CreateDynVideoResult?.orDefault(): bilibili.dynamic.common.CreateDynVideoResult = this ?: CreateDynVideoResult.defaultInstance

private fun CreateDynVideoResult.protoMergeImpl(plus: pbandk.Message?): CreateDynVideoResult = (plus as? CreateDynVideoResult)?.let {
    it.copy(
        submitactBanner = submitactBanner?.plus(plus.submitactBanner) ?: plus.submitactBanner,
        pushIntro = pushIntro?.plus(plus.pushIntro) ?: plus.pushIntro,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateDynVideoResult.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateDynVideoResult {
    var aid = 0L
    var message = ""
    var submitactBanner: bilibili.dynamic.common.DynVideoSubmitActBanner? = null
    var pushIntro: bilibili.dynamic.common.DynVideoPushIntro? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> message = _fieldValue as String
            3 -> submitactBanner = _fieldValue as bilibili.dynamic.common.DynVideoSubmitActBanner
            4 -> pushIntro = _fieldValue as bilibili.dynamic.common.DynVideoPushIntro
        }
    }

    return CreateDynVideoResult(aid, message, submitactBanner, pushIntro, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateGoodsCard")
public fun CreateGoodsCard?.orDefault(): bilibili.dynamic.common.CreateGoodsCard = this ?: CreateGoodsCard.defaultInstance

private fun CreateGoodsCard.protoMergeImpl(plus: pbandk.Message?): CreateGoodsCard = (plus as? CreateGoodsCard)?.let {
    it.copy(
        itemId = itemId + plus.itemId,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateGoodsCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateGoodsCard {
    var itemId: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemId = (itemId ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return CreateGoodsCard(pbandk.ListWithSize.Builder.fixed(itemId), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateOption")
public fun CreateOption?.orDefault(): bilibili.dynamic.common.CreateOption = this ?: CreateOption.defaultInstance

private fun CreateOption.protoMergeImpl(plus: pbandk.Message?): CreateOption = (plus as? CreateOption)?.let {
    it.copy(
        videoShareInfo = videoShareInfo?.plus(plus.videoShareInfo) ?: plus.videoShareInfo,
        activity = activity?.plus(plus.activity) ?: plus.activity,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateOption {
    var upChooseComment = 0
    var closeComment = 0
    var foldExclude = 0
    var auditLevel = 0
    var syncToComment = 0
    var videoShareInfo: bilibili.dynamic.common.VideoShareInfo? = null
    var activity: bilibili.dynamic.common.CreateActivity? = null
    var picMode = 0
    var onlyFans = 0L
    var limitPegasus = 0
    var limitSearch = 0
    var timerPubTime = 0L
    var onlyFansDnd = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upChooseComment = _fieldValue as Int
            2 -> closeComment = _fieldValue as Int
            3 -> foldExclude = _fieldValue as Int
            4 -> auditLevel = _fieldValue as Int
            5 -> syncToComment = _fieldValue as Int
            6 -> videoShareInfo = _fieldValue as bilibili.dynamic.common.VideoShareInfo
            7 -> activity = _fieldValue as bilibili.dynamic.common.CreateActivity
            10 -> picMode = _fieldValue as Int
            11 -> onlyFans = _fieldValue as Long
            12 -> limitPegasus = _fieldValue as Int
            13 -> limitSearch = _fieldValue as Int
            14 -> timerPubTime = _fieldValue as Long
            15 -> onlyFansDnd = _fieldValue as Long
        }
    }

    return CreateOption(upChooseComment, closeComment, foldExclude, auditLevel,
        syncToComment, videoShareInfo, activity, picMode,
        onlyFans, limitPegasus, limitSearch, timerPubTime,
        onlyFansDnd, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePic")
public fun CreatePic?.orDefault(): bilibili.dynamic.common.CreatePic = this ?: CreatePic.defaultInstance

private fun CreatePic.protoMergeImpl(plus: pbandk.Message?): CreatePic = (plus as? CreatePic)?.let {
    it.copy(
        imgTags = imgTags + plus.imgTags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePic {
    var imgSrc = ""
    var imgWidth = 0.0
    var imgHeight = 0.0
    var imgSize = 0.0
    var imgTags: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePicTag>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> imgSrc = _fieldValue as String
            2 -> imgWidth = _fieldValue as Double
            3 -> imgHeight = _fieldValue as Double
            4 -> imgSize = _fieldValue as Double
            5 -> imgTags = (imgTags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePicTag> }
        }
    }

    return CreatePic(imgSrc, imgWidth, imgHeight, imgSize,
        pbandk.ListWithSize.Builder.fixed(imgTags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePicTag")
public fun CreatePicTag?.orDefault(): bilibili.dynamic.common.CreatePicTag = this ?: CreatePicTag.defaultInstance

private fun CreatePicTag.protoMergeImpl(plus: pbandk.Message?): CreatePicTag = (plus as? CreatePicTag)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePicTag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePicTag {
    var itemId = 0L
    var tid = 0L
    var mid = 0L
    var text = ""
    var textString = ""
    var type = 0L
    var sourceType = 0L
    var url = ""
    var schemaUrl = ""
    var jumpUrl = ""
    var orientation = 0L
    var x = 0L
    var y = 0L
    var poi = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemId = _fieldValue as Long
            2 -> tid = _fieldValue as Long
            3 -> mid = _fieldValue as Long
            4 -> text = _fieldValue as String
            5 -> textString = _fieldValue as String
            6 -> type = _fieldValue as Long
            7 -> sourceType = _fieldValue as Long
            8 -> url = _fieldValue as String
            9 -> schemaUrl = _fieldValue as String
            10 -> jumpUrl = _fieldValue as String
            11 -> orientation = _fieldValue as Long
            12 -> x = _fieldValue as Long
            13 -> y = _fieldValue as Long
            14 -> poi = _fieldValue as String
        }
    }

    return CreatePicTag(itemId, tid, mid, text,
        textString, type, sourceType, url,
        schemaUrl, jumpUrl, orientation, x,
        y, poi, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateResp")
public fun CreateResp?.orDefault(): bilibili.dynamic.common.CreateResp = this ?: CreateResp.defaultInstance

private fun CreateResp.protoMergeImpl(plus: pbandk.Message?): CreateResp = (plus as? CreateResp)?.let {
    it.copy(
        fakeCard = fakeCard?.plus(plus.fakeCard) ?: plus.fakeCard,
        videoResult = videoResult?.plus(plus.videoResult) ?: plus.videoResult,
        shareWindow = shareWindow?.plus(plus.shareWindow) ?: plus.shareWindow,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateResp {
    var dynId = 0L
    var dynIdStr = ""
    var dynType = 0L
    var dynRid = 0L
    var fakeCard: bilibili.app.dynamic.v2.DynamicItem? = null
    var videoResult: bilibili.dynamic.common.CreateDynVideoResult? = null
    var shareWindow: bilibili.dynamic.common.ShareDynWindow? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> dynIdStr = _fieldValue as String
            3 -> dynType = _fieldValue as Long
            4 -> dynRid = _fieldValue as Long
            5 -> fakeCard = _fieldValue as bilibili.app.dynamic.v2.DynamicItem
            6 -> videoResult = _fieldValue as bilibili.dynamic.common.CreateDynVideoResult
            7 -> shareWindow = _fieldValue as bilibili.dynamic.common.ShareDynWindow
        }
    }

    return CreateResp(dynId, dynIdStr, dynType, dynRid,
        fakeCard, videoResult, shareWindow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateTag")
public fun CreateTag?.orDefault(): bilibili.dynamic.common.CreateTag = this ?: CreateTag.defaultInstance

private fun CreateTag.protoMergeImpl(plus: pbandk.Message?): CreateTag = (plus as? CreateTag)?.let {
    it.copy(
        lbs = lbs?.plus(plus.lbs) ?: plus.lbs,
        sdkGame = sdkGame?.plus(plus.sdkGame) ?: plus.sdkGame,
        diversion = diversion?.plus(plus.diversion) ?: plus.diversion,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateTag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateTag {
    var lbs: bilibili.dynamic.common.ExtLbs? = null
    var sdkGame: bilibili.dynamic.common.BottomBusiness? = null
    var diversion: bilibili.dynamic.common.BottomBusiness? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lbs = _fieldValue as bilibili.dynamic.common.ExtLbs
            2 -> sdkGame = _fieldValue as bilibili.dynamic.common.BottomBusiness
            3 -> diversion = _fieldValue as bilibili.dynamic.common.BottomBusiness
        }
    }

    return CreateTag(lbs, sdkGame, diversion, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateTopic")
public fun CreateTopic?.orDefault(): bilibili.dynamic.common.CreateTopic = this ?: CreateTopic.defaultInstance

private fun CreateTopic.protoMergeImpl(plus: pbandk.Message?): CreateTopic = (plus as? CreateTopic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateTopic {
    var id = 0L
    var name = ""
    var fromSource = ""
    var fromTopicId = 0L
    var superTopicId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> fromSource = _fieldValue as String
            4 -> fromTopicId = _fieldValue as Long
            5 -> superTopicId = _fieldValue as Long
        }
    }

    return CreateTopic(id, name, fromSource, fromTopicId,
        superTopicId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynIdentity")
public fun DynIdentity?.orDefault(): bilibili.dynamic.common.DynIdentity = this ?: DynIdentity.defaultInstance

private fun DynIdentity.protoMergeImpl(plus: pbandk.Message?): DynIdentity = (plus as? DynIdentity)?.let {
    it.copy(
        revsId = revsId?.plus(plus.revsId) ?: plus.revsId,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynIdentity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynIdentity {
    var dynId = 0L
    var revsId: bilibili.dynamic.common.DynRevsId? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> revsId = _fieldValue as bilibili.dynamic.common.DynRevsId
        }
    }

    return DynIdentity(dynId, revsId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynRevsId")
public fun DynRevsId?.orDefault(): bilibili.dynamic.common.DynRevsId = this ?: DynRevsId.defaultInstance

private fun DynRevsId.protoMergeImpl(plus: pbandk.Message?): DynRevsId = (plus as? DynRevsId)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynRevsId.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynRevsId {
    var dynType = 0L
    var rid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynType = _fieldValue as Long
            2 -> rid = _fieldValue as Long
        }
    }

    return DynRevsId(dynType, rid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoEditor")
public fun DynVideoEditor?.orDefault(): bilibili.dynamic.common.DynVideoEditor = this ?: DynVideoEditor.defaultInstance

private fun DynVideoEditor.protoMergeImpl(plus: pbandk.Message?): DynVideoEditor = (plus as? DynVideoEditor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoEditor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoEditor {
    var cid = 0L
    var upfrom = 0
    var filters = ""
    var fonts = ""
    var subtitles = ""
    var bgms = ""
    var stickers = ""
    var videoupStickers = ""
    var trans = ""
    var makeups = ""
    var surgerys = ""
    var videofxs = ""
    var themes = ""
    var cooperates = ""
    var rhythms = ""
    var effects = ""
    var backgrounds = ""
    var videos = ""
    var sounds = ""
    var flowers = ""
    var coverTemplates = ""
    var tts = ""
    var openings = ""
    var recordText = false
    var vupers = ""
    var features = ""
    var bcutFeatures = ""
    var audioRecord = 0
    var camera = 0
    var speed = 0
    var cameraRotate = 0
    var screenRecord = 0
    var defaultEnd = 0
    var duration = 0
    var picCount = 0
    var videoCount = 0
    var shotDuration = 0
    var shotGame = ""
    var highlight = false
    var highlightCnt = 0
    var pipCount = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> upfrom = _fieldValue as Int
            3 -> filters = _fieldValue as String
            4 -> fonts = _fieldValue as String
            5 -> subtitles = _fieldValue as String
            6 -> bgms = _fieldValue as String
            7 -> stickers = _fieldValue as String
            8 -> videoupStickers = _fieldValue as String
            9 -> trans = _fieldValue as String
            10 -> makeups = _fieldValue as String
            11 -> surgerys = _fieldValue as String
            12 -> videofxs = _fieldValue as String
            13 -> themes = _fieldValue as String
            14 -> cooperates = _fieldValue as String
            15 -> rhythms = _fieldValue as String
            16 -> effects = _fieldValue as String
            17 -> backgrounds = _fieldValue as String
            18 -> videos = _fieldValue as String
            19 -> sounds = _fieldValue as String
            20 -> flowers = _fieldValue as String
            21 -> coverTemplates = _fieldValue as String
            22 -> tts = _fieldValue as String
            23 -> openings = _fieldValue as String
            24 -> recordText = _fieldValue as Boolean
            25 -> vupers = _fieldValue as String
            26 -> features = _fieldValue as String
            27 -> bcutFeatures = _fieldValue as String
            28 -> audioRecord = _fieldValue as Int
            29 -> camera = _fieldValue as Int
            30 -> speed = _fieldValue as Int
            31 -> cameraRotate = _fieldValue as Int
            32 -> screenRecord = _fieldValue as Int
            33 -> defaultEnd = _fieldValue as Int
            34 -> duration = _fieldValue as Int
            35 -> picCount = _fieldValue as Int
            36 -> videoCount = _fieldValue as Int
            37 -> shotDuration = _fieldValue as Int
            38 -> shotGame = _fieldValue as String
            39 -> highlight = _fieldValue as Boolean
            40 -> highlightCnt = _fieldValue as Int
            41 -> pipCount = _fieldValue as Int
        }
    }

    return DynVideoEditor(cid, upfrom, filters, fonts,
        subtitles, bgms, stickers, videoupStickers,
        trans, makeups, surgerys, videofxs,
        themes, cooperates, rhythms, effects,
        backgrounds, videos, sounds, flowers,
        coverTemplates, tts, openings, recordText,
        vupers, features, bcutFeatures, audioRecord,
        camera, speed, cameraRotate, screenRecord,
        defaultEnd, duration, picCount, videoCount,
        shotDuration, shotGame, highlight, highlightCnt,
        pipCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoHotAct")
public fun DynVideoHotAct?.orDefault(): bilibili.dynamic.common.DynVideoHotAct = this ?: DynVideoHotAct.defaultInstance

private fun DynVideoHotAct.protoMergeImpl(plus: pbandk.Message?): DynVideoHotAct = (plus as? DynVideoHotAct)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoHotAct.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoHotAct {
    var actId = 0L
    var etime = 0L
    var id = 0L
    var pic = ""
    var stime = 0L
    var title = ""
    var link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> actId = _fieldValue as Long
            2 -> etime = _fieldValue as Long
            3 -> id = _fieldValue as Long
            4 -> pic = _fieldValue as String
            5 -> stime = _fieldValue as Long
            6 -> title = _fieldValue as String
            7 -> link = _fieldValue as String
        }
    }

    return DynVideoHotAct(actId, etime, id, pic,
        stime, title, link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoMultiP")
public fun DynVideoMultiP?.orDefault(): bilibili.dynamic.common.DynVideoMultiP = this ?: DynVideoMultiP.defaultInstance

private fun DynVideoMultiP.protoMergeImpl(plus: pbandk.Message?): DynVideoMultiP = (plus as? DynVideoMultiP)?.let {
    it.copy(
        editor = editor?.plus(plus.editor) ?: plus.editor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoMultiP.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoMultiP {
    var title = ""
    var filename = ""
    var cid = 0L
    var editor: bilibili.dynamic.common.DynVideoEditor? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> filename = _fieldValue as String
            3 -> cid = _fieldValue as Long
            4 -> editor = _fieldValue as bilibili.dynamic.common.DynVideoEditor
        }
    }

    return DynVideoMultiP(title, filename, cid, editor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoPushIntro")
public fun DynVideoPushIntro?.orDefault(): bilibili.dynamic.common.DynVideoPushIntro = this ?: DynVideoPushIntro.defaultInstance

private fun DynVideoPushIntro.protoMergeImpl(plus: pbandk.Message?): DynVideoPushIntro = (plus as? DynVideoPushIntro)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoPushIntro.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoPushIntro {
    var show = 0
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> show = _fieldValue as Int
            2 -> text = _fieldValue as String
        }
    }

    return DynVideoPushIntro(show, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoSubmitActBanner")
public fun DynVideoSubmitActBanner?.orDefault(): bilibili.dynamic.common.DynVideoSubmitActBanner = this ?: DynVideoSubmitActBanner.defaultInstance

private fun DynVideoSubmitActBanner.protoMergeImpl(plus: pbandk.Message?): DynVideoSubmitActBanner = (plus as? DynVideoSubmitActBanner)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoSubmitActBanner.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoSubmitActBanner {
    var hotactText = ""
    var hotactUrl = ""
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.common.DynVideoHotAct>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hotactText = _fieldValue as String
            2 -> hotactUrl = _fieldValue as String
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.DynVideoHotAct> }
        }
    }

    return DynVideoSubmitActBanner(hotactText, hotactUrl, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoTopic")
public fun DynVideoTopic?.orDefault(): bilibili.dynamic.common.DynVideoTopic = this ?: DynVideoTopic.defaultInstance

private fun DynVideoTopic.protoMergeImpl(plus: pbandk.Message?): DynVideoTopic = (plus as? DynVideoTopic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoTopic {
    var fromSource = ""
    var fromTopicId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fromSource = _fieldValue as String
            2 -> fromTopicId = _fieldValue as Long
        }
    }

    return DynVideoTopic(fromSource, fromTopicId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoVote")
public fun DynVideoVote?.orDefault(): bilibili.dynamic.common.DynVideoVote = this ?: DynVideoVote.defaultInstance

private fun DynVideoVote.protoMergeImpl(plus: pbandk.Message?): DynVideoVote = (plus as? DynVideoVote)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoVote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoVote {
    var voteId = 0L
    var voteTitle = ""
    var topForReply = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> voteId = _fieldValue as Long
            2 -> voteTitle = _fieldValue as String
            3 -> topForReply = _fieldValue as Int
        }
    }

    return DynVideoVote(voteId, voteTitle, topForReply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoWatermark")
public fun DynVideoWatermark?.orDefault(): bilibili.dynamic.common.DynVideoWatermark = this ?: DynVideoWatermark.defaultInstance

private fun DynVideoWatermark.protoMergeImpl(plus: pbandk.Message?): DynVideoWatermark = (plus as? DynVideoWatermark)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoWatermark.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoWatermark {
    var state = 0
    var type = 0
    var position = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> state = _fieldValue as Int
            2 -> type = _fieldValue as Int
            3 -> position = _fieldValue as Int
        }
    }

    return DynVideoWatermark(state, type, position, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEmoteNode")
public fun EmoteNode?.orDefault(): bilibili.dynamic.common.EmoteNode = this ?: EmoteNode.defaultInstance

private fun EmoteNode.protoMergeImpl(plus: pbandk.Message?): EmoteNode = (plus as? EmoteNode)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EmoteNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EmoteNode {
    var rawText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rawText = _fieldValue as String
        }
    }

    return EmoteNode(rawText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtLbs")
public fun ExtLbs?.orDefault(): bilibili.dynamic.common.ExtLbs = this ?: ExtLbs.defaultInstance

private fun ExtLbs.protoMergeImpl(plus: pbandk.Message?): ExtLbs = (plus as? ExtLbs)?.let {
    it.copy(
        location = location?.plus(plus.location) ?: plus.location,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtLbs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtLbs {
    var address = ""
    var distance = 0L
    var type = 0L
    var poi = ""
    var location: bilibili.dynamic.common.LbsLoc? = null
    var showTitle = ""
    var title = ""
    var showDistance = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> address = _fieldValue as String
            2 -> distance = _fieldValue as Long
            3 -> type = _fieldValue as Long
            4 -> poi = _fieldValue as String
            5 -> location = _fieldValue as bilibili.dynamic.common.LbsLoc
            6 -> showTitle = _fieldValue as String
            7 -> title = _fieldValue as String
            8 -> showDistance = _fieldValue as String
        }
    }

    return ExtLbs(address, distance, type, poi,
        location, showTitle, title, showDistance, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFormulaNode")
public fun FormulaNode?.orDefault(): bilibili.dynamic.common.FormulaNode = this ?: FormulaNode.defaultInstance

private fun FormulaNode.protoMergeImpl(plus: pbandk.Message?): FormulaNode = (plus as? FormulaNode)?.let {
    it.copy(
        imageSpec = imageSpec?.plus(plus.imageSpec) ?: plus.imageSpec,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FormulaNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FormulaNode {
    var latexContent = ""
    var imageSpec: bilibili.dynamic.common.ImgInlineCfg? = null
    var pngImageData: pbandk.ByteArr = pbandk.ByteArr.empty

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> latexContent = _fieldValue as String
            2 -> imageSpec = _fieldValue as bilibili.dynamic.common.ImgInlineCfg
            3 -> pngImageData = _fieldValue as pbandk.ByteArr
        }
    }

    return FormulaNode(latexContent, imageSpec, pngImageData, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetUidByNameReq")
public fun GetUidByNameReq?.orDefault(): bilibili.dynamic.common.GetUidByNameReq = this ?: GetUidByNameReq.defaultInstance

private fun GetUidByNameReq.protoMergeImpl(plus: pbandk.Message?): GetUidByNameReq = (plus as? GetUidByNameReq)?.let {
    it.copy(
        names = names + plus.names,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetUidByNameReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetUidByNameReq {
    var names: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> names = (names ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return GetUidByNameReq(pbandk.ListWithSize.Builder.fixed(names), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetUidByNameRsp")
public fun GetUidByNameRsp?.orDefault(): bilibili.dynamic.common.GetUidByNameRsp = this ?: GetUidByNameRsp.defaultInstance

private fun GetUidByNameRsp.protoMergeImpl(plus: pbandk.Message?): GetUidByNameRsp = (plus as? GetUidByNameRsp)?.let {
    it.copy(
        uids = uids + plus.uids,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetUidByNameRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetUidByNameRsp {
    var uids: pbandk.MessageMap.Builder<String, Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uids = (uids ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Long>> }
        }
    }

    return GetUidByNameRsp(pbandk.MessageMap.Builder.fixed(uids), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetUidByNameRspUidsEntry")
public fun GetUidByNameRsp.UidsEntry?.orDefault(): bilibili.dynamic.common.GetUidByNameRsp.UidsEntry = this ?: GetUidByNameRsp.UidsEntry.defaultInstance

private fun GetUidByNameRsp.UidsEntry.protoMergeImpl(plus: pbandk.Message?): GetUidByNameRsp.UidsEntry = (plus as? GetUidByNameRsp.UidsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetUidByNameRsp.UidsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetUidByNameRsp.UidsEntry {
    var key = ""
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Long
        }
    }

    return GetUidByNameRsp.UidsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsContent")
public fun GoodsContent?.orDefault(): bilibili.dynamic.common.GoodsContent = this ?: GoodsContent.defaultInstance

private fun GoodsContent.protoMergeImpl(plus: pbandk.Message?): GoodsContent = (plus as? GoodsContent)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsContent {
    var sourceType = 0
    var itemId = 0L
    var shopId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sourceType = _fieldValue as Int
            2 -> itemId = _fieldValue as Long
            3 -> shopId = _fieldValue as Long
        }
    }

    return GoodsContent(sourceType, itemId, shopId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForImgInlineCfg")
public fun ImgInlineCfg?.orDefault(): bilibili.dynamic.common.ImgInlineCfg = this ?: ImgInlineCfg.defaultInstance

private fun ImgInlineCfg.protoMergeImpl(plus: pbandk.Message?): ImgInlineCfg = (plus as? ImgInlineCfg)?.let {
    it.copy(
        color = color?.plus(plus.color) ?: plus.color,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ImgInlineCfg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ImgInlineCfg {
    var width = 0.0
    var height = 0.0
    var color: bilibili.dynamic.common.Colors? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> width = _fieldValue as Double
            2 -> height = _fieldValue as Double
            3 -> color = _fieldValue as bilibili.dynamic.common.Colors
        }
    }

    return ImgInlineCfg(width, height, color, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLaunchedActivity")
public fun LaunchedActivity?.orDefault(): bilibili.dynamic.common.LaunchedActivity = this ?: LaunchedActivity.defaultInstance

private fun LaunchedActivity.protoMergeImpl(plus: pbandk.Message?): LaunchedActivity = (plus as? LaunchedActivity)?.let {
    it.copy(
        activities = activities + plus.activities,
        showMore = showMore?.plus(plus.showMore) ?: plus.showMore,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LaunchedActivity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LaunchedActivity {
    var moduleTitle = ""
    var activities: pbandk.ListWithSize.Builder<bilibili.dynamic.common.LaunchedActivityItem>? = null
    var showMore: bilibili.dynamic.common.ShowMoreLaunchedActivity? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> moduleTitle = _fieldValue as String
            2 -> activities = (activities ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.LaunchedActivityItem> }
            3 -> showMore = _fieldValue as bilibili.dynamic.common.ShowMoreLaunchedActivity
        }
    }

    return LaunchedActivity(moduleTitle, pbandk.ListWithSize.Builder.fixed(activities), showMore, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLaunchedActivityItem")
public fun LaunchedActivityItem?.orDefault(): bilibili.dynamic.common.LaunchedActivityItem = this ?: LaunchedActivityItem.defaultInstance

private fun LaunchedActivityItem.protoMergeImpl(plus: pbandk.Message?): LaunchedActivityItem = (plus as? LaunchedActivityItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LaunchedActivityItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LaunchedActivityItem {
    var activityId = 0L
    var activityName = ""
    var activityState = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activityId = _fieldValue as Long
            2 -> activityName = _fieldValue as String
            3 -> activityState = _fieldValue as Int
        }
    }

    return LaunchedActivityItem(activityId, activityName, activityState, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLbsLoc")
public fun LbsLoc?.orDefault(): bilibili.dynamic.common.LbsLoc = this ?: LbsLoc.defaultInstance

private fun LbsLoc.protoMergeImpl(plus: pbandk.Message?): LbsLoc = (plus as? LbsLoc)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LbsLoc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LbsLoc {
    var lat = 0.0
    var lng = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lat = _fieldValue as Double
            2 -> lng = _fieldValue as Double
        }
    }

    return LbsLoc(lat, lng, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLineParagraph")
public fun LineParagraph?.orDefault(): bilibili.dynamic.common.LineParagraph = this ?: LineParagraph.defaultInstance

private fun LineParagraph.protoMergeImpl(plus: pbandk.Message?): LineParagraph = (plus as? LineParagraph)?.let {
    it.copy(
        pic = pic?.plus(plus.pic) ?: plus.pic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LineParagraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LineParagraph {
    var pic: bilibili.dynamic.common.Pic? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pic = _fieldValue as bilibili.dynamic.common.Pic
        }
    }

    return LineParagraph(pic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLinkNode")
public fun LinkNode?.orDefault(): bilibili.dynamic.common.LinkNode = this ?: LinkNode.defaultInstance

private fun LinkNode.protoMergeImpl(plus: pbandk.Message?): LinkNode = (plus as? LinkNode)?.let {
    it.copy(
        showText = showText?.plus(plus.showText) ?: plus.showText,
        videoTs = videoTs?.plus(plus.videoTs) ?: plus.videoTs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LinkNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LinkNode {
    var showText: bilibili.dynamic.common.WordNode? = null
    var link = ""
    var icon = ""
    var iconSuffix = ""
    var linkType = 0
    var bizId = ""
    var videoTs: bilibili.dynamic.common.VideoTs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> showText = _fieldValue as bilibili.dynamic.common.WordNode
            2 -> link = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> iconSuffix = _fieldValue as String
            5 -> linkType = _fieldValue as Int
            6 -> bizId = _fieldValue as String
            7 -> videoTs = _fieldValue as bilibili.dynamic.common.VideoTs
        }
    }

    return LinkNode(showText, link, icon, iconSuffix,
        linkType, bizId, videoTs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMetaDataCtrl")
public fun MetaDataCtrl?.orDefault(): bilibili.dynamic.common.MetaDataCtrl = this ?: MetaDataCtrl.defaultInstance

private fun MetaDataCtrl.protoMergeImpl(plus: pbandk.Message?): MetaDataCtrl = (plus as? MetaDataCtrl)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MetaDataCtrl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MetaDataCtrl {
    var platform = ""
    var build = ""
    var mobiApp = ""
    var buvid = ""
    var device = ""
    var fromSpmid = ""
    var from = ""
    var traceId = ""
    var teenagerMode = 0
    var coldStart = 0
    var version = ""
    var network = 0
    var ip = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> platform = _fieldValue as String
            2 -> build = _fieldValue as String
            3 -> mobiApp = _fieldValue as String
            4 -> buvid = _fieldValue as String
            5 -> device = _fieldValue as String
            6 -> fromSpmid = _fieldValue as String
            7 -> from = _fieldValue as String
            8 -> traceId = _fieldValue as String
            9 -> teenagerMode = _fieldValue as Int
            10 -> coldStart = _fieldValue as Int
            11 -> version = _fieldValue as String
            12 -> network = _fieldValue as Int
            13 -> ip = _fieldValue as String
        }
    }

    return MetaDataCtrl(platform, build, mobiApp, buvid,
        device, fromSpmid, from, traceId,
        teenagerMode, coldStart, version, network,
        ip, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnlyFansDndSetting")
public fun OnlyFansDndSetting?.orDefault(): bilibili.dynamic.common.OnlyFansDndSetting = this ?: OnlyFansDndSetting.defaultInstance

private fun OnlyFansDndSetting.protoMergeImpl(plus: pbandk.Message?): OnlyFansDndSetting = (plus as? OnlyFansDndSetting)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnlyFansDndSetting.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnlyFansDndSetting {
    var title = ""
    var popTitle = ""
    var popDesc = ""
    var popPicture = ""
    var popBtnText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> popTitle = _fieldValue as String
            3 -> popDesc = _fieldValue as String
            4 -> popPicture = _fieldValue as String
            5 -> popBtnText = _fieldValue as String
        }
    }

    return OnlyFansDndSetting(title, popTitle, popDesc, popPicture,
        popBtnText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnlyFansOption")
public fun OnlyFansOption?.orDefault(): bilibili.dynamic.common.OnlyFansOption = this ?: OnlyFansOption.defaultInstance

private fun OnlyFansOption.protoMergeImpl(plus: pbandk.Message?): OnlyFansOption = (plus as? OnlyFansOption)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnlyFansOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnlyFansOption {
    var type: bilibili.dynamic.common.OnlyFansOptionType = bilibili.dynamic.common.OnlyFansOptionType.fromValue(0)
    var disabled = 0
    var title = ""
    var subtitle = ""
    var icon = ""
    var onlyFansName = ""
    var descSubtitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.common.OnlyFansOptionType
            2 -> disabled = _fieldValue as Int
            3 -> title = _fieldValue as String
            4 -> subtitle = _fieldValue as String
            5 -> icon = _fieldValue as String
            6 -> onlyFansName = _fieldValue as String
            7 -> descSubtitle = _fieldValue as String
        }
    }

    return OnlyFansOption(type, disabled, title, subtitle,
        icon, onlyFansName, descSubtitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnlyFansPermission")
public fun OnlyFansPermission?.orDefault(): bilibili.dynamic.common.OnlyFansPermission = this ?: OnlyFansPermission.defaultInstance

private fun OnlyFansPermission.protoMergeImpl(plus: pbandk.Message?): OnlyFansPermission = (plus as? OnlyFansPermission)?.let {
    it.copy(
        options = options + plus.options,
        dndSetting = dndSetting?.plus(plus.dndSetting) ?: plus.dndSetting,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnlyFansPermission.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnlyFansPermission {
    var permission = 0
    var title = ""
    var subtitle = ""
    var icon = ""
    var toast = ""
    var options: pbandk.ListWithSize.Builder<bilibili.dynamic.common.OnlyFansOption>? = null
    var dndSetting: bilibili.dynamic.common.OnlyFansDndSetting? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> permission = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> subtitle = _fieldValue as String
            4 -> icon = _fieldValue as String
            5 -> toast = _fieldValue as String
            6 -> options = (options ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.OnlyFansOption> }
            7 -> dndSetting = _fieldValue as bilibili.dynamic.common.OnlyFansDndSetting
        }
    }

    return OnlyFansPermission(permission, title, subtitle, icon,
        toast, pbandk.ListWithSize.Builder.fixed(options), dndSetting, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpus")
public fun Opus?.orDefault(): bilibili.dynamic.common.Opus = this ?: Opus.defaultInstance

private fun Opus.protoMergeImpl(plus: pbandk.Message?): Opus = (plus as? Opus)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        tags = tags + plus.tags,
        pubInfo = pubInfo?.plus(plus.pubInfo) ?: plus.pubInfo,
        article = article?.plus(plus.article) ?: plus.article,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Opus.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Opus {
    var opusId = 0L
    var opusSource = 0
    var title = ""
    var coverAvid = 0L
    var h5Content = ""
    var content: bilibili.dynamic.common.OpusContent? = null
    var tags: pbandk.ListWithSize.Builder<bilibili.dynamic.common.OpusTag>? = null
    var pubInfo: bilibili.dynamic.common.PubInfo? = null
    var article: bilibili.dynamic.common.Article? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusId = _fieldValue as Long
            2 -> opusSource = _fieldValue as Int
            3 -> title = _fieldValue as String
            4 -> coverAvid = _fieldValue as Long
            5 -> h5Content = _fieldValue as String
            6 -> content = _fieldValue as bilibili.dynamic.common.OpusContent
            7 -> tags = (tags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.OpusTag> }
            8 -> pubInfo = _fieldValue as bilibili.dynamic.common.PubInfo
            9 -> article = _fieldValue as bilibili.dynamic.common.Article
        }
    }

    return Opus(opusId, opusSource, title, coverAvid,
        h5Content, content, pbandk.ListWithSize.Builder.fixed(tags), pubInfo,
        article, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusContent")
public fun OpusContent?.orDefault(): bilibili.dynamic.common.OpusContent = this ?: OpusContent.defaultInstance

private fun OpusContent.protoMergeImpl(plus: pbandk.Message?): OpusContent = (plus as? OpusContent)?.let {
    it.copy(
        paragraphs = paragraphs + plus.paragraphs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusContent {
    var paragraphs: pbandk.ListWithSize.Builder<bilibili.dynamic.common.Paragraph>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> paragraphs = (paragraphs ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.Paragraph> }
        }
    }

    return OpusContent(pbandk.ListWithSize.Builder.fixed(paragraphs), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusSummary")
public fun OpusSummary?.orDefault(): bilibili.dynamic.common.OpusSummary = this ?: OpusSummary.defaultInstance

private fun OpusSummary.protoMergeImpl(plus: pbandk.Message?): OpusSummary = (plus as? OpusSummary)?.let {
    it.copy(
        cover = cover + plus.cover,
        summary = summary?.plus(plus.summary) ?: plus.summary,
        tags = tags + plus.tags,
        pubInfo = pubInfo?.plus(plus.pubInfo) ?: plus.pubInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusSummary.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusSummary {
    var opusSource = 0
    var title = ""
    var cover: pbandk.ListWithSize.Builder<bilibili.dynamic.common.Pic>? = null
    var summary: bilibili.dynamic.common.OpusContent? = null
    var tags: pbandk.ListWithSize.Builder<bilibili.dynamic.common.OpusTag>? = null
    var pubInfo: bilibili.dynamic.common.PubInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opusSource = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> cover = (cover ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.Pic> }
            4 -> summary = _fieldValue as bilibili.dynamic.common.OpusContent
            5 -> tags = (tags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.OpusTag> }
            6 -> pubInfo = _fieldValue as bilibili.dynamic.common.PubInfo
        }
    }

    return OpusSummary(opusSource, title, pbandk.ListWithSize.Builder.fixed(cover), summary,
        pbandk.ListWithSize.Builder.fixed(tags), pubInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOpusTag")
public fun OpusTag?.orDefault(): bilibili.dynamic.common.OpusTag = this ?: OpusTag.defaultInstance

private fun OpusTag.protoMergeImpl(plus: pbandk.Message?): OpusTag = (plus as? OpusTag)?.let {
    it.copy(
        tag = tag?.plus(plus.tag) ?: plus.tag,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OpusTag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OpusTag {
    var tag: bilibili.dynamic.common.LinkNode? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tag = _fieldValue as bilibili.dynamic.common.LinkNode
        }
    }

    return OpusTag(tag, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForParagraph")
public fun Paragraph?.orDefault(): bilibili.dynamic.common.Paragraph = this ?: Paragraph.defaultInstance

private fun Paragraph.protoMergeImpl(plus: pbandk.Message?): Paragraph = (plus as? Paragraph)?.let {
    it.copy(
        format = format?.plus(plus.format) ?: plus.format,
        text = text?.plus(plus.text) ?: plus.text,
        pic = pic?.plus(plus.pic) ?: plus.pic,
        line = line?.plus(plus.line) ?: plus.line,
        linkCard = linkCard?.plus(plus.linkCard) ?: plus.linkCard,
        code = code?.plus(plus.code) ?: plus.code,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Paragraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Paragraph {
    var paraType: bilibili.dynamic.common.Paragraph.ParagraphType = bilibili.dynamic.common.Paragraph.ParagraphType.fromValue(0)
    var format: bilibili.dynamic.common.Paragraph.ParagraphFormat? = null
    var text: bilibili.dynamic.common.TextParagraph? = null
    var pic: bilibili.dynamic.common.PicParagraph? = null
    var line: bilibili.dynamic.common.LineParagraph? = null
    var linkCard: bilibili.dynamic.common.CardParagraph? = null
    var code: bilibili.dynamic.common.CodeParagraph? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> paraType = _fieldValue as bilibili.dynamic.common.Paragraph.ParagraphType
            2 -> format = _fieldValue as bilibili.dynamic.common.Paragraph.ParagraphFormat
            3 -> text = _fieldValue as bilibili.dynamic.common.TextParagraph
            4 -> pic = _fieldValue as bilibili.dynamic.common.PicParagraph
            5 -> line = _fieldValue as bilibili.dynamic.common.LineParagraph
            6 -> linkCard = _fieldValue as bilibili.dynamic.common.CardParagraph
            7 -> code = _fieldValue as bilibili.dynamic.common.CodeParagraph
        }
    }

    return Paragraph(paraType, format, text, pic,
        line, linkCard, code, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForParagraphListFormat")
public fun Paragraph.ListFormat?.orDefault(): bilibili.dynamic.common.Paragraph.ListFormat = this ?: Paragraph.ListFormat.defaultInstance

private fun Paragraph.ListFormat.protoMergeImpl(plus: pbandk.Message?): Paragraph.ListFormat = (plus as? Paragraph.ListFormat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Paragraph.ListFormat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Paragraph.ListFormat {
    var level = 0
    var order = 0
    var theme = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> level = _fieldValue as Int
            2 -> order = _fieldValue as Int
            3 -> theme = _fieldValue as String
        }
    }

    return Paragraph.ListFormat(level, order, theme, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForParagraphParagraphFormat")
public fun Paragraph.ParagraphFormat?.orDefault(): bilibili.dynamic.common.Paragraph.ParagraphFormat = this ?: Paragraph.ParagraphFormat.defaultInstance

private fun Paragraph.ParagraphFormat.protoMergeImpl(plus: pbandk.Message?): Paragraph.ParagraphFormat = (plus as? Paragraph.ParagraphFormat)?.let {
    it.copy(
        listFormat = listFormat?.plus(plus.listFormat) ?: plus.listFormat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Paragraph.ParagraphFormat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Paragraph.ParagraphFormat {
    var align = 0
    var listFormat: bilibili.dynamic.common.Paragraph.ListFormat? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> align = _fieldValue as Int
            2 -> listFormat = _fieldValue as bilibili.dynamic.common.Paragraph.ListFormat
        }
    }

    return Paragraph.ParagraphFormat(align, listFormat, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPic")
public fun Pic?.orDefault(): bilibili.dynamic.common.Pic = this ?: Pic.defaultInstance

private fun Pic.protoMergeImpl(plus: pbandk.Message?): Pic = (plus as? Pic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Pic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Pic {
    var url = ""
    var width = 0.0
    var height = 0.0
    var size = 0.0
    var comment = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> width = _fieldValue as Double
            3 -> height = _fieldValue as Double
            4 -> size = _fieldValue as Double
            5 -> comment = _fieldValue as String
        }
    }

    return Pic(url, width, height, size,
        comment, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPicParagraph")
public fun PicParagraph?.orDefault(): bilibili.dynamic.common.PicParagraph = this ?: PicParagraph.defaultInstance

private fun PicParagraph.protoMergeImpl(plus: pbandk.Message?): PicParagraph = (plus as? PicParagraph)?.let {
    it.copy(
        pics = pics + plus.pics,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PicParagraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PicParagraph {
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.Pic>? = null
    var style: bilibili.dynamic.common.PicParagraph.PicParagraphStyle = bilibili.dynamic.common.PicParagraph.PicParagraphStyle.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.Pic> }
            2 -> style = _fieldValue as bilibili.dynamic.common.PicParagraph.PicParagraphStyle
        }
    }

    return PicParagraph(pbandk.ListWithSize.Builder.fixed(pics), style, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlusRedDot")
public fun PlusRedDot?.orDefault(): bilibili.dynamic.common.PlusRedDot = this ?: PlusRedDot.defaultInstance

private fun PlusRedDot.protoMergeImpl(plus: pbandk.Message?): PlusRedDot = (plus as? PlusRedDot)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlusRedDot.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlusRedDot {
    var plusHasRedDot = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> plusHasRedDot = _fieldValue as Long
        }
    }

    return PlusRedDot(plusHasRedDot, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForProgram")
public fun Program?.orDefault(): bilibili.dynamic.common.Program = this ?: Program.defaultInstance

private fun Program.protoMergeImpl(plus: pbandk.Message?): Program = (plus as? Program)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Program.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Program {
    var title = ""
    var desc = ""
    var cover = ""
    var targetUrl = ""
    var icon = ""
    var programText = ""
    var jumpText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> targetUrl = _fieldValue as String
            5 -> icon = _fieldValue as String
            6 -> programText = _fieldValue as String
            7 -> jumpText = _fieldValue as String
        }
    }

    return Program(title, desc, cover, targetUrl,
        icon, programText, jumpText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPubInfo")
public fun PubInfo?.orDefault(): bilibili.dynamic.common.PubInfo = this ?: PubInfo.defaultInstance

private fun PubInfo.protoMergeImpl(plus: pbandk.Message?): PubInfo = (plus as? PubInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PubInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PubInfo {
    var uid = 0L
    var pubTime = 0L
    var lastMtime = 0L
    var timerPubTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> pubTime = _fieldValue as Long
            3 -> lastMtime = _fieldValue as Long
            4 -> timerPubTime = _fieldValue as Long
        }
    }

    return PubInfo(uid, pubTime, lastMtime, timerPubTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPublishSetting")
public fun PublishSetting?.orDefault(): bilibili.dynamic.common.PublishSetting = this ?: PublishSetting.defaultInstance

private fun PublishSetting.protoMergeImpl(plus: pbandk.Message?): PublishSetting = (plus as? PublishSetting)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PublishSetting.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PublishSetting {
    var minWordsToArticle = 0
    var maxWordsToArticle = 0
    var uploadSize = 0
    var maxAtCount = 0
    var maxDraftCount = 0
    var titleMaxLen = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> minWordsToArticle = _fieldValue as Int
            2 -> maxWordsToArticle = _fieldValue as Int
            3 -> uploadSize = _fieldValue as Int
            4 -> maxAtCount = _fieldValue as Int
            5 -> maxDraftCount = _fieldValue as Int
            6 -> titleMaxLen = _fieldValue as Long
        }
    }

    return PublishSetting(minWordsToArticle, maxWordsToArticle, uploadSize, maxAtCount,
        maxDraftCount, titleMaxLen, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPublishYellowBar")
public fun PublishYellowBar?.orDefault(): bilibili.dynamic.common.PublishYellowBar = this ?: PublishYellowBar.defaultInstance

private fun PublishYellowBar.protoMergeImpl(plus: pbandk.Message?): PublishYellowBar = (plus as? PublishYellowBar)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PublishYellowBar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PublishYellowBar {
    var text = ""
    var url = ""
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> icon = _fieldValue as String
        }
    }

    return PublishYellowBar(text, url, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRepostInitCheck")
public fun RepostInitCheck?.orDefault(): bilibili.dynamic.common.RepostInitCheck = this ?: RepostInitCheck.defaultInstance

private fun RepostInitCheck.protoMergeImpl(plus: pbandk.Message?): RepostInitCheck = (plus as? RepostInitCheck)?.let {
    it.copy(
        repostSrc = repostSrc?.plus(plus.repostSrc) ?: plus.repostSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RepostInitCheck.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RepostInitCheck {
    var repostSrc: bilibili.dynamic.common.DynIdentity? = null
    var shareId = ""
    var shareMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> repostSrc = _fieldValue as bilibili.dynamic.common.DynIdentity
            2 -> shareId = _fieldValue as String
            3 -> shareMode = _fieldValue as Int
        }
    }

    return RepostInitCheck(repostSrc, shareId, shareMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareChannel")
public fun ShareChannel?.orDefault(): bilibili.dynamic.common.ShareChannel = this ?: ShareChannel.defaultInstance

private fun ShareChannel.protoMergeImpl(plus: pbandk.Message?): ShareChannel = (plus as? ShareChannel)?.let {
    it.copy(
        shareChannels = shareChannels + plus.shareChannels,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareChannel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareChannel {
    var shareOrigin = ""
    var oid = ""
    var sid = ""
    var shareChannels: pbandk.ListWithSize.Builder<bilibili.dynamic.common.ShareChannelItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> shareOrigin = _fieldValue as String
            2 -> oid = _fieldValue as String
            3 -> sid = _fieldValue as String
            4 -> shareChannels = (shareChannels ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.ShareChannelItem> }
        }
    }

    return ShareChannel(shareOrigin, oid, sid, pbandk.ListWithSize.Builder.fixed(shareChannels), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareChannelItem")
public fun ShareChannelItem?.orDefault(): bilibili.dynamic.common.ShareChannelItem = this ?: ShareChannelItem.defaultInstance

private fun ShareChannelItem.protoMergeImpl(plus: pbandk.Message?): ShareChannelItem = (plus as? ShareChannelItem)?.let {
    it.copy(
        reserve = reserve?.plus(plus.reserve) ?: plus.reserve,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareChannelItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareChannelItem {
    var name = ""
    var picture = ""
    var shareChannel = ""
    var reserve: bilibili.dynamic.common.ShareReserve? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> picture = _fieldValue as String
            3 -> shareChannel = _fieldValue as String
            4 -> reserve = _fieldValue as bilibili.dynamic.common.ShareReserve
        }
    }

    return ShareChannelItem(name, picture, shareChannel, reserve, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareDynWindow")
public fun ShareDynWindow?.orDefault(): bilibili.dynamic.common.ShareDynWindow = this ?: ShareDynWindow.defaultInstance

private fun ShareDynWindow.protoMergeImpl(plus: pbandk.Message?): ShareDynWindow = (plus as? ShareDynWindow)?.let {
    it.copy(
        dynItem = dynItem?.plus(plus.dynItem) ?: plus.dynItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareDynWindow.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareDynWindow {
    var mainTitle = ""
    var subTitle = ""
    var dynItem: bilibili.app.dynamic.v2.DynamicItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mainTitle = _fieldValue as String
            2 -> subTitle = _fieldValue as String
            3 -> dynItem = _fieldValue as bilibili.app.dynamic.v2.DynamicItem
        }
    }

    return ShareDynWindow(mainTitle, subTitle, dynItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareReserve")
public fun ShareReserve?.orDefault(): bilibili.dynamic.common.ShareReserve = this ?: ShareReserve.defaultInstance

private fun ShareReserve.protoMergeImpl(plus: pbandk.Message?): ShareReserve = (plus as? ShareReserve)?.let {
    it.copy(
        poster = poster?.plus(plus.poster) ?: plus.poster,
        reserveLottery = reserveLottery?.plus(plus.reserveLottery) ?: plus.reserveLottery,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareReserve.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareReserve {
    var title = ""
    var desc = ""
    var qrCodeIcon = ""
    var qrCodeText = ""
    var qrCodeUrl = ""
    var name = ""
    var face = ""
    var poster: bilibili.dynamic.common.ShareReservePoster? = null
    var reserveLottery: bilibili.dynamic.common.ShareReserveLottery? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
            3 -> qrCodeIcon = _fieldValue as String
            4 -> qrCodeText = _fieldValue as String
            5 -> qrCodeUrl = _fieldValue as String
            6 -> name = _fieldValue as String
            7 -> face = _fieldValue as String
            8 -> poster = _fieldValue as bilibili.dynamic.common.ShareReservePoster
            9 -> reserveLottery = _fieldValue as bilibili.dynamic.common.ShareReserveLottery
        }
    }

    return ShareReserve(title, desc, qrCodeIcon, qrCodeText,
        qrCodeUrl, name, face, poster,
        reserveLottery, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareReserveLottery")
public fun ShareReserveLottery?.orDefault(): bilibili.dynamic.common.ShareReserveLottery = this ?: ShareReserveLottery.defaultInstance

private fun ShareReserveLottery.protoMergeImpl(plus: pbandk.Message?): ShareReserveLottery = (plus as? ShareReserveLottery)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareReserveLottery.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareReserveLottery {
    var icon = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> text = _fieldValue as String
        }
    }

    return ShareReserveLottery(icon, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareReservePoster")
public fun ShareReservePoster?.orDefault(): bilibili.dynamic.common.ShareReservePoster = this ?: ShareReservePoster.defaultInstance

private fun ShareReservePoster.protoMergeImpl(plus: pbandk.Message?): ShareReservePoster = (plus as? ShareReservePoster)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareReservePoster.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareReservePoster {
    var url = ""
    var width = 0.0
    var height = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> width = _fieldValue as Double
            3 -> height = _fieldValue as Double
        }
    }

    return ShareReservePoster(url, width, height, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareResult")
public fun ShareResult?.orDefault(): bilibili.dynamic.common.ShareResult = this ?: ShareResult.defaultInstance

private fun ShareResult.protoMergeImpl(plus: pbandk.Message?): ShareResult = (plus as? ShareResult)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareResult.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareResult {
    var shareEnable = 0L
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> shareEnable = _fieldValue as Long
            2 -> toast = _fieldValue as String
        }
    }

    return ShareResult(shareEnable, toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShowMoreLaunchedActivity")
public fun ShowMoreLaunchedActivity?.orDefault(): bilibili.dynamic.common.ShowMoreLaunchedActivity = this ?: ShowMoreLaunchedActivity.defaultInstance

private fun ShowMoreLaunchedActivity.protoMergeImpl(plus: pbandk.Message?): ShowMoreLaunchedActivity = (plus as? ShowMoreLaunchedActivity)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShowMoreLaunchedActivity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShowMoreLaunchedActivity {
    var buttonText = ""
    var jumpUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> buttonText = _fieldValue as String
            2 -> jumpUrl = _fieldValue as String
        }
    }

    return ShowMoreLaunchedActivity(buttonText, jumpUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSketch")
public fun Sketch?.orDefault(): bilibili.dynamic.common.Sketch = this ?: Sketch.defaultInstance

private fun Sketch.protoMergeImpl(plus: pbandk.Message?): Sketch = (plus as? Sketch)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Sketch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Sketch {
    var title = ""
    var descText = ""
    var text = ""
    var bizId = 0L
    var bizType = 0L
    var coverUrl = ""
    var targetUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> descText = _fieldValue as String
            3 -> text = _fieldValue as String
            4 -> bizId = _fieldValue as Long
            5 -> bizType = _fieldValue as Long
            6 -> coverUrl = _fieldValue as String
            7 -> targetUrl = _fieldValue as String
        }
    }

    return Sketch(title, descText, text, bizId,
        bizType, coverUrl, targetUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextNode")
public fun TextNode?.orDefault(): bilibili.dynamic.common.TextNode = this ?: TextNode.defaultInstance

private fun TextNode.protoMergeImpl(plus: pbandk.Message?): TextNode = (plus as? TextNode)?.let {
    it.copy(
        word = word?.plus(plus.word) ?: plus.word,
        emote = emote?.plus(plus.emote) ?: plus.emote,
        link = link?.plus(plus.link) ?: plus.link,
        formula = formula?.plus(plus.formula) ?: plus.formula,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextNode {
    var nodeType: bilibili.dynamic.common.TextNode.TextNodeType = bilibili.dynamic.common.TextNode.TextNodeType.fromValue(0)
    var word: bilibili.dynamic.common.WordNode? = null
    var emote: bilibili.dynamic.common.EmoteNode? = null
    var link: bilibili.dynamic.common.LinkNode? = null
    var formula: bilibili.dynamic.common.FormulaNode? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nodeType = _fieldValue as bilibili.dynamic.common.TextNode.TextNodeType
            2 -> word = _fieldValue as bilibili.dynamic.common.WordNode
            3 -> emote = _fieldValue as bilibili.dynamic.common.EmoteNode
            4 -> link = _fieldValue as bilibili.dynamic.common.LinkNode
            5 -> formula = _fieldValue as bilibili.dynamic.common.FormulaNode
        }
    }

    return TextNode(nodeType, word, emote, link,
        formula, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextParagraph")
public fun TextParagraph?.orDefault(): bilibili.dynamic.common.TextParagraph = this ?: TextParagraph.defaultInstance

private fun TextParagraph.protoMergeImpl(plus: pbandk.Message?): TextParagraph = (plus as? TextParagraph)?.let {
    it.copy(
        nodes = nodes + plus.nodes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextParagraph.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextParagraph {
    var nodes: pbandk.ListWithSize.Builder<bilibili.dynamic.common.TextNode>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nodes = (nodes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.TextNode> }
        }
    }

    return TextParagraph(pbandk.ListWithSize.Builder.fixed(nodes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpPermission")
public fun UpPermission?.orDefault(): bilibili.dynamic.common.UpPermission = this ?: UpPermission.defaultInstance

private fun UpPermission.protoMergeImpl(plus: pbandk.Message?): UpPermission = (plus as? UpPermission)?.let {
    it.copy(
        items = items + plus.items,
        launchedActivity = launchedActivity?.plus(plus.launchedActivity) ?: plus.launchedActivity,
        shareResult = shareResult?.plus(plus.shareResult) ?: plus.shareResult,
        onlyFansPermission = onlyFansPermission?.plus(plus.onlyFansPermission) ?: plus.onlyFansPermission,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpPermission.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpPermission {
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.common.UpPermissionItem>? = null
    var launchedActivity: bilibili.dynamic.common.LaunchedActivity? = null
    var shareResult: bilibili.dynamic.common.ShareResult? = null
    var onlyFansPermission: bilibili.dynamic.common.OnlyFansPermission? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.UpPermissionItem> }
            2 -> launchedActivity = _fieldValue as bilibili.dynamic.common.LaunchedActivity
            3 -> shareResult = _fieldValue as bilibili.dynamic.common.ShareResult
            4 -> onlyFansPermission = _fieldValue as bilibili.dynamic.common.OnlyFansPermission
        }
    }

    return UpPermission(pbandk.ListWithSize.Builder.fixed(items), launchedActivity, shareResult, onlyFansPermission, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpPermissionItem")
public fun UpPermissionItem?.orDefault(): bilibili.dynamic.common.UpPermissionItem = this ?: UpPermissionItem.defaultInstance

private fun UpPermissionItem.protoMergeImpl(plus: pbandk.Message?): UpPermissionItem = (plus as? UpPermissionItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpPermissionItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpPermissionItem {
    var type = 0
    var permission = 0
    var title = ""
    var subtitle = ""
    var icon = ""
    var jumpUrl = ""
    var toast = ""
    var hasRedDot = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> permission = _fieldValue as Int
            3 -> title = _fieldValue as String
            4 -> subtitle = _fieldValue as String
            5 -> icon = _fieldValue as String
            6 -> jumpUrl = _fieldValue as String
            7 -> toast = _fieldValue as String
            8 -> hasRedDot = _fieldValue as Long
        }
    }

    return UpPermissionItem(type, permission, title, subtitle,
        icon, jumpUrl, toast, hasRedDot, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserCreateMeta")
public fun UserCreateMeta?.orDefault(): bilibili.dynamic.common.UserCreateMeta = this ?: UserCreateMeta.defaultInstance

private fun UserCreateMeta.protoMergeImpl(plus: pbandk.Message?): UserCreateMeta = (plus as? UserCreateMeta)?.let {
    it.copy(
        appMeta = appMeta?.plus(plus.appMeta) ?: plus.appMeta,
        loc = loc?.plus(plus.loc) ?: plus.loc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserCreateMeta.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserCreateMeta {
    var appMeta: bilibili.dynamic.common.MetaDataCtrl? = null
    var loc: bilibili.dynamic.common.LbsLoc? = null
    var repostMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> appMeta = _fieldValue as bilibili.dynamic.common.MetaDataCtrl
            2 -> loc = _fieldValue as bilibili.dynamic.common.LbsLoc
            3 -> repostMode = _fieldValue as Int
        }
    }

    return UserCreateMeta(appMeta, loc, repostMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoShareInfo")
public fun VideoShareInfo?.orDefault(): bilibili.dynamic.common.VideoShareInfo = this ?: VideoShareInfo.defaultInstance

private fun VideoShareInfo.protoMergeImpl(plus: pbandk.Message?): VideoShareInfo = (plus as? VideoShareInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoShareInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoShareInfo {
    var cid = 0L
    var part = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> part = _fieldValue as Int
        }
    }

    return VideoShareInfo(cid, part, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoTs")
public fun VideoTs?.orDefault(): bilibili.dynamic.common.VideoTs = this ?: VideoTs.defaultInstance

private fun VideoTs.protoMergeImpl(plus: pbandk.Message?): VideoTs = (plus as? VideoTs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoTs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoTs {
    var cid = 0L
    var oidType = 0L
    var status = 0L
    var index = 0L
    var seconds = 0L
    var cidcount = 0L
    var key = ""
    var title = ""
    var epid = 0L
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> oidType = _fieldValue as Long
            3 -> status = _fieldValue as Long
            4 -> index = _fieldValue as Long
            5 -> seconds = _fieldValue as Long
            6 -> cidcount = _fieldValue as Long
            7 -> key = _fieldValue as String
            8 -> title = _fieldValue as String
            9 -> epid = _fieldValue as Long
            10 -> desc = _fieldValue as String
        }
    }

    return VideoTs(cid, oidType, status, index,
        seconds, cidcount, key, title,
        epid, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWordNode")
public fun WordNode?.orDefault(): bilibili.dynamic.common.WordNode = this ?: WordNode.defaultInstance

private fun WordNode.protoMergeImpl(plus: pbandk.Message?): WordNode = (plus as? WordNode)?.let {
    it.copy(
        style = style?.plus(plus.style) ?: plus.style,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WordNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WordNode {
    var words = ""
    var fontSize = 0.0
    var color = ""
    var darkColor = ""
    var style: bilibili.dynamic.common.WordNode.WordNodeStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> words = _fieldValue as String
            2 -> fontSize = _fieldValue as Double
            3 -> color = _fieldValue as String
            4 -> darkColor = _fieldValue as String
            5 -> style = _fieldValue as bilibili.dynamic.common.WordNode.WordNodeStyle
        }
    }

    return WordNode(words, fontSize, color, darkColor,
        style, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWordNodeWordNodeStyle")
public fun WordNode.WordNodeStyle?.orDefault(): bilibili.dynamic.common.WordNode.WordNodeStyle = this ?: WordNode.WordNodeStyle.defaultInstance

private fun WordNode.WordNodeStyle.protoMergeImpl(plus: pbandk.Message?): WordNode.WordNodeStyle = (plus as? WordNode.WordNodeStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WordNode.WordNodeStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WordNode.WordNodeStyle {
    var bold = false
    var italic = false
    var strikethrough = false
    var underline = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bold = _fieldValue as Boolean
            2 -> italic = _fieldValue as Boolean
            3 -> strikethrough = _fieldValue as Boolean
            4 -> underline = _fieldValue as Boolean
        }
    }

    return WordNode.WordNodeStyle(bold, italic, strikethrough, underline, unknownFields)
}
