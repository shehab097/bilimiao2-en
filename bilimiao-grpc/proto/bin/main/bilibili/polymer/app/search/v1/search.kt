@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.polymer.app.search.v1

@pbandk.Export
public sealed class CategorySort(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.CategorySort && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CategorySort.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : CategorySort(0, "CATEGORY_SORT_DEFAULT")
    public object PUBLISH_TIME : CategorySort(1, "CATEGORY_SORT_PUBLISH_TIME")
    public object CLICK_COUNT : CategorySort(2, "CATEGORY_SORT_CLICK_COUNT")
    public object COMMENT_COUNT : CategorySort(3, "CATEGORY_SORT_COMMENT_COUNT")
    public object LIKE_COUNT : CategorySort(4, "CATEGORY_SORT_LIKE_COUNT")
    public class UNRECOGNIZED(value: Int) : CategorySort(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.CategorySort> {
        public val values: List<bilibili.polymer.app.search.v1.CategorySort> by lazy { listOf(DEFAULT, PUBLISH_TIME, CLICK_COUNT, COMMENT_COUNT, LIKE_COUNT) }
        override fun fromValue(value: Int): bilibili.polymer.app.search.v1.CategorySort = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.search.v1.CategorySort = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CategorySort with name: $name")
    }
}

@pbandk.Export
public sealed class Sort(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.Sort && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Sort.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : Sort(0, "SORT_DEFAULT")
    public object VIEW_COUNT : Sort(1, "SORT_VIEW_COUNT")
    public object PUBLISH_TIME : Sort(2, "SORT_PUBLISH_TIME")
    public object DANMAKU_COUNT : Sort(3, "SORT_DANMAKU_COUNT")
    public class UNRECOGNIZED(value: Int) : Sort(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.Sort> {
        public val values: List<bilibili.polymer.app.search.v1.Sort> by lazy { listOf(DEFAULT, VIEW_COUNT, PUBLISH_TIME, DANMAKU_COUNT) }
        override fun fromValue(value: Int): bilibili.polymer.app.search.v1.Sort = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.search.v1.Sort = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Sort with name: $name")
    }
}

@pbandk.Export
public sealed class UserSort(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.UserSort && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UserSort.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : UserSort(0, "USER_SORT_DEFAULT")
    public object FANS_DESCEND : UserSort(1, "USER_SORT_FANS_DESCEND")
    public object FANS_ASCEND : UserSort(2, "USER_SORT_FANS_ASCEND")
    public object LEVEL_DESCEND : UserSort(3, "USER_SORT_LEVEL_DESCEND")
    public object LEVEL_ASCEND : UserSort(4, "USER_SORT_LEVEL_ASCEND")
    public class UNRECOGNIZED(value: Int) : UserSort(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.UserSort> {
        public val values: List<bilibili.polymer.app.search.v1.UserSort> by lazy { listOf(DEFAULT, FANS_DESCEND, FANS_ASCEND, LEVEL_DESCEND, LEVEL_ASCEND) }
        override fun fromValue(value: Int): bilibili.polymer.app.search.v1.UserSort = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.search.v1.UserSort = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserSort with name: $name")
    }
}

@pbandk.Export
public sealed class UserType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.UserType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UserType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ALL : UserType(0, "ALL")
    public object UP : UserType(1, "UP")
    public object NORMAL_USER : UserType(2, "NORMAL_USER")
    public object AUTHENTICATED_USER : UserType(3, "AUTHENTICATED_USER")
    public class UNRECOGNIZED(value: Int) : UserType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.UserType> {
        public val values: List<bilibili.polymer.app.search.v1.UserType> by lazy { listOf(ALL, UP, NORMAL_USER, AUTHENTICATED_USER) }
        override fun fromValue(value: Int): bilibili.polymer.app.search.v1.UserType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.search.v1.UserType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserType with name: $name")
    }
}

@pbandk.Export
public data class Args(
    val online: Int = 0,
    val rname: String = "",
    val roomId: Long = 0L,
    val tname: String = "",
    val upId: Long = 0L,
    val upName: String = "",
    val rid: Long = 0L,
    val tid: Long = 0L,
    val aid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Args = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Args> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Args> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Args by lazy { bilibili.polymer.app.search.v1.Args() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Args = bilibili.polymer.app.search.v1.Args.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Args> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Args",
            messageClass = bilibili.polymer.app.search.v1.Args::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "online",
                        value = bilibili.polymer.app.search.v1.Args::online
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rname",
                        value = bilibili.polymer.app.search.v1.Args::rname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.polymer.app.search.v1.Args::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tname",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tname",
                        value = bilibili.polymer.app.search.v1.Args::tname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.polymer.app.search.v1.Args::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upName",
                        value = bilibili.polymer.app.search.v1.Args::upName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.polymer.app.search.v1.Args::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tid",
                        value = bilibili.polymer.app.search.v1.Args::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.Args::aid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Avatar(
    val cover: String = "",
    val event: String = "",
    val eventV2: String = "",
    val text: String = "",
    val upId: Long = 0L,
    val uri: String = "",
    val faceNftNew: Int = 0,
    val nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Avatar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Avatar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Avatar> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Avatar by lazy { bilibili.polymer.app.search.v1.Avatar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Avatar = bilibili.polymer.app.search.v1.Avatar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Avatar> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Avatar",
            messageClass = bilibili.polymer.app.search.v1.Avatar::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.Avatar::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.polymer.app.search.v1.Avatar::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.polymer.app.search.v1.Avatar::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.Avatar::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.polymer.app.search.v1.Avatar::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.Avatar::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.polymer.app.search.v1.Avatar::faceNftNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_face_icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NftFaceIcon.Companion),
                        jsonName = "nftFaceIcon",
                        value = bilibili.polymer.app.search.v1.Avatar::nftFaceIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AvItem(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val ctimeLabel: String = "",
    val duration: String = "",
    val play: Int = 0,
    val danmaku: Long = 0L,
    val ctime: Int = 0,
    val goto: String = "",
    val param: String = "",
    val position: Int = 0,
    val ctimeLabelV2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.AvItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.AvItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.AvItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.AvItem by lazy { bilibili.polymer.app.search.v1.AvItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.AvItem = bilibili.polymer.app.search.v1.AvItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.AvItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.AvItem",
            messageClass = bilibili.polymer.app.search.v1.AvItem::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.AvItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.AvItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.AvItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime_label",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctimeLabel",
                        value = bilibili.polymer.app.search.v1.AvItem::ctimeLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "duration",
                        value = bilibili.polymer.app.search.v1.AvItem::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.AvItem::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "danmaku",
                        value = bilibili.polymer.app.search.v1.AvItem::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ctime",
                        value = bilibili.polymer.app.search.v1.AvItem::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.AvItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.AvItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.polymer.app.search.v1.AvItem::position
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime_label_v2",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctimeLabelV2",
                        value = bilibili.polymer.app.search.v1.AvItem::ctimeLabelV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Background(
    val show: Int = 0,
    val bgPicUrl: String = "",
    val fgPicUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Background = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Background> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Background> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Background by lazy { bilibili.polymer.app.search.v1.Background() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Background = bilibili.polymer.app.search.v1.Background.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Background> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Background",
            messageClass = bilibili.polymer.app.search.v1.Background::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "show",
                        value = bilibili.polymer.app.search.v1.Background::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_pic_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgPicUrl",
                        value = bilibili.polymer.app.search.v1.Background::bgPicUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fg_pic_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fgPicUrl",
                        value = bilibili.polymer.app.search.v1.Background::fgPicUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Badge(
    val text: String = "",
    val bgCover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Badge = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Badge> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Badge> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Badge by lazy { bilibili.polymer.app.search.v1.Badge() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Badge = bilibili.polymer.app.search.v1.Badge.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Badge> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Badge",
            messageClass = bilibili.polymer.app.search.v1.Badge::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.Badge::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.Badge::bgCover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Badge2(
    val bgCover: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Badge2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Badge2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Badge2> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Badge2 by lazy { bilibili.polymer.app.search.v1.Badge2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Badge2 = bilibili.polymer.app.search.v1.Badge2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Badge2> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Badge2",
            messageClass = bilibili.polymer.app.search.v1.Badge2::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.Badge2::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.Badge2::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BottomButton(
    val desc: String = "",
    val link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.BottomButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BottomButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.BottomButton> {
        public val defaultInstance: bilibili.polymer.app.search.v1.BottomButton by lazy { bilibili.polymer.app.search.v1.BottomButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.BottomButton = bilibili.polymer.app.search.v1.BottomButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BottomButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.BottomButton",
            messageClass = bilibili.polymer.app.search.v1.BottomButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.BottomButton::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.polymer.app.search.v1.BottomButton::link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BrandADAccount(
    val param: String = "",
    val goto: String = "",
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val sign: String = "",
    val relation: bilibili.polymer.app.search.v1.Relation? = null,
    val roomid: Long = 0L,
    val liveStatus: Long = 0L,
    val liveLink: String = "",
    val officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null,
    val vip: bilibili.polymer.app.search.v1.VipInfo? = null,
    val uri: String = "",
    val faceNftNew: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.BrandADAccount = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BrandADAccount> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.BrandADAccount> {
        public val defaultInstance: bilibili.polymer.app.search.v1.BrandADAccount by lazy { bilibili.polymer.app.search.v1.BrandADAccount() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.BrandADAccount = bilibili.polymer.app.search.v1.BrandADAccount.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BrandADAccount> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.BrandADAccount",
            messageClass = bilibili.polymer.app.search.v1.BrandADAccount::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "roomid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomid",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::roomid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "liveStatus",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.polymer.app.search.v1.BrandADAccount::faceNftNew
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BrandADArc(
    val param: String = "",
    val goto: String = "",
    val aid: Long = 0L,
    val play: Long = 0L,
    val reply: Long = 0L,
    val duration: String = "",
    val author: String = "",
    val title: String = "",
    val uri: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.BrandADArc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BrandADArc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.BrandADArc> {
        public val defaultInstance: bilibili.polymer.app.search.v1.BrandADArc by lazy { bilibili.polymer.app.search.v1.BrandADArc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.BrandADArc = bilibili.polymer.app.search.v1.BrandADArc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.BrandADArc> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.BrandADArc",
            messageClass = bilibili.polymer.app.search.v1.BrandADArc::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.BrandADArc::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.BrandADArc::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.BrandADArc::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.BrandADArc::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reply",
                        value = bilibili.polymer.app.search.v1.BrandADArc::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "duration",
                        value = bilibili.polymer.app.search.v1.BrandADArc::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.BrandADArc::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.BrandADArc::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.BrandADArc::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.BrandADArc::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val text: String = "",
    val param: String = "",
    val uri: String = "",
    val event: String = "",
    val selected: Int = 0,
    val type: Int = 0,
    val eventV2: String = "",
    val relation: bilibili.polymer.app.search.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Button> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Button by lazy { bilibili.polymer.app.search.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Button = bilibili.polymer.app.search.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Button",
            messageClass = bilibili.polymer.app.search.v1.Button::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.Button::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.Button::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.Button::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.polymer.app.search.v1.Button::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.polymer.app.search.v1.Button::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.Button::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.polymer.app.search.v1.Button::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.polymer.app.search.v1.Button::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ButtonMeta(
    val icon: String = "",
    val text: String = "",
    val buttonStatus: String = "",
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ButtonMeta = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ButtonMeta> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ButtonMeta> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ButtonMeta by lazy { bilibili.polymer.app.search.v1.ButtonMeta() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ButtonMeta = bilibili.polymer.app.search.v1.ButtonMeta.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ButtonMeta> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ButtonMeta",
            messageClass = bilibili.polymer.app.search.v1.ButtonMeta::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.ButtonMeta::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.ButtonMeta::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonStatus",
                        value = bilibili.polymer.app.search.v1.ButtonMeta::buttonStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.polymer.app.search.v1.ButtonMeta::toast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardBusinessBadge(
    val gotoIcon: bilibili.polymer.app.search.v1.GotoIcon? = null,
    val badgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.CardBusinessBadge = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CardBusinessBadge> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.CardBusinessBadge> {
        public val defaultInstance: bilibili.polymer.app.search.v1.CardBusinessBadge by lazy { bilibili.polymer.app.search.v1.CardBusinessBadge() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.CardBusinessBadge = bilibili.polymer.app.search.v1.CardBusinessBadge.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CardBusinessBadge> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.CardBusinessBadge",
            messageClass = bilibili.polymer.app.search.v1.CardBusinessBadge::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.GotoIcon.Companion),
                        jsonName = "gotoIcon",
                        value = bilibili.polymer.app.search.v1.CardBusinessBadge::gotoIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "badgeStyle",
                        value = bilibili.polymer.app.search.v1.CardBusinessBadge::badgeStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ChannelLabel(
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ChannelLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ChannelLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ChannelLabel> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ChannelLabel by lazy { bilibili.polymer.app.search.v1.ChannelLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ChannelLabel = bilibili.polymer.app.search.v1.ChannelLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ChannelLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ChannelLabel",
            messageClass = bilibili.polymer.app.search.v1.ChannelLabel::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.ChannelLabel::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.ChannelLabel::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ChannelMixedItem(
    val id: Long = 0L,
    val coverLeftIcon1: Int = 0,
    val coverLeftText1: String = "",
    val cover: String = "",
    val goto: String = "",
    val param: String = "",
    val uri: String = "",
    val title: String = "",
    val badge: bilibili.polymer.app.search.v1.Badge2? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ChannelMixedItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ChannelMixedItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ChannelMixedItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ChannelMixedItem by lazy { bilibili.polymer.app.search.v1.ChannelMixedItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ChannelMixedItem = bilibili.polymer.app.search.v1.ChannelMixedItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ChannelMixedItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ChannelMixedItem",
            messageClass = bilibili.polymer.app.search.v1.ChannelMixedItem::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Badge2.Companion),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.ChannelMixedItem::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CheckMore(
    val content: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.CheckMore = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CheckMore> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.CheckMore> {
        public val defaultInstance: bilibili.polymer.app.search.v1.CheckMore by lazy { bilibili.polymer.app.search.v1.CheckMore() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.CheckMore = bilibili.polymer.app.search.v1.CheckMore.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CheckMore> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.CheckMore",
            messageClass = bilibili.polymer.app.search.v1.CheckMore::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.polymer.app.search.v1.CheckMore::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.CheckMore::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CloudGameParams(
    val sourceFrom: Long = 0L,
    val scene: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.CloudGameParams = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CloudGameParams> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.CloudGameParams> {
        public val defaultInstance: bilibili.polymer.app.search.v1.CloudGameParams by lazy { bilibili.polymer.app.search.v1.CloudGameParams() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.CloudGameParams = bilibili.polymer.app.search.v1.CloudGameParams.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.CloudGameParams> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.CloudGameParams",
            messageClass = bilibili.polymer.app.search.v1.CloudGameParams::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sourceFrom",
                        value = bilibili.polymer.app.search.v1.CloudGameParams::sourceFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "scene",
                        value = bilibili.polymer.app.search.v1.CloudGameParams::scene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DetailsRelationItem(
    val title: String = "",
    val cover: String = "",
    val coverLeftText: String = "",
    val coverBadgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    val modulePos: String = "",
    val goto: String = "",
    val param: String = "",
    val uri: String = "",
    val position: Int = 0,
    val coverLeftTextV2: String = "",
    val coverBadgeStyleV2: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.DetailsRelationItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DetailsRelationItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.DetailsRelationItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.DetailsRelationItem by lazy { bilibili.polymer.app.search.v1.DetailsRelationItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.DetailsRelationItem = bilibili.polymer.app.search.v1.DetailsRelationItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DetailsRelationItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.DetailsRelationItem",
            messageClass = bilibili.polymer.app.search.v1.DetailsRelationItem::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::coverLeftText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "coverBadgeStyle",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::coverBadgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_pos",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "modulePos",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::modulePos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::position
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_v2",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftTextV2",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::coverLeftTextV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge_style_v2",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "coverBadgeStyleV2",
                        value = bilibili.polymer.app.search.v1.DetailsRelationItem::coverBadgeStyleV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DislikeReason(
    val id: Int = 0,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.DislikeReason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DislikeReason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.DislikeReason> {
        public val defaultInstance: bilibili.polymer.app.search.v1.DislikeReason by lazy { bilibili.polymer.app.search.v1.DislikeReason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.DislikeReason = bilibili.polymer.app.search.v1.DislikeReason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DislikeReason> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.DislikeReason",
            messageClass = bilibili.polymer.app.search.v1.DislikeReason::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.DislikeReason::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.DislikeReason::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DisplayOption(
    val videoTitleRow: Int = 0,
    val searchPageVisualOpti: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.DisplayOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DisplayOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.DisplayOption> {
        public val defaultInstance: bilibili.polymer.app.search.v1.DisplayOption by lazy { bilibili.polymer.app.search.v1.DisplayOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.DisplayOption = bilibili.polymer.app.search.v1.DisplayOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DisplayOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.DisplayOption",
            messageClass = bilibili.polymer.app.search.v1.DisplayOption::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_title_row",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "videoTitleRow",
                        value = bilibili.polymer.app.search.v1.DisplayOption::videoTitleRow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_page_visual_opti",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "searchPageVisualOpti",
                        value = bilibili.polymer.app.search.v1.DisplayOption::searchPageVisualOpti
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DyTopic(
    val title: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.DyTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DyTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.DyTopic> {
        public val defaultInstance: bilibili.polymer.app.search.v1.DyTopic by lazy { bilibili.polymer.app.search.v1.DyTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.DyTopic = bilibili.polymer.app.search.v1.DyTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.DyTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.DyTopic",
            messageClass = bilibili.polymer.app.search.v1.DyTopic::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.DyTopic::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.DyTopic::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EasterEgg(
    val id: Int = 0,
    val showCount: Int = 0,
    val type: Int = 0,
    val url: String = "",
    val closeCount: Int = 0,
    val maskTransparency: Int = 0,
    val maskColor: String = "",
    val picType: Int = 0,
    val showTime: Int = 0,
    val sourceUrl: String = "",
    val sourceMd5: String = "",
    val sourceSize: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.EasterEgg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.EasterEgg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.EasterEgg> {
        public val defaultInstance: bilibili.polymer.app.search.v1.EasterEgg by lazy { bilibili.polymer.app.search.v1.EasterEgg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.EasterEgg = bilibili.polymer.app.search.v1.EasterEgg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.EasterEgg> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.EasterEgg",
            messageClass = bilibili.polymer.app.search.v1.EasterEgg::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.EasterEgg::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showCount",
                        value = bilibili.polymer.app.search.v1.EasterEgg::showCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.EasterEgg::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.polymer.app.search.v1.EasterEgg::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_count",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "closeCount",
                        value = bilibili.polymer.app.search.v1.EasterEgg::closeCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_transparency",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maskTransparency",
                        value = bilibili.polymer.app.search.v1.EasterEgg::maskTransparency
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskColor",
                        value = bilibili.polymer.app.search.v1.EasterEgg::maskColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "picType",
                        value = bilibili.polymer.app.search.v1.EasterEgg::picType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_time",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showTime",
                        value = bilibili.polymer.app.search.v1.EasterEgg::showTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sourceUrl",
                        value = bilibili.polymer.app.search.v1.EasterEgg::sourceUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_md5",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sourceMd5",
                        value = bilibili.polymer.app.search.v1.EasterEgg::sourceMd5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_size",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceSize",
                        value = bilibili.polymer.app.search.v1.EasterEgg::sourceSize
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Episode(
    val uri: String = "",
    val param: String = "",
    val index: String = "",
    val badges: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val position: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Episode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Episode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Episode> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Episode by lazy { bilibili.polymer.app.search.v1.Episode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Episode = bilibili.polymer.app.search.v1.Episode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Episode> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Episode",
            messageClass = bilibili.polymer.app.search.v1.Episode::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.Episode::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.Episode::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "index",
                        value = bilibili.polymer.app.search.v1.Episode::index
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badges",
                        value = bilibili.polymer.app.search.v1.Episode::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.polymer.app.search.v1.Episode::position
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpisodeNew(
    val title: String = "",
    val uri: String = "",
    val param: String = "",
    val isNew: Int = 0,
    val badges: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val type: Int = 0,
    val position: Int = 0,
    val cover: String = "",
    val label: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.EpisodeNew = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.EpisodeNew> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.EpisodeNew> {
        public val defaultInstance: bilibili.polymer.app.search.v1.EpisodeNew by lazy { bilibili.polymer.app.search.v1.EpisodeNew() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.EpisodeNew = bilibili.polymer.app.search.v1.EpisodeNew.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.EpisodeNew> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.EpisodeNew",
            messageClass = bilibili.polymer.app.search.v1.EpisodeNew::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_new",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isNew",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::isNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badges",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::position
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.polymer.app.search.v1.EpisodeNew::label
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtraLink(
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ExtraLink = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ExtraLink> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ExtraLink> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ExtraLink by lazy { bilibili.polymer.app.search.v1.ExtraLink() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ExtraLink = bilibili.polymer.app.search.v1.ExtraLink.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ExtraLink> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ExtraLink",
            messageClass = bilibili.polymer.app.search.v1.ExtraLink::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.ExtraLink::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.ExtraLink::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FollowButton(
    val icon: String = "",
    val texts: Map<String, String> = emptyMap(),
    val statusReport: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.FollowButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FollowButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.FollowButton> {
        public val defaultInstance: bilibili.polymer.app.search.v1.FollowButton by lazy { bilibili.polymer.app.search.v1.FollowButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.FollowButton = bilibili.polymer.app.search.v1.FollowButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FollowButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.FollowButton",
            messageClass = bilibili.polymer.app.search.v1.FollowButton::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.FollowButton::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "texts",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "texts",
                        value = bilibili.polymer.app.search.v1.FollowButton::texts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status_report",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "statusReport",
                        value = bilibili.polymer.app.search.v1.FollowButton::statusReport
                    )
                )
            }
        )
    }

    public data class TextsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.FollowButton.TextsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FollowButton.TextsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.FollowButton.TextsEntry> {
            public val defaultInstance: bilibili.polymer.app.search.v1.FollowButton.TextsEntry by lazy { bilibili.polymer.app.search.v1.FollowButton.TextsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.FollowButton.TextsEntry = bilibili.polymer.app.search.v1.FollowButton.TextsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FollowButton.TextsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.polymer.app.search.v1.FollowButton.TextsEntry",
                messageClass = bilibili.polymer.app.search.v1.FollowButton.TextsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.polymer.app.search.v1.FollowButton.TextsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.polymer.app.search.v1.FollowButton.TextsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class FullTextResult(
    val type: Int = 0,
    val showText: String = "",
    val jumpStartProgress: Long = 0L,
    val jumpUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.FullTextResult = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FullTextResult> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.FullTextResult> {
        public val defaultInstance: bilibili.polymer.app.search.v1.FullTextResult by lazy { bilibili.polymer.app.search.v1.FullTextResult() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.FullTextResult = bilibili.polymer.app.search.v1.FullTextResult.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.FullTextResult> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.FullTextResult",
            messageClass = bilibili.polymer.app.search.v1.FullTextResult::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.FullTextResult::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showText",
                        value = bilibili.polymer.app.search.v1.FullTextResult::showText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_start_progress",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "jumpStartProgress",
                        value = bilibili.polymer.app.search.v1.FullTextResult::jumpStartProgress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUri",
                        value = bilibili.polymer.app.search.v1.FullTextResult::jumpUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GotoIcon(
    val iconUrl: String = "",
    val iconNightUrl: String = "",
    val iconWidth: Int = 0,
    val iconHeight: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.GotoIcon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.GotoIcon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.GotoIcon> {
        public val defaultInstance: bilibili.polymer.app.search.v1.GotoIcon by lazy { bilibili.polymer.app.search.v1.GotoIcon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.GotoIcon = bilibili.polymer.app.search.v1.GotoIcon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.GotoIcon> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.GotoIcon",
            messageClass = bilibili.polymer.app.search.v1.GotoIcon::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrl",
                        value = bilibili.polymer.app.search.v1.GotoIcon::iconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNightUrl",
                        value = bilibili.polymer.app.search.v1.GotoIcon::iconNightUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_width",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "iconWidth",
                        value = bilibili.polymer.app.search.v1.GotoIcon::iconWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_height",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "iconHeight",
                        value = bilibili.polymer.app.search.v1.GotoIcon::iconHeight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class InlineProgressBar(
    val iconDrag: String = "",
    val iconDragHash: String = "",
    val iconStop: String = "",
    val iconStopHash: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.InlineProgressBar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.InlineProgressBar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.InlineProgressBar> {
        public val defaultInstance: bilibili.polymer.app.search.v1.InlineProgressBar by lazy { bilibili.polymer.app.search.v1.InlineProgressBar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.InlineProgressBar = bilibili.polymer.app.search.v1.InlineProgressBar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.InlineProgressBar> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.InlineProgressBar",
            messageClass = bilibili.polymer.app.search.v1.InlineProgressBar::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_drag",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconDrag",
                        value = bilibili.polymer.app.search.v1.InlineProgressBar::iconDrag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_drag_hash",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconDragHash",
                        value = bilibili.polymer.app.search.v1.InlineProgressBar::iconDragHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_stop",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconStop",
                        value = bilibili.polymer.app.search.v1.InlineProgressBar::iconStop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_stop_hash",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconStopHash",
                        value = bilibili.polymer.app.search.v1.InlineProgressBar::iconStopHash
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class InlineThreePointPanel(
    val panelType: Int = 0,
    val shareId: String = "",
    val shareOrigin: String = "",
    val functionalButtons: List<bilibili.polymer.app.search.v1.ShareButtonItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.InlineThreePointPanel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.InlineThreePointPanel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.InlineThreePointPanel> {
        public val defaultInstance: bilibili.polymer.app.search.v1.InlineThreePointPanel by lazy { bilibili.polymer.app.search.v1.InlineThreePointPanel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.InlineThreePointPanel = bilibili.polymer.app.search.v1.InlineThreePointPanel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.InlineThreePointPanel> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.InlineThreePointPanel",
            messageClass = bilibili.polymer.app.search.v1.InlineThreePointPanel::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "panel_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "panelType",
                        value = bilibili.polymer.app.search.v1.InlineThreePointPanel::panelType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareId",
                        value = bilibili.polymer.app.search.v1.InlineThreePointPanel::shareId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_origin",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareOrigin",
                        value = bilibili.polymer.app.search.v1.InlineThreePointPanel::shareOrigin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "functional_buttons",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ShareButtonItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ShareButtonItem.Companion)),
                        jsonName = "functionalButtons",
                        value = bilibili.polymer.app.search.v1.InlineThreePointPanel::functionalButtons
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Item(
    val uri: String = "",
    val param: String = "",
    val goto: String = "",
    val linktype: String = "",
    val position: Int = 0,
    val trackid: String = "",
    val cardItem: CardItem<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class CardItem<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Special(special: bilibili.polymer.app.search.v1.SearchSpecialCard) : CardItem<bilibili.polymer.app.search.v1.SearchSpecialCard>(special)
        public class Article(article: bilibili.polymer.app.search.v1.SearchArticleCard) : CardItem<bilibili.polymer.app.search.v1.SearchArticleCard>(article)
        public class Banner(banner: bilibili.polymer.app.search.v1.SearchBannerCard) : CardItem<bilibili.polymer.app.search.v1.SearchBannerCard>(banner)
        public class Live(live: bilibili.polymer.app.search.v1.SearchLiveCard) : CardItem<bilibili.polymer.app.search.v1.SearchLiveCard>(live)
        public class Game(game: bilibili.polymer.app.search.v1.SearchGameCard) : CardItem<bilibili.polymer.app.search.v1.SearchGameCard>(game)
        public class Purchase(purchase: bilibili.polymer.app.search.v1.SearchPurchaseCard) : CardItem<bilibili.polymer.app.search.v1.SearchPurchaseCard>(purchase)
        public class RecommendWord(recommendWord: bilibili.polymer.app.search.v1.SearchRecommendWordCard) : CardItem<bilibili.polymer.app.search.v1.SearchRecommendWordCard>(recommendWord)
        public class Dynamic(dynamic: bilibili.polymer.app.search.v1.SearchDynamicCard) : CardItem<bilibili.polymer.app.search.v1.SearchDynamicCard>(dynamic)
        public class SuggestKeyword(suggestKeyword: bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard) : CardItem<bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard>(suggestKeyword)
        public class SpecialGuide(specialGuide: bilibili.polymer.app.search.v1.SearchSpecialGuideCard) : CardItem<bilibili.polymer.app.search.v1.SearchSpecialGuideCard>(specialGuide)
        public class Comic(comic: bilibili.polymer.app.search.v1.SearchComicCard) : CardItem<bilibili.polymer.app.search.v1.SearchComicCard>(comic)
        public class ChannelNew(channelNew: bilibili.polymer.app.search.v1.SearchNewChannelCard) : CardItem<bilibili.polymer.app.search.v1.SearchNewChannelCard>(channelNew)
        public class OgvCard(ogvCard: bilibili.polymer.app.search.v1.SearchOgvCard) : CardItem<bilibili.polymer.app.search.v1.SearchOgvCard>(ogvCard)
        public class BangumiRelates(bangumiRelates: bilibili.polymer.app.search.v1.SearchOgvRelationCard) : CardItem<bilibili.polymer.app.search.v1.SearchOgvRelationCard>(bangumiRelates)
        public class FindMore(findMore: bilibili.polymer.app.search.v1.SearchOgvRecommendCard) : CardItem<bilibili.polymer.app.search.v1.SearchOgvRecommendCard>(findMore)
        public class Esport(esport: bilibili.polymer.app.search.v1.SearchSportCard) : CardItem<bilibili.polymer.app.search.v1.SearchSportCard>(esport)
        public class AuthorNew(authorNew: bilibili.polymer.app.search.v1.SearchAuthorNewCard) : CardItem<bilibili.polymer.app.search.v1.SearchAuthorNewCard>(authorNew)
        public class Tips(tips: bilibili.polymer.app.search.v1.SearchTipsCard) : CardItem<bilibili.polymer.app.search.v1.SearchTipsCard>(tips)
        public class Cm(cm: bilibili.polymer.app.search.v1.SearchAdCard) : CardItem<bilibili.polymer.app.search.v1.SearchAdCard>(cm)
        public class PediaCard(pediaCard: bilibili.polymer.app.search.v1.SearchPediaCard) : CardItem<bilibili.polymer.app.search.v1.SearchPediaCard>(pediaCard)
        public class UgcInline(ugcInline: bilibili.polymer.app.search.v1.SearchUgcInlineCard) : CardItem<bilibili.polymer.app.search.v1.SearchUgcInlineCard>(ugcInline)
        public class LiveInline(liveInline: bilibili.polymer.app.search.v1.SearchLiveInlineCard) : CardItem<bilibili.polymer.app.search.v1.SearchLiveInlineCard>(liveInline)
        public class TopGame(topGame: bilibili.polymer.app.search.v1.SearchTopGameCard) : CardItem<bilibili.polymer.app.search.v1.SearchTopGameCard>(topGame)
        public class Sports(sports: bilibili.polymer.app.search.v1.SearchOlympicGameCard) : CardItem<bilibili.polymer.app.search.v1.SearchOlympicGameCard>(sports)
        public class PediaCardInline(pediaCardInline: bilibili.polymer.app.search.v1.SearchOlympicWikiCard) : CardItem<bilibili.polymer.app.search.v1.SearchOlympicWikiCard>(pediaCardInline)
        public class RecommendTips(recommendTips: bilibili.polymer.app.search.v1.SearchRecommendTipCard) : CardItem<bilibili.polymer.app.search.v1.SearchRecommendTipCard>(recommendTips)
        public class CollectionCard(collectionCard: bilibili.polymer.app.search.v1.SearchCollectionCard) : CardItem<bilibili.polymer.app.search.v1.SearchCollectionCard>(collectionCard)
        public class OgvChannel(ogvChannel: bilibili.polymer.app.search.v1.SearchOgvChannelCard) : CardItem<bilibili.polymer.app.search.v1.SearchOgvChannelCard>(ogvChannel)
        public class OgvInline(ogvInline: bilibili.polymer.app.search.v1.SearchOgvInlineCard) : CardItem<bilibili.polymer.app.search.v1.SearchOgvInlineCard>(ogvInline)
        public class Author(author: bilibili.polymer.app.search.v1.SearchUpperCard) : CardItem<bilibili.polymer.app.search.v1.SearchUpperCard>(author)
        public class Av(av: bilibili.polymer.app.search.v1.SearchVideoCard) : CardItem<bilibili.polymer.app.search.v1.SearchVideoCard>(av)
        public class Bangumi(bangumi: bilibili.polymer.app.search.v1.SearchBangumiCard) : CardItem<bilibili.polymer.app.search.v1.SearchBangumiCard>(bangumi)
        public class EsportsInline(esportsInline: bilibili.polymer.app.search.v1.SearchSportInlineCard) : CardItem<bilibili.polymer.app.search.v1.SearchSportInlineCard>(esportsInline)
    }

    val special: bilibili.polymer.app.search.v1.SearchSpecialCard?
        get() = (cardItem as? CardItem.Special)?.value
    val article: bilibili.polymer.app.search.v1.SearchArticleCard?
        get() = (cardItem as? CardItem.Article)?.value
    val banner: bilibili.polymer.app.search.v1.SearchBannerCard?
        get() = (cardItem as? CardItem.Banner)?.value
    val live: bilibili.polymer.app.search.v1.SearchLiveCard?
        get() = (cardItem as? CardItem.Live)?.value
    val game: bilibili.polymer.app.search.v1.SearchGameCard?
        get() = (cardItem as? CardItem.Game)?.value
    val purchase: bilibili.polymer.app.search.v1.SearchPurchaseCard?
        get() = (cardItem as? CardItem.Purchase)?.value
    val recommendWord: bilibili.polymer.app.search.v1.SearchRecommendWordCard?
        get() = (cardItem as? CardItem.RecommendWord)?.value
    val dynamic: bilibili.polymer.app.search.v1.SearchDynamicCard?
        get() = (cardItem as? CardItem.Dynamic)?.value
    val suggestKeyword: bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard?
        get() = (cardItem as? CardItem.SuggestKeyword)?.value
    val specialGuide: bilibili.polymer.app.search.v1.SearchSpecialGuideCard?
        get() = (cardItem as? CardItem.SpecialGuide)?.value
    val comic: bilibili.polymer.app.search.v1.SearchComicCard?
        get() = (cardItem as? CardItem.Comic)?.value
    val channelNew: bilibili.polymer.app.search.v1.SearchNewChannelCard?
        get() = (cardItem as? CardItem.ChannelNew)?.value
    val ogvCard: bilibili.polymer.app.search.v1.SearchOgvCard?
        get() = (cardItem as? CardItem.OgvCard)?.value
    val bangumiRelates: bilibili.polymer.app.search.v1.SearchOgvRelationCard?
        get() = (cardItem as? CardItem.BangumiRelates)?.value
    val findMore: bilibili.polymer.app.search.v1.SearchOgvRecommendCard?
        get() = (cardItem as? CardItem.FindMore)?.value
    val esport: bilibili.polymer.app.search.v1.SearchSportCard?
        get() = (cardItem as? CardItem.Esport)?.value
    val authorNew: bilibili.polymer.app.search.v1.SearchAuthorNewCard?
        get() = (cardItem as? CardItem.AuthorNew)?.value
    val tips: bilibili.polymer.app.search.v1.SearchTipsCard?
        get() = (cardItem as? CardItem.Tips)?.value
    val cm: bilibili.polymer.app.search.v1.SearchAdCard?
        get() = (cardItem as? CardItem.Cm)?.value
    val pediaCard: bilibili.polymer.app.search.v1.SearchPediaCard?
        get() = (cardItem as? CardItem.PediaCard)?.value
    val ugcInline: bilibili.polymer.app.search.v1.SearchUgcInlineCard?
        get() = (cardItem as? CardItem.UgcInline)?.value
    val liveInline: bilibili.polymer.app.search.v1.SearchLiveInlineCard?
        get() = (cardItem as? CardItem.LiveInline)?.value
    val topGame: bilibili.polymer.app.search.v1.SearchTopGameCard?
        get() = (cardItem as? CardItem.TopGame)?.value
    val sports: bilibili.polymer.app.search.v1.SearchOlympicGameCard?
        get() = (cardItem as? CardItem.Sports)?.value
    val pediaCardInline: bilibili.polymer.app.search.v1.SearchOlympicWikiCard?
        get() = (cardItem as? CardItem.PediaCardInline)?.value
    val recommendTips: bilibili.polymer.app.search.v1.SearchRecommendTipCard?
        get() = (cardItem as? CardItem.RecommendTips)?.value
    val collectionCard: bilibili.polymer.app.search.v1.SearchCollectionCard?
        get() = (cardItem as? CardItem.CollectionCard)?.value
    val ogvChannel: bilibili.polymer.app.search.v1.SearchOgvChannelCard?
        get() = (cardItem as? CardItem.OgvChannel)?.value
    val ogvInline: bilibili.polymer.app.search.v1.SearchOgvInlineCard?
        get() = (cardItem as? CardItem.OgvInline)?.value
    val author: bilibili.polymer.app.search.v1.SearchUpperCard?
        get() = (cardItem as? CardItem.Author)?.value
    val av: bilibili.polymer.app.search.v1.SearchVideoCard?
        get() = (cardItem as? CardItem.Av)?.value
    val bangumi: bilibili.polymer.app.search.v1.SearchBangumiCard?
        get() = (cardItem as? CardItem.Bangumi)?.value
    val esportsInline: bilibili.polymer.app.search.v1.SearchSportInlineCard?
        get() = (cardItem as? CardItem.EsportsInline)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Item> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Item by lazy { bilibili.polymer.app.search.v1.Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Item = bilibili.polymer.app.search.v1.Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Item",
            messageClass = bilibili.polymer.app.search.v1.Item::class,
            messageCompanion = this,
            fields = buildList(39) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.Item::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.Item::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.Item::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "linktype",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "linktype",
                        value = bilibili.polymer.app.search.v1.Item::linktype
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "position",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "position",
                        value = bilibili.polymer.app.search.v1.Item::position
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.polymer.app.search.v1.Item::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchSpecialCard.Companion),
                        oneofMember = true,
                        jsonName = "special",
                        value = bilibili.polymer.app.search.v1.Item::special
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "article",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchArticleCard.Companion),
                        oneofMember = true,
                        jsonName = "article",
                        value = bilibili.polymer.app.search.v1.Item::article
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "banner",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchBannerCard.Companion),
                        oneofMember = true,
                        jsonName = "banner",
                        value = bilibili.polymer.app.search.v1.Item::banner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchLiveCard.Companion),
                        oneofMember = true,
                        jsonName = "live",
                        value = bilibili.polymer.app.search.v1.Item::live
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchGameCard.Companion),
                        oneofMember = true,
                        jsonName = "game",
                        value = bilibili.polymer.app.search.v1.Item::game
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "purchase",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchPurchaseCard.Companion),
                        oneofMember = true,
                        jsonName = "purchase",
                        value = bilibili.polymer.app.search.v1.Item::purchase
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recommend_word",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchRecommendWordCard.Companion),
                        oneofMember = true,
                        jsonName = "recommendWord",
                        value = bilibili.polymer.app.search.v1.Item::recommendWord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchDynamicCard.Companion),
                        oneofMember = true,
                        jsonName = "dynamic",
                        value = bilibili.polymer.app.search.v1.Item::dynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "suggest_keyword",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard.Companion),
                        oneofMember = true,
                        jsonName = "suggestKeyword",
                        value = bilibili.polymer.app.search.v1.Item::suggestKeyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_guide",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchSpecialGuideCard.Companion),
                        oneofMember = true,
                        jsonName = "specialGuide",
                        value = bilibili.polymer.app.search.v1.Item::specialGuide
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comic",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchComicCard.Companion),
                        oneofMember = true,
                        jsonName = "comic",
                        value = bilibili.polymer.app.search.v1.Item::comic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_new",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchNewChannelCard.Companion),
                        oneofMember = true,
                        jsonName = "channelNew",
                        value = bilibili.polymer.app.search.v1.Item::channelNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_card",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOgvCard.Companion),
                        oneofMember = true,
                        jsonName = "ogvCard",
                        value = bilibili.polymer.app.search.v1.Item::ogvCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bangumi_relates",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOgvRelationCard.Companion),
                        oneofMember = true,
                        jsonName = "bangumiRelates",
                        value = bilibili.polymer.app.search.v1.Item::bangumiRelates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "find_more",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOgvRecommendCard.Companion),
                        oneofMember = true,
                        jsonName = "findMore",
                        value = bilibili.polymer.app.search.v1.Item::findMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "esport",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchSportCard.Companion),
                        oneofMember = true,
                        jsonName = "esport",
                        value = bilibili.polymer.app.search.v1.Item::esport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_new",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchAuthorNewCard.Companion),
                        oneofMember = true,
                        jsonName = "authorNew",
                        value = bilibili.polymer.app.search.v1.Item::authorNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tips",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchTipsCard.Companion),
                        oneofMember = true,
                        jsonName = "tips",
                        value = bilibili.polymer.app.search.v1.Item::tips
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchAdCard.Companion),
                        oneofMember = true,
                        jsonName = "cm",
                        value = bilibili.polymer.app.search.v1.Item::cm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pedia_card",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchPediaCard.Companion),
                        oneofMember = true,
                        jsonName = "pediaCard",
                        value = bilibili.polymer.app.search.v1.Item::pediaCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_inline",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchUgcInlineCard.Companion),
                        oneofMember = true,
                        jsonName = "ugcInline",
                        value = bilibili.polymer.app.search.v1.Item::ugcInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_inline",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchLiveInlineCard.Companion),
                        oneofMember = true,
                        jsonName = "liveInline",
                        value = bilibili.polymer.app.search.v1.Item::liveInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_game",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchTopGameCard.Companion),
                        oneofMember = true,
                        jsonName = "topGame",
                        value = bilibili.polymer.app.search.v1.Item::topGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sports",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOlympicGameCard.Companion),
                        oneofMember = true,
                        jsonName = "sports",
                        value = bilibili.polymer.app.search.v1.Item::sports
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pedia_card_inline",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOlympicWikiCard.Companion),
                        oneofMember = true,
                        jsonName = "pediaCardInline",
                        value = bilibili.polymer.app.search.v1.Item::pediaCardInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recommend_tips",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchRecommendTipCard.Companion),
                        oneofMember = true,
                        jsonName = "recommendTips",
                        value = bilibili.polymer.app.search.v1.Item::recommendTips
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "collection_card",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchCollectionCard.Companion),
                        oneofMember = true,
                        jsonName = "collectionCard",
                        value = bilibili.polymer.app.search.v1.Item::collectionCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_channel",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOgvChannelCard.Companion),
                        oneofMember = true,
                        jsonName = "ogvChannel",
                        value = bilibili.polymer.app.search.v1.Item::ogvChannel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_inline",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchOgvInlineCard.Companion),
                        oneofMember = true,
                        jsonName = "ogvInline",
                        value = bilibili.polymer.app.search.v1.Item::ogvInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchUpperCard.Companion),
                        oneofMember = true,
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.Item::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "av",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchVideoCard.Companion),
                        oneofMember = true,
                        jsonName = "av",
                        value = bilibili.polymer.app.search.v1.Item::av
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bangumi",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchBangumiCard.Companion),
                        oneofMember = true,
                        jsonName = "bangumi",
                        value = bilibili.polymer.app.search.v1.Item::bangumi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "esports_inline",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchSportInlineCard.Companion),
                        oneofMember = true,
                        jsonName = "esportsInline",
                        value = bilibili.polymer.app.search.v1.Item::esportsInline
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeResource(
    val url: String = "",
    val contentHash: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.LikeResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.LikeResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.LikeResource> {
        public val defaultInstance: bilibili.polymer.app.search.v1.LikeResource by lazy { bilibili.polymer.app.search.v1.LikeResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.LikeResource = bilibili.polymer.app.search.v1.LikeResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.LikeResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.LikeResource",
            messageClass = bilibili.polymer.app.search.v1.LikeResource::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.polymer.app.search.v1.LikeResource::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content_hash",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "contentHash",
                        value = bilibili.polymer.app.search.v1.LikeResource::contentHash
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveBadgeResource(
    val text: String = "",
    val animationUrl: String = "",
    val animationUrlHash: String = "",
    val backgroundColorLight: String = "",
    val backgroundColorNight: String = "",
    val alphaLight: Long = 0L,
    val alphaNight: Long = 0L,
    val fontColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.LiveBadgeResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.LiveBadgeResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.LiveBadgeResource> {
        public val defaultInstance: bilibili.polymer.app.search.v1.LiveBadgeResource by lazy { bilibili.polymer.app.search.v1.LiveBadgeResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.LiveBadgeResource = bilibili.polymer.app.search.v1.LiveBadgeResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.LiveBadgeResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.LiveBadgeResource",
            messageClass = bilibili.polymer.app.search.v1.LiveBadgeResource::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "animationUrl",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::animationUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation_url_hash",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "animationUrlHash",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::animationUrlHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_color_light",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundColorLight",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::backgroundColorLight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundColorNight",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::backgroundColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "alpha_light",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "alphaLight",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::alphaLight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "alpha_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "alphaNight",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::alphaNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "font_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fontColor",
                        value = bilibili.polymer.app.search.v1.LiveBadgeResource::fontColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Mask(
    val avatar: bilibili.polymer.app.search.v1.Avatar? = null,
    val button: bilibili.polymer.app.search.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Mask = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Mask> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Mask> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Mask by lazy { bilibili.polymer.app.search.v1.Mask() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Mask = bilibili.polymer.app.search.v1.Mask.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Mask> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Mask",
            messageClass = bilibili.polymer.app.search.v1.Mask::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.polymer.app.search.v1.Mask::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.polymer.app.search.v1.Mask::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MatchInfoObj(
    val id: Long = 0L,
    val status: Int = 0,
    val matchStage: String = "",
    val team1: bilibili.polymer.app.search.v1.MatchTeam? = null,
    val team2: bilibili.polymer.app.search.v1.MatchTeam? = null,
    val matchLabel: bilibili.polymer.app.search.v1.MatchItem? = null,
    val matchTime: bilibili.polymer.app.search.v1.MatchItem? = null,
    val matchButton: bilibili.polymer.app.search.v1.MatchItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.MatchInfoObj = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchInfoObj> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.MatchInfoObj> {
        public val defaultInstance: bilibili.polymer.app.search.v1.MatchInfoObj by lazy { bilibili.polymer.app.search.v1.MatchInfoObj() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.MatchInfoObj = bilibili.polymer.app.search.v1.MatchInfoObj.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchInfoObj> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.MatchInfoObj",
            messageClass = bilibili.polymer.app.search.v1.MatchInfoObj::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_stage",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "matchStage",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::matchStage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "team1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchTeam.Companion),
                        jsonName = "team1",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::team1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "team2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchTeam.Companion),
                        jsonName = "team2",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::team2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchLabel",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::matchLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_time",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchTime",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::matchTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_button",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchButton",
                        value = bilibili.polymer.app.search.v1.MatchInfoObj::matchButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MatchItem(
    val state: Int = 0,
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val uri: String = "",
    val liveLink: String = "",
    val texts: bilibili.polymer.app.search.v1.Texts? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.MatchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.MatchItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.MatchItem by lazy { bilibili.polymer.app.search.v1.MatchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.MatchItem = bilibili.polymer.app.search.v1.MatchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.MatchItem",
            messageClass = bilibili.polymer.app.search.v1.MatchItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.polymer.app.search.v1.MatchItem::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.MatchItem::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.polymer.app.search.v1.MatchItem::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.polymer.app.search.v1.MatchItem::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.MatchItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.MatchItem::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "texts",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Texts.Companion),
                        jsonName = "texts",
                        value = bilibili.polymer.app.search.v1.MatchItem::texts
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MatchTeam(
    val id: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val score: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.MatchTeam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchTeam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.MatchTeam> {
        public val defaultInstance: bilibili.polymer.app.search.v1.MatchTeam by lazy { bilibili.polymer.app.search.v1.MatchTeam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.MatchTeam = bilibili.polymer.app.search.v1.MatchTeam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.MatchTeam> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.MatchTeam",
            messageClass = bilibili.polymer.app.search.v1.MatchTeam::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.MatchTeam::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.MatchTeam::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.MatchTeam::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "score",
                        value = bilibili.polymer.app.search.v1.MatchTeam::score
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Nav(
    val name: String = "",
    val total: Int = 0,
    val pages: Int = 0,
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Nav = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Nav> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Nav> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Nav by lazy { bilibili.polymer.app.search.v1.Nav() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Nav = bilibili.polymer.app.search.v1.Nav.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Nav> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Nav",
            messageClass = bilibili.polymer.app.search.v1.Nav::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.Nav::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.polymer.app.search.v1.Nav::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pages",
                        value = bilibili.polymer.app.search.v1.Nav::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.Nav::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Navigation(
    val id: Long = 0L,
    val children: List<bilibili.polymer.app.search.v1.Navigation> = emptyList(),
    val inlineChildren: List<bilibili.polymer.app.search.v1.Navigation> = emptyList(),
    val title: String = "",
    val uri: String = "",
    val button: bilibili.polymer.app.search.v1.NavigationButton? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Navigation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Navigation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Navigation> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Navigation by lazy { bilibili.polymer.app.search.v1.Navigation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Navigation = bilibili.polymer.app.search.v1.Navigation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Navigation> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Navigation",
            messageClass = bilibili.polymer.app.search.v1.Navigation::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.Navigation::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "children",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Navigation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Navigation.Companion)),
                        jsonName = "children",
                        value = bilibili.polymer.app.search.v1.Navigation::children
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_children",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Navigation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Navigation.Companion)),
                        jsonName = "inlineChildren",
                        value = bilibili.polymer.app.search.v1.Navigation::inlineChildren
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.Navigation::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.Navigation::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NavigationButton.Companion),
                        jsonName = "button",
                        value = bilibili.polymer.app.search.v1.Navigation::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NavigationButton(
    val type: Long = 0L,
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.NavigationButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.NavigationButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.NavigationButton> {
        public val defaultInstance: bilibili.polymer.app.search.v1.NavigationButton by lazy { bilibili.polymer.app.search.v1.NavigationButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.NavigationButton = bilibili.polymer.app.search.v1.NavigationButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.NavigationButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.NavigationButton",
            messageClass = bilibili.polymer.app.search.v1.NavigationButton::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.NavigationButton::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.NavigationButton::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.NavigationButton::uri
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
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.NftFaceIcon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.NftFaceIcon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.NftFaceIcon> {
        public val defaultInstance: bilibili.polymer.app.search.v1.NftFaceIcon by lazy { bilibili.polymer.app.search.v1.NftFaceIcon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.NftFaceIcon = bilibili.polymer.app.search.v1.NftFaceIcon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.NftFaceIcon> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.NftFaceIcon",
            messageClass = bilibili.polymer.app.search.v1.NftFaceIcon::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "region_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "regionType",
                        value = bilibili.polymer.app.search.v1.NftFaceIcon::regionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.NftFaceIcon::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showStatus",
                        value = bilibili.polymer.app.search.v1.NftFaceIcon::showStatus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Notice(
    val mid: Long = 0L,
    val noticeId: Long = 0L,
    val content: String = "",
    val url: String = "",
    val noticeType: Long = 0L,
    val icon: String = "",
    val iconNight: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Notice = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Notice> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Notice> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Notice by lazy { bilibili.polymer.app.search.v1.Notice() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Notice = bilibili.polymer.app.search.v1.Notice.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Notice> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Notice",
            messageClass = bilibili.polymer.app.search.v1.Notice::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.Notice::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "noticeId",
                        value = bilibili.polymer.app.search.v1.Notice::noticeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.polymer.app.search.v1.Notice::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.polymer.app.search.v1.Notice::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "noticeType",
                        value = bilibili.polymer.app.search.v1.Notice::noticeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.Notice::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNight",
                        value = bilibili.polymer.app.search.v1.Notice::iconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.polymer.app.search.v1.Notice::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.polymer.app.search.v1.Notice::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.polymer.app.search.v1.Notice::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.polymer.app.search.v1.Notice::bgColorNight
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
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.OfficialVerify> {
        public val defaultInstance: bilibili.polymer.app.search.v1.OfficialVerify by lazy { bilibili.polymer.app.search.v1.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.OfficialVerify = bilibili.polymer.app.search.v1.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.OfficialVerify",
            messageClass = bilibili.polymer.app.search.v1.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.OfficialVerify::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OgvCardUI(
    val backgroundImage: String = "",
    val gaussianBlurValue: String = "",
    val moduleColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.OgvCardUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvCardUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.OgvCardUI> {
        public val defaultInstance: bilibili.polymer.app.search.v1.OgvCardUI by lazy { bilibili.polymer.app.search.v1.OgvCardUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.OgvCardUI = bilibili.polymer.app.search.v1.OgvCardUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvCardUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.OgvCardUI",
            messageClass = bilibili.polymer.app.search.v1.OgvCardUI::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_image",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundImage",
                        value = bilibili.polymer.app.search.v1.OgvCardUI::backgroundImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gaussian_blur_value",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "gaussianBlurValue",
                        value = bilibili.polymer.app.search.v1.OgvCardUI::gaussianBlurValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleColor",
                        value = bilibili.polymer.app.search.v1.OgvCardUI::moduleColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OgvClipInfo(
    val playStartTime: Long = 0L,
    val playEndTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.OgvClipInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvClipInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.OgvClipInfo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.OgvClipInfo by lazy { bilibili.polymer.app.search.v1.OgvClipInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.OgvClipInfo = bilibili.polymer.app.search.v1.OgvClipInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvClipInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.OgvClipInfo",
            messageClass = bilibili.polymer.app.search.v1.OgvClipInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_start_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playStartTime",
                        value = bilibili.polymer.app.search.v1.OgvClipInfo::playStartTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_end_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playEndTime",
                        value = bilibili.polymer.app.search.v1.OgvClipInfo::playEndTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OgvRecommendWord(
    val title: String = "",
    val goto: String = "",
    val param: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.OgvRecommendWord = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvRecommendWord> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.OgvRecommendWord> {
        public val defaultInstance: bilibili.polymer.app.search.v1.OgvRecommendWord by lazy { bilibili.polymer.app.search.v1.OgvRecommendWord() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.OgvRecommendWord = bilibili.polymer.app.search.v1.OgvRecommendWord.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.OgvRecommendWord> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.OgvRecommendWord",
            messageClass = bilibili.polymer.app.search.v1.OgvRecommendWord::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.OgvRecommendWord::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.OgvRecommendWord::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.OgvRecommendWord::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.OgvRecommendWord::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PediaCover(
    val coverType: Long = 0L,
    val coverSunUrl: String = "",
    val coverNightUrl: String = "",
    val coverWidth: Int = 0,
    val coverHeight: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.PediaCover = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PediaCover> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.PediaCover> {
        public val defaultInstance: bilibili.polymer.app.search.v1.PediaCover by lazy { bilibili.polymer.app.search.v1.PediaCover() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.PediaCover = bilibili.polymer.app.search.v1.PediaCover.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PediaCover> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.PediaCover",
            messageClass = bilibili.polymer.app.search.v1.PediaCover::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverType",
                        value = bilibili.polymer.app.search.v1.PediaCover::coverType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_sun_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverSunUrl",
                        value = bilibili.polymer.app.search.v1.PediaCover::coverSunUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_night_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverNightUrl",
                        value = bilibili.polymer.app.search.v1.PediaCover::coverNightUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_width",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverWidth",
                        value = bilibili.polymer.app.search.v1.PediaCover::coverWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_height",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverHeight",
                        value = bilibili.polymer.app.search.v1.PediaCover::coverHeight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerArgs(
    val isLive: Int = 0,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val subType: Int = 0,
    val roomId: Long = 0L,
    val epId: Long = 0L,
    val isPreview: Int = 0,
    val type: String = "",
    val duration: Int = 0,
    val seasonId: Long = 0L,
    val reportRequiredPlayDuration: Int = 0,
    val reportRequiredTime: Int = 0,
    val manualPlay: Int = 0,
    val hidePlayButton: Boolean = false,
    val contentMode: Int = 0,
    val reportHistory: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.PlayerArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PlayerArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.PlayerArgs> {
        public val defaultInstance: bilibili.polymer.app.search.v1.PlayerArgs by lazy { bilibili.polymer.app.search.v1.PlayerArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.PlayerArgs = bilibili.polymer.app.search.v1.PlayerArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PlayerArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.PlayerArgs",
            messageClass = bilibili.polymer.app.search.v1.PlayerArgs::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_live",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isLive",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::isLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "subType",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::subType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epId",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPreview",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_required_play_duration",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reportRequiredPlayDuration",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::reportRequiredPlayDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_required_time",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reportRequiredTime",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::reportRequiredTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "manual_play",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "manualPlay",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::manualPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hide_play_button",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hidePlayButton",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::hidePlayButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content_mode",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "contentMode",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::contentMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_history",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reportHistory",
                        value = bilibili.polymer.app.search.v1.PlayerArgs::reportHistory
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerWidget(
    val title: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.PlayerWidget = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PlayerWidget> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.PlayerWidget> {
        public val defaultInstance: bilibili.polymer.app.search.v1.PlayerWidget by lazy { bilibili.polymer.app.search.v1.PlayerWidget() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.PlayerWidget = bilibili.polymer.app.search.v1.PlayerWidget.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.PlayerWidget> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.PlayerWidget",
            messageClass = bilibili.polymer.app.search.v1.PlayerWidget::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.PlayerWidget::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.PlayerWidget::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RankInfo(
    val searchNightIconUrl: String = "",
    val searchDayIconUrl: String = "",
    val searchBkgNightColor: String = "",
    val searchBkgDayColor: String = "",
    val searchFontNightColor: String = "",
    val searchFontDayColor: String = "",
    val rankContent: String = "",
    val rankLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.RankInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RankInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.RankInfo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.RankInfo by lazy { bilibili.polymer.app.search.v1.RankInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.RankInfo = bilibili.polymer.app.search.v1.RankInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RankInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.RankInfo",
            messageClass = bilibili.polymer.app.search.v1.RankInfo::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_night_icon_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchNightIconUrl",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchNightIconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_day_icon_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchDayIconUrl",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchDayIconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_bkg_night_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchBkgNightColor",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchBkgNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_bkg_day_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchBkgDayColor",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchBkgDayColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_font_night_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchFontNightColor",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchFontNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_font_day_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchFontDayColor",
                        value = bilibili.polymer.app.search.v1.RankInfo::searchFontDayColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rankContent",
                        value = bilibili.polymer.app.search.v1.RankInfo::rankContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_link",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rankLink",
                        value = bilibili.polymer.app.search.v1.RankInfo::rankLink
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RcmdReason(
    val content: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.RcmdReason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RcmdReason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.RcmdReason> {
        public val defaultInstance: bilibili.polymer.app.search.v1.RcmdReason by lazy { bilibili.polymer.app.search.v1.RcmdReason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.RcmdReason = bilibili.polymer.app.search.v1.RcmdReason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RcmdReason> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.RcmdReason",
            messageClass = bilibili.polymer.app.search.v1.RcmdReason::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.polymer.app.search.v1.RcmdReason::content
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
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ReasonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ReasonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ReasonStyle> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ReasonStyle by lazy { bilibili.polymer.app.search.v1.ReasonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ReasonStyle = bilibili.polymer.app.search.v1.ReasonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ReasonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ReasonStyle",
            messageClass = bilibili.polymer.app.search.v1.ReasonStyle::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.polymer.app.search.v1.ReasonStyle::bgStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RecommendWord(
    val param: String = "",
    val type: String = "",
    val title: String = "",
    val fromSource: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.RecommendWord = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RecommendWord> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.RecommendWord> {
        public val defaultInstance: bilibili.polymer.app.search.v1.RecommendWord by lazy { bilibili.polymer.app.search.v1.RecommendWord() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.RecommendWord = bilibili.polymer.app.search.v1.RecommendWord.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RecommendWord> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.RecommendWord",
            messageClass = bilibili.polymer.app.search.v1.RecommendWord::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.RecommendWord::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.RecommendWord::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.RecommendWord::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSource",
                        value = bilibili.polymer.app.search.v1.RecommendWord::fromSource
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relation(
    val status: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Relation> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Relation by lazy { bilibili.polymer.app.search.v1.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Relation = bilibili.polymer.app.search.v1.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Relation",
            messageClass = bilibili.polymer.app.search.v1.Relation::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.polymer.app.search.v1.Relation::status
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RightTopLiveBadge(
    val liveStatus: Int = 0,
    val inLive: bilibili.polymer.app.search.v1.LiveBadgeResource? = null,
    val liveStatsDesc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.RightTopLiveBadge = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RightTopLiveBadge> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.RightTopLiveBadge> {
        public val defaultInstance: bilibili.polymer.app.search.v1.RightTopLiveBadge by lazy { bilibili.polymer.app.search.v1.RightTopLiveBadge() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.RightTopLiveBadge = bilibili.polymer.app.search.v1.RightTopLiveBadge.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.RightTopLiveBadge> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.RightTopLiveBadge",
            messageClass = bilibili.polymer.app.search.v1.RightTopLiveBadge::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liveStatus",
                        value = bilibili.polymer.app.search.v1.RightTopLiveBadge::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "in_live",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.LiveBadgeResource.Companion),
                        jsonName = "inLive",
                        value = bilibili.polymer.app.search.v1.RightTopLiveBadge::inLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_stats_desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveStatsDesc",
                        value = bilibili.polymer.app.search.v1.RightTopLiveBadge::liveStatsDesc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchAdCard(
    val jsonStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchAdCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAdCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchAdCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchAdCard by lazy { bilibili.polymer.app.search.v1.SearchAdCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchAdCard = bilibili.polymer.app.search.v1.SearchAdCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAdCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchAdCard",
            messageClass = bilibili.polymer.app.search.v1.SearchAdCard::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "json_str",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jsonStr",
                        value = bilibili.polymer.app.search.v1.SearchAdCard::jsonStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchAllRequest(
    val keyword: String = "",
    val order: Int = 0,
    val tidList: String = "",
    val durationList: String = "",
    val extraWord: String = "",
    val fromSource: String = "",
    val isOrgQuery: Int = 0,
    val localTime: Int = 0,
    val adExtra: String = "",
    val pagination: bilibili.pagination.Pagination? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val timeType: String = "",
    val timeFrom: Long = 0L,
    val timeTo: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchAllRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchAllRequest> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchAllRequest by lazy { bilibili.polymer.app.search.v1.SearchAllRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchAllRequest = bilibili.polymer.app.search.v1.SearchAllRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchAllRequest",
            messageClass = bilibili.polymer.app.search.v1.SearchAllRequest::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "order",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid_list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tidList",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::tidList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration_list",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "durationList",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::durationList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_word",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extraWord",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::extraWord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSource",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::fromSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_org_query",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isOrgQuery",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::isOrgQuery
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.Pagination.Companion),
                        jsonName = "pagination",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_type",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "timeType",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::timeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_from",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "timeFrom",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::timeFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_to",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "timeTo",
                        value = bilibili.polymer.app.search.v1.SearchAllRequest::timeTo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchAllResponse(
    val keyword: String = "",
    val trackid: String = "",
    val nav: List<bilibili.polymer.app.search.v1.Nav> = emptyList(),
    val item: List<bilibili.polymer.app.search.v1.Item> = emptyList(),
    val easterEgg: bilibili.polymer.app.search.v1.EasterEgg? = null,
    val expStr: String = "",
    val extraWordList: List<String> = emptyList(),
    val orgExtraWord: String = "",
    val selectBarType: Long = 0L,
    val newSearchExpNum: Long = 0L,
    val pagination: bilibili.pagination.PaginationReply? = null,
    val appDisplayOption: bilibili.polymer.app.search.v1.DisplayOption? = null,
    val annotation: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchAllResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchAllResponse> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchAllResponse by lazy { bilibili.polymer.app.search.v1.SearchAllResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchAllResponse = bilibili.polymer.app.search.v1.SearchAllResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchAllResponse",
            messageClass = bilibili.polymer.app.search.v1.SearchAllResponse::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nav",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Nav>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Nav.Companion)),
                        jsonName = "nav",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::nav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Item.Companion)),
                        jsonName = "item",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "easter_egg",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.EasterEgg.Companion),
                        jsonName = "easterEgg",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::easterEgg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_str",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "expStr",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::expStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_word_list",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "extraWordList",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::extraWordList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "org_extra_word",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "orgExtraWord",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::orgExtraWord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "select_bar_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "selectBarType",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::selectBarType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_search_exp_num",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "newSearchExpNum",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::newSearchExpNum
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.PaginationReply.Companion),
                        jsonName = "pagination",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_display_option",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DisplayOption.Companion),
                        jsonName = "appDisplayOption",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::appDisplayOption
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "annotation",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "annotation",
                        value = bilibili.polymer.app.search.v1.SearchAllResponse::annotation
                    )
                )
            }
        )
    }

    public data class AnnotationEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry> {
            public val defaultInstance: bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry by lazy { bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry = bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry",
                messageClass = bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class SearchArticleCard(
    val title: String = "",
    val cover: String = "",
    val play: Int = 0,
    val like: Int = 0,
    val reply: Int = 0,
    val imageUrls: List<String> = emptyList(),
    val author: String = "",
    val templateId: Int = 0,
    val id: Long = 0L,
    val mid: Long = 0L,
    val name: String = "",
    val desc: String = "",
    val view: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchArticleCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchArticleCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchArticleCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchArticleCard by lazy { bilibili.polymer.app.search.v1.SearchArticleCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchArticleCard = bilibili.polymer.app.search.v1.SearchArticleCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchArticleCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchArticleCard",
            messageClass = bilibili.polymer.app.search.v1.SearchArticleCard::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_urls",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "imageUrls",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::imageUrls
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "template_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "templateId",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::templateId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.polymer.app.search.v1.SearchArticleCard::view
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchAuthorNewCard(
    val title: String = "",
    val cover: String = "",
    val liveFace: Int = 0,
    val liveUri: String = "",
    val liveLink: String = "",
    val fans: Int = 0,
    val level: Int = 0,
    val sign: String = "",
    val isUp: Boolean = false,
    val archives: Int = 0,
    val mid: Long = 0L,
    val roomid: Long = 0L,
    val relation: bilibili.polymer.app.search.v1.Relation? = null,
    val officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null,
    val faceNftNew: Int = 0,
    val nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null,
    val isSeniorMember: Int = 0,
    val background: bilibili.polymer.app.search.v1.Background? = null,
    val avStyle: Int = 0,
    val space: bilibili.polymer.app.search.v1.Space? = null,
    val avItems: List<bilibili.polymer.app.search.v1.AvItem> = emptyList(),
    val notice: bilibili.polymer.app.search.v1.Notice? = null,
    val sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null,
    val inlineType: String = "",
    val inlineLive: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val isInlineLive: Int = 0,
    val threePoint: List<bilibili.polymer.app.search.v1.ThreePoint> = emptyList(),
    val liveStatus: Int = 0,
    val vip: bilibili.polymer.app.search.v1.VipInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchAuthorNewCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAuthorNewCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchAuthorNewCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchAuthorNewCard by lazy { bilibili.polymer.app.search.v1.SearchAuthorNewCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchAuthorNewCard = bilibili.polymer.app.search.v1.SearchAuthorNewCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchAuthorNewCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchAuthorNewCard",
            messageClass = bilibili.polymer.app.search.v1.SearchAuthorNewCard::class,
            messageCompanion = this,
            fields = buildList(29) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liveFace",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::liveFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveUri",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::liveUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "level",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_up",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isUp",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::isUp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archives",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "archives",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::archives
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "roomid",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomid",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::roomid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::faceNftNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_face_icon",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NftFaceIcon.Companion),
                        jsonName = "nftFaceIcon",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::nftFaceIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_senior_member",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isSeniorMember",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::isSeniorMember
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Background.Companion),
                        jsonName = "background",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::background
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "av_style",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "avStyle",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::avStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "space",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Space.Companion),
                        jsonName = "space",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::space
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "av_items",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.AvItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.AvItem.Companion)),
                        jsonName = "avItems",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::avItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Notice.Companion),
                        jsonName = "notice",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::notice
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_plane",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SharePlane.Companion),
                        jsonName = "sharePlane",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::sharePlane
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_live",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "inlineLive",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::inlineLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_inline_live",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isInlineLive",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::isInlineLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ThreePoint>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ThreePoint.Companion)),
                        jsonName = "threePoint",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::threePoint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liveStatus",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.polymer.app.search.v1.SearchAuthorNewCard::vip
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchBangumiCard(
    val title: String = "",
    val cover: String = "",
    val mediaType: Int = 0,
    val playState: Int = 0,
    val area: String = "",
    val style: String = "",
    val styles: String = "",
    val cv: String = "",
    val rating: Double = 0.0,
    val vote: Int = 0,
    val target: String = "",
    val staff: String = "",
    val prompt: String = "",
    val ptime: Long = 0L,
    val seasonTypeName: String = "",
    val episodes: List<bilibili.polymer.app.search.v1.Episode> = emptyList(),
    val isSelection: Int = 0,
    val isAtten: Int = 0,
    val label: String = "",
    val seasonId: Long = 0L,
    val outName: String = "",
    val outIcon: String = "",
    val outUrl: String = "",
    val badges: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val isOut: Int = 0,
    val episodesNew: List<bilibili.polymer.app.search.v1.EpisodeNew> = emptyList(),
    val watchButton: bilibili.polymer.app.search.v1.WatchButton? = null,
    val selectionStyle: String = "",
    val checkMore: bilibili.polymer.app.search.v1.CheckMore? = null,
    val followButton: bilibili.polymer.app.search.v1.FollowButton? = null,
    val styleLabel: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    val badgesV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val stylesV2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchBangumiCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchBangumiCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchBangumiCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchBangumiCard by lazy { bilibili.polymer.app.search.v1.SearchBangumiCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchBangumiCard = bilibili.polymer.app.search.v1.SearchBangumiCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchBangumiCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchBangumiCard",
            messageClass = bilibili.polymer.app.search.v1.SearchBangumiCard::class,
            messageCompanion = this,
            fields = buildList(33) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "media_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "mediaType",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::mediaType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_state",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playState",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::playState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "area",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "area",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::area
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "style",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "styles",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "styles",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::styles
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cv",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cv",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::cv
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "rating",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vote",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "target",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::target
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "staff",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prompt",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "prompt",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::prompt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ptime",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ptime",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::ptime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type_name",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "seasonTypeName",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::seasonTypeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodes",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Episode>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Episode.Companion)),
                        jsonName = "episodes",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::episodes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_selection",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isSelection",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::isSelection
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_atten",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isAtten",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::isAtten
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "out_name",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "outName",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::outName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "out_icon",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "outIcon",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::outIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "out_url",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "outUrl",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::outUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badges",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_out",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isOut",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::isOut
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodes_new",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.EpisodeNew>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.EpisodeNew.Companion)),
                        jsonName = "episodesNew",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::episodesNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_button",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.WatchButton.Companion),
                        jsonName = "watchButton",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::watchButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selection_style",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectionStyle",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::selectionStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_more",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CheckMore.Companion),
                        jsonName = "checkMore",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::checkMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_button",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.FollowButton.Companion),
                        jsonName = "followButton",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::followButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style_label",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "styleLabel",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::styleLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges_v2",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badgesV2",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::badgesV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "styles_v2",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "stylesV2",
                        value = bilibili.polymer.app.search.v1.SearchBangumiCard::stylesV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchBannerCard(
    val title: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchBannerCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchBannerCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchBannerCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchBannerCard by lazy { bilibili.polymer.app.search.v1.SearchBannerCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchBannerCard = bilibili.polymer.app.search.v1.SearchBannerCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchBannerCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchBannerCard",
            messageClass = bilibili.polymer.app.search.v1.SearchBannerCard::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchBannerCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchBannerCard::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchByTypeRequest(
    val type: Int = 0,
    val keyword: String = "",
    val categorySort: bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort = bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort.fromValue(0),
    val categoryId: Long = 0L,
    val userType: bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType.fromValue(0),
    val userSort: bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort.fromValue(0),
    val pagination: bilibili.pagination.Pagination? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchByTypeRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchByTypeRequest> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchByTypeRequest by lazy { bilibili.polymer.app.search.v1.SearchByTypeRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchByTypeRequest = bilibili.polymer.app.search.v1.SearchByTypeRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchByTypeRequest",
            messageClass = bilibili.polymer.app.search.v1.SearchByTypeRequest::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "category_sort",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort.Companion),
                        jsonName = "categorySort",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::categorySort
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "category_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "categoryId",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::categoryId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType.Companion),
                        jsonName = "userType",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::userType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_sort",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort.Companion),
                        jsonName = "userSort",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::userSort
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.Pagination.Companion),
                        jsonName = "pagination",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.polymer.app.search.v1.SearchByTypeRequest::playerArgs
                    )
                )
            }
        )
    }

    public sealed class CategorySort(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "SearchByTypeRequest.CategorySort.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : CategorySort(0, "CATEGORY_SORT_DEFAULT")
        public object PUBLISH_TIME : CategorySort(1, "CATEGORY_SORT_PUBLISH_TIME")
        public object CLICK_COUNT : CategorySort(2, "CATEGORY_SORT_CLICK_COUNT")
        public object COMMENT_COUNT : CategorySort(3, "CATEGORY_SORT_COMMENT_COUNT")
        public object LIKE_COUNT : CategorySort(4, "CATEGORY_SORT_LIKE_COUNT")
        public class UNRECOGNIZED(value: Int) : CategorySort(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort> {
            public val values: List<bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort> by lazy { listOf(DEFAULT, PUBLISH_TIME, CLICK_COUNT, COMMENT_COUNT, LIKE_COUNT) }
            override fun fromValue(value: Int): bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CategorySort with name: $name")
        }
    }

    public sealed class UserType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "SearchByTypeRequest.UserType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object ALL : UserType(0, "ALL")
        public object UP : UserType(1, "UP")
        public object NORMAL_USER : UserType(2, "NORMAL_USER")
        public object AUTHENTICATED_USER : UserType(3, "AUTHENTICATED_USER")
        public class UNRECOGNIZED(value: Int) : UserType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType> {
            public val values: List<bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType> by lazy { listOf(ALL, UP, NORMAL_USER, AUTHENTICATED_USER) }
            override fun fromValue(value: Int): bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserType with name: $name")
        }
    }

    public sealed class UserSort(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "SearchByTypeRequest.UserSort.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DEFAULT : UserSort(0, "USER_SORT_DEFAULT")
        public object FANS_DESCEND : UserSort(1, "USER_SORT_FANS_DESCEND")
        public object FANS_ASCEND : UserSort(2, "USER_SORT_FANS_ASCEND")
        public object LEVEL_DESCEND : UserSort(3, "USER_SORT_LEVEL_DESCEND")
        public object LEVEL_ASCEND : UserSort(4, "USER_SORT_LEVEL_ASCEND")
        public class UNRECOGNIZED(value: Int) : UserSort(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort> {
            public val values: List<bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort> by lazy { listOf(DEFAULT, FANS_DESCEND, FANS_ASCEND, LEVEL_DESCEND, LEVEL_ASCEND) }
            override fun fromValue(value: Int): bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserSort with name: $name")
        }
    }
}

@pbandk.Export
public data class SearchByTypeResponse(
    val trackid: String = "",
    val pages: Int = 0,
    val expStr: String = "",
    val keyword: String = "",
    val resultIsRecommend: Int = 0,
    val items: List<bilibili.polymer.app.search.v1.Item> = emptyList(),
    val pagination: bilibili.pagination.PaginationReply? = null,
    val annotation: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchByTypeResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchByTypeResponse> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchByTypeResponse by lazy { bilibili.polymer.app.search.v1.SearchByTypeResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchByTypeResponse = bilibili.polymer.app.search.v1.SearchByTypeResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchByTypeResponse",
            messageClass = bilibili.polymer.app.search.v1.SearchByTypeResponse::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pages",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_str",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "expStr",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::expStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "result_is_recommend",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "resultIsRecommend",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::resultIsRecommend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Item.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.PaginationReply.Companion),
                        jsonName = "pagination",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "annotation",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "annotation",
                        value = bilibili.polymer.app.search.v1.SearchByTypeResponse::annotation
                    )
                )
            }
        )
    }

    public data class AnnotationEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry> {
            public val defaultInstance: bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry by lazy { bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry = bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry",
                messageClass = bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class SearchCollectionCard(
    val title: String = "",
    val cover: String = "",
    val author: String = "",
    val avItems: List<bilibili.polymer.app.search.v1.AvItem> = emptyList(),
    val bottomButton: bilibili.polymer.app.search.v1.BottomButton? = null,
    val collectionIcon: String = "",
    val showCardDesc1: String = "",
    val showCardDesc2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchCollectionCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchCollectionCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchCollectionCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchCollectionCard by lazy { bilibili.polymer.app.search.v1.SearchCollectionCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchCollectionCard = bilibili.polymer.app.search.v1.SearchCollectionCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchCollectionCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchCollectionCard",
            messageClass = bilibili.polymer.app.search.v1.SearchCollectionCard::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "av_items",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.AvItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.AvItem.Companion)),
                        jsonName = "avItems",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::avItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_button",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.BottomButton.Companion),
                        jsonName = "bottomButton",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::bottomButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "collection_icon",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "collectionIcon",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::collectionIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_card_desc1",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showCardDesc1",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::showCardDesc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_card_desc2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showCardDesc2",
                        value = bilibili.polymer.app.search.v1.SearchCollectionCard::showCardDesc2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchComicCard(
    val title: String = "",
    val cover: String = "",
    val name: String = "",
    val style: String = "",
    val comicUrl: String = "",
    val badge: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchComicCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchComicCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchComicCard by lazy { bilibili.polymer.app.search.v1.SearchComicCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchComicCard = bilibili.polymer.app.search.v1.SearchComicCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchComicCard",
            messageClass = bilibili.polymer.app.search.v1.SearchComicCard::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "style",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comic_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comicUrl",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::comicUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.SearchComicCard::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchComicInfo(
    val uri: String = "",
    val param: String = "",
    val comic: bilibili.polymer.app.search.v1.SearchComicCard? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchComicInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchComicInfo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchComicInfo by lazy { bilibili.polymer.app.search.v1.SearchComicInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchComicInfo = bilibili.polymer.app.search.v1.SearchComicInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchComicInfo",
            messageClass = bilibili.polymer.app.search.v1.SearchComicInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.SearchComicInfo::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.SearchComicInfo::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchComicCard.Companion),
                        jsonName = "comic",
                        value = bilibili.polymer.app.search.v1.SearchComicInfo::comic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchComicRequest(
    val idList: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchComicRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchComicRequest> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchComicRequest by lazy { bilibili.polymer.app.search.v1.SearchComicRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchComicRequest = bilibili.polymer.app.search.v1.SearchComicRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchComicRequest",
            messageClass = bilibili.polymer.app.search.v1.SearchComicRequest::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idList",
                        value = bilibili.polymer.app.search.v1.SearchComicRequest::idList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchComicResponse(
    val items: List<bilibili.polymer.app.search.v1.SearchComicInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchComicResponse = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicResponse> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchComicResponse> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchComicResponse by lazy { bilibili.polymer.app.search.v1.SearchComicResponse() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchComicResponse = bilibili.polymer.app.search.v1.SearchComicResponse.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchComicResponse> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchComicResponse",
            messageClass = bilibili.polymer.app.search.v1.SearchComicResponse::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.SearchComicInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchComicInfo.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchComicResponse::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchDynamicCard(
    val title: String = "",
    val cover: String = "",
    val coverCount: Int = 0,
    val covers: List<String> = emptyList(),
    val upper: bilibili.polymer.app.search.v1.Upper? = null,
    val stat: bilibili.polymer.app.search.v1.Stat? = null,
    val dyTopic: List<bilibili.polymer.app.search.v1.DyTopic> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchDynamicCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchDynamicCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchDynamicCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchDynamicCard by lazy { bilibili.polymer.app.search.v1.SearchDynamicCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchDynamicCard = bilibili.polymer.app.search.v1.SearchDynamicCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchDynamicCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchDynamicCard",
            messageClass = bilibili.polymer.app.search.v1.SearchDynamicCard::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_count",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverCount",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::coverCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "covers",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "covers",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::covers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upper",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Upper.Companion),
                        jsonName = "upper",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::upper
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dy_topic",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DyTopic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DyTopic.Companion)),
                        jsonName = "dyTopic",
                        value = bilibili.polymer.app.search.v1.SearchDynamicCard::dyTopic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchGameCard(
    val title: String = "",
    val cover: String = "",
    val reserve: String = "",
    val rating: Float = 0.0F,
    val tags: String = "",
    val noticeName: String = "",
    val noticeContent: String = "",
    val giftContent: String = "",
    val giftUrl: String = "",
    val reserveStatus: Int = 0,
    val rankInfo: bilibili.polymer.app.search.v1.RankInfo? = null,
    val specialBgColor: String = "",
    val cloudGameParams: bilibili.polymer.app.search.v1.CloudGameParams? = null,
    val showCloudGameEntry: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchGameCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchGameCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchGameCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchGameCard by lazy { bilibili.polymer.app.search.v1.SearchGameCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchGameCard = bilibili.polymer.app.search.v1.SearchGameCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchGameCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchGameCard",
            messageClass = bilibili.polymer.app.search.v1.SearchGameCard::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reserve",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "rating",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tags",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noticeName",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::noticeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noticeContent",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::noticeContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gift_content",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "giftContent",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::giftContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gift_url",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "giftUrl",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::giftUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_status",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reserveStatus",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::reserveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_info",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RankInfo.Companion),
                        jsonName = "rankInfo",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::rankInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_bg_color",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "specialBgColor",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::specialBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cloud_game_params",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CloudGameParams.Companion),
                        jsonName = "cloudGameParams",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::cloudGameParams
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_cloud_game_entry",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showCloudGameEntry",
                        value = bilibili.polymer.app.search.v1.SearchGameCard::showCloudGameEntry
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchInlineData(
    val uri: String = "",
    val title: String = "",
    val playerArgs: bilibili.polymer.app.search.v1.PlayerArgs? = null,
    val canPlay: Int = 0,
    val args: bilibili.polymer.app.search.v1.Args? = null,
    val cardGoto: String = "",
    val cardType: String = "",
    val cover: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftIcon2: Int = 0,
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val upArgs: bilibili.polymer.app.search.v1.UpArgs? = null,
    val extraUri: String = "",
    val isFav: Boolean = false,
    val isCoin: Boolean = false,
    val goto: String = "",
    val share: bilibili.polymer.app.search.v1.Share? = null,
    val threePoint: bilibili.polymer.app.search.v1.ThreePoint2? = null,
    val threePointV2: List<bilibili.polymer.app.search.v1.ThreePointV2> = emptyList(),
    val sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null,
    val threePointMeta: bilibili.polymer.app.search.v1.InlineThreePointPanel? = null,
    val avatar: bilibili.polymer.app.search.v1.Avatar? = null,
    val coverRightText: String = "",
    val desc: String = "",
    val inlineProgressBar: bilibili.polymer.app.search.v1.InlineProgressBar? = null,
    val likeButton: bilibili.polymer.app.search.v1.SearchLikeButtonItem? = null,
    val officialIcon: Int = 0,
    val officialIconV2: Int = 0,
    val param: String = "",
    val trafficConfig: bilibili.polymer.app.search.v1.TrafficConfig? = null,
    val isAtten: Boolean = false,
    val gotoIcon: bilibili.polymer.app.search.v1.GotoIcon? = null,
    val disableDanmaku: Boolean = false,
    val hideDanmakuSwitch: Boolean = false,
    val badgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    val playerWidget: bilibili.polymer.app.search.v1.PlayerWidget? = null,
    val coverBadgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    val rightTopLiveBadge: bilibili.polymer.app.search.v1.RightTopLiveBadge? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchInlineData = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchInlineData> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchInlineData> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchInlineData by lazy { bilibili.polymer.app.search.v1.SearchInlineData() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchInlineData = bilibili.polymer.app.search.v1.SearchInlineData.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchInlineData> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchInlineData",
            messageClass = bilibili.polymer.app.search.v1.SearchInlineData::class,
            messageCompanion = this,
            fields = buildList(39) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Args.Companion),
                        jsonName = "args",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::args
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_goto",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardGoto",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::cardGoto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon1",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon2",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text1",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text2",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_args",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.UpArgs.Companion),
                        jsonName = "upArgs",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::upArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_uri",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extraUri",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::extraUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_fav",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFav",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::isFav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_coin",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isCoin",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::isCoin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Share.Companion),
                        jsonName = "share",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ThreePoint2.Companion),
                        jsonName = "threePoint",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::threePoint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point_v2",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ThreePointV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ThreePointV2.Companion)),
                        jsonName = "threePointV2",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::threePointV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_plane",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SharePlane.Companion),
                        jsonName = "sharePlane",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::sharePlane
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point_meta",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.InlineThreePointPanel.Companion),
                        jsonName = "threePointMeta",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::threePointMeta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_progress_bar",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.InlineProgressBar.Companion),
                        jsonName = "inlineProgressBar",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::inlineProgressBar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_button",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchLikeButtonItem.Companion),
                        jsonName = "likeButton",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::likeButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon_v2",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIconV2",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::officialIconV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "traffic_config",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.TrafficConfig.Companion),
                        jsonName = "trafficConfig",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::trafficConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_atten",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAtten",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::isAtten
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto_icon",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.GotoIcon.Companion),
                        jsonName = "gotoIcon",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::gotoIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_danmaku",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "disableDanmaku",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::disableDanmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hide_danmaku_switch",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hideDanmakuSwitch",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::hideDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_style",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "badgeStyle",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::badgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_widget",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.PlayerWidget.Companion),
                        jsonName = "playerWidget",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::playerWidget
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge_style",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "coverBadgeStyle",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::coverBadgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_top_live_badge",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RightTopLiveBadge.Companion),
                        jsonName = "rightTopLiveBadge",
                        value = bilibili.polymer.app.search.v1.SearchInlineData::rightTopLiveBadge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchLikeButtonItem(
    val aid: Long = 0L,
    val count: Long = 0L,
    val selected: Int = 0,
    val showCount: Boolean = false,
    val likeResource: bilibili.polymer.app.search.v1.LikeResource? = null,
    val likeNightResource: bilibili.polymer.app.search.v1.LikeResource? = null,
    val dislikeResource: bilibili.polymer.app.search.v1.LikeResource? = null,
    val dislikeNightResource: bilibili.polymer.app.search.v1.LikeResource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchLikeButtonItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLikeButtonItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchLikeButtonItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchLikeButtonItem by lazy { bilibili.polymer.app.search.v1.SearchLikeButtonItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchLikeButtonItem = bilibili.polymer.app.search.v1.SearchLikeButtonItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLikeButtonItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchLikeButtonItem",
            messageClass = bilibili.polymer.app.search.v1.SearchLikeButtonItem::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showCount",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::showCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_resource",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.LikeResource.Companion),
                        jsonName = "likeResource",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::likeResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_night_resource",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.LikeResource.Companion),
                        jsonName = "likeNightResource",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::likeNightResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_resource",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.LikeResource.Companion),
                        jsonName = "dislikeResource",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::dislikeResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_night_resource",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.LikeResource.Companion),
                        jsonName = "dislikeNightResource",
                        value = bilibili.polymer.app.search.v1.SearchLikeButtonItem::dislikeNightResource
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchLiveCard(
    val title: String = "",
    val cover: String = "",
    val rcmdReason: bilibili.polymer.app.search.v1.RcmdReason? = null,
    val name: String = "",
    val online: Int = 0,
    val badge: String = "",
    val liveLink: String = "",
    val cardLeftText: String = "",
    val cardLeftIcon: Int = 0,
    val showCardDesc2: String = "",
    val rightTopLiveBadge: bilibili.polymer.app.search.v1.RightTopLiveBadge? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchLiveCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLiveCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchLiveCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchLiveCard by lazy { bilibili.polymer.app.search.v1.SearchLiveCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchLiveCard = bilibili.polymer.app.search.v1.SearchLiveCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLiveCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchLiveCard",
            messageClass = bilibili.polymer.app.search.v1.SearchLiveCard::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RcmdReason.Companion),
                        jsonName = "rcmdReason",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "online",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::online
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_left_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardLeftText",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::cardLeftText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_left_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cardLeftIcon",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::cardLeftIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_card_desc2",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showCardDesc2",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::showCardDesc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_top_live_badge",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RightTopLiveBadge.Companion),
                        jsonName = "rightTopLiveBadge",
                        value = bilibili.polymer.app.search.v1.SearchLiveCard::rightTopLiveBadge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchLiveInlineCard(
    val title: String = "",
    val cover: String = "",
    val mid: Long = 0L,
    val rcmdReasonStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null,
    val roomid: Long = 0L,
    val liveLink: String = "",
    val liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val inlineType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchLiveInlineCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLiveInlineCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchLiveInlineCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchLiveInlineCard by lazy { bilibili.polymer.app.search.v1.SearchLiveInlineCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchLiveInlineCard = bilibili.polymer.app.search.v1.SearchLiveInlineCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchLiveInlineCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchLiveInlineCard",
            messageClass = bilibili.polymer.app.search.v1.SearchLiveInlineCard::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "roomid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomid",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::roomid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_room_inline",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "liveRoomInline",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::liveRoomInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchLiveInlineCard::inlineType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchNewChannelCard(
    val title: String = "",
    val cover: String = "",
    val id: Long = 0L,
    val typeIcon: String = "",
    val channelLabel1: bilibili.polymer.app.search.v1.ChannelLabel? = null,
    val channelLabel2: bilibili.polymer.app.search.v1.ChannelLabel? = null,
    val channelButton: bilibili.polymer.app.search.v1.ChannelLabel? = null,
    val designType: String = "",
    val items: List<bilibili.polymer.app.search.v1.ChannelMixedItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchNewChannelCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchNewChannelCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchNewChannelCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchNewChannelCard by lazy { bilibili.polymer.app.search.v1.SearchNewChannelCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchNewChannelCard = bilibili.polymer.app.search.v1.SearchNewChannelCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchNewChannelCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchNewChannelCard",
            messageClass = bilibili.polymer.app.search.v1.SearchNewChannelCard::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type_icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "typeIcon",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::typeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_label1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ChannelLabel.Companion),
                        jsonName = "channelLabel1",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::channelLabel1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_label2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ChannelLabel.Companion),
                        jsonName = "channelLabel2",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::channelLabel2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_button",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ChannelLabel.Companion),
                        jsonName = "channelButton",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::channelButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "design_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "designType",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::designType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ChannelMixedItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ChannelMixedItem.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchNewChannelCard::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchNoResultSuggestWordCard(
    val title: String = "",
    val cover: String = "",
    val sugKeyWordType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard by lazy { bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard",
            messageClass = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sug_key_word_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sugKeyWordType",
                        value = bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard::sugKeyWordType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOgvCard(
    val title: String = "",
    val subTitle1: String = "",
    val subTitle2: String = "",
    val cover: String = "",
    val bgCover: String = "",
    val specialBgColor: String = "",
    val coverUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOgvCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOgvCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOgvCard by lazy { bilibili.polymer.app.search.v1.SearchOgvCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOgvCard = bilibili.polymer.app.search.v1.SearchOgvCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOgvCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOgvCard::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle1",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::subTitle1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle2",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::subTitle2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_bg_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "specialBgColor",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::specialBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverUri",
                        value = bilibili.polymer.app.search.v1.SearchOgvCard::coverUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOgvChannelCard(
    val title: String = "",
    val cover: String = "",
    val mediaId: Long = 0L,
    val styles: String = "",
    val area: String = "",
    val staff: String = "",
    val badge: String = "",
    val watchButton: bilibili.polymer.app.search.v1.WatchButton? = null,
    val rating: Double = 0.0,
    val desc: String = "",
    val badgesV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val stylesV2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOgvChannelCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvChannelCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOgvChannelCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOgvChannelCard by lazy { bilibili.polymer.app.search.v1.SearchOgvChannelCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOgvChannelCard = bilibili.polymer.app.search.v1.SearchOgvChannelCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvChannelCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOgvChannelCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOgvChannelCard::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "media_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mediaId",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::mediaId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "styles",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "styles",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::styles
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "area",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "area",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::area
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "staff",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_button",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.WatchButton.Companion),
                        jsonName = "watchButton",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::watchButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "rating",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges_v2",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badgesV2",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::badgesV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "styles_v2",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "stylesV2",
                        value = bilibili.polymer.app.search.v1.SearchOgvChannelCard::stylesV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOgvInlineCard(
    val title: String = "",
    val cover: String = "",
    val author: String = "",
    val danmaku: Int = 0,
    val desc: String = "",
    val face: String = "",
    val inlineType: String = "",
    val mid: Long = 0L,
    val play: Long = 0L,
    val ogvInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val ogvClipInfo: bilibili.polymer.app.search.v1.OgvClipInfo? = null,
    val watchButton: bilibili.polymer.app.search.v1.WatchButton? = null,
    val score: String = "",
    val ogvInlineExp: Int = 0,
    val badgesV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOgvInlineCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvInlineCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOgvInlineCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOgvInlineCard by lazy { bilibili.polymer.app.search.v1.SearchOgvInlineCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOgvInlineCard = bilibili.polymer.app.search.v1.SearchOgvInlineCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvInlineCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOgvInlineCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOgvInlineCard::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_inline",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "ogvInline",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::ogvInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_clip_info",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OgvClipInfo.Companion),
                        jsonName = "ogvClipInfo",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::ogvClipInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_button",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.WatchButton.Companion),
                        jsonName = "watchButton",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::watchButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "score",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::score
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_inline_exp",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ogvInlineExp",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::ogvInlineExp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges_v2",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badgesV2",
                        value = bilibili.polymer.app.search.v1.SearchOgvInlineCard::badgesV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOgvRecommendCard(
    val title: String = "",
    val cover: String = "",
    val items: List<bilibili.polymer.app.search.v1.OgvRecommendWord> = emptyList(),
    val specialBgColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOgvRecommendCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvRecommendCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOgvRecommendCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOgvRecommendCard by lazy { bilibili.polymer.app.search.v1.SearchOgvRecommendCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOgvRecommendCard = bilibili.polymer.app.search.v1.SearchOgvRecommendCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvRecommendCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOgvRecommendCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOgvRecommendCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOgvRecommendCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOgvRecommendCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.OgvRecommendWord>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OgvRecommendWord.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchOgvRecommendCard::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "specialBgColor",
                        value = bilibili.polymer.app.search.v1.SearchOgvRecommendCard::specialBgColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOgvRelationCard(
    val title: String = "",
    val cover: String = "",
    val specialBgColor: String = "",
    val moreText: String = "",
    val moreUrl: String = "",
    val items: List<bilibili.polymer.app.search.v1.DetailsRelationItem> = emptyList(),
    val isNewStyle: Int = 0,
    val ogvCardUi: bilibili.polymer.app.search.v1.OgvCardUI? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOgvRelationCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvRelationCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOgvRelationCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOgvRelationCard by lazy { bilibili.polymer.app.search.v1.SearchOgvRelationCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOgvRelationCard = bilibili.polymer.app.search.v1.SearchOgvRelationCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOgvRelationCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOgvRelationCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOgvRelationCard::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "specialBgColor",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::specialBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreText",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::moreText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreUrl",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::moreUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DetailsRelationItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DetailsRelationItem.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_new_style",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isNewStyle",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::isNewStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_card_ui",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OgvCardUI.Companion),
                        jsonName = "ogvCardUi",
                        value = bilibili.polymer.app.search.v1.SearchOgvRelationCard::ogvCardUi
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOlympicGameCard(
    val title: String = "",
    val cover: String = "",
    val sportsMatchItem: bilibili.polymer.app.search.v1.SportsMatchItem? = null,
    val matchTop: bilibili.polymer.app.search.v1.MatchItem? = null,
    val bgCover: String = "",
    val extraLink: List<bilibili.polymer.app.search.v1.ExtraLink> = emptyList(),
    val inlineType: String = "",
    val ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOlympicGameCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOlympicGameCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOlympicGameCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOlympicGameCard by lazy { bilibili.polymer.app.search.v1.SearchOlympicGameCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOlympicGameCard = bilibili.polymer.app.search.v1.SearchOlympicGameCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOlympicGameCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOlympicGameCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOlympicGameCard::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sports_match_item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SportsMatchItem.Companion),
                        jsonName = "sportsMatchItem",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::sportsMatchItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_top",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchTop",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::matchTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ExtraLink>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ExtraLink.Companion)),
                        jsonName = "extraLink",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::extraLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_inline",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "ugcInline",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::ugcInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_room_inline",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "liveRoomInline",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::liveRoomInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_bottom",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchBottom",
                        value = bilibili.polymer.app.search.v1.SearchOlympicGameCard::matchBottom
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchOlympicWikiCard(
    val title: String = "",
    val cover: String = "",
    val cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null,
    val readMore: bilibili.polymer.app.search.v1.NavigationButton? = null,
    val inlineType: String = "",
    val ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val pediaCover: bilibili.polymer.app.search.v1.PediaCover? = null,
    val navigation: List<bilibili.polymer.app.search.v1.Navigation> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchOlympicWikiCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOlympicWikiCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchOlympicWikiCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchOlympicWikiCard by lazy { bilibili.polymer.app.search.v1.SearchOlympicWikiCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchOlympicWikiCard = bilibili.polymer.app.search.v1.SearchOlympicWikiCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchOlympicWikiCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchOlympicWikiCard",
            messageClass = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_business_badge",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CardBusinessBadge.Companion),
                        jsonName = "cardBusinessBadge",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::cardBusinessBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_more",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NavigationButton.Companion),
                        jsonName = "readMore",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::readMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_inline",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "ugcInline",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::ugcInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_room_inline",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "liveRoomInline",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::liveRoomInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pedia_cover",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.PediaCover.Companion),
                        jsonName = "pediaCover",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::pediaCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "navigation",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Navigation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Navigation.Companion)),
                        jsonName = "navigation",
                        value = bilibili.polymer.app.search.v1.SearchOlympicWikiCard::navigation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchPediaCard(
    val title: String = "",
    val cover: String = "",
    val navigation: List<bilibili.polymer.app.search.v1.Navigation> = emptyList(),
    val readMore: bilibili.polymer.app.search.v1.NavigationButton? = null,
    val navigationModuleCount: Int = 0,
    val pediaCover: bilibili.polymer.app.search.v1.PediaCover? = null,
    val cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchPediaCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchPediaCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchPediaCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchPediaCard by lazy { bilibili.polymer.app.search.v1.SearchPediaCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchPediaCard = bilibili.polymer.app.search.v1.SearchPediaCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchPediaCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchPediaCard",
            messageClass = bilibili.polymer.app.search.v1.SearchPediaCard::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "navigation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.Navigation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Navigation.Companion)),
                        jsonName = "navigation",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::navigation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_more",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NavigationButton.Companion),
                        jsonName = "readMore",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::readMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "navigation_module_count",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "navigationModuleCount",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::navigationModuleCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pedia_cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.PediaCover.Companion),
                        jsonName = "pediaCover",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::pediaCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_business_badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CardBusinessBadge.Companion),
                        jsonName = "cardBusinessBadge",
                        value = bilibili.polymer.app.search.v1.SearchPediaCard::cardBusinessBadge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchPurchaseCard(
    val title: String = "",
    val cover: String = "",
    val badge: String = "",
    val venue: String = "",
    val price: Int = 0,
    val priceComplete: String = "",
    val priceType: Int = 0,
    val requiredNumber: Int = 0,
    val city: String = "",
    val showTime: String = "",
    val id: Long = 0L,
    val shopName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchPurchaseCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchPurchaseCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchPurchaseCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchPurchaseCard by lazy { bilibili.polymer.app.search.v1.SearchPurchaseCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchPurchaseCard = bilibili.polymer.app.search.v1.SearchPurchaseCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchPurchaseCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchPurchaseCard",
            messageClass = bilibili.polymer.app.search.v1.SearchPurchaseCard::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "venue",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "venue",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::venue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "price",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price_complete",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "priceComplete",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::priceComplete
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "priceType",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::priceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "required_number",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "requiredNumber",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::requiredNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "city",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "city",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::city
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_time",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showTime",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::showTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shop_name",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shopName",
                        value = bilibili.polymer.app.search.v1.SearchPurchaseCard::shopName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchRecommendTipCard(
    val title: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchRecommendTipCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchRecommendTipCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchRecommendTipCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchRecommendTipCard by lazy { bilibili.polymer.app.search.v1.SearchRecommendTipCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchRecommendTipCard = bilibili.polymer.app.search.v1.SearchRecommendTipCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchRecommendTipCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchRecommendTipCard",
            messageClass = bilibili.polymer.app.search.v1.SearchRecommendTipCard::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchRecommendTipCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchRecommendTipCard::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchRecommendWordCard(
    val title: String = "",
    val cover: String = "",
    val list: List<bilibili.polymer.app.search.v1.RecommendWord> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchRecommendWordCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchRecommendWordCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchRecommendWordCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchRecommendWordCard by lazy { bilibili.polymer.app.search.v1.SearchRecommendWordCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchRecommendWordCard = bilibili.polymer.app.search.v1.SearchRecommendWordCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchRecommendWordCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchRecommendWordCard",
            messageClass = bilibili.polymer.app.search.v1.SearchRecommendWordCard::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchRecommendWordCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchRecommendWordCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.RecommendWord>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RecommendWord.Companion)),
                        jsonName = "list",
                        value = bilibili.polymer.app.search.v1.SearchRecommendWordCard::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchSpecialCard(
    val title: String = "",
    val cover: String = "",
    val newRecTags: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null,
    val badge: String = "",
    val desc: String = "",
    val newRecTagsV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchSpecialCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSpecialCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchSpecialCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchSpecialCard by lazy { bilibili.polymer.app.search.v1.SearchSpecialCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchSpecialCard = bilibili.polymer.app.search.v1.SearchSpecialCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSpecialCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchSpecialCard",
            messageClass = bilibili.polymer.app.search.v1.SearchSpecialCard::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_rec_tags",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "newRecTags",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::newRecTags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_business_badge",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CardBusinessBadge.Companion),
                        jsonName = "cardBusinessBadge",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::cardBusinessBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_rec_tags_v2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "newRecTagsV2",
                        value = bilibili.polymer.app.search.v1.SearchSpecialCard::newRecTagsV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchSpecialGuideCard(
    val title: String = "",
    val cover: String = "",
    val phone: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchSpecialGuideCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSpecialGuideCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchSpecialGuideCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchSpecialGuideCard by lazy { bilibili.polymer.app.search.v1.SearchSpecialGuideCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchSpecialGuideCard = bilibili.polymer.app.search.v1.SearchSpecialGuideCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSpecialGuideCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchSpecialGuideCard",
            messageClass = bilibili.polymer.app.search.v1.SearchSpecialGuideCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchSpecialGuideCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchSpecialGuideCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "phone",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "phone",
                        value = bilibili.polymer.app.search.v1.SearchSpecialGuideCard::phone
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchSpecialGuideCard::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchSportCard(
    val title: String = "",
    val cover: String = "",
    val bgCover: String = "",
    val matchTop: bilibili.polymer.app.search.v1.MatchItem? = null,
    val matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null,
    val extraLink: List<bilibili.polymer.app.search.v1.ExtraLink> = emptyList(),
    val items: List<bilibili.polymer.app.search.v1.MatchInfoObj> = emptyList(),
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchSportCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSportCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchSportCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchSportCard by lazy { bilibili.polymer.app.search.v1.SearchSportCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchSportCard = bilibili.polymer.app.search.v1.SearchSportCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSportCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchSportCard",
            messageClass = bilibili.polymer.app.search.v1.SearchSportCard::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_top",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchTop",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::matchTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_bottom",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchBottom",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::matchBottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ExtraLink>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ExtraLink.Companion)),
                        jsonName = "extraLink",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::extraLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.MatchInfoObj>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchInfoObj.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.SearchSportCard::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchSportInlineCard(
    val title: String = "",
    val cover: String = "",
    val bgCover: String = "",
    val matchTop: bilibili.polymer.app.search.v1.MatchItem? = null,
    val matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null,
    val extraLink: List<bilibili.polymer.app.search.v1.ExtraLink> = emptyList(),
    val items: List<bilibili.polymer.app.search.v1.MatchInfoObj> = emptyList(),
    val id: Long = 0L,
    val esportsInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val inlineType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchSportInlineCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSportInlineCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchSportInlineCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchSportInlineCard by lazy { bilibili.polymer.app.search.v1.SearchSportInlineCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchSportInlineCard = bilibili.polymer.app.search.v1.SearchSportInlineCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchSportInlineCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchSportInlineCard",
            messageClass = bilibili.polymer.app.search.v1.SearchSportInlineCard::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_top",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchTop",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::matchTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_bottom",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchItem.Companion),
                        jsonName = "matchBottom",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::matchBottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ExtraLink>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ExtraLink.Companion)),
                        jsonName = "extraLink",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::extraLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.MatchInfoObj>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.MatchInfoObj.Companion)),
                        jsonName = "items",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "esports_inline",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "esportsInline",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::esportsInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchSportInlineCard::inlineType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchTipsCard(
    val title: String = "",
    val cover: String = "",
    val subTitle: String = "",
    val coverNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchTipsCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchTipsCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchTipsCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchTipsCard by lazy { bilibili.polymer.app.search.v1.SearchTipsCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchTipsCard = bilibili.polymer.app.search.v1.SearchTipsCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchTipsCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchTipsCard",
            messageClass = bilibili.polymer.app.search.v1.SearchTipsCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchTipsCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchTipsCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.polymer.app.search.v1.SearchTipsCard::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_night",
                        number = 134,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverNight",
                        value = bilibili.polymer.app.search.v1.SearchTipsCard::coverNight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchTopGameCard(
    val title: String = "",
    val cover: String = "",
    val array: Int = 0,
    val backgroundImage: String = "",
    val buttonType: Int = 0,
    val gameIcon: String = "",
    val gameBaseId: Long = 0L,
    val gameStatus: Int = 0,
    val inlineType: String = "",
    val topGameUi: bilibili.polymer.app.search.v1.TopGameUI? = null,
    val noticeContent: String = "",
    val noticeName: String = "",
    val rating: Float = 0.0F,
    val score: String = "",
    val tabInfo: List<bilibili.polymer.app.search.v1.TabInfo> = emptyList(),
    val tags: String = "",
    val ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val videoCoverImage: String = "",
    val inlineLive: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchTopGameCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchTopGameCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchTopGameCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchTopGameCard by lazy { bilibili.polymer.app.search.v1.SearchTopGameCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchTopGameCard = bilibili.polymer.app.search.v1.SearchTopGameCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchTopGameCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchTopGameCard",
            messageClass = bilibili.polymer.app.search.v1.SearchTopGameCard::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "array",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "array",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::array
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_image",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundImage",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::backgroundImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "buttonType",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::buttonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game_icon",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "gameIcon",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::gameIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game_base_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "gameBaseId",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::gameBaseId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game_status",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "gameStatus",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::gameStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_game_ui",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.TopGameUI.Companion),
                        jsonName = "topGameUi",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::topGameUi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_content",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noticeContent",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::noticeContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice_name",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noticeName",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::noticeName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "rating",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "score",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::score
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_info",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.TabInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.TabInfo.Companion)),
                        jsonName = "tabInfo",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::tabInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tags",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_inline",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "ugcInline",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::ugcInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_cover_image",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videoCoverImage",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::videoCoverImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_live",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "inlineLive",
                        value = bilibili.polymer.app.search.v1.SearchTopGameCard::inlineLive
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchUgcInlineCard(
    val title: String = "",
    val cover: String = "",
    val author: String = "",
    val danmaku: Int = 0,
    val desc: String = "",
    val inlineType: String = "",
    val mid: Long = 0L,
    val play: Long = 0L,
    val ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null,
    val fullText: bilibili.polymer.app.search.v1.FullTextResult? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchUgcInlineCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchUgcInlineCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchUgcInlineCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchUgcInlineCard by lazy { bilibili.polymer.app.search.v1.SearchUgcInlineCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchUgcInlineCard = bilibili.polymer.app.search.v1.SearchUgcInlineCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchUgcInlineCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchUgcInlineCard",
            messageClass = bilibili.polymer.app.search.v1.SearchUgcInlineCard::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineType",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_inline",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SearchInlineData.Companion),
                        jsonName = "ugcInline",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::ugcInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_text",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.FullTextResult.Companion),
                        jsonName = "fullText",
                        value = bilibili.polymer.app.search.v1.SearchUgcInlineCard::fullText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchUpperCard(
    val title: String = "",
    val cover: String = "",
    val sign: String = "",
    val fans: Int = 0,
    val archives: Int = 0,
    val liveStatus: Int = 0,
    val roomid: Int = 0,
    val officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null,
    val faceNftNew: Int = 0,
    val nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null,
    val avItems: List<bilibili.polymer.app.search.v1.AvItem> = emptyList(),
    val isUp: Boolean = false,
    val attentions: Int = 0,
    val level: Int = 0,
    val isSeniorMember: Int = 0,
    val vip: bilibili.polymer.app.search.v1.VipInfo? = null,
    val relation: bilibili.polymer.app.search.v1.Relation? = null,
    val liveLink: String = "",
    val notice: bilibili.polymer.app.search.v1.Notice? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchUpperCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchUpperCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchUpperCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchUpperCard by lazy { bilibili.polymer.app.search.v1.SearchUpperCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchUpperCard = bilibili.polymer.app.search.v1.SearchUpperCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchUpperCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchUpperCard",
            messageClass = bilibili.polymer.app.search.v1.SearchUpperCard::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archives",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "archives",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::archives
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liveStatus",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "roomid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "roomid",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::roomid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_nft_new",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "faceNftNew",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::faceNftNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_face_icon",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.NftFaceIcon.Companion),
                        jsonName = "nftFaceIcon",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::nftFaceIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "av_items",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.AvItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.AvItem.Companion)),
                        jsonName = "avItems",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::avItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_up",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isUp",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::isUp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attentions",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attentions",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::attentions
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "level",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_senior_member",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isSeniorMember",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::isSeniorMember
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_link",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "liveLink",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::liveLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Notice.Companion),
                        jsonName = "notice",
                        value = bilibili.polymer.app.search.v1.SearchUpperCard::notice
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchVideoCard(
    val title: String = "",
    val cover: String = "",
    val rcmdReason: bilibili.polymer.app.search.v1.RcmdReason? = null,
    val newRecTags: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val threePoint: List<bilibili.polymer.app.search.v1.ThreePoint> = emptyList(),
    val share: bilibili.polymer.app.search.v1.Share? = null,
    val cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null,
    val play: Int = 0,
    val danmaku: Int = 0,
    val author: String = "",
    val desc: String = "",
    val duration: String = "",
    val badges: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val mid: Long = 0L,
    val showCardDesc1: String = "",
    val showCardDesc2: String = "",
    val fullText: bilibili.polymer.app.search.v1.FullTextResult? = null,
    val newRecTagsV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    val badgesV2: List<bilibili.polymer.app.search.v1.ReasonStyle> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SearchVideoCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchVideoCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SearchVideoCard> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SearchVideoCard by lazy { bilibili.polymer.app.search.v1.SearchVideoCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SearchVideoCard = bilibili.polymer.app.search.v1.SearchVideoCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SearchVideoCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SearchVideoCard",
            messageClass = bilibili.polymer.app.search.v1.SearchVideoCard::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.RcmdReason.Companion),
                        jsonName = "rcmdReason",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_rec_tags",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "newRecTags",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::newRecTags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ThreePoint>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ThreePoint.Companion)),
                        jsonName = "threePoint",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::threePoint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Share.Companion),
                        jsonName = "share",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_business_badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.CardBusinessBadge.Companion),
                        jsonName = "cardBusinessBadge",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::cardBusinessBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "duration",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badges",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::badges
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_card_desc1",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showCardDesc1",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::showCardDesc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_card_desc2",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showCardDesc2",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::showCardDesc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_text",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.FullTextResult.Companion),
                        jsonName = "fullText",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::fullText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_rec_tags_v2",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "newRecTagsV2",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::newRecTagsV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badges_v2",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ReasonStyle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ReasonStyle.Companion)),
                        jsonName = "badgesV2",
                        value = bilibili.polymer.app.search.v1.SearchVideoCard::badgesV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Share(
    val type: String = "",
    val video: bilibili.polymer.app.search.v1.Video? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Share = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Share> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Share> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Share by lazy { bilibili.polymer.app.search.v1.Share() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Share = bilibili.polymer.app.search.v1.Share.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Share> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Share",
            messageClass = bilibili.polymer.app.search.v1.Share::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.Share::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.Video.Companion),
                        jsonName = "video",
                        value = bilibili.polymer.app.search.v1.Share::video
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareButtonItem(
    val type: Int = 0,
    val buttonMetas: List<bilibili.polymer.app.search.v1.ButtonMeta> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ShareButtonItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ShareButtonItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ShareButtonItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ShareButtonItem by lazy { bilibili.polymer.app.search.v1.ShareButtonItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ShareButtonItem = bilibili.polymer.app.search.v1.ShareButtonItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ShareButtonItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ShareButtonItem",
            messageClass = bilibili.polymer.app.search.v1.ShareButtonItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.ShareButtonItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_metas",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.ButtonMeta>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ButtonMeta.Companion)),
                        jsonName = "buttonMetas",
                        value = bilibili.polymer.app.search.v1.ShareButtonItem::buttonMetas
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SharePlane(
    val title: String = "",
    val shareSubtitle: String = "",
    val desc: String = "",
    val cover: String = "",
    val aid: Long = 0L,
    val bvid: String = "",
    val shareTo: bilibili.polymer.app.search.v1.ShareTo? = null,
    val author: String = "",
    val authorId: Long = 0L,
    val shortLink: String = "",
    val playNumber: String = "",
    val roomId: Long = 0L,
    val epId: Int = 0,
    val areaName: String = "",
    val authorFace: String = "",
    val seasonId: Int = 0,
    val shareFrom: String = "",
    val seasonTitle: String = "",
    val from: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SharePlane = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SharePlane> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SharePlane> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SharePlane by lazy { bilibili.polymer.app.search.v1.SharePlane() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SharePlane = bilibili.polymer.app.search.v1.SharePlane.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SharePlane> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SharePlane",
            messageClass = bilibili.polymer.app.search.v1.SharePlane::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.SharePlane::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.polymer.app.search.v1.SharePlane::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.polymer.app.search.v1.SharePlane::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.SharePlane::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.SharePlane::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.polymer.app.search.v1.SharePlane::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_to",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.ShareTo.Companion),
                        jsonName = "shareTo",
                        value = bilibili.polymer.app.search.v1.SharePlane::shareTo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.polymer.app.search.v1.SharePlane::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "authorId",
                        value = bilibili.polymer.app.search.v1.SharePlane::authorId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.polymer.app.search.v1.SharePlane::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_number",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playNumber",
                        value = bilibili.polymer.app.search.v1.SharePlane::playNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.polymer.app.search.v1.SharePlane::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "epId",
                        value = bilibili.polymer.app.search.v1.SharePlane::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "area_name",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "areaName",
                        value = bilibili.polymer.app.search.v1.SharePlane::areaName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_face",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "authorFace",
                        value = bilibili.polymer.app.search.v1.SharePlane::authorFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonId",
                        value = bilibili.polymer.app.search.v1.SharePlane::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_from",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareFrom",
                        value = bilibili.polymer.app.search.v1.SharePlane::shareFrom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_title",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "seasonTitle",
                        value = bilibili.polymer.app.search.v1.SharePlane::seasonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.polymer.app.search.v1.SharePlane::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareTo(
    val dynamic: Boolean = false,
    val im: Boolean = false,
    val copy: Boolean = false,
    val more: Boolean = false,
    val wechat: Boolean = false,
    val weibo: Boolean = false,
    val wechatMonment: Boolean = false,
    val qq: Boolean = false,
    val qzone: Boolean = false,
    val facebook: Boolean = false,
    val line: Boolean = false,
    val messenger: Boolean = false,
    val whatsApp: Boolean = false,
    val twitter: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ShareTo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ShareTo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ShareTo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ShareTo by lazy { bilibili.polymer.app.search.v1.ShareTo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ShareTo = bilibili.polymer.app.search.v1.ShareTo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ShareTo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ShareTo",
            messageClass = bilibili.polymer.app.search.v1.ShareTo::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dynamic",
                        value = bilibili.polymer.app.search.v1.ShareTo::dynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "im",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "im",
                        value = bilibili.polymer.app.search.v1.ShareTo::im
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "copy",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "copy",
                        value = bilibili.polymer.app.search.v1.ShareTo::copy
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "more",
                        value = bilibili.polymer.app.search.v1.ShareTo::more
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "wechat",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "wechat",
                        value = bilibili.polymer.app.search.v1.ShareTo::wechat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weibo",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "weibo",
                        value = bilibili.polymer.app.search.v1.ShareTo::weibo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "wechat_monment",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "wechatMonment",
                        value = bilibili.polymer.app.search.v1.ShareTo::wechatMonment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qq",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "qq",
                        value = bilibili.polymer.app.search.v1.ShareTo::qq
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qzone",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "qzone",
                        value = bilibili.polymer.app.search.v1.ShareTo::qzone
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "facebook",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "facebook",
                        value = bilibili.polymer.app.search.v1.ShareTo::facebook
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "line",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "line",
                        value = bilibili.polymer.app.search.v1.ShareTo::line
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "messenger",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "messenger",
                        value = bilibili.polymer.app.search.v1.ShareTo::messenger
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "whats_app",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "whatsApp",
                        value = bilibili.polymer.app.search.v1.ShareTo::whatsApp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "twitter",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "twitter",
                        value = bilibili.polymer.app.search.v1.ShareTo::twitter
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Space(
    val show: Int = 0,
    val textColor: String = "",
    val textColorNight: String = "",
    val text: String = "",
    val spaceUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Space = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Space> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Space> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Space by lazy { bilibili.polymer.app.search.v1.Space() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Space = bilibili.polymer.app.search.v1.Space.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Space> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Space",
            messageClass = bilibili.polymer.app.search.v1.Space::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "show",
                        value = bilibili.polymer.app.search.v1.Space::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.polymer.app.search.v1.Space::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.polymer.app.search.v1.Space::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.Space::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "space_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spaceUrl",
                        value = bilibili.polymer.app.search.v1.Space::spaceUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SportsMatchItem(
    val matchId: Long = 0L,
    val seasonId: Long = 0L,
    val matchName: String = "",
    val img: String = "",
    val beginTimeDesc: String = "",
    val matchStatusDesc: String = "",
    val subContent: String = "",
    val subExtraIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.SportsMatchItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SportsMatchItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.SportsMatchItem> {
        public val defaultInstance: bilibili.polymer.app.search.v1.SportsMatchItem by lazy { bilibili.polymer.app.search.v1.SportsMatchItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.SportsMatchItem = bilibili.polymer.app.search.v1.SportsMatchItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.SportsMatchItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.SportsMatchItem",
            messageClass = bilibili.polymer.app.search.v1.SportsMatchItem::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "matchId",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::matchId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "matchName",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::matchName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_time_desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "beginTimeDesc",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::beginTimeDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_status_desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "matchStatusDesc",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::matchStatusDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subContent",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::subContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_extra_icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subExtraIcon",
                        value = bilibili.polymer.app.search.v1.SportsMatchItem::subExtraIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Stat(
    val play: Int = 0,
    val like: Int = 0,
    val reply: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Stat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Stat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Stat> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Stat by lazy { bilibili.polymer.app.search.v1.Stat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Stat = bilibili.polymer.app.search.v1.Stat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Stat> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Stat",
            messageClass = bilibili.polymer.app.search.v1.Stat::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "play",
                        value = bilibili.polymer.app.search.v1.Stat::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.polymer.app.search.v1.Stat::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.polymer.app.search.v1.Stat::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TabInfo(
    val tabName: String = "",
    val tabUrl: String = "",
    val sort: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TabInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TabInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TabInfo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TabInfo by lazy { bilibili.polymer.app.search.v1.TabInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TabInfo = bilibili.polymer.app.search.v1.TabInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TabInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TabInfo",
            messageClass = bilibili.polymer.app.search.v1.TabInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tabName",
                        value = bilibili.polymer.app.search.v1.TabInfo::tabName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tabUrl",
                        value = bilibili.polymer.app.search.v1.TabInfo::tabUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sort",
                        value = bilibili.polymer.app.search.v1.TabInfo::sort
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextButton(
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TextButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TextButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TextButton> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TextButton by lazy { bilibili.polymer.app.search.v1.TextButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TextButton = bilibili.polymer.app.search.v1.TextButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TextButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TextButton",
            messageClass = bilibili.polymer.app.search.v1.TextButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.TextButton::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.TextButton::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextLabel(
    val text: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TextLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TextLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TextLabel> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TextLabel by lazy { bilibili.polymer.app.search.v1.TextLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TextLabel = bilibili.polymer.app.search.v1.TextLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TextLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TextLabel",
            messageClass = bilibili.polymer.app.search.v1.TextLabel::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.TextLabel::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.polymer.app.search.v1.TextLabel::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Texts(
    val bookingText: String = "",
    val unbookingText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Texts = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Texts> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Texts> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Texts by lazy { bilibili.polymer.app.search.v1.Texts() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Texts = bilibili.polymer.app.search.v1.Texts.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Texts> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Texts",
            messageClass = bilibili.polymer.app.search.v1.Texts::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "booking_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bookingText",
                        value = bilibili.polymer.app.search.v1.Texts::bookingText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unbooking_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "unbookingText",
                        value = bilibili.polymer.app.search.v1.Texts::unbookingText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePoint(
    val type: String = "",
    val icon: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ThreePoint = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePoint> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ThreePoint> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ThreePoint by lazy { bilibili.polymer.app.search.v1.ThreePoint() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ThreePoint = bilibili.polymer.app.search.v1.ThreePoint.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePoint> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ThreePoint",
            messageClass = bilibili.polymer.app.search.v1.ThreePoint::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.ThreePoint::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.ThreePoint::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.ThreePoint::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePoint2(
    val dislikeReasons: List<bilibili.polymer.app.search.v1.DislikeReason> = emptyList(),
    val feedbacks: List<bilibili.polymer.app.search.v1.DislikeReason> = emptyList(),
    val watchLater: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ThreePoint2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePoint2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ThreePoint2> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ThreePoint2 by lazy { bilibili.polymer.app.search.v1.ThreePoint2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ThreePoint2 = bilibili.polymer.app.search.v1.ThreePoint2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePoint2> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ThreePoint2",
            messageClass = bilibili.polymer.app.search.v1.ThreePoint2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_reasons",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DislikeReason.Companion)),
                        jsonName = "dislikeReasons",
                        value = bilibili.polymer.app.search.v1.ThreePoint2::dislikeReasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedbacks",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DislikeReason.Companion)),
                        jsonName = "feedbacks",
                        value = bilibili.polymer.app.search.v1.ThreePoint2::feedbacks
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_later",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "watchLater",
                        value = bilibili.polymer.app.search.v1.ThreePoint2::watchLater
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV2(
    val title: String = "",
    val subtitle: String = "",
    val reasons: List<bilibili.polymer.app.search.v1.DislikeReason> = emptyList(),
    val type: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ThreePointV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ThreePointV2> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ThreePointV2 by lazy { bilibili.polymer.app.search.v1.ThreePointV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ThreePointV2 = bilibili.polymer.app.search.v1.ThreePointV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ThreePointV2",
            messageClass = bilibili.polymer.app.search.v1.ThreePointV2::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.ThreePointV2::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.polymer.app.search.v1.ThreePointV2::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reasons",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DislikeReason.Companion)),
                        jsonName = "reasons",
                        value = bilibili.polymer.app.search.v1.ThreePointV2::reasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.ThreePointV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.ThreePointV2::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV3(
    val title: String = "",
    val selectedTitle: String = "",
    val subtitle: String = "",
    val reasons: List<bilibili.polymer.app.search.v1.DislikeReason> = emptyList(),
    val type: String = "",
    val id: Long = 0L,
    val selected: Int = 0,
    val icon: String = "",
    val selectedIcon: String = "",
    val url: String = "",
    val defaultId: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ThreePointV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ThreePointV3> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ThreePointV3 by lazy { bilibili.polymer.app.search.v1.ThreePointV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ThreePointV3 = bilibili.polymer.app.search.v1.ThreePointV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ThreePointV3",
            messageClass = bilibili.polymer.app.search.v1.ThreePointV3::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedTitle",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::selectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reasons",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.DislikeReason.Companion)),
                        jsonName = "reasons",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::reasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedIcon",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::selectedIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "defaultId",
                        value = bilibili.polymer.app.search.v1.ThreePointV3::defaultId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV4(
    val sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null,
    val watchLater: bilibili.polymer.app.search.v1.WatchLater? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.ThreePointV4 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV4> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.ThreePointV4> {
        public val defaultInstance: bilibili.polymer.app.search.v1.ThreePointV4 by lazy { bilibili.polymer.app.search.v1.ThreePointV4() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.ThreePointV4 = bilibili.polymer.app.search.v1.ThreePointV4.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.ThreePointV4> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.ThreePointV4",
            messageClass = bilibili.polymer.app.search.v1.ThreePointV4::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_plane",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.SharePlane.Companion),
                        jsonName = "sharePlane",
                        value = bilibili.polymer.app.search.v1.ThreePointV4::sharePlane
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_later",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.WatchLater.Companion),
                        jsonName = "watchLater",
                        value = bilibili.polymer.app.search.v1.ThreePointV4::watchLater
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopGameUI(
    val backgroundImage: String = "",
    val coverDefaultColor: String = "",
    val gaussianBlurValue: String = "",
    val maskColorValue: String = "",
    val maskOpacity: String = "",
    val moduleColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TopGameUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TopGameUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TopGameUI> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TopGameUI by lazy { bilibili.polymer.app.search.v1.TopGameUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TopGameUI = bilibili.polymer.app.search.v1.TopGameUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TopGameUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TopGameUI",
            messageClass = bilibili.polymer.app.search.v1.TopGameUI::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_image",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backgroundImage",
                        value = bilibili.polymer.app.search.v1.TopGameUI::backgroundImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_default_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverDefaultColor",
                        value = bilibili.polymer.app.search.v1.TopGameUI::coverDefaultColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gaussian_blur_value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "gaussianBlurValue",
                        value = bilibili.polymer.app.search.v1.TopGameUI::gaussianBlurValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_color_value",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskColorValue",
                        value = bilibili.polymer.app.search.v1.TopGameUI::maskColorValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_opacity",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskOpacity",
                        value = bilibili.polymer.app.search.v1.TopGameUI::maskOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleColor",
                        value = bilibili.polymer.app.search.v1.TopGameUI::moduleColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TrafficConfig(
    val title: String = "",
    val options: List<bilibili.polymer.app.search.v1.TrafficConfigOption> = emptyList(),
    val defaultOptionId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TrafficConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TrafficConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TrafficConfig> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TrafficConfig by lazy { bilibili.polymer.app.search.v1.TrafficConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TrafficConfig = bilibili.polymer.app.search.v1.TrafficConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TrafficConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TrafficConfig",
            messageClass = bilibili.polymer.app.search.v1.TrafficConfig::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.TrafficConfig::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "options",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.polymer.app.search.v1.TrafficConfigOption>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.TrafficConfigOption.Companion)),
                        jsonName = "options",
                        value = bilibili.polymer.app.search.v1.TrafficConfig::options
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_option_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "defaultOptionId",
                        value = bilibili.polymer.app.search.v1.TrafficConfig::defaultOptionId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TrafficConfigOption(
    val id: Int = 0,
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.TrafficConfigOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TrafficConfigOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.TrafficConfigOption> {
        public val defaultInstance: bilibili.polymer.app.search.v1.TrafficConfigOption by lazy { bilibili.polymer.app.search.v1.TrafficConfigOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.TrafficConfigOption = bilibili.polymer.app.search.v1.TrafficConfigOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.TrafficConfigOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.TrafficConfigOption",
            messageClass = bilibili.polymer.app.search.v1.TrafficConfigOption::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.polymer.app.search.v1.TrafficConfigOption::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.TrafficConfigOption::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpArgs(
    val upId: Long = 0L,
    val upName: String = "",
    val upFace: String = "",
    val selected: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.UpArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.UpArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.UpArgs> {
        public val defaultInstance: bilibili.polymer.app.search.v1.UpArgs by lazy { bilibili.polymer.app.search.v1.UpArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.UpArgs = bilibili.polymer.app.search.v1.UpArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.UpArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.UpArgs",
            messageClass = bilibili.polymer.app.search.v1.UpArgs::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.polymer.app.search.v1.UpArgs::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upName",
                        value = bilibili.polymer.app.search.v1.UpArgs::upName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upFace",
                        value = bilibili.polymer.app.search.v1.UpArgs::upFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.polymer.app.search.v1.UpArgs::selected
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Upper(
    val mid: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val ptimeText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Upper = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Upper> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Upper> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Upper by lazy { bilibili.polymer.app.search.v1.Upper() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Upper = bilibili.polymer.app.search.v1.Upper.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Upper> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Upper",
            messageClass = bilibili.polymer.app.search.v1.Upper::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.search.v1.Upper::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.Upper::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.polymer.app.search.v1.Upper::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ptime_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ptimeText",
                        value = bilibili.polymer.app.search.v1.Upper::ptimeText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Video(
    val bvid: String = "",
    val cid: Long = 0L,
    val shareSubtitle: String = "",
    val isHotLabel: Boolean = false,
    val page: Int = 0,
    val pageCount: Int = 0,
    val shortLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.Video = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Video> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.Video> {
        public val defaultInstance: bilibili.polymer.app.search.v1.Video by lazy { bilibili.polymer.app.search.v1.Video() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.Video = bilibili.polymer.app.search.v1.Video.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.Video> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.Video",
            messageClass = bilibili.polymer.app.search.v1.Video::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.polymer.app.search.v1.Video::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.polymer.app.search.v1.Video::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.polymer.app.search.v1.Video::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_hot_label",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isHotLabel",
                        value = bilibili.polymer.app.search.v1.Video::isHotLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.polymer.app.search.v1.Video::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_count",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageCount",
                        value = bilibili.polymer.app.search.v1.Video::pageCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.polymer.app.search.v1.Video::shortLink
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
    val dueDate: Long = 0L,
    val vipPayType: Int = 0,
    val themeType: Int = 0,
    val label: bilibili.polymer.app.search.v1.VipLabel? = null,
    val avatarSubscript: Int = 0,
    val nicknameColor: String = "",
    val role: Long = 0L,
    val avatarSubscriptUrl: String = "",
    val tvVipStatus: Int = 0,
    val tvVipPayType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.VipInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.VipInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.VipInfo> {
        public val defaultInstance: bilibili.polymer.app.search.v1.VipInfo by lazy { bilibili.polymer.app.search.v1.VipInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.VipInfo = bilibili.polymer.app.search.v1.VipInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.VipInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.VipInfo",
            messageClass = bilibili.polymer.app.search.v1.VipInfo::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.polymer.app.search.v1.VipInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.polymer.app.search.v1.VipInfo::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_date",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dueDate",
                        value = bilibili.polymer.app.search.v1.VipInfo::dueDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_pay_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipPayType",
                        value = bilibili.polymer.app.search.v1.VipInfo::vipPayType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.polymer.app.search.v1.VipInfo::themeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.search.v1.VipLabel.Companion),
                        jsonName = "label",
                        value = bilibili.polymer.app.search.v1.VipInfo::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar_subscript",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "avatarSubscript",
                        value = bilibili.polymer.app.search.v1.VipInfo::avatarSubscript
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nickname_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nicknameColor",
                        value = bilibili.polymer.app.search.v1.VipInfo::nicknameColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "role",
                        value = bilibili.polymer.app.search.v1.VipInfo::role
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar_subscript_url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatarSubscriptUrl",
                        value = bilibili.polymer.app.search.v1.VipInfo::avatarSubscriptUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tv_vip_status",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tvVipStatus",
                        value = bilibili.polymer.app.search.v1.VipInfo::tvVipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tv_vip_pay_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tvVipPayType",
                        value = bilibili.polymer.app.search.v1.VipInfo::tvVipPayType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VipLabel(
    val path: String = "",
    val text: String = "",
    val labelTheme: String = "",
    val textColor: String = "",
    val bgStyle: Int = 0,
    val bgColor: String = "",
    val borderColor: String = "",
    val useImgLabel: Boolean = false,
    val imgLabelUriHans: String = "",
    val imgLabelUriHant: String = "",
    val imgLabelUriHansStatic: String = "",
    val imgLabelUriHantStatic: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.VipLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.VipLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.VipLabel> {
        public val defaultInstance: bilibili.polymer.app.search.v1.VipLabel by lazy { bilibili.polymer.app.search.v1.VipLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.VipLabel = bilibili.polymer.app.search.v1.VipLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.VipLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.VipLabel",
            messageClass = bilibili.polymer.app.search.v1.VipLabel::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "path",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "path",
                        value = bilibili.polymer.app.search.v1.VipLabel::path
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.polymer.app.search.v1.VipLabel::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_theme",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTheme",
                        value = bilibili.polymer.app.search.v1.VipLabel::labelTheme
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.polymer.app.search.v1.VipLabel::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.polymer.app.search.v1.VipLabel::bgStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.polymer.app.search.v1.VipLabel::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.polymer.app.search.v1.VipLabel::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "use_img_label",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "useImgLabel",
                        value = bilibili.polymer.app.search.v1.VipLabel::useImgLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_label_uri_hans",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgLabelUriHans",
                        value = bilibili.polymer.app.search.v1.VipLabel::imgLabelUriHans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_label_uri_hant",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgLabelUriHant",
                        value = bilibili.polymer.app.search.v1.VipLabel::imgLabelUriHant
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_label_uri_hans_static",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgLabelUriHansStatic",
                        value = bilibili.polymer.app.search.v1.VipLabel::imgLabelUriHansStatic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_label_uri_hant_static",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgLabelUriHantStatic",
                        value = bilibili.polymer.app.search.v1.VipLabel::imgLabelUriHantStatic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WatchButton(
    val title: String = "",
    val link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.WatchButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.WatchButton> {
        public val defaultInstance: bilibili.polymer.app.search.v1.WatchButton by lazy { bilibili.polymer.app.search.v1.WatchButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.WatchButton = bilibili.polymer.app.search.v1.WatchButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.WatchButton",
            messageClass = bilibili.polymer.app.search.v1.WatchButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.polymer.app.search.v1.WatchButton::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.polymer.app.search.v1.WatchButton::link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WatchedShow(
    val switch: Boolean = false,
    val num: Long = 0L,
    val textSmall: String = "",
    val textLarge: String = "",
    val icon: String = "",
    val iconLocation: String = "",
    val iconWeb: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.WatchedShow = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchedShow> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.WatchedShow> {
        public val defaultInstance: bilibili.polymer.app.search.v1.WatchedShow by lazy { bilibili.polymer.app.search.v1.WatchedShow() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.WatchedShow = bilibili.polymer.app.search.v1.WatchedShow.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchedShow> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.WatchedShow",
            messageClass = bilibili.polymer.app.search.v1.WatchedShow::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "switch",
                        value = bilibili.polymer.app.search.v1.WatchedShow::switch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "num",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "num",
                        value = bilibili.polymer.app.search.v1.WatchedShow::num
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_small",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textSmall",
                        value = bilibili.polymer.app.search.v1.WatchedShow::textSmall
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_large",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textLarge",
                        value = bilibili.polymer.app.search.v1.WatchedShow::textLarge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.polymer.app.search.v1.WatchedShow::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_location",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconLocation",
                        value = bilibili.polymer.app.search.v1.WatchedShow::iconLocation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_web",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconWeb",
                        value = bilibili.polymer.app.search.v1.WatchedShow::iconWeb
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WatchLater(
    val aid: Long = 0L,
    val bvid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.search.v1.WatchLater = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchLater> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.search.v1.WatchLater> {
        public val defaultInstance: bilibili.polymer.app.search.v1.WatchLater by lazy { bilibili.polymer.app.search.v1.WatchLater() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.search.v1.WatchLater = bilibili.polymer.app.search.v1.WatchLater.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.search.v1.WatchLater> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.search.v1.WatchLater",
            messageClass = bilibili.polymer.app.search.v1.WatchLater::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.polymer.app.search.v1.WatchLater::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.polymer.app.search.v1.WatchLater::bvid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArgs")
public fun Args?.orDefault(): bilibili.polymer.app.search.v1.Args = this ?: Args.defaultInstance

private fun Args.protoMergeImpl(plus: pbandk.Message?): Args = (plus as? Args)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Args.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Args {
    var online = 0
    var rname = ""
    var roomId = 0L
    var tname = ""
    var upId = 0L
    var upName = ""
    var rid = 0L
    var tid = 0L
    var aid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> online = _fieldValue as Int
            2 -> rname = _fieldValue as String
            3 -> roomId = _fieldValue as Long
            4 -> tname = _fieldValue as String
            5 -> upId = _fieldValue as Long
            6 -> upName = _fieldValue as String
            7 -> rid = _fieldValue as Long
            8 -> tid = _fieldValue as Long
            9 -> aid = _fieldValue as Long
        }
    }

    return Args(online, rname, roomId, tname,
        upId, upName, rid, tid,
        aid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAvatar")
public fun Avatar?.orDefault(): bilibili.polymer.app.search.v1.Avatar = this ?: Avatar.defaultInstance

private fun Avatar.protoMergeImpl(plus: pbandk.Message?): Avatar = (plus as? Avatar)?.let {
    it.copy(
        nftFaceIcon = nftFaceIcon?.plus(plus.nftFaceIcon) ?: plus.nftFaceIcon,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Avatar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Avatar {
    var cover = ""
    var event = ""
    var eventV2 = ""
    var text = ""
    var upId = 0L
    var uri = ""
    var faceNftNew = 0
    var nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> event = _fieldValue as String
            3 -> eventV2 = _fieldValue as String
            4 -> text = _fieldValue as String
            5 -> upId = _fieldValue as Long
            6 -> uri = _fieldValue as String
            7 -> faceNftNew = _fieldValue as Int
            8 -> nftFaceIcon = _fieldValue as bilibili.polymer.app.search.v1.NftFaceIcon
        }
    }

    return Avatar(cover, event, eventV2, text,
        upId, uri, faceNftNew, nftFaceIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAvItem")
public fun AvItem?.orDefault(): bilibili.polymer.app.search.v1.AvItem = this ?: AvItem.defaultInstance

private fun AvItem.protoMergeImpl(plus: pbandk.Message?): AvItem = (plus as? AvItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AvItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AvItem {
    var title = ""
    var cover = ""
    var uri = ""
    var ctimeLabel = ""
    var duration = ""
    var play = 0
    var danmaku = 0L
    var ctime = 0
    var goto = ""
    var param = ""
    var position = 0
    var ctimeLabelV2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> ctimeLabel = _fieldValue as String
            5 -> duration = _fieldValue as String
            6 -> play = _fieldValue as Int
            7 -> danmaku = _fieldValue as Long
            8 -> ctime = _fieldValue as Int
            9 -> goto = _fieldValue as String
            10 -> param = _fieldValue as String
            11 -> position = _fieldValue as Int
            12 -> ctimeLabelV2 = _fieldValue as String
        }
    }

    return AvItem(title, cover, uri, ctimeLabel,
        duration, play, danmaku, ctime,
        goto, param, position, ctimeLabelV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBackground")
public fun Background?.orDefault(): bilibili.polymer.app.search.v1.Background = this ?: Background.defaultInstance

private fun Background.protoMergeImpl(plus: pbandk.Message?): Background = (plus as? Background)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Background.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Background {
    var show = 0
    var bgPicUrl = ""
    var fgPicUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> show = _fieldValue as Int
            2 -> bgPicUrl = _fieldValue as String
            3 -> fgPicUrl = _fieldValue as String
        }
    }

    return Background(show, bgPicUrl, fgPicUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBadge")
public fun Badge?.orDefault(): bilibili.polymer.app.search.v1.Badge = this ?: Badge.defaultInstance

private fun Badge.protoMergeImpl(plus: pbandk.Message?): Badge = (plus as? Badge)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Badge.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Badge {
    var text = ""
    var bgCover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> bgCover = _fieldValue as String
        }
    }

    return Badge(text, bgCover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBadge2")
public fun Badge2?.orDefault(): bilibili.polymer.app.search.v1.Badge2 = this ?: Badge2.defaultInstance

private fun Badge2.protoMergeImpl(plus: pbandk.Message?): Badge2 = (plus as? Badge2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Badge2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Badge2 {
    var bgCover = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bgCover = _fieldValue as String
            2 -> text = _fieldValue as String
        }
    }

    return Badge2(bgCover, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBottomButton")
public fun BottomButton?.orDefault(): bilibili.polymer.app.search.v1.BottomButton = this ?: BottomButton.defaultInstance

private fun BottomButton.protoMergeImpl(plus: pbandk.Message?): BottomButton = (plus as? BottomButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BottomButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BottomButton {
    var desc = ""
    var link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> desc = _fieldValue as String
            2 -> link = _fieldValue as String
        }
    }

    return BottomButton(desc, link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBrandADAccount")
public fun BrandADAccount?.orDefault(): bilibili.polymer.app.search.v1.BrandADAccount = this ?: BrandADAccount.defaultInstance

private fun BrandADAccount.protoMergeImpl(plus: pbandk.Message?): BrandADAccount = (plus as? BrandADAccount)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BrandADAccount.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BrandADAccount {
    var param = ""
    var goto = ""
    var mid = 0L
    var name = ""
    var face = ""
    var sign = ""
    var relation: bilibili.polymer.app.search.v1.Relation? = null
    var roomid = 0L
    var liveStatus = 0L
    var liveLink = ""
    var officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null
    var vip: bilibili.polymer.app.search.v1.VipInfo? = null
    var uri = ""
    var faceNftNew = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> param = _fieldValue as String
            2 -> goto = _fieldValue as String
            3 -> mid = _fieldValue as Long
            4 -> name = _fieldValue as String
            5 -> face = _fieldValue as String
            6 -> sign = _fieldValue as String
            7 -> relation = _fieldValue as bilibili.polymer.app.search.v1.Relation
            8 -> roomid = _fieldValue as Long
            9 -> liveStatus = _fieldValue as Long
            10 -> liveLink = _fieldValue as String
            11 -> officialVerify = _fieldValue as bilibili.polymer.app.search.v1.OfficialVerify
            12 -> vip = _fieldValue as bilibili.polymer.app.search.v1.VipInfo
            13 -> uri = _fieldValue as String
            14 -> faceNftNew = _fieldValue as Int
        }
    }

    return BrandADAccount(param, goto, mid, name,
        face, sign, relation, roomid,
        liveStatus, liveLink, officialVerify, vip,
        uri, faceNftNew, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBrandADArc")
public fun BrandADArc?.orDefault(): bilibili.polymer.app.search.v1.BrandADArc = this ?: BrandADArc.defaultInstance

private fun BrandADArc.protoMergeImpl(plus: pbandk.Message?): BrandADArc = (plus as? BrandADArc)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BrandADArc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BrandADArc {
    var param = ""
    var goto = ""
    var aid = 0L
    var play = 0L
    var reply = 0L
    var duration = ""
    var author = ""
    var title = ""
    var uri = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> param = _fieldValue as String
            2 -> goto = _fieldValue as String
            3 -> aid = _fieldValue as Long
            4 -> play = _fieldValue as Long
            5 -> reply = _fieldValue as Long
            6 -> duration = _fieldValue as String
            7 -> author = _fieldValue as String
            8 -> title = _fieldValue as String
            9 -> uri = _fieldValue as String
            10 -> cover = _fieldValue as String
        }
    }

    return BrandADArc(param, goto, aid, play,
        reply, duration, author, title,
        uri, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.polymer.app.search.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var text = ""
    var param = ""
    var uri = ""
    var event = ""
    var selected = 0
    var type = 0
    var eventV2 = ""
    var relation: bilibili.polymer.app.search.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> event = _fieldValue as String
            5 -> selected = _fieldValue as Int
            6 -> type = _fieldValue as Int
            7 -> eventV2 = _fieldValue as String
            8 -> relation = _fieldValue as bilibili.polymer.app.search.v1.Relation
        }
    }

    return Button(text, param, uri, event,
        selected, type, eventV2, relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButtonMeta")
public fun ButtonMeta?.orDefault(): bilibili.polymer.app.search.v1.ButtonMeta = this ?: ButtonMeta.defaultInstance

private fun ButtonMeta.protoMergeImpl(plus: pbandk.Message?): ButtonMeta = (plus as? ButtonMeta)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ButtonMeta.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ButtonMeta {
    var icon = ""
    var text = ""
    var buttonStatus = ""
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> buttonStatus = _fieldValue as String
            4 -> toast = _fieldValue as String
        }
    }

    return ButtonMeta(icon, text, buttonStatus, toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardBusinessBadge")
public fun CardBusinessBadge?.orDefault(): bilibili.polymer.app.search.v1.CardBusinessBadge = this ?: CardBusinessBadge.defaultInstance

private fun CardBusinessBadge.protoMergeImpl(plus: pbandk.Message?): CardBusinessBadge = (plus as? CardBusinessBadge)?.let {
    it.copy(
        gotoIcon = gotoIcon?.plus(plus.gotoIcon) ?: plus.gotoIcon,
        badgeStyle = badgeStyle?.plus(plus.badgeStyle) ?: plus.badgeStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardBusinessBadge.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardBusinessBadge {
    var gotoIcon: bilibili.polymer.app.search.v1.GotoIcon? = null
    var badgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> gotoIcon = _fieldValue as bilibili.polymer.app.search.v1.GotoIcon
            2 -> badgeStyle = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
        }
    }

    return CardBusinessBadge(gotoIcon, badgeStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChannelLabel")
public fun ChannelLabel?.orDefault(): bilibili.polymer.app.search.v1.ChannelLabel = this ?: ChannelLabel.defaultInstance

private fun ChannelLabel.protoMergeImpl(plus: pbandk.Message?): ChannelLabel = (plus as? ChannelLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ChannelLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ChannelLabel {
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return ChannelLabel(text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChannelMixedItem")
public fun ChannelMixedItem?.orDefault(): bilibili.polymer.app.search.v1.ChannelMixedItem = this ?: ChannelMixedItem.defaultInstance

private fun ChannelMixedItem.protoMergeImpl(plus: pbandk.Message?): ChannelMixedItem = (plus as? ChannelMixedItem)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ChannelMixedItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ChannelMixedItem {
    var id = 0L
    var coverLeftIcon1 = 0
    var coverLeftText1 = ""
    var cover = ""
    var goto = ""
    var param = ""
    var uri = ""
    var title = ""
    var badge: bilibili.polymer.app.search.v1.Badge2? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> coverLeftIcon1 = _fieldValue as Int
            3 -> coverLeftText1 = _fieldValue as String
            4 -> cover = _fieldValue as String
            5 -> goto = _fieldValue as String
            6 -> param = _fieldValue as String
            7 -> uri = _fieldValue as String
            8 -> title = _fieldValue as String
            9 -> badge = _fieldValue as bilibili.polymer.app.search.v1.Badge2
        }
    }

    return ChannelMixedItem(id, coverLeftIcon1, coverLeftText1, cover,
        goto, param, uri, title,
        badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCheckMore")
public fun CheckMore?.orDefault(): bilibili.polymer.app.search.v1.CheckMore = this ?: CheckMore.defaultInstance

private fun CheckMore.protoMergeImpl(plus: pbandk.Message?): CheckMore = (plus as? CheckMore)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CheckMore.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CheckMore {
    var content = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return CheckMore(content, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCloudGameParams")
public fun CloudGameParams?.orDefault(): bilibili.polymer.app.search.v1.CloudGameParams = this ?: CloudGameParams.defaultInstance

private fun CloudGameParams.protoMergeImpl(plus: pbandk.Message?): CloudGameParams = (plus as? CloudGameParams)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CloudGameParams.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CloudGameParams {
    var sourceFrom = 0L
    var scene = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sourceFrom = _fieldValue as Long
            2 -> scene = _fieldValue as String
        }
    }

    return CloudGameParams(sourceFrom, scene, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDetailsRelationItem")
public fun DetailsRelationItem?.orDefault(): bilibili.polymer.app.search.v1.DetailsRelationItem = this ?: DetailsRelationItem.defaultInstance

private fun DetailsRelationItem.protoMergeImpl(plus: pbandk.Message?): DetailsRelationItem = (plus as? DetailsRelationItem)?.let {
    it.copy(
        coverBadgeStyle = coverBadgeStyle?.plus(plus.coverBadgeStyle) ?: plus.coverBadgeStyle,
        coverBadgeStyleV2 = coverBadgeStyleV2?.plus(plus.coverBadgeStyleV2) ?: plus.coverBadgeStyleV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DetailsRelationItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DetailsRelationItem {
    var title = ""
    var cover = ""
    var coverLeftText = ""
    var coverBadgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null
    var modulePos = ""
    var goto = ""
    var param = ""
    var uri = ""
    var position = 0
    var coverLeftTextV2 = ""
    var coverBadgeStyleV2: bilibili.polymer.app.search.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> coverLeftText = _fieldValue as String
            4 -> coverBadgeStyle = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
            5 -> modulePos = _fieldValue as String
            6 -> goto = _fieldValue as String
            7 -> param = _fieldValue as String
            8 -> uri = _fieldValue as String
            9 -> position = _fieldValue as Int
            10 -> coverLeftTextV2 = _fieldValue as String
            11 -> coverBadgeStyleV2 = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
        }
    }

    return DetailsRelationItem(title, cover, coverLeftText, coverBadgeStyle,
        modulePos, goto, param, uri,
        position, coverLeftTextV2, coverBadgeStyleV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDislikeReason")
public fun DislikeReason?.orDefault(): bilibili.polymer.app.search.v1.DislikeReason = this ?: DislikeReason.defaultInstance

private fun DislikeReason.protoMergeImpl(plus: pbandk.Message?): DislikeReason = (plus as? DislikeReason)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DislikeReason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DislikeReason {
    var id = 0
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> name = _fieldValue as String
        }
    }

    return DislikeReason(id, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDisplayOption")
public fun DisplayOption?.orDefault(): bilibili.polymer.app.search.v1.DisplayOption = this ?: DisplayOption.defaultInstance

private fun DisplayOption.protoMergeImpl(plus: pbandk.Message?): DisplayOption = (plus as? DisplayOption)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DisplayOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DisplayOption {
    var videoTitleRow = 0
    var searchPageVisualOpti = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> videoTitleRow = _fieldValue as Int
            2 -> searchPageVisualOpti = _fieldValue as Int
        }
    }

    return DisplayOption(videoTitleRow, searchPageVisualOpti, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDyTopic")
public fun DyTopic?.orDefault(): bilibili.polymer.app.search.v1.DyTopic = this ?: DyTopic.defaultInstance

private fun DyTopic.protoMergeImpl(plus: pbandk.Message?): DyTopic = (plus as? DyTopic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DyTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DyTopic {
    var title = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return DyTopic(title, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEasterEgg")
public fun EasterEgg?.orDefault(): bilibili.polymer.app.search.v1.EasterEgg = this ?: EasterEgg.defaultInstance

private fun EasterEgg.protoMergeImpl(plus: pbandk.Message?): EasterEgg = (plus as? EasterEgg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EasterEgg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EasterEgg {
    var id = 0
    var showCount = 0
    var type = 0
    var url = ""
    var closeCount = 0
    var maskTransparency = 0
    var maskColor = ""
    var picType = 0
    var showTime = 0
    var sourceUrl = ""
    var sourceMd5 = ""
    var sourceSize = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> showCount = _fieldValue as Int
            3 -> type = _fieldValue as Int
            4 -> url = _fieldValue as String
            5 -> closeCount = _fieldValue as Int
            6 -> maskTransparency = _fieldValue as Int
            7 -> maskColor = _fieldValue as String
            8 -> picType = _fieldValue as Int
            9 -> showTime = _fieldValue as Int
            10 -> sourceUrl = _fieldValue as String
            11 -> sourceMd5 = _fieldValue as String
            12 -> sourceSize = _fieldValue as Int
        }
    }

    return EasterEgg(id, showCount, type, url,
        closeCount, maskTransparency, maskColor, picType,
        showTime, sourceUrl, sourceMd5, sourceSize, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisode")
public fun Episode?.orDefault(): bilibili.polymer.app.search.v1.Episode = this ?: Episode.defaultInstance

private fun Episode.protoMergeImpl(plus: pbandk.Message?): Episode = (plus as? Episode)?.let {
    it.copy(
        badges = badges + plus.badges,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Episode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Episode {
    var uri = ""
    var param = ""
    var index = ""
    var badges: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var position = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uri = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> index = _fieldValue as String
            4 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            5 -> position = _fieldValue as Int
        }
    }

    return Episode(uri, param, index, pbandk.ListWithSize.Builder.fixed(badges),
        position, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisodeNew")
public fun EpisodeNew?.orDefault(): bilibili.polymer.app.search.v1.EpisodeNew = this ?: EpisodeNew.defaultInstance

private fun EpisodeNew.protoMergeImpl(plus: pbandk.Message?): EpisodeNew = (plus as? EpisodeNew)?.let {
    it.copy(
        badges = badges + plus.badges,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpisodeNew.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpisodeNew {
    var title = ""
    var uri = ""
    var param = ""
    var isNew = 0
    var badges: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var type = 0
    var position = 0
    var cover = ""
    var label = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> param = _fieldValue as String
            4 -> isNew = _fieldValue as Int
            5 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            6 -> type = _fieldValue as Int
            7 -> position = _fieldValue as Int
            8 -> cover = _fieldValue as String
            9 -> label = _fieldValue as String
        }
    }

    return EpisodeNew(title, uri, param, isNew,
        pbandk.ListWithSize.Builder.fixed(badges), type, position, cover,
        label, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtraLink")
public fun ExtraLink?.orDefault(): bilibili.polymer.app.search.v1.ExtraLink = this ?: ExtraLink.defaultInstance

private fun ExtraLink.protoMergeImpl(plus: pbandk.Message?): ExtraLink = (plus as? ExtraLink)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtraLink.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtraLink {
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return ExtraLink(text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFollowButton")
public fun FollowButton?.orDefault(): bilibili.polymer.app.search.v1.FollowButton = this ?: FollowButton.defaultInstance

private fun FollowButton.protoMergeImpl(plus: pbandk.Message?): FollowButton = (plus as? FollowButton)?.let {
    it.copy(
        texts = texts + plus.texts,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FollowButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FollowButton {
    var icon = ""
    var texts: pbandk.MessageMap.Builder<String, String>? = null
    var statusReport = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> texts = (texts ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            3 -> statusReport = _fieldValue as String
        }
    }

    return FollowButton(icon, pbandk.MessageMap.Builder.fixed(texts), statusReport, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFollowButtonTextsEntry")
public fun FollowButton.TextsEntry?.orDefault(): bilibili.polymer.app.search.v1.FollowButton.TextsEntry = this ?: FollowButton.TextsEntry.defaultInstance

private fun FollowButton.TextsEntry.protoMergeImpl(plus: pbandk.Message?): FollowButton.TextsEntry = (plus as? FollowButton.TextsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FollowButton.TextsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FollowButton.TextsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return FollowButton.TextsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFullTextResult")
public fun FullTextResult?.orDefault(): bilibili.polymer.app.search.v1.FullTextResult = this ?: FullTextResult.defaultInstance

private fun FullTextResult.protoMergeImpl(plus: pbandk.Message?): FullTextResult = (plus as? FullTextResult)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FullTextResult.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FullTextResult {
    var type = 0
    var showText = ""
    var jumpStartProgress = 0L
    var jumpUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> showText = _fieldValue as String
            3 -> jumpStartProgress = _fieldValue as Long
            4 -> jumpUri = _fieldValue as String
        }
    }

    return FullTextResult(type, showText, jumpStartProgress, jumpUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGotoIcon")
public fun GotoIcon?.orDefault(): bilibili.polymer.app.search.v1.GotoIcon = this ?: GotoIcon.defaultInstance

private fun GotoIcon.protoMergeImpl(plus: pbandk.Message?): GotoIcon = (plus as? GotoIcon)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GotoIcon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GotoIcon {
    var iconUrl = ""
    var iconNightUrl = ""
    var iconWidth = 0
    var iconHeight = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconUrl = _fieldValue as String
            2 -> iconNightUrl = _fieldValue as String
            3 -> iconWidth = _fieldValue as Int
            4 -> iconHeight = _fieldValue as Int
        }
    }

    return GotoIcon(iconUrl, iconNightUrl, iconWidth, iconHeight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInlineProgressBar")
public fun InlineProgressBar?.orDefault(): bilibili.polymer.app.search.v1.InlineProgressBar = this ?: InlineProgressBar.defaultInstance

private fun InlineProgressBar.protoMergeImpl(plus: pbandk.Message?): InlineProgressBar = (plus as? InlineProgressBar)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun InlineProgressBar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): InlineProgressBar {
    var iconDrag = ""
    var iconDragHash = ""
    var iconStop = ""
    var iconStopHash = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconDrag = _fieldValue as String
            2 -> iconDragHash = _fieldValue as String
            3 -> iconStop = _fieldValue as String
            4 -> iconStopHash = _fieldValue as String
        }
    }

    return InlineProgressBar(iconDrag, iconDragHash, iconStop, iconStopHash, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInlineThreePointPanel")
public fun InlineThreePointPanel?.orDefault(): bilibili.polymer.app.search.v1.InlineThreePointPanel = this ?: InlineThreePointPanel.defaultInstance

private fun InlineThreePointPanel.protoMergeImpl(plus: pbandk.Message?): InlineThreePointPanel = (plus as? InlineThreePointPanel)?.let {
    it.copy(
        functionalButtons = functionalButtons + plus.functionalButtons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun InlineThreePointPanel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): InlineThreePointPanel {
    var panelType = 0
    var shareId = ""
    var shareOrigin = ""
    var functionalButtons: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ShareButtonItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> panelType = _fieldValue as Int
            2 -> shareId = _fieldValue as String
            3 -> shareOrigin = _fieldValue as String
            4 -> functionalButtons = (functionalButtons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ShareButtonItem> }
        }
    }

    return InlineThreePointPanel(panelType, shareId, shareOrigin, pbandk.ListWithSize.Builder.fixed(functionalButtons), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForItem")
public fun Item?.orDefault(): bilibili.polymer.app.search.v1.Item = this ?: Item.defaultInstance

private fun Item.protoMergeImpl(plus: pbandk.Message?): Item = (plus as? Item)?.let {
    it.copy(
        cardItem = when {
            cardItem is Item.CardItem.Special && plus.cardItem is Item.CardItem.Special ->
                Item.CardItem.Special(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Article && plus.cardItem is Item.CardItem.Article ->
                Item.CardItem.Article(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Banner && plus.cardItem is Item.CardItem.Banner ->
                Item.CardItem.Banner(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Live && plus.cardItem is Item.CardItem.Live ->
                Item.CardItem.Live(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Game && plus.cardItem is Item.CardItem.Game ->
                Item.CardItem.Game(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Purchase && plus.cardItem is Item.CardItem.Purchase ->
                Item.CardItem.Purchase(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.RecommendWord && plus.cardItem is Item.CardItem.RecommendWord ->
                Item.CardItem.RecommendWord(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Dynamic && plus.cardItem is Item.CardItem.Dynamic ->
                Item.CardItem.Dynamic(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.SuggestKeyword && plus.cardItem is Item.CardItem.SuggestKeyword ->
                Item.CardItem.SuggestKeyword(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.SpecialGuide && plus.cardItem is Item.CardItem.SpecialGuide ->
                Item.CardItem.SpecialGuide(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Comic && plus.cardItem is Item.CardItem.Comic ->
                Item.CardItem.Comic(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.ChannelNew && plus.cardItem is Item.CardItem.ChannelNew ->
                Item.CardItem.ChannelNew(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.OgvCard && plus.cardItem is Item.CardItem.OgvCard ->
                Item.CardItem.OgvCard(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.BangumiRelates && plus.cardItem is Item.CardItem.BangumiRelates ->
                Item.CardItem.BangumiRelates(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.FindMore && plus.cardItem is Item.CardItem.FindMore ->
                Item.CardItem.FindMore(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Esport && plus.cardItem is Item.CardItem.Esport ->
                Item.CardItem.Esport(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.AuthorNew && plus.cardItem is Item.CardItem.AuthorNew ->
                Item.CardItem.AuthorNew(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Tips && plus.cardItem is Item.CardItem.Tips ->
                Item.CardItem.Tips(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Cm && plus.cardItem is Item.CardItem.Cm ->
                Item.CardItem.Cm(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.PediaCard && plus.cardItem is Item.CardItem.PediaCard ->
                Item.CardItem.PediaCard(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.UgcInline && plus.cardItem is Item.CardItem.UgcInline ->
                Item.CardItem.UgcInline(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.LiveInline && plus.cardItem is Item.CardItem.LiveInline ->
                Item.CardItem.LiveInline(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.TopGame && plus.cardItem is Item.CardItem.TopGame ->
                Item.CardItem.TopGame(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Sports && plus.cardItem is Item.CardItem.Sports ->
                Item.CardItem.Sports(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.PediaCardInline && plus.cardItem is Item.CardItem.PediaCardInline ->
                Item.CardItem.PediaCardInline(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.RecommendTips && plus.cardItem is Item.CardItem.RecommendTips ->
                Item.CardItem.RecommendTips(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.CollectionCard && plus.cardItem is Item.CardItem.CollectionCard ->
                Item.CardItem.CollectionCard(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.OgvChannel && plus.cardItem is Item.CardItem.OgvChannel ->
                Item.CardItem.OgvChannel(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.OgvInline && plus.cardItem is Item.CardItem.OgvInline ->
                Item.CardItem.OgvInline(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Author && plus.cardItem is Item.CardItem.Author ->
                Item.CardItem.Author(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Av && plus.cardItem is Item.CardItem.Av ->
                Item.CardItem.Av(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.Bangumi && plus.cardItem is Item.CardItem.Bangumi ->
                Item.CardItem.Bangumi(cardItem.value + plus.cardItem.value)
            cardItem is Item.CardItem.EsportsInline && plus.cardItem is Item.CardItem.EsportsInline ->
                Item.CardItem.EsportsInline(cardItem.value + plus.cardItem.value)
            else ->
                plus.cardItem ?: cardItem
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Item {
    var uri = ""
    var param = ""
    var goto = ""
    var linktype = ""
    var position = 0
    var trackid = ""
    var cardItem: Item.CardItem<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uri = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> goto = _fieldValue as String
            4 -> linktype = _fieldValue as String
            5 -> position = _fieldValue as Int
            6 -> trackid = _fieldValue as String
            7 -> cardItem = Item.CardItem.Special(_fieldValue as bilibili.polymer.app.search.v1.SearchSpecialCard)
            8 -> cardItem = Item.CardItem.Article(_fieldValue as bilibili.polymer.app.search.v1.SearchArticleCard)
            9 -> cardItem = Item.CardItem.Banner(_fieldValue as bilibili.polymer.app.search.v1.SearchBannerCard)
            10 -> cardItem = Item.CardItem.Live(_fieldValue as bilibili.polymer.app.search.v1.SearchLiveCard)
            11 -> cardItem = Item.CardItem.Game(_fieldValue as bilibili.polymer.app.search.v1.SearchGameCard)
            12 -> cardItem = Item.CardItem.Purchase(_fieldValue as bilibili.polymer.app.search.v1.SearchPurchaseCard)
            13 -> cardItem = Item.CardItem.RecommendWord(_fieldValue as bilibili.polymer.app.search.v1.SearchRecommendWordCard)
            14 -> cardItem = Item.CardItem.Dynamic(_fieldValue as bilibili.polymer.app.search.v1.SearchDynamicCard)
            15 -> cardItem = Item.CardItem.SuggestKeyword(_fieldValue as bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard)
            16 -> cardItem = Item.CardItem.SpecialGuide(_fieldValue as bilibili.polymer.app.search.v1.SearchSpecialGuideCard)
            17 -> cardItem = Item.CardItem.Comic(_fieldValue as bilibili.polymer.app.search.v1.SearchComicCard)
            18 -> cardItem = Item.CardItem.ChannelNew(_fieldValue as bilibili.polymer.app.search.v1.SearchNewChannelCard)
            19 -> cardItem = Item.CardItem.OgvCard(_fieldValue as bilibili.polymer.app.search.v1.SearchOgvCard)
            20 -> cardItem = Item.CardItem.BangumiRelates(_fieldValue as bilibili.polymer.app.search.v1.SearchOgvRelationCard)
            21 -> cardItem = Item.CardItem.FindMore(_fieldValue as bilibili.polymer.app.search.v1.SearchOgvRecommendCard)
            22 -> cardItem = Item.CardItem.Esport(_fieldValue as bilibili.polymer.app.search.v1.SearchSportCard)
            23 -> cardItem = Item.CardItem.AuthorNew(_fieldValue as bilibili.polymer.app.search.v1.SearchAuthorNewCard)
            24 -> cardItem = Item.CardItem.Tips(_fieldValue as bilibili.polymer.app.search.v1.SearchTipsCard)
            25 -> cardItem = Item.CardItem.Cm(_fieldValue as bilibili.polymer.app.search.v1.SearchAdCard)
            26 -> cardItem = Item.CardItem.PediaCard(_fieldValue as bilibili.polymer.app.search.v1.SearchPediaCard)
            27 -> cardItem = Item.CardItem.UgcInline(_fieldValue as bilibili.polymer.app.search.v1.SearchUgcInlineCard)
            28 -> cardItem = Item.CardItem.LiveInline(_fieldValue as bilibili.polymer.app.search.v1.SearchLiveInlineCard)
            29 -> cardItem = Item.CardItem.TopGame(_fieldValue as bilibili.polymer.app.search.v1.SearchTopGameCard)
            30 -> cardItem = Item.CardItem.Sports(_fieldValue as bilibili.polymer.app.search.v1.SearchOlympicGameCard)
            31 -> cardItem = Item.CardItem.PediaCardInline(_fieldValue as bilibili.polymer.app.search.v1.SearchOlympicWikiCard)
            32 -> cardItem = Item.CardItem.RecommendTips(_fieldValue as bilibili.polymer.app.search.v1.SearchRecommendTipCard)
            33 -> cardItem = Item.CardItem.CollectionCard(_fieldValue as bilibili.polymer.app.search.v1.SearchCollectionCard)
            34 -> cardItem = Item.CardItem.OgvChannel(_fieldValue as bilibili.polymer.app.search.v1.SearchOgvChannelCard)
            35 -> cardItem = Item.CardItem.OgvInline(_fieldValue as bilibili.polymer.app.search.v1.SearchOgvInlineCard)
            36 -> cardItem = Item.CardItem.Author(_fieldValue as bilibili.polymer.app.search.v1.SearchUpperCard)
            37 -> cardItem = Item.CardItem.Av(_fieldValue as bilibili.polymer.app.search.v1.SearchVideoCard)
            38 -> cardItem = Item.CardItem.Bangumi(_fieldValue as bilibili.polymer.app.search.v1.SearchBangumiCard)
            39 -> cardItem = Item.CardItem.EsportsInline(_fieldValue as bilibili.polymer.app.search.v1.SearchSportInlineCard)
        }
    }

    return Item(uri, param, goto, linktype,
        position, trackid, cardItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeResource")
public fun LikeResource?.orDefault(): bilibili.polymer.app.search.v1.LikeResource = this ?: LikeResource.defaultInstance

private fun LikeResource.protoMergeImpl(plus: pbandk.Message?): LikeResource = (plus as? LikeResource)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeResource {
    var url = ""
    var contentHash = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> contentHash = _fieldValue as String
        }
    }

    return LikeResource(url, contentHash, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveBadgeResource")
public fun LiveBadgeResource?.orDefault(): bilibili.polymer.app.search.v1.LiveBadgeResource = this ?: LiveBadgeResource.defaultInstance

private fun LiveBadgeResource.protoMergeImpl(plus: pbandk.Message?): LiveBadgeResource = (plus as? LiveBadgeResource)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveBadgeResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveBadgeResource {
    var text = ""
    var animationUrl = ""
    var animationUrlHash = ""
    var backgroundColorLight = ""
    var backgroundColorNight = ""
    var alphaLight = 0L
    var alphaNight = 0L
    var fontColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> animationUrl = _fieldValue as String
            3 -> animationUrlHash = _fieldValue as String
            4 -> backgroundColorLight = _fieldValue as String
            5 -> backgroundColorNight = _fieldValue as String
            6 -> alphaLight = _fieldValue as Long
            7 -> alphaNight = _fieldValue as Long
            8 -> fontColor = _fieldValue as String
        }
    }

    return LiveBadgeResource(text, animationUrl, animationUrlHash, backgroundColorLight,
        backgroundColorNight, alphaLight, alphaNight, fontColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMask")
public fun Mask?.orDefault(): bilibili.polymer.app.search.v1.Mask = this ?: Mask.defaultInstance

private fun Mask.protoMergeImpl(plus: pbandk.Message?): Mask = (plus as? Mask)?.let {
    it.copy(
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Mask.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Mask {
    var avatar: bilibili.polymer.app.search.v1.Avatar? = null
    var button: bilibili.polymer.app.search.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> avatar = _fieldValue as bilibili.polymer.app.search.v1.Avatar
            2 -> button = _fieldValue as bilibili.polymer.app.search.v1.Button
        }
    }

    return Mask(avatar, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMatchInfoObj")
public fun MatchInfoObj?.orDefault(): bilibili.polymer.app.search.v1.MatchInfoObj = this ?: MatchInfoObj.defaultInstance

private fun MatchInfoObj.protoMergeImpl(plus: pbandk.Message?): MatchInfoObj = (plus as? MatchInfoObj)?.let {
    it.copy(
        team1 = team1?.plus(plus.team1) ?: plus.team1,
        team2 = team2?.plus(plus.team2) ?: plus.team2,
        matchLabel = matchLabel?.plus(plus.matchLabel) ?: plus.matchLabel,
        matchTime = matchTime?.plus(plus.matchTime) ?: plus.matchTime,
        matchButton = matchButton?.plus(plus.matchButton) ?: plus.matchButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MatchInfoObj.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MatchInfoObj {
    var id = 0L
    var status = 0
    var matchStage = ""
    var team1: bilibili.polymer.app.search.v1.MatchTeam? = null
    var team2: bilibili.polymer.app.search.v1.MatchTeam? = null
    var matchLabel: bilibili.polymer.app.search.v1.MatchItem? = null
    var matchTime: bilibili.polymer.app.search.v1.MatchItem? = null
    var matchButton: bilibili.polymer.app.search.v1.MatchItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> status = _fieldValue as Int
            3 -> matchStage = _fieldValue as String
            4 -> team1 = _fieldValue as bilibili.polymer.app.search.v1.MatchTeam
            5 -> team2 = _fieldValue as bilibili.polymer.app.search.v1.MatchTeam
            6 -> matchLabel = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            7 -> matchTime = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            8 -> matchButton = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
        }
    }

    return MatchInfoObj(id, status, matchStage, team1,
        team2, matchLabel, matchTime, matchButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMatchItem")
public fun MatchItem?.orDefault(): bilibili.polymer.app.search.v1.MatchItem = this ?: MatchItem.defaultInstance

private fun MatchItem.protoMergeImpl(plus: pbandk.Message?): MatchItem = (plus as? MatchItem)?.let {
    it.copy(
        texts = texts?.plus(plus.texts) ?: plus.texts,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MatchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MatchItem {
    var state = 0
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var uri = ""
    var liveLink = ""
    var texts: bilibili.polymer.app.search.v1.Texts? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> state = _fieldValue as Int
            2 -> text = _fieldValue as String
            3 -> textColor = _fieldValue as String
            4 -> textColorNight = _fieldValue as String
            5 -> uri = _fieldValue as String
            6 -> liveLink = _fieldValue as String
            7 -> texts = _fieldValue as bilibili.polymer.app.search.v1.Texts
        }
    }

    return MatchItem(state, text, textColor, textColorNight,
        uri, liveLink, texts, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMatchTeam")
public fun MatchTeam?.orDefault(): bilibili.polymer.app.search.v1.MatchTeam = this ?: MatchTeam.defaultInstance

private fun MatchTeam.protoMergeImpl(plus: pbandk.Message?): MatchTeam = (plus as? MatchTeam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MatchTeam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MatchTeam {
    var id = 0L
    var title = ""
    var cover = ""
    var score = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> score = _fieldValue as Int
        }
    }

    return MatchTeam(id, title, cover, score, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNav")
public fun Nav?.orDefault(): bilibili.polymer.app.search.v1.Nav = this ?: Nav.defaultInstance

private fun Nav.protoMergeImpl(plus: pbandk.Message?): Nav = (plus as? Nav)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Nav.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Nav {
    var name = ""
    var total = 0
    var pages = 0
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> total = _fieldValue as Int
            3 -> pages = _fieldValue as Int
            4 -> type = _fieldValue as Int
        }
    }

    return Nav(name, total, pages, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNavigation")
public fun Navigation?.orDefault(): bilibili.polymer.app.search.v1.Navigation = this ?: Navigation.defaultInstance

private fun Navigation.protoMergeImpl(plus: pbandk.Message?): Navigation = (plus as? Navigation)?.let {
    it.copy(
        children = children + plus.children,
        inlineChildren = inlineChildren + plus.inlineChildren,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Navigation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Navigation {
    var id = 0L
    var children: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Navigation>? = null
    var inlineChildren: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Navigation>? = null
    var title = ""
    var uri = ""
    var button: bilibili.polymer.app.search.v1.NavigationButton? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> children = (children ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Navigation> }
            3 -> inlineChildren = (inlineChildren ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Navigation> }
            4 -> title = _fieldValue as String
            5 -> uri = _fieldValue as String
            6 -> button = _fieldValue as bilibili.polymer.app.search.v1.NavigationButton
        }
    }

    return Navigation(id, pbandk.ListWithSize.Builder.fixed(children), pbandk.ListWithSize.Builder.fixed(inlineChildren), title,
        uri, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNavigationButton")
public fun NavigationButton?.orDefault(): bilibili.polymer.app.search.v1.NavigationButton = this ?: NavigationButton.defaultInstance

private fun NavigationButton.protoMergeImpl(plus: pbandk.Message?): NavigationButton = (plus as? NavigationButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NavigationButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NavigationButton {
    var type = 0L
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Long
            2 -> text = _fieldValue as String
            3 -> uri = _fieldValue as String
        }
    }

    return NavigationButton(type, text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNftFaceIcon")
public fun NftFaceIcon?.orDefault(): bilibili.polymer.app.search.v1.NftFaceIcon = this ?: NftFaceIcon.defaultInstance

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
@pbandk.JsName("orDefaultForNotice")
public fun Notice?.orDefault(): bilibili.polymer.app.search.v1.Notice = this ?: Notice.defaultInstance

private fun Notice.protoMergeImpl(plus: pbandk.Message?): Notice = (plus as? Notice)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Notice.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Notice {
    var mid = 0L
    var noticeId = 0L
    var content = ""
    var url = ""
    var noticeType = 0L
    var icon = ""
    var iconNight = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> noticeId = _fieldValue as Long
            3 -> content = _fieldValue as String
            4 -> url = _fieldValue as String
            5 -> noticeType = _fieldValue as Long
            6 -> icon = _fieldValue as String
            7 -> iconNight = _fieldValue as String
            8 -> textColor = _fieldValue as String
            9 -> textColorNight = _fieldValue as String
            10 -> bgColor = _fieldValue as String
            11 -> bgColorNight = _fieldValue as String
        }
    }

    return Notice(mid, noticeId, content, url,
        noticeType, icon, iconNight, textColor,
        textColorNight, bgColor, bgColorNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.polymer.app.search.v1.OfficialVerify = this ?: OfficialVerify.defaultInstance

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
@pbandk.JsName("orDefaultForOgvCardUI")
public fun OgvCardUI?.orDefault(): bilibili.polymer.app.search.v1.OgvCardUI = this ?: OgvCardUI.defaultInstance

private fun OgvCardUI.protoMergeImpl(plus: pbandk.Message?): OgvCardUI = (plus as? OgvCardUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OgvCardUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OgvCardUI {
    var backgroundImage = ""
    var gaussianBlurValue = ""
    var moduleColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundImage = _fieldValue as String
            2 -> gaussianBlurValue = _fieldValue as String
            3 -> moduleColor = _fieldValue as String
        }
    }

    return OgvCardUI(backgroundImage, gaussianBlurValue, moduleColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOgvClipInfo")
public fun OgvClipInfo?.orDefault(): bilibili.polymer.app.search.v1.OgvClipInfo = this ?: OgvClipInfo.defaultInstance

private fun OgvClipInfo.protoMergeImpl(plus: pbandk.Message?): OgvClipInfo = (plus as? OgvClipInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OgvClipInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OgvClipInfo {
    var playStartTime = 0L
    var playEndTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playStartTime = _fieldValue as Long
            2 -> playEndTime = _fieldValue as Long
        }
    }

    return OgvClipInfo(playStartTime, playEndTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOgvRecommendWord")
public fun OgvRecommendWord?.orDefault(): bilibili.polymer.app.search.v1.OgvRecommendWord = this ?: OgvRecommendWord.defaultInstance

private fun OgvRecommendWord.protoMergeImpl(plus: pbandk.Message?): OgvRecommendWord = (plus as? OgvRecommendWord)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OgvRecommendWord.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OgvRecommendWord {
    var title = ""
    var goto = ""
    var param = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> goto = _fieldValue as String
            3 -> param = _fieldValue as String
            4 -> uri = _fieldValue as String
        }
    }

    return OgvRecommendWord(title, goto, param, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPediaCover")
public fun PediaCover?.orDefault(): bilibili.polymer.app.search.v1.PediaCover = this ?: PediaCover.defaultInstance

private fun PediaCover.protoMergeImpl(plus: pbandk.Message?): PediaCover = (plus as? PediaCover)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PediaCover.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PediaCover {
    var coverType = 0L
    var coverSunUrl = ""
    var coverNightUrl = ""
    var coverWidth = 0
    var coverHeight = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> coverType = _fieldValue as Long
            2 -> coverSunUrl = _fieldValue as String
            3 -> coverNightUrl = _fieldValue as String
            4 -> coverWidth = _fieldValue as Int
            5 -> coverHeight = _fieldValue as Int
        }
    }

    return PediaCover(coverType, coverSunUrl, coverNightUrl, coverWidth,
        coverHeight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerArgs")
public fun PlayerArgs?.orDefault(): bilibili.polymer.app.search.v1.PlayerArgs = this ?: PlayerArgs.defaultInstance

private fun PlayerArgs.protoMergeImpl(plus: pbandk.Message?): PlayerArgs = (plus as? PlayerArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerArgs {
    var isLive = 0
    var aid = 0L
    var cid = 0L
    var subType = 0
    var roomId = 0L
    var epId = 0L
    var isPreview = 0
    var type = ""
    var duration = 0
    var seasonId = 0L
    var reportRequiredPlayDuration = 0
    var reportRequiredTime = 0
    var manualPlay = 0
    var hidePlayButton = false
    var contentMode = 0
    var reportHistory = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isLive = _fieldValue as Int
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> subType = _fieldValue as Int
            5 -> roomId = _fieldValue as Long
            7 -> epId = _fieldValue as Long
            8 -> isPreview = _fieldValue as Int
            9 -> type = _fieldValue as String
            10 -> duration = _fieldValue as Int
            11 -> seasonId = _fieldValue as Long
            12 -> reportRequiredPlayDuration = _fieldValue as Int
            13 -> reportRequiredTime = _fieldValue as Int
            14 -> manualPlay = _fieldValue as Int
            15 -> hidePlayButton = _fieldValue as Boolean
            16 -> contentMode = _fieldValue as Int
            17 -> reportHistory = _fieldValue as Int
        }
    }

    return PlayerArgs(isLive, aid, cid, subType,
        roomId, epId, isPreview, type,
        duration, seasonId, reportRequiredPlayDuration, reportRequiredTime,
        manualPlay, hidePlayButton, contentMode, reportHistory, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerWidget")
public fun PlayerWidget?.orDefault(): bilibili.polymer.app.search.v1.PlayerWidget = this ?: PlayerWidget.defaultInstance

private fun PlayerWidget.protoMergeImpl(plus: pbandk.Message?): PlayerWidget = (plus as? PlayerWidget)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerWidget.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerWidget {
    var title = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
        }
    }

    return PlayerWidget(title, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRankInfo")
public fun RankInfo?.orDefault(): bilibili.polymer.app.search.v1.RankInfo = this ?: RankInfo.defaultInstance

private fun RankInfo.protoMergeImpl(plus: pbandk.Message?): RankInfo = (plus as? RankInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RankInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RankInfo {
    var searchNightIconUrl = ""
    var searchDayIconUrl = ""
    var searchBkgNightColor = ""
    var searchBkgDayColor = ""
    var searchFontNightColor = ""
    var searchFontDayColor = ""
    var rankContent = ""
    var rankLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> searchNightIconUrl = _fieldValue as String
            2 -> searchDayIconUrl = _fieldValue as String
            3 -> searchBkgNightColor = _fieldValue as String
            4 -> searchBkgDayColor = _fieldValue as String
            5 -> searchFontNightColor = _fieldValue as String
            6 -> searchFontDayColor = _fieldValue as String
            7 -> rankContent = _fieldValue as String
            8 -> rankLink = _fieldValue as String
        }
    }

    return RankInfo(searchNightIconUrl, searchDayIconUrl, searchBkgNightColor, searchBkgDayColor,
        searchFontNightColor, searchFontDayColor, rankContent, rankLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRcmdReason")
public fun RcmdReason?.orDefault(): bilibili.polymer.app.search.v1.RcmdReason = this ?: RcmdReason.defaultInstance

private fun RcmdReason.protoMergeImpl(plus: pbandk.Message?): RcmdReason = (plus as? RcmdReason)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RcmdReason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RcmdReason {
    var content = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
        }
    }

    return RcmdReason(content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReasonStyle")
public fun ReasonStyle?.orDefault(): bilibili.polymer.app.search.v1.ReasonStyle = this ?: ReasonStyle.defaultInstance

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

@pbandk.Export
@pbandk.JsName("orDefaultForRecommendWord")
public fun RecommendWord?.orDefault(): bilibili.polymer.app.search.v1.RecommendWord = this ?: RecommendWord.defaultInstance

private fun RecommendWord.protoMergeImpl(plus: pbandk.Message?): RecommendWord = (plus as? RecommendWord)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RecommendWord.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RecommendWord {
    var param = ""
    var type = ""
    var title = ""
    var fromSource = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> param = _fieldValue as String
            2 -> type = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> fromSource = _fieldValue as String
        }
    }

    return RecommendWord(param, type, title, fromSource, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.polymer.app.search.v1.Relation = this ?: Relation.defaultInstance

private fun Relation.protoMergeImpl(plus: pbandk.Message?): Relation = (plus as? Relation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relation {
    var status = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Int
        }
    }

    return Relation(status, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRightTopLiveBadge")
public fun RightTopLiveBadge?.orDefault(): bilibili.polymer.app.search.v1.RightTopLiveBadge = this ?: RightTopLiveBadge.defaultInstance

private fun RightTopLiveBadge.protoMergeImpl(plus: pbandk.Message?): RightTopLiveBadge = (plus as? RightTopLiveBadge)?.let {
    it.copy(
        inLive = inLive?.plus(plus.inLive) ?: plus.inLive,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RightTopLiveBadge.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RightTopLiveBadge {
    var liveStatus = 0
    var inLive: bilibili.polymer.app.search.v1.LiveBadgeResource? = null
    var liveStatsDesc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> liveStatus = _fieldValue as Int
            2 -> inLive = _fieldValue as bilibili.polymer.app.search.v1.LiveBadgeResource
            3 -> liveStatsDesc = _fieldValue as String
        }
    }

    return RightTopLiveBadge(liveStatus, inLive, liveStatsDesc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchAdCard")
public fun SearchAdCard?.orDefault(): bilibili.polymer.app.search.v1.SearchAdCard = this ?: SearchAdCard.defaultInstance

private fun SearchAdCard.protoMergeImpl(plus: pbandk.Message?): SearchAdCard = (plus as? SearchAdCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchAdCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchAdCard {
    var jsonStr = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> jsonStr = _fieldValue as String
        }
    }

    return SearchAdCard(jsonStr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchAllRequest")
public fun SearchAllRequest?.orDefault(): bilibili.polymer.app.search.v1.SearchAllRequest = this ?: SearchAllRequest.defaultInstance

private fun SearchAllRequest.protoMergeImpl(plus: pbandk.Message?): SearchAllRequest = (plus as? SearchAllRequest)?.let {
    it.copy(
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchAllRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchAllRequest {
    var keyword = ""
    var order = 0
    var tidList = ""
    var durationList = ""
    var extraWord = ""
    var fromSource = ""
    var isOrgQuery = 0
    var localTime = 0
    var adExtra = ""
    var pagination: bilibili.pagination.Pagination? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var timeType = ""
    var timeFrom = 0L
    var timeTo = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> order = _fieldValue as Int
            3 -> tidList = _fieldValue as String
            4 -> durationList = _fieldValue as String
            5 -> extraWord = _fieldValue as String
            6 -> fromSource = _fieldValue as String
            7 -> isOrgQuery = _fieldValue as Int
            8 -> localTime = _fieldValue as Int
            9 -> adExtra = _fieldValue as String
            10 -> pagination = _fieldValue as bilibili.pagination.Pagination
            11 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            16 -> timeType = _fieldValue as String
            17 -> timeFrom = _fieldValue as Long
            18 -> timeTo = _fieldValue as Long
        }
    }

    return SearchAllRequest(keyword, order, tidList, durationList,
        extraWord, fromSource, isOrgQuery, localTime,
        adExtra, pagination, playerArgs, timeType,
        timeFrom, timeTo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchAllResponse")
public fun SearchAllResponse?.orDefault(): bilibili.polymer.app.search.v1.SearchAllResponse = this ?: SearchAllResponse.defaultInstance

private fun SearchAllResponse.protoMergeImpl(plus: pbandk.Message?): SearchAllResponse = (plus as? SearchAllResponse)?.let {
    it.copy(
        nav = nav + plus.nav,
        item = item + plus.item,
        easterEgg = easterEgg?.plus(plus.easterEgg) ?: plus.easterEgg,
        extraWordList = extraWordList + plus.extraWordList,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        appDisplayOption = appDisplayOption?.plus(plus.appDisplayOption) ?: plus.appDisplayOption,
        annotation = annotation + plus.annotation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchAllResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchAllResponse {
    var keyword = ""
    var trackid = ""
    var nav: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Nav>? = null
    var item: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Item>? = null
    var easterEgg: bilibili.polymer.app.search.v1.EasterEgg? = null
    var expStr = ""
    var extraWordList: pbandk.ListWithSize.Builder<String>? = null
    var orgExtraWord = ""
    var selectBarType = 0L
    var newSearchExpNum = 0L
    var pagination: bilibili.pagination.PaginationReply? = null
    var appDisplayOption: bilibili.polymer.app.search.v1.DisplayOption? = null
    var annotation: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> trackid = _fieldValue as String
            3 -> nav = (nav ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Nav> }
            4 -> item = (item ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Item> }
            5 -> easterEgg = _fieldValue as bilibili.polymer.app.search.v1.EasterEgg
            6 -> expStr = _fieldValue as String
            7 -> extraWordList = (extraWordList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            8 -> orgExtraWord = _fieldValue as String
            9 -> selectBarType = _fieldValue as Long
            10 -> newSearchExpNum = _fieldValue as Long
            11 -> pagination = _fieldValue as bilibili.pagination.PaginationReply
            12 -> appDisplayOption = _fieldValue as bilibili.polymer.app.search.v1.DisplayOption
            13 -> annotation = (annotation ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return SearchAllResponse(keyword, trackid, pbandk.ListWithSize.Builder.fixed(nav), pbandk.ListWithSize.Builder.fixed(item),
        easterEgg, expStr, pbandk.ListWithSize.Builder.fixed(extraWordList), orgExtraWord,
        selectBarType, newSearchExpNum, pagination, appDisplayOption,
        pbandk.MessageMap.Builder.fixed(annotation), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchAllResponseAnnotationEntry")
public fun SearchAllResponse.AnnotationEntry?.orDefault(): bilibili.polymer.app.search.v1.SearchAllResponse.AnnotationEntry = this ?: SearchAllResponse.AnnotationEntry.defaultInstance

private fun SearchAllResponse.AnnotationEntry.protoMergeImpl(plus: pbandk.Message?): SearchAllResponse.AnnotationEntry = (plus as? SearchAllResponse.AnnotationEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchAllResponse.AnnotationEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchAllResponse.AnnotationEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return SearchAllResponse.AnnotationEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchArticleCard")
public fun SearchArticleCard?.orDefault(): bilibili.polymer.app.search.v1.SearchArticleCard = this ?: SearchArticleCard.defaultInstance

private fun SearchArticleCard.protoMergeImpl(plus: pbandk.Message?): SearchArticleCard = (plus as? SearchArticleCard)?.let {
    it.copy(
        imageUrls = imageUrls + plus.imageUrls,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchArticleCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchArticleCard {
    var title = ""
    var cover = ""
    var play = 0
    var like = 0
    var reply = 0
    var imageUrls: pbandk.ListWithSize.Builder<String>? = null
    var author = ""
    var templateId = 0
    var id = 0L
    var mid = 0L
    var name = ""
    var desc = ""
    var view = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> play = _fieldValue as Int
            4 -> like = _fieldValue as Int
            5 -> reply = _fieldValue as Int
            6 -> imageUrls = (imageUrls ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            7 -> author = _fieldValue as String
            8 -> templateId = _fieldValue as Int
            9 -> id = _fieldValue as Long
            10 -> mid = _fieldValue as Long
            11 -> name = _fieldValue as String
            12 -> desc = _fieldValue as String
            13 -> view = _fieldValue as Int
        }
    }

    return SearchArticleCard(title, cover, play, like,
        reply, pbandk.ListWithSize.Builder.fixed(imageUrls), author, templateId,
        id, mid, name, desc,
        view, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchAuthorNewCard")
public fun SearchAuthorNewCard?.orDefault(): bilibili.polymer.app.search.v1.SearchAuthorNewCard = this ?: SearchAuthorNewCard.defaultInstance

private fun SearchAuthorNewCard.protoMergeImpl(plus: pbandk.Message?): SearchAuthorNewCard = (plus as? SearchAuthorNewCard)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        nftFaceIcon = nftFaceIcon?.plus(plus.nftFaceIcon) ?: plus.nftFaceIcon,
        background = background?.plus(plus.background) ?: plus.background,
        space = space?.plus(plus.space) ?: plus.space,
        avItems = avItems + plus.avItems,
        notice = notice?.plus(plus.notice) ?: plus.notice,
        sharePlane = sharePlane?.plus(plus.sharePlane) ?: plus.sharePlane,
        inlineLive = inlineLive?.plus(plus.inlineLive) ?: plus.inlineLive,
        threePoint = threePoint + plus.threePoint,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchAuthorNewCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchAuthorNewCard {
    var title = ""
    var cover = ""
    var liveFace = 0
    var liveUri = ""
    var liveLink = ""
    var fans = 0
    var level = 0
    var sign = ""
    var isUp = false
    var archives = 0
    var mid = 0L
    var roomid = 0L
    var relation: bilibili.polymer.app.search.v1.Relation? = null
    var officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null
    var faceNftNew = 0
    var nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null
    var isSeniorMember = 0
    var background: bilibili.polymer.app.search.v1.Background? = null
    var avStyle = 0
    var space: bilibili.polymer.app.search.v1.Space? = null
    var avItems: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.AvItem>? = null
    var notice: bilibili.polymer.app.search.v1.Notice? = null
    var sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null
    var inlineType = ""
    var inlineLive: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var isInlineLive = 0
    var threePoint: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ThreePoint>? = null
    var liveStatus = 0
    var vip: bilibili.polymer.app.search.v1.VipInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> liveFace = _fieldValue as Int
            4 -> liveUri = _fieldValue as String
            5 -> liveLink = _fieldValue as String
            6 -> fans = _fieldValue as Int
            7 -> level = _fieldValue as Int
            8 -> sign = _fieldValue as String
            9 -> isUp = _fieldValue as Boolean
            10 -> archives = _fieldValue as Int
            11 -> mid = _fieldValue as Long
            12 -> roomid = _fieldValue as Long
            13 -> relation = _fieldValue as bilibili.polymer.app.search.v1.Relation
            14 -> officialVerify = _fieldValue as bilibili.polymer.app.search.v1.OfficialVerify
            15 -> faceNftNew = _fieldValue as Int
            16 -> nftFaceIcon = _fieldValue as bilibili.polymer.app.search.v1.NftFaceIcon
            17 -> isSeniorMember = _fieldValue as Int
            18 -> background = _fieldValue as bilibili.polymer.app.search.v1.Background
            19 -> avStyle = _fieldValue as Int
            20 -> space = _fieldValue as bilibili.polymer.app.search.v1.Space
            21 -> avItems = (avItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.AvItem> }
            22 -> notice = _fieldValue as bilibili.polymer.app.search.v1.Notice
            23 -> sharePlane = _fieldValue as bilibili.polymer.app.search.v1.SharePlane
            24 -> inlineType = _fieldValue as String
            25 -> inlineLive = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            26 -> isInlineLive = _fieldValue as Int
            27 -> threePoint = (threePoint ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ThreePoint> }
            28 -> liveStatus = _fieldValue as Int
            29 -> vip = _fieldValue as bilibili.polymer.app.search.v1.VipInfo
        }
    }

    return SearchAuthorNewCard(title, cover, liveFace, liveUri,
        liveLink, fans, level, sign,
        isUp, archives, mid, roomid,
        relation, officialVerify, faceNftNew, nftFaceIcon,
        isSeniorMember, background, avStyle, space,
        pbandk.ListWithSize.Builder.fixed(avItems), notice, sharePlane, inlineType,
        inlineLive, isInlineLive, pbandk.ListWithSize.Builder.fixed(threePoint), liveStatus,
        vip, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchBangumiCard")
public fun SearchBangumiCard?.orDefault(): bilibili.polymer.app.search.v1.SearchBangumiCard = this ?: SearchBangumiCard.defaultInstance

private fun SearchBangumiCard.protoMergeImpl(plus: pbandk.Message?): SearchBangumiCard = (plus as? SearchBangumiCard)?.let {
    it.copy(
        episodes = episodes + plus.episodes,
        badges = badges + plus.badges,
        episodesNew = episodesNew + plus.episodesNew,
        watchButton = watchButton?.plus(plus.watchButton) ?: plus.watchButton,
        checkMore = checkMore?.plus(plus.checkMore) ?: plus.checkMore,
        followButton = followButton?.plus(plus.followButton) ?: plus.followButton,
        styleLabel = styleLabel?.plus(plus.styleLabel) ?: plus.styleLabel,
        badgesV2 = badgesV2 + plus.badgesV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchBangumiCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchBangumiCard {
    var title = ""
    var cover = ""
    var mediaType = 0
    var playState = 0
    var area = ""
    var style = ""
    var styles = ""
    var cv = ""
    var rating = 0.0
    var vote = 0
    var target = ""
    var staff = ""
    var prompt = ""
    var ptime = 0L
    var seasonTypeName = ""
    var episodes: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Episode>? = null
    var isSelection = 0
    var isAtten = 0
    var label = ""
    var seasonId = 0L
    var outName = ""
    var outIcon = ""
    var outUrl = ""
    var badges: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var isOut = 0
    var episodesNew: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.EpisodeNew>? = null
    var watchButton: bilibili.polymer.app.search.v1.WatchButton? = null
    var selectionStyle = ""
    var checkMore: bilibili.polymer.app.search.v1.CheckMore? = null
    var followButton: bilibili.polymer.app.search.v1.FollowButton? = null
    var styleLabel: bilibili.polymer.app.search.v1.ReasonStyle? = null
    var badgesV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var stylesV2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> mediaType = _fieldValue as Int
            4 -> playState = _fieldValue as Int
            5 -> area = _fieldValue as String
            6 -> style = _fieldValue as String
            7 -> styles = _fieldValue as String
            8 -> cv = _fieldValue as String
            9 -> rating = _fieldValue as Double
            10 -> vote = _fieldValue as Int
            11 -> target = _fieldValue as String
            12 -> staff = _fieldValue as String
            13 -> prompt = _fieldValue as String
            14 -> ptime = _fieldValue as Long
            15 -> seasonTypeName = _fieldValue as String
            16 -> episodes = (episodes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Episode> }
            17 -> isSelection = _fieldValue as Int
            18 -> isAtten = _fieldValue as Int
            19 -> label = _fieldValue as String
            20 -> seasonId = _fieldValue as Long
            21 -> outName = _fieldValue as String
            22 -> outIcon = _fieldValue as String
            23 -> outUrl = _fieldValue as String
            24 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            25 -> isOut = _fieldValue as Int
            26 -> episodesNew = (episodesNew ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.EpisodeNew> }
            27 -> watchButton = _fieldValue as bilibili.polymer.app.search.v1.WatchButton
            28 -> selectionStyle = _fieldValue as String
            29 -> checkMore = _fieldValue as bilibili.polymer.app.search.v1.CheckMore
            30 -> followButton = _fieldValue as bilibili.polymer.app.search.v1.FollowButton
            31 -> styleLabel = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
            32 -> badgesV2 = (badgesV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            33 -> stylesV2 = _fieldValue as String
        }
    }

    return SearchBangumiCard(title, cover, mediaType, playState,
        area, style, styles, cv,
        rating, vote, target, staff,
        prompt, ptime, seasonTypeName, pbandk.ListWithSize.Builder.fixed(episodes),
        isSelection, isAtten, label, seasonId,
        outName, outIcon, outUrl, pbandk.ListWithSize.Builder.fixed(badges),
        isOut, pbandk.ListWithSize.Builder.fixed(episodesNew), watchButton, selectionStyle,
        checkMore, followButton, styleLabel, pbandk.ListWithSize.Builder.fixed(badgesV2),
        stylesV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchBannerCard")
public fun SearchBannerCard?.orDefault(): bilibili.polymer.app.search.v1.SearchBannerCard = this ?: SearchBannerCard.defaultInstance

private fun SearchBannerCard.protoMergeImpl(plus: pbandk.Message?): SearchBannerCard = (plus as? SearchBannerCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchBannerCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchBannerCard {
    var title = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
        }
    }

    return SearchBannerCard(title, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchByTypeRequest")
public fun SearchByTypeRequest?.orDefault(): bilibili.polymer.app.search.v1.SearchByTypeRequest = this ?: SearchByTypeRequest.defaultInstance

private fun SearchByTypeRequest.protoMergeImpl(plus: pbandk.Message?): SearchByTypeRequest = (plus as? SearchByTypeRequest)?.let {
    it.copy(
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchByTypeRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchByTypeRequest {
    var type = 0
    var keyword = ""
    var categorySort: bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort = bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort.fromValue(0)
    var categoryId = 0L
    var userType: bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType.fromValue(0)
    var userSort: bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort = bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort.fromValue(0)
    var pagination: bilibili.pagination.Pagination? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> keyword = _fieldValue as String
            3 -> categorySort = _fieldValue as bilibili.polymer.app.search.v1.SearchByTypeRequest.CategorySort
            4 -> categoryId = _fieldValue as Long
            5 -> userType = _fieldValue as bilibili.polymer.app.search.v1.SearchByTypeRequest.UserType
            6 -> userSort = _fieldValue as bilibili.polymer.app.search.v1.SearchByTypeRequest.UserSort
            7 -> pagination = _fieldValue as bilibili.pagination.Pagination
            8 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return SearchByTypeRequest(type, keyword, categorySort, categoryId,
        userType, userSort, pagination, playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchByTypeResponse")
public fun SearchByTypeResponse?.orDefault(): bilibili.polymer.app.search.v1.SearchByTypeResponse = this ?: SearchByTypeResponse.defaultInstance

private fun SearchByTypeResponse.protoMergeImpl(plus: pbandk.Message?): SearchByTypeResponse = (plus as? SearchByTypeResponse)?.let {
    it.copy(
        items = items + plus.items,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        annotation = annotation + plus.annotation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchByTypeResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchByTypeResponse {
    var trackid = ""
    var pages = 0
    var expStr = ""
    var keyword = ""
    var resultIsRecommend = 0
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Item>? = null
    var pagination: bilibili.pagination.PaginationReply? = null
    var annotation: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trackid = _fieldValue as String
            2 -> pages = _fieldValue as Int
            3 -> expStr = _fieldValue as String
            4 -> keyword = _fieldValue as String
            5 -> resultIsRecommend = _fieldValue as Int
            6 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Item> }
            7 -> pagination = _fieldValue as bilibili.pagination.PaginationReply
            8 -> annotation = (annotation ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return SearchByTypeResponse(trackid, pages, expStr, keyword,
        resultIsRecommend, pbandk.ListWithSize.Builder.fixed(items), pagination, pbandk.MessageMap.Builder.fixed(annotation), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchByTypeResponseAnnotationEntry")
public fun SearchByTypeResponse.AnnotationEntry?.orDefault(): bilibili.polymer.app.search.v1.SearchByTypeResponse.AnnotationEntry = this ?: SearchByTypeResponse.AnnotationEntry.defaultInstance

private fun SearchByTypeResponse.AnnotationEntry.protoMergeImpl(plus: pbandk.Message?): SearchByTypeResponse.AnnotationEntry = (plus as? SearchByTypeResponse.AnnotationEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchByTypeResponse.AnnotationEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchByTypeResponse.AnnotationEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return SearchByTypeResponse.AnnotationEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchCollectionCard")
public fun SearchCollectionCard?.orDefault(): bilibili.polymer.app.search.v1.SearchCollectionCard = this ?: SearchCollectionCard.defaultInstance

private fun SearchCollectionCard.protoMergeImpl(plus: pbandk.Message?): SearchCollectionCard = (plus as? SearchCollectionCard)?.let {
    it.copy(
        avItems = avItems + plus.avItems,
        bottomButton = bottomButton?.plus(plus.bottomButton) ?: plus.bottomButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchCollectionCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchCollectionCard {
    var title = ""
    var cover = ""
    var author = ""
    var avItems: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.AvItem>? = null
    var bottomButton: bilibili.polymer.app.search.v1.BottomButton? = null
    var collectionIcon = ""
    var showCardDesc1 = ""
    var showCardDesc2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> author = _fieldValue as String
            4 -> avItems = (avItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.AvItem> }
            5 -> bottomButton = _fieldValue as bilibili.polymer.app.search.v1.BottomButton
            6 -> collectionIcon = _fieldValue as String
            7 -> showCardDesc1 = _fieldValue as String
            8 -> showCardDesc2 = _fieldValue as String
        }
    }

    return SearchCollectionCard(title, cover, author, pbandk.ListWithSize.Builder.fixed(avItems),
        bottomButton, collectionIcon, showCardDesc1, showCardDesc2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchComicCard")
public fun SearchComicCard?.orDefault(): bilibili.polymer.app.search.v1.SearchComicCard = this ?: SearchComicCard.defaultInstance

private fun SearchComicCard.protoMergeImpl(plus: pbandk.Message?): SearchComicCard = (plus as? SearchComicCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchComicCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchComicCard {
    var title = ""
    var cover = ""
    var name = ""
    var style = ""
    var comicUrl = ""
    var badge = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> name = _fieldValue as String
            4 -> style = _fieldValue as String
            5 -> comicUrl = _fieldValue as String
            6 -> badge = _fieldValue as String
        }
    }

    return SearchComicCard(title, cover, name, style,
        comicUrl, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchComicInfo")
public fun SearchComicInfo?.orDefault(): bilibili.polymer.app.search.v1.SearchComicInfo = this ?: SearchComicInfo.defaultInstance

private fun SearchComicInfo.protoMergeImpl(plus: pbandk.Message?): SearchComicInfo = (plus as? SearchComicInfo)?.let {
    it.copy(
        comic = comic?.plus(plus.comic) ?: plus.comic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchComicInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchComicInfo {
    var uri = ""
    var param = ""
    var comic: bilibili.polymer.app.search.v1.SearchComicCard? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uri = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> comic = _fieldValue as bilibili.polymer.app.search.v1.SearchComicCard
        }
    }

    return SearchComicInfo(uri, param, comic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchComicRequest")
public fun SearchComicRequest?.orDefault(): bilibili.polymer.app.search.v1.SearchComicRequest = this ?: SearchComicRequest.defaultInstance

private fun SearchComicRequest.protoMergeImpl(plus: pbandk.Message?): SearchComicRequest = (plus as? SearchComicRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchComicRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchComicRequest {
    var idList = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> idList = _fieldValue as String
        }
    }

    return SearchComicRequest(idList, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchComicResponse")
public fun SearchComicResponse?.orDefault(): bilibili.polymer.app.search.v1.SearchComicResponse = this ?: SearchComicResponse.defaultInstance

private fun SearchComicResponse.protoMergeImpl(plus: pbandk.Message?): SearchComicResponse = (plus as? SearchComicResponse)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchComicResponse.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchComicResponse {
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.SearchComicInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.SearchComicInfo> }
        }
    }

    return SearchComicResponse(pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchDynamicCard")
public fun SearchDynamicCard?.orDefault(): bilibili.polymer.app.search.v1.SearchDynamicCard = this ?: SearchDynamicCard.defaultInstance

private fun SearchDynamicCard.protoMergeImpl(plus: pbandk.Message?): SearchDynamicCard = (plus as? SearchDynamicCard)?.let {
    it.copy(
        covers = covers + plus.covers,
        upper = upper?.plus(plus.upper) ?: plus.upper,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        dyTopic = dyTopic + plus.dyTopic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchDynamicCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchDynamicCard {
    var title = ""
    var cover = ""
    var coverCount = 0
    var covers: pbandk.ListWithSize.Builder<String>? = null
    var upper: bilibili.polymer.app.search.v1.Upper? = null
    var stat: bilibili.polymer.app.search.v1.Stat? = null
    var dyTopic: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DyTopic>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> coverCount = _fieldValue as Int
            4 -> covers = (covers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            5 -> upper = _fieldValue as bilibili.polymer.app.search.v1.Upper
            6 -> stat = _fieldValue as bilibili.polymer.app.search.v1.Stat
            7 -> dyTopic = (dyTopic ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DyTopic> }
        }
    }

    return SearchDynamicCard(title, cover, coverCount, pbandk.ListWithSize.Builder.fixed(covers),
        upper, stat, pbandk.ListWithSize.Builder.fixed(dyTopic), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchGameCard")
public fun SearchGameCard?.orDefault(): bilibili.polymer.app.search.v1.SearchGameCard = this ?: SearchGameCard.defaultInstance

private fun SearchGameCard.protoMergeImpl(plus: pbandk.Message?): SearchGameCard = (plus as? SearchGameCard)?.let {
    it.copy(
        rankInfo = rankInfo?.plus(plus.rankInfo) ?: plus.rankInfo,
        cloudGameParams = cloudGameParams?.plus(plus.cloudGameParams) ?: plus.cloudGameParams,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchGameCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchGameCard {
    var title = ""
    var cover = ""
    var reserve = ""
    var rating = 0.0F
    var tags = ""
    var noticeName = ""
    var noticeContent = ""
    var giftContent = ""
    var giftUrl = ""
    var reserveStatus = 0
    var rankInfo: bilibili.polymer.app.search.v1.RankInfo? = null
    var specialBgColor = ""
    var cloudGameParams: bilibili.polymer.app.search.v1.CloudGameParams? = null
    var showCloudGameEntry = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> reserve = _fieldValue as String
            4 -> rating = _fieldValue as Float
            5 -> tags = _fieldValue as String
            6 -> noticeName = _fieldValue as String
            7 -> noticeContent = _fieldValue as String
            8 -> giftContent = _fieldValue as String
            9 -> giftUrl = _fieldValue as String
            10 -> reserveStatus = _fieldValue as Int
            11 -> rankInfo = _fieldValue as bilibili.polymer.app.search.v1.RankInfo
            12 -> specialBgColor = _fieldValue as String
            13 -> cloudGameParams = _fieldValue as bilibili.polymer.app.search.v1.CloudGameParams
            14 -> showCloudGameEntry = _fieldValue as Boolean
        }
    }

    return SearchGameCard(title, cover, reserve, rating,
        tags, noticeName, noticeContent, giftContent,
        giftUrl, reserveStatus, rankInfo, specialBgColor,
        cloudGameParams, showCloudGameEntry, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchInlineData")
public fun SearchInlineData?.orDefault(): bilibili.polymer.app.search.v1.SearchInlineData = this ?: SearchInlineData.defaultInstance

private fun SearchInlineData.protoMergeImpl(plus: pbandk.Message?): SearchInlineData = (plus as? SearchInlineData)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        args = args?.plus(plus.args) ?: plus.args,
        upArgs = upArgs?.plus(plus.upArgs) ?: plus.upArgs,
        share = share?.plus(plus.share) ?: plus.share,
        threePoint = threePoint?.plus(plus.threePoint) ?: plus.threePoint,
        threePointV2 = threePointV2 + plus.threePointV2,
        sharePlane = sharePlane?.plus(plus.sharePlane) ?: plus.sharePlane,
        threePointMeta = threePointMeta?.plus(plus.threePointMeta) ?: plus.threePointMeta,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        inlineProgressBar = inlineProgressBar?.plus(plus.inlineProgressBar) ?: plus.inlineProgressBar,
        likeButton = likeButton?.plus(plus.likeButton) ?: plus.likeButton,
        trafficConfig = trafficConfig?.plus(plus.trafficConfig) ?: plus.trafficConfig,
        gotoIcon = gotoIcon?.plus(plus.gotoIcon) ?: plus.gotoIcon,
        badgeStyle = badgeStyle?.plus(plus.badgeStyle) ?: plus.badgeStyle,
        playerWidget = playerWidget?.plus(plus.playerWidget) ?: plus.playerWidget,
        coverBadgeStyle = coverBadgeStyle?.plus(plus.coverBadgeStyle) ?: plus.coverBadgeStyle,
        rightTopLiveBadge = rightTopLiveBadge?.plus(plus.rightTopLiveBadge) ?: plus.rightTopLiveBadge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchInlineData.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchInlineData {
    var uri = ""
    var title = ""
    var playerArgs: bilibili.polymer.app.search.v1.PlayerArgs? = null
    var canPlay = 0
    var args: bilibili.polymer.app.search.v1.Args? = null
    var cardGoto = ""
    var cardType = ""
    var cover = ""
    var coverLeftIcon1 = 0
    var coverLeftIcon2 = 0
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var upArgs: bilibili.polymer.app.search.v1.UpArgs? = null
    var extraUri = ""
    var isFav = false
    var isCoin = false
    var goto = ""
    var share: bilibili.polymer.app.search.v1.Share? = null
    var threePoint: bilibili.polymer.app.search.v1.ThreePoint2? = null
    var threePointV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ThreePointV2>? = null
    var sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null
    var threePointMeta: bilibili.polymer.app.search.v1.InlineThreePointPanel? = null
    var avatar: bilibili.polymer.app.search.v1.Avatar? = null
    var coverRightText = ""
    var desc = ""
    var inlineProgressBar: bilibili.polymer.app.search.v1.InlineProgressBar? = null
    var likeButton: bilibili.polymer.app.search.v1.SearchLikeButtonItem? = null
    var officialIcon = 0
    var officialIconV2 = 0
    var param = ""
    var trafficConfig: bilibili.polymer.app.search.v1.TrafficConfig? = null
    var isAtten = false
    var gotoIcon: bilibili.polymer.app.search.v1.GotoIcon? = null
    var disableDanmaku = false
    var hideDanmakuSwitch = false
    var badgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null
    var playerWidget: bilibili.polymer.app.search.v1.PlayerWidget? = null
    var coverBadgeStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null
    var rightTopLiveBadge: bilibili.polymer.app.search.v1.RightTopLiveBadge? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uri = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> playerArgs = _fieldValue as bilibili.polymer.app.search.v1.PlayerArgs
            4 -> canPlay = _fieldValue as Int
            5 -> args = _fieldValue as bilibili.polymer.app.search.v1.Args
            6 -> cardGoto = _fieldValue as String
            7 -> cardType = _fieldValue as String
            8 -> cover = _fieldValue as String
            9 -> coverLeftIcon1 = _fieldValue as Int
            10 -> coverLeftIcon2 = _fieldValue as Int
            11 -> coverLeftText1 = _fieldValue as String
            12 -> coverLeftText2 = _fieldValue as String
            13 -> upArgs = _fieldValue as bilibili.polymer.app.search.v1.UpArgs
            14 -> extraUri = _fieldValue as String
            15 -> isFav = _fieldValue as Boolean
            16 -> isCoin = _fieldValue as Boolean
            17 -> goto = _fieldValue as String
            18 -> share = _fieldValue as bilibili.polymer.app.search.v1.Share
            19 -> threePoint = _fieldValue as bilibili.polymer.app.search.v1.ThreePoint2
            20 -> threePointV2 = (threePointV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ThreePointV2> }
            21 -> sharePlane = _fieldValue as bilibili.polymer.app.search.v1.SharePlane
            22 -> threePointMeta = _fieldValue as bilibili.polymer.app.search.v1.InlineThreePointPanel
            23 -> avatar = _fieldValue as bilibili.polymer.app.search.v1.Avatar
            24 -> coverRightText = _fieldValue as String
            25 -> desc = _fieldValue as String
            26 -> inlineProgressBar = _fieldValue as bilibili.polymer.app.search.v1.InlineProgressBar
            27 -> likeButton = _fieldValue as bilibili.polymer.app.search.v1.SearchLikeButtonItem
            28 -> officialIcon = _fieldValue as Int
            29 -> officialIconV2 = _fieldValue as Int
            30 -> param = _fieldValue as String
            31 -> trafficConfig = _fieldValue as bilibili.polymer.app.search.v1.TrafficConfig
            32 -> isAtten = _fieldValue as Boolean
            33 -> gotoIcon = _fieldValue as bilibili.polymer.app.search.v1.GotoIcon
            34 -> disableDanmaku = _fieldValue as Boolean
            35 -> hideDanmakuSwitch = _fieldValue as Boolean
            36 -> badgeStyle = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
            37 -> playerWidget = _fieldValue as bilibili.polymer.app.search.v1.PlayerWidget
            38 -> coverBadgeStyle = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
            39 -> rightTopLiveBadge = _fieldValue as bilibili.polymer.app.search.v1.RightTopLiveBadge
        }
    }

    return SearchInlineData(uri, title, playerArgs, canPlay,
        args, cardGoto, cardType, cover,
        coverLeftIcon1, coverLeftIcon2, coverLeftText1, coverLeftText2,
        upArgs, extraUri, isFav, isCoin,
        goto, share, threePoint, pbandk.ListWithSize.Builder.fixed(threePointV2),
        sharePlane, threePointMeta, avatar, coverRightText,
        desc, inlineProgressBar, likeButton, officialIcon,
        officialIconV2, param, trafficConfig, isAtten,
        gotoIcon, disableDanmaku, hideDanmakuSwitch, badgeStyle,
        playerWidget, coverBadgeStyle, rightTopLiveBadge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchLikeButtonItem")
public fun SearchLikeButtonItem?.orDefault(): bilibili.polymer.app.search.v1.SearchLikeButtonItem = this ?: SearchLikeButtonItem.defaultInstance

private fun SearchLikeButtonItem.protoMergeImpl(plus: pbandk.Message?): SearchLikeButtonItem = (plus as? SearchLikeButtonItem)?.let {
    it.copy(
        likeResource = likeResource?.plus(plus.likeResource) ?: plus.likeResource,
        likeNightResource = likeNightResource?.plus(plus.likeNightResource) ?: plus.likeNightResource,
        dislikeResource = dislikeResource?.plus(plus.dislikeResource) ?: plus.dislikeResource,
        dislikeNightResource = dislikeNightResource?.plus(plus.dislikeNightResource) ?: plus.dislikeNightResource,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchLikeButtonItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchLikeButtonItem {
    var aid = 0L
    var count = 0L
    var selected = 0
    var showCount = false
    var likeResource: bilibili.polymer.app.search.v1.LikeResource? = null
    var likeNightResource: bilibili.polymer.app.search.v1.LikeResource? = null
    var dislikeResource: bilibili.polymer.app.search.v1.LikeResource? = null
    var dislikeNightResource: bilibili.polymer.app.search.v1.LikeResource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> count = _fieldValue as Long
            3 -> selected = _fieldValue as Int
            4 -> showCount = _fieldValue as Boolean
            5 -> likeResource = _fieldValue as bilibili.polymer.app.search.v1.LikeResource
            6 -> likeNightResource = _fieldValue as bilibili.polymer.app.search.v1.LikeResource
            7 -> dislikeResource = _fieldValue as bilibili.polymer.app.search.v1.LikeResource
            8 -> dislikeNightResource = _fieldValue as bilibili.polymer.app.search.v1.LikeResource
        }
    }

    return SearchLikeButtonItem(aid, count, selected, showCount,
        likeResource, likeNightResource, dislikeResource, dislikeNightResource, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchLiveCard")
public fun SearchLiveCard?.orDefault(): bilibili.polymer.app.search.v1.SearchLiveCard = this ?: SearchLiveCard.defaultInstance

private fun SearchLiveCard.protoMergeImpl(plus: pbandk.Message?): SearchLiveCard = (plus as? SearchLiveCard)?.let {
    it.copy(
        rcmdReason = rcmdReason?.plus(plus.rcmdReason) ?: plus.rcmdReason,
        rightTopLiveBadge = rightTopLiveBadge?.plus(plus.rightTopLiveBadge) ?: plus.rightTopLiveBadge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchLiveCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchLiveCard {
    var title = ""
    var cover = ""
    var rcmdReason: bilibili.polymer.app.search.v1.RcmdReason? = null
    var name = ""
    var online = 0
    var badge = ""
    var liveLink = ""
    var cardLeftText = ""
    var cardLeftIcon = 0
    var showCardDesc2 = ""
    var rightTopLiveBadge: bilibili.polymer.app.search.v1.RightTopLiveBadge? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> rcmdReason = _fieldValue as bilibili.polymer.app.search.v1.RcmdReason
            4 -> name = _fieldValue as String
            5 -> online = _fieldValue as Int
            6 -> badge = _fieldValue as String
            7 -> liveLink = _fieldValue as String
            8 -> cardLeftText = _fieldValue as String
            9 -> cardLeftIcon = _fieldValue as Int
            10 -> showCardDesc2 = _fieldValue as String
            11 -> rightTopLiveBadge = _fieldValue as bilibili.polymer.app.search.v1.RightTopLiveBadge
        }
    }

    return SearchLiveCard(title, cover, rcmdReason, name,
        online, badge, liveLink, cardLeftText,
        cardLeftIcon, showCardDesc2, rightTopLiveBadge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchLiveInlineCard")
public fun SearchLiveInlineCard?.orDefault(): bilibili.polymer.app.search.v1.SearchLiveInlineCard = this ?: SearchLiveInlineCard.defaultInstance

private fun SearchLiveInlineCard.protoMergeImpl(plus: pbandk.Message?): SearchLiveInlineCard = (plus as? SearchLiveInlineCard)?.let {
    it.copy(
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        liveRoomInline = liveRoomInline?.plus(plus.liveRoomInline) ?: plus.liveRoomInline,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchLiveInlineCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchLiveInlineCard {
    var title = ""
    var cover = ""
    var mid = 0L
    var rcmdReasonStyle: bilibili.polymer.app.search.v1.ReasonStyle? = null
    var roomid = 0L
    var liveLink = ""
    var liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var inlineType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> mid = _fieldValue as Long
            4 -> rcmdReasonStyle = _fieldValue as bilibili.polymer.app.search.v1.ReasonStyle
            5 -> roomid = _fieldValue as Long
            6 -> liveLink = _fieldValue as String
            7 -> liveRoomInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            8 -> inlineType = _fieldValue as String
        }
    }

    return SearchLiveInlineCard(title, cover, mid, rcmdReasonStyle,
        roomid, liveLink, liveRoomInline, inlineType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchNewChannelCard")
public fun SearchNewChannelCard?.orDefault(): bilibili.polymer.app.search.v1.SearchNewChannelCard = this ?: SearchNewChannelCard.defaultInstance

private fun SearchNewChannelCard.protoMergeImpl(plus: pbandk.Message?): SearchNewChannelCard = (plus as? SearchNewChannelCard)?.let {
    it.copy(
        channelLabel1 = channelLabel1?.plus(plus.channelLabel1) ?: plus.channelLabel1,
        channelLabel2 = channelLabel2?.plus(plus.channelLabel2) ?: plus.channelLabel2,
        channelButton = channelButton?.plus(plus.channelButton) ?: plus.channelButton,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchNewChannelCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchNewChannelCard {
    var title = ""
    var cover = ""
    var id = 0L
    var typeIcon = ""
    var channelLabel1: bilibili.polymer.app.search.v1.ChannelLabel? = null
    var channelLabel2: bilibili.polymer.app.search.v1.ChannelLabel? = null
    var channelButton: bilibili.polymer.app.search.v1.ChannelLabel? = null
    var designType = ""
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ChannelMixedItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> id = _fieldValue as Long
            4 -> typeIcon = _fieldValue as String
            5 -> channelLabel1 = _fieldValue as bilibili.polymer.app.search.v1.ChannelLabel
            6 -> channelLabel2 = _fieldValue as bilibili.polymer.app.search.v1.ChannelLabel
            7 -> channelButton = _fieldValue as bilibili.polymer.app.search.v1.ChannelLabel
            8 -> designType = _fieldValue as String
            9 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ChannelMixedItem> }
        }
    }

    return SearchNewChannelCard(title, cover, id, typeIcon,
        channelLabel1, channelLabel2, channelButton, designType,
        pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchNoResultSuggestWordCard")
public fun SearchNoResultSuggestWordCard?.orDefault(): bilibili.polymer.app.search.v1.SearchNoResultSuggestWordCard = this ?: SearchNoResultSuggestWordCard.defaultInstance

private fun SearchNoResultSuggestWordCard.protoMergeImpl(plus: pbandk.Message?): SearchNoResultSuggestWordCard = (plus as? SearchNoResultSuggestWordCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchNoResultSuggestWordCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchNoResultSuggestWordCard {
    var title = ""
    var cover = ""
    var sugKeyWordType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> sugKeyWordType = _fieldValue as Int
        }
    }

    return SearchNoResultSuggestWordCard(title, cover, sugKeyWordType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOgvCard")
public fun SearchOgvCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOgvCard = this ?: SearchOgvCard.defaultInstance

private fun SearchOgvCard.protoMergeImpl(plus: pbandk.Message?): SearchOgvCard = (plus as? SearchOgvCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOgvCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOgvCard {
    var title = ""
    var subTitle1 = ""
    var subTitle2 = ""
    var cover = ""
    var bgCover = ""
    var specialBgColor = ""
    var coverUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subTitle1 = _fieldValue as String
            3 -> subTitle2 = _fieldValue as String
            4 -> cover = _fieldValue as String
            5 -> bgCover = _fieldValue as String
            6 -> specialBgColor = _fieldValue as String
            7 -> coverUri = _fieldValue as String
        }
    }

    return SearchOgvCard(title, subTitle1, subTitle2, cover,
        bgCover, specialBgColor, coverUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOgvChannelCard")
public fun SearchOgvChannelCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOgvChannelCard = this ?: SearchOgvChannelCard.defaultInstance

private fun SearchOgvChannelCard.protoMergeImpl(plus: pbandk.Message?): SearchOgvChannelCard = (plus as? SearchOgvChannelCard)?.let {
    it.copy(
        watchButton = watchButton?.plus(plus.watchButton) ?: plus.watchButton,
        badgesV2 = badgesV2 + plus.badgesV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOgvChannelCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOgvChannelCard {
    var title = ""
    var cover = ""
    var mediaId = 0L
    var styles = ""
    var area = ""
    var staff = ""
    var badge = ""
    var watchButton: bilibili.polymer.app.search.v1.WatchButton? = null
    var rating = 0.0
    var desc = ""
    var badgesV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var stylesV2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> mediaId = _fieldValue as Long
            4 -> styles = _fieldValue as String
            5 -> area = _fieldValue as String
            6 -> staff = _fieldValue as String
            7 -> badge = _fieldValue as String
            8 -> watchButton = _fieldValue as bilibili.polymer.app.search.v1.WatchButton
            9 -> rating = _fieldValue as Double
            10 -> desc = _fieldValue as String
            11 -> badgesV2 = (badgesV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            12 -> stylesV2 = _fieldValue as String
        }
    }

    return SearchOgvChannelCard(title, cover, mediaId, styles,
        area, staff, badge, watchButton,
        rating, desc, pbandk.ListWithSize.Builder.fixed(badgesV2), stylesV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOgvInlineCard")
public fun SearchOgvInlineCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOgvInlineCard = this ?: SearchOgvInlineCard.defaultInstance

private fun SearchOgvInlineCard.protoMergeImpl(plus: pbandk.Message?): SearchOgvInlineCard = (plus as? SearchOgvInlineCard)?.let {
    it.copy(
        ogvInline = ogvInline?.plus(plus.ogvInline) ?: plus.ogvInline,
        ogvClipInfo = ogvClipInfo?.plus(plus.ogvClipInfo) ?: plus.ogvClipInfo,
        watchButton = watchButton?.plus(plus.watchButton) ?: plus.watchButton,
        badgesV2 = badgesV2 + plus.badgesV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOgvInlineCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOgvInlineCard {
    var title = ""
    var cover = ""
    var author = ""
    var danmaku = 0
    var desc = ""
    var face = ""
    var inlineType = ""
    var mid = 0L
    var play = 0L
    var ogvInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var ogvClipInfo: bilibili.polymer.app.search.v1.OgvClipInfo? = null
    var watchButton: bilibili.polymer.app.search.v1.WatchButton? = null
    var score = ""
    var ogvInlineExp = 0
    var badgesV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> author = _fieldValue as String
            4 -> danmaku = _fieldValue as Int
            5 -> desc = _fieldValue as String
            6 -> face = _fieldValue as String
            7 -> inlineType = _fieldValue as String
            8 -> mid = _fieldValue as Long
            9 -> play = _fieldValue as Long
            10 -> ogvInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            11 -> ogvClipInfo = _fieldValue as bilibili.polymer.app.search.v1.OgvClipInfo
            12 -> watchButton = _fieldValue as bilibili.polymer.app.search.v1.WatchButton
            13 -> score = _fieldValue as String
            14 -> ogvInlineExp = _fieldValue as Int
            15 -> badgesV2 = (badgesV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
        }
    }

    return SearchOgvInlineCard(title, cover, author, danmaku,
        desc, face, inlineType, mid,
        play, ogvInline, ogvClipInfo, watchButton,
        score, ogvInlineExp, pbandk.ListWithSize.Builder.fixed(badgesV2), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOgvRecommendCard")
public fun SearchOgvRecommendCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOgvRecommendCard = this ?: SearchOgvRecommendCard.defaultInstance

private fun SearchOgvRecommendCard.protoMergeImpl(plus: pbandk.Message?): SearchOgvRecommendCard = (plus as? SearchOgvRecommendCard)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOgvRecommendCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOgvRecommendCard {
    var title = ""
    var cover = ""
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.OgvRecommendWord>? = null
    var specialBgColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.OgvRecommendWord> }
            4 -> specialBgColor = _fieldValue as String
        }
    }

    return SearchOgvRecommendCard(title, cover, pbandk.ListWithSize.Builder.fixed(items), specialBgColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOgvRelationCard")
public fun SearchOgvRelationCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOgvRelationCard = this ?: SearchOgvRelationCard.defaultInstance

private fun SearchOgvRelationCard.protoMergeImpl(plus: pbandk.Message?): SearchOgvRelationCard = (plus as? SearchOgvRelationCard)?.let {
    it.copy(
        items = items + plus.items,
        ogvCardUi = ogvCardUi?.plus(plus.ogvCardUi) ?: plus.ogvCardUi,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOgvRelationCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOgvRelationCard {
    var title = ""
    var cover = ""
    var specialBgColor = ""
    var moreText = ""
    var moreUrl = ""
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DetailsRelationItem>? = null
    var isNewStyle = 0
    var ogvCardUi: bilibili.polymer.app.search.v1.OgvCardUI? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> specialBgColor = _fieldValue as String
            4 -> moreText = _fieldValue as String
            5 -> moreUrl = _fieldValue as String
            6 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DetailsRelationItem> }
            7 -> isNewStyle = _fieldValue as Int
            8 -> ogvCardUi = _fieldValue as bilibili.polymer.app.search.v1.OgvCardUI
        }
    }

    return SearchOgvRelationCard(title, cover, specialBgColor, moreText,
        moreUrl, pbandk.ListWithSize.Builder.fixed(items), isNewStyle, ogvCardUi, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOlympicGameCard")
public fun SearchOlympicGameCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOlympicGameCard = this ?: SearchOlympicGameCard.defaultInstance

private fun SearchOlympicGameCard.protoMergeImpl(plus: pbandk.Message?): SearchOlympicGameCard = (plus as? SearchOlympicGameCard)?.let {
    it.copy(
        sportsMatchItem = sportsMatchItem?.plus(plus.sportsMatchItem) ?: plus.sportsMatchItem,
        matchTop = matchTop?.plus(plus.matchTop) ?: plus.matchTop,
        extraLink = extraLink + plus.extraLink,
        ugcInline = ugcInline?.plus(plus.ugcInline) ?: plus.ugcInline,
        liveRoomInline = liveRoomInline?.plus(plus.liveRoomInline) ?: plus.liveRoomInline,
        matchBottom = matchBottom?.plus(plus.matchBottom) ?: plus.matchBottom,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOlympicGameCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOlympicGameCard {
    var title = ""
    var cover = ""
    var sportsMatchItem: bilibili.polymer.app.search.v1.SportsMatchItem? = null
    var matchTop: bilibili.polymer.app.search.v1.MatchItem? = null
    var bgCover = ""
    var extraLink: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ExtraLink>? = null
    var inlineType = ""
    var ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> sportsMatchItem = _fieldValue as bilibili.polymer.app.search.v1.SportsMatchItem
            4 -> matchTop = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            5 -> bgCover = _fieldValue as String
            6 -> extraLink = (extraLink ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ExtraLink> }
            7 -> inlineType = _fieldValue as String
            8 -> ugcInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            9 -> liveRoomInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            10 -> matchBottom = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
        }
    }

    return SearchOlympicGameCard(title, cover, sportsMatchItem, matchTop,
        bgCover, pbandk.ListWithSize.Builder.fixed(extraLink), inlineType, ugcInline,
        liveRoomInline, matchBottom, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchOlympicWikiCard")
public fun SearchOlympicWikiCard?.orDefault(): bilibili.polymer.app.search.v1.SearchOlympicWikiCard = this ?: SearchOlympicWikiCard.defaultInstance

private fun SearchOlympicWikiCard.protoMergeImpl(plus: pbandk.Message?): SearchOlympicWikiCard = (plus as? SearchOlympicWikiCard)?.let {
    it.copy(
        cardBusinessBadge = cardBusinessBadge?.plus(plus.cardBusinessBadge) ?: plus.cardBusinessBadge,
        readMore = readMore?.plus(plus.readMore) ?: plus.readMore,
        ugcInline = ugcInline?.plus(plus.ugcInline) ?: plus.ugcInline,
        liveRoomInline = liveRoomInline?.plus(plus.liveRoomInline) ?: plus.liveRoomInline,
        pediaCover = pediaCover?.plus(plus.pediaCover) ?: plus.pediaCover,
        navigation = navigation + plus.navigation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchOlympicWikiCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchOlympicWikiCard {
    var title = ""
    var cover = ""
    var cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null
    var readMore: bilibili.polymer.app.search.v1.NavigationButton? = null
    var inlineType = ""
    var ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var liveRoomInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var pediaCover: bilibili.polymer.app.search.v1.PediaCover? = null
    var navigation: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Navigation>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> cardBusinessBadge = _fieldValue as bilibili.polymer.app.search.v1.CardBusinessBadge
            4 -> readMore = _fieldValue as bilibili.polymer.app.search.v1.NavigationButton
            5 -> inlineType = _fieldValue as String
            6 -> ugcInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            7 -> liveRoomInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            8 -> pediaCover = _fieldValue as bilibili.polymer.app.search.v1.PediaCover
            9 -> navigation = (navigation ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Navigation> }
        }
    }

    return SearchOlympicWikiCard(title, cover, cardBusinessBadge, readMore,
        inlineType, ugcInline, liveRoomInline, pediaCover,
        pbandk.ListWithSize.Builder.fixed(navigation), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchPediaCard")
public fun SearchPediaCard?.orDefault(): bilibili.polymer.app.search.v1.SearchPediaCard = this ?: SearchPediaCard.defaultInstance

private fun SearchPediaCard.protoMergeImpl(plus: pbandk.Message?): SearchPediaCard = (plus as? SearchPediaCard)?.let {
    it.copy(
        navigation = navigation + plus.navigation,
        readMore = readMore?.plus(plus.readMore) ?: plus.readMore,
        pediaCover = pediaCover?.plus(plus.pediaCover) ?: plus.pediaCover,
        cardBusinessBadge = cardBusinessBadge?.plus(plus.cardBusinessBadge) ?: plus.cardBusinessBadge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchPediaCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchPediaCard {
    var title = ""
    var cover = ""
    var navigation: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.Navigation>? = null
    var readMore: bilibili.polymer.app.search.v1.NavigationButton? = null
    var navigationModuleCount = 0
    var pediaCover: bilibili.polymer.app.search.v1.PediaCover? = null
    var cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> navigation = (navigation ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.Navigation> }
            4 -> readMore = _fieldValue as bilibili.polymer.app.search.v1.NavigationButton
            5 -> navigationModuleCount = _fieldValue as Int
            6 -> pediaCover = _fieldValue as bilibili.polymer.app.search.v1.PediaCover
            7 -> cardBusinessBadge = _fieldValue as bilibili.polymer.app.search.v1.CardBusinessBadge
        }
    }

    return SearchPediaCard(title, cover, pbandk.ListWithSize.Builder.fixed(navigation), readMore,
        navigationModuleCount, pediaCover, cardBusinessBadge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchPurchaseCard")
public fun SearchPurchaseCard?.orDefault(): bilibili.polymer.app.search.v1.SearchPurchaseCard = this ?: SearchPurchaseCard.defaultInstance

private fun SearchPurchaseCard.protoMergeImpl(plus: pbandk.Message?): SearchPurchaseCard = (plus as? SearchPurchaseCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchPurchaseCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchPurchaseCard {
    var title = ""
    var cover = ""
    var badge = ""
    var venue = ""
    var price = 0
    var priceComplete = ""
    var priceType = 0
    var requiredNumber = 0
    var city = ""
    var showTime = ""
    var id = 0L
    var shopName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> badge = _fieldValue as String
            4 -> venue = _fieldValue as String
            5 -> price = _fieldValue as Int
            6 -> priceComplete = _fieldValue as String
            7 -> priceType = _fieldValue as Int
            8 -> requiredNumber = _fieldValue as Int
            9 -> city = _fieldValue as String
            10 -> showTime = _fieldValue as String
            11 -> id = _fieldValue as Long
            12 -> shopName = _fieldValue as String
        }
    }

    return SearchPurchaseCard(title, cover, badge, venue,
        price, priceComplete, priceType, requiredNumber,
        city, showTime, id, shopName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchRecommendTipCard")
public fun SearchRecommendTipCard?.orDefault(): bilibili.polymer.app.search.v1.SearchRecommendTipCard = this ?: SearchRecommendTipCard.defaultInstance

private fun SearchRecommendTipCard.protoMergeImpl(plus: pbandk.Message?): SearchRecommendTipCard = (plus as? SearchRecommendTipCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchRecommendTipCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchRecommendTipCard {
    var title = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
        }
    }

    return SearchRecommendTipCard(title, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchRecommendWordCard")
public fun SearchRecommendWordCard?.orDefault(): bilibili.polymer.app.search.v1.SearchRecommendWordCard = this ?: SearchRecommendWordCard.defaultInstance

private fun SearchRecommendWordCard.protoMergeImpl(plus: pbandk.Message?): SearchRecommendWordCard = (plus as? SearchRecommendWordCard)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchRecommendWordCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchRecommendWordCard {
    var title = ""
    var cover = ""
    var list: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.RecommendWord>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.RecommendWord> }
        }
    }

    return SearchRecommendWordCard(title, cover, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchSpecialCard")
public fun SearchSpecialCard?.orDefault(): bilibili.polymer.app.search.v1.SearchSpecialCard = this ?: SearchSpecialCard.defaultInstance

private fun SearchSpecialCard.protoMergeImpl(plus: pbandk.Message?): SearchSpecialCard = (plus as? SearchSpecialCard)?.let {
    it.copy(
        newRecTags = newRecTags + plus.newRecTags,
        cardBusinessBadge = cardBusinessBadge?.plus(plus.cardBusinessBadge) ?: plus.cardBusinessBadge,
        newRecTagsV2 = newRecTagsV2 + plus.newRecTagsV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchSpecialCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchSpecialCard {
    var title = ""
    var cover = ""
    var newRecTags: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null
    var badge = ""
    var desc = ""
    var newRecTagsV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> newRecTags = (newRecTags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            4 -> cardBusinessBadge = _fieldValue as bilibili.polymer.app.search.v1.CardBusinessBadge
            5 -> badge = _fieldValue as String
            6 -> desc = _fieldValue as String
            7 -> newRecTagsV2 = (newRecTagsV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
        }
    }

    return SearchSpecialCard(title, cover, pbandk.ListWithSize.Builder.fixed(newRecTags), cardBusinessBadge,
        badge, desc, pbandk.ListWithSize.Builder.fixed(newRecTagsV2), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchSpecialGuideCard")
public fun SearchSpecialGuideCard?.orDefault(): bilibili.polymer.app.search.v1.SearchSpecialGuideCard = this ?: SearchSpecialGuideCard.defaultInstance

private fun SearchSpecialGuideCard.protoMergeImpl(plus: pbandk.Message?): SearchSpecialGuideCard = (plus as? SearchSpecialGuideCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchSpecialGuideCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchSpecialGuideCard {
    var title = ""
    var cover = ""
    var phone = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> phone = _fieldValue as String
            4 -> desc = _fieldValue as String
        }
    }

    return SearchSpecialGuideCard(title, cover, phone, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchSportCard")
public fun SearchSportCard?.orDefault(): bilibili.polymer.app.search.v1.SearchSportCard = this ?: SearchSportCard.defaultInstance

private fun SearchSportCard.protoMergeImpl(plus: pbandk.Message?): SearchSportCard = (plus as? SearchSportCard)?.let {
    it.copy(
        matchTop = matchTop?.plus(plus.matchTop) ?: plus.matchTop,
        matchBottom = matchBottom?.plus(plus.matchBottom) ?: plus.matchBottom,
        extraLink = extraLink + plus.extraLink,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchSportCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchSportCard {
    var title = ""
    var cover = ""
    var bgCover = ""
    var matchTop: bilibili.polymer.app.search.v1.MatchItem? = null
    var matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null
    var extraLink: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ExtraLink>? = null
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.MatchInfoObj>? = null
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> bgCover = _fieldValue as String
            4 -> matchTop = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            5 -> matchBottom = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            6 -> extraLink = (extraLink ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ExtraLink> }
            7 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.MatchInfoObj> }
            8 -> id = _fieldValue as Long
        }
    }

    return SearchSportCard(title, cover, bgCover, matchTop,
        matchBottom, pbandk.ListWithSize.Builder.fixed(extraLink), pbandk.ListWithSize.Builder.fixed(items), id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchSportInlineCard")
public fun SearchSportInlineCard?.orDefault(): bilibili.polymer.app.search.v1.SearchSportInlineCard = this ?: SearchSportInlineCard.defaultInstance

private fun SearchSportInlineCard.protoMergeImpl(plus: pbandk.Message?): SearchSportInlineCard = (plus as? SearchSportInlineCard)?.let {
    it.copy(
        matchTop = matchTop?.plus(plus.matchTop) ?: plus.matchTop,
        matchBottom = matchBottom?.plus(plus.matchBottom) ?: plus.matchBottom,
        extraLink = extraLink + plus.extraLink,
        items = items + plus.items,
        esportsInline = esportsInline?.plus(plus.esportsInline) ?: plus.esportsInline,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchSportInlineCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchSportInlineCard {
    var title = ""
    var cover = ""
    var bgCover = ""
    var matchTop: bilibili.polymer.app.search.v1.MatchItem? = null
    var matchBottom: bilibili.polymer.app.search.v1.MatchItem? = null
    var extraLink: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ExtraLink>? = null
    var items: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.MatchInfoObj>? = null
    var id = 0L
    var esportsInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var inlineType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> bgCover = _fieldValue as String
            4 -> matchTop = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            5 -> matchBottom = _fieldValue as bilibili.polymer.app.search.v1.MatchItem
            6 -> extraLink = (extraLink ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ExtraLink> }
            7 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.MatchInfoObj> }
            8 -> id = _fieldValue as Long
            9 -> esportsInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            10 -> inlineType = _fieldValue as String
        }
    }

    return SearchSportInlineCard(title, cover, bgCover, matchTop,
        matchBottom, pbandk.ListWithSize.Builder.fixed(extraLink), pbandk.ListWithSize.Builder.fixed(items), id,
        esportsInline, inlineType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchTipsCard")
public fun SearchTipsCard?.orDefault(): bilibili.polymer.app.search.v1.SearchTipsCard = this ?: SearchTipsCard.defaultInstance

private fun SearchTipsCard.protoMergeImpl(plus: pbandk.Message?): SearchTipsCard = (plus as? SearchTipsCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchTipsCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchTipsCard {
    var title = ""
    var cover = ""
    var subTitle = ""
    var coverNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            4 -> subTitle = _fieldValue as String
            134 -> coverNight = _fieldValue as String
        }
    }

    return SearchTipsCard(title, cover, subTitle, coverNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchTopGameCard")
public fun SearchTopGameCard?.orDefault(): bilibili.polymer.app.search.v1.SearchTopGameCard = this ?: SearchTopGameCard.defaultInstance

private fun SearchTopGameCard.protoMergeImpl(plus: pbandk.Message?): SearchTopGameCard = (plus as? SearchTopGameCard)?.let {
    it.copy(
        topGameUi = topGameUi?.plus(plus.topGameUi) ?: plus.topGameUi,
        tabInfo = tabInfo + plus.tabInfo,
        ugcInline = ugcInline?.plus(plus.ugcInline) ?: plus.ugcInline,
        inlineLive = inlineLive?.plus(plus.inlineLive) ?: plus.inlineLive,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchTopGameCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchTopGameCard {
    var title = ""
    var cover = ""
    var array = 0
    var backgroundImage = ""
    var buttonType = 0
    var gameIcon = ""
    var gameBaseId = 0L
    var gameStatus = 0
    var inlineType = ""
    var topGameUi: bilibili.polymer.app.search.v1.TopGameUI? = null
    var noticeContent = ""
    var noticeName = ""
    var rating = 0.0F
    var score = ""
    var tabInfo: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.TabInfo>? = null
    var tags = ""
    var ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var videoCoverImage = ""
    var inlineLive: bilibili.polymer.app.search.v1.SearchInlineData? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> array = _fieldValue as Int
            4 -> backgroundImage = _fieldValue as String
            5 -> buttonType = _fieldValue as Int
            6 -> gameIcon = _fieldValue as String
            7 -> gameBaseId = _fieldValue as Long
            8 -> gameStatus = _fieldValue as Int
            9 -> inlineType = _fieldValue as String
            10 -> topGameUi = _fieldValue as bilibili.polymer.app.search.v1.TopGameUI
            11 -> noticeContent = _fieldValue as String
            12 -> noticeName = _fieldValue as String
            13 -> rating = _fieldValue as Float
            14 -> score = _fieldValue as String
            15 -> tabInfo = (tabInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.TabInfo> }
            16 -> tags = _fieldValue as String
            17 -> ugcInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            18 -> videoCoverImage = _fieldValue as String
            19 -> inlineLive = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
        }
    }

    return SearchTopGameCard(title, cover, array, backgroundImage,
        buttonType, gameIcon, gameBaseId, gameStatus,
        inlineType, topGameUi, noticeContent, noticeName,
        rating, score, pbandk.ListWithSize.Builder.fixed(tabInfo), tags,
        ugcInline, videoCoverImage, inlineLive, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchUgcInlineCard")
public fun SearchUgcInlineCard?.orDefault(): bilibili.polymer.app.search.v1.SearchUgcInlineCard = this ?: SearchUgcInlineCard.defaultInstance

private fun SearchUgcInlineCard.protoMergeImpl(plus: pbandk.Message?): SearchUgcInlineCard = (plus as? SearchUgcInlineCard)?.let {
    it.copy(
        ugcInline = ugcInline?.plus(plus.ugcInline) ?: plus.ugcInline,
        fullText = fullText?.plus(plus.fullText) ?: plus.fullText,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchUgcInlineCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchUgcInlineCard {
    var title = ""
    var cover = ""
    var author = ""
    var danmaku = 0
    var desc = ""
    var inlineType = ""
    var mid = 0L
    var play = 0L
    var ugcInline: bilibili.polymer.app.search.v1.SearchInlineData? = null
    var fullText: bilibili.polymer.app.search.v1.FullTextResult? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> author = _fieldValue as String
            4 -> danmaku = _fieldValue as Int
            5 -> desc = _fieldValue as String
            6 -> inlineType = _fieldValue as String
            7 -> mid = _fieldValue as Long
            8 -> play = _fieldValue as Long
            9 -> ugcInline = _fieldValue as bilibili.polymer.app.search.v1.SearchInlineData
            10 -> fullText = _fieldValue as bilibili.polymer.app.search.v1.FullTextResult
        }
    }

    return SearchUgcInlineCard(title, cover, author, danmaku,
        desc, inlineType, mid, play,
        ugcInline, fullText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchUpperCard")
public fun SearchUpperCard?.orDefault(): bilibili.polymer.app.search.v1.SearchUpperCard = this ?: SearchUpperCard.defaultInstance

private fun SearchUpperCard.protoMergeImpl(plus: pbandk.Message?): SearchUpperCard = (plus as? SearchUpperCard)?.let {
    it.copy(
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        nftFaceIcon = nftFaceIcon?.plus(plus.nftFaceIcon) ?: plus.nftFaceIcon,
        avItems = avItems + plus.avItems,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        notice = notice?.plus(plus.notice) ?: plus.notice,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchUpperCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchUpperCard {
    var title = ""
    var cover = ""
    var sign = ""
    var fans = 0
    var archives = 0
    var liveStatus = 0
    var roomid = 0
    var officialVerify: bilibili.polymer.app.search.v1.OfficialVerify? = null
    var faceNftNew = 0
    var nftFaceIcon: bilibili.polymer.app.search.v1.NftFaceIcon? = null
    var avItems: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.AvItem>? = null
    var isUp = false
    var attentions = 0
    var level = 0
    var isSeniorMember = 0
    var vip: bilibili.polymer.app.search.v1.VipInfo? = null
    var relation: bilibili.polymer.app.search.v1.Relation? = null
    var liveLink = ""
    var notice: bilibili.polymer.app.search.v1.Notice? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> sign = _fieldValue as String
            4 -> fans = _fieldValue as Int
            5 -> archives = _fieldValue as Int
            6 -> liveStatus = _fieldValue as Int
            7 -> roomid = _fieldValue as Int
            8 -> officialVerify = _fieldValue as bilibili.polymer.app.search.v1.OfficialVerify
            9 -> faceNftNew = _fieldValue as Int
            10 -> nftFaceIcon = _fieldValue as bilibili.polymer.app.search.v1.NftFaceIcon
            11 -> avItems = (avItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.AvItem> }
            12 -> isUp = _fieldValue as Boolean
            13 -> attentions = _fieldValue as Int
            14 -> level = _fieldValue as Int
            15 -> isSeniorMember = _fieldValue as Int
            16 -> vip = _fieldValue as bilibili.polymer.app.search.v1.VipInfo
            17 -> relation = _fieldValue as bilibili.polymer.app.search.v1.Relation
            18 -> liveLink = _fieldValue as String
            19 -> notice = _fieldValue as bilibili.polymer.app.search.v1.Notice
        }
    }

    return SearchUpperCard(title, cover, sign, fans,
        archives, liveStatus, roomid, officialVerify,
        faceNftNew, nftFaceIcon, pbandk.ListWithSize.Builder.fixed(avItems), isUp,
        attentions, level, isSeniorMember, vip,
        relation, liveLink, notice, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchVideoCard")
public fun SearchVideoCard?.orDefault(): bilibili.polymer.app.search.v1.SearchVideoCard = this ?: SearchVideoCard.defaultInstance

private fun SearchVideoCard.protoMergeImpl(plus: pbandk.Message?): SearchVideoCard = (plus as? SearchVideoCard)?.let {
    it.copy(
        rcmdReason = rcmdReason?.plus(plus.rcmdReason) ?: plus.rcmdReason,
        newRecTags = newRecTags + plus.newRecTags,
        threePoint = threePoint + plus.threePoint,
        share = share?.plus(plus.share) ?: plus.share,
        cardBusinessBadge = cardBusinessBadge?.plus(plus.cardBusinessBadge) ?: plus.cardBusinessBadge,
        badges = badges + plus.badges,
        fullText = fullText?.plus(plus.fullText) ?: plus.fullText,
        newRecTagsV2 = newRecTagsV2 + plus.newRecTagsV2,
        badgesV2 = badgesV2 + plus.badgesV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchVideoCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchVideoCard {
    var title = ""
    var cover = ""
    var rcmdReason: bilibili.polymer.app.search.v1.RcmdReason? = null
    var newRecTags: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var threePoint: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ThreePoint>? = null
    var share: bilibili.polymer.app.search.v1.Share? = null
    var cardBusinessBadge: bilibili.polymer.app.search.v1.CardBusinessBadge? = null
    var play = 0
    var danmaku = 0
    var author = ""
    var desc = ""
    var duration = ""
    var badges: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var mid = 0L
    var showCardDesc1 = ""
    var showCardDesc2 = ""
    var fullText: bilibili.polymer.app.search.v1.FullTextResult? = null
    var newRecTagsV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null
    var badgesV2: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ReasonStyle>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> rcmdReason = _fieldValue as bilibili.polymer.app.search.v1.RcmdReason
            4 -> newRecTags = (newRecTags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            5 -> threePoint = (threePoint ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ThreePoint> }
            6 -> share = _fieldValue as bilibili.polymer.app.search.v1.Share
            7 -> cardBusinessBadge = _fieldValue as bilibili.polymer.app.search.v1.CardBusinessBadge
            8 -> play = _fieldValue as Int
            9 -> danmaku = _fieldValue as Int
            10 -> author = _fieldValue as String
            11 -> desc = _fieldValue as String
            12 -> duration = _fieldValue as String
            13 -> badges = (badges ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            14 -> mid = _fieldValue as Long
            15 -> showCardDesc1 = _fieldValue as String
            16 -> showCardDesc2 = _fieldValue as String
            17 -> fullText = _fieldValue as bilibili.polymer.app.search.v1.FullTextResult
            18 -> newRecTagsV2 = (newRecTagsV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
            19 -> badgesV2 = (badgesV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ReasonStyle> }
        }
    }

    return SearchVideoCard(title, cover, rcmdReason, pbandk.ListWithSize.Builder.fixed(newRecTags),
        pbandk.ListWithSize.Builder.fixed(threePoint), share, cardBusinessBadge, play,
        danmaku, author, desc, duration,
        pbandk.ListWithSize.Builder.fixed(badges), mid, showCardDesc1, showCardDesc2,
        fullText, pbandk.ListWithSize.Builder.fixed(newRecTagsV2), pbandk.ListWithSize.Builder.fixed(badgesV2), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShare")
public fun Share?.orDefault(): bilibili.polymer.app.search.v1.Share = this ?: Share.defaultInstance

private fun Share.protoMergeImpl(plus: pbandk.Message?): Share = (plus as? Share)?.let {
    it.copy(
        video = video?.plus(plus.video) ?: plus.video,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Share.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Share {
    var type = ""
    var video: bilibili.polymer.app.search.v1.Video? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as String
            2 -> video = _fieldValue as bilibili.polymer.app.search.v1.Video
        }
    }

    return Share(type, video, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareButtonItem")
public fun ShareButtonItem?.orDefault(): bilibili.polymer.app.search.v1.ShareButtonItem = this ?: ShareButtonItem.defaultInstance

private fun ShareButtonItem.protoMergeImpl(plus: pbandk.Message?): ShareButtonItem = (plus as? ShareButtonItem)?.let {
    it.copy(
        buttonMetas = buttonMetas + plus.buttonMetas,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareButtonItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareButtonItem {
    var type = 0
    var buttonMetas: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.ButtonMeta>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> buttonMetas = (buttonMetas ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.ButtonMeta> }
        }
    }

    return ShareButtonItem(type, pbandk.ListWithSize.Builder.fixed(buttonMetas), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSharePlane")
public fun SharePlane?.orDefault(): bilibili.polymer.app.search.v1.SharePlane = this ?: SharePlane.defaultInstance

private fun SharePlane.protoMergeImpl(plus: pbandk.Message?): SharePlane = (plus as? SharePlane)?.let {
    it.copy(
        shareTo = shareTo?.plus(plus.shareTo) ?: plus.shareTo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SharePlane.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SharePlane {
    var title = ""
    var shareSubtitle = ""
    var desc = ""
    var cover = ""
    var aid = 0L
    var bvid = ""
    var shareTo: bilibili.polymer.app.search.v1.ShareTo? = null
    var author = ""
    var authorId = 0L
    var shortLink = ""
    var playNumber = ""
    var roomId = 0L
    var epId = 0
    var areaName = ""
    var authorFace = ""
    var seasonId = 0
    var shareFrom = ""
    var seasonTitle = ""
    var from = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> shareSubtitle = _fieldValue as String
            3 -> desc = _fieldValue as String
            4 -> cover = _fieldValue as String
            5 -> aid = _fieldValue as Long
            6 -> bvid = _fieldValue as String
            7 -> shareTo = _fieldValue as bilibili.polymer.app.search.v1.ShareTo
            8 -> author = _fieldValue as String
            9 -> authorId = _fieldValue as Long
            10 -> shortLink = _fieldValue as String
            11 -> playNumber = _fieldValue as String
            12 -> roomId = _fieldValue as Long
            13 -> epId = _fieldValue as Int
            14 -> areaName = _fieldValue as String
            15 -> authorFace = _fieldValue as String
            16 -> seasonId = _fieldValue as Int
            17 -> shareFrom = _fieldValue as String
            18 -> seasonTitle = _fieldValue as String
            19 -> from = _fieldValue as String
        }
    }

    return SharePlane(title, shareSubtitle, desc, cover,
        aid, bvid, shareTo, author,
        authorId, shortLink, playNumber, roomId,
        epId, areaName, authorFace, seasonId,
        shareFrom, seasonTitle, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareTo")
public fun ShareTo?.orDefault(): bilibili.polymer.app.search.v1.ShareTo = this ?: ShareTo.defaultInstance

private fun ShareTo.protoMergeImpl(plus: pbandk.Message?): ShareTo = (plus as? ShareTo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareTo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareTo {
    var dynamic = false
    var im = false
    var copy = false
    var more = false
    var wechat = false
    var weibo = false
    var wechatMonment = false
    var qq = false
    var qzone = false
    var facebook = false
    var line = false
    var messenger = false
    var whatsApp = false
    var twitter = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamic = _fieldValue as Boolean
            2 -> im = _fieldValue as Boolean
            3 -> copy = _fieldValue as Boolean
            4 -> more = _fieldValue as Boolean
            5 -> wechat = _fieldValue as Boolean
            6 -> weibo = _fieldValue as Boolean
            7 -> wechatMonment = _fieldValue as Boolean
            8 -> qq = _fieldValue as Boolean
            9 -> qzone = _fieldValue as Boolean
            10 -> facebook = _fieldValue as Boolean
            11 -> line = _fieldValue as Boolean
            12 -> messenger = _fieldValue as Boolean
            13 -> whatsApp = _fieldValue as Boolean
            14 -> twitter = _fieldValue as Boolean
        }
    }

    return ShareTo(dynamic, im, copy, more,
        wechat, weibo, wechatMonment, qq,
        qzone, facebook, line, messenger,
        whatsApp, twitter, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSpace")
public fun Space?.orDefault(): bilibili.polymer.app.search.v1.Space = this ?: Space.defaultInstance

private fun Space.protoMergeImpl(plus: pbandk.Message?): Space = (plus as? Space)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Space.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Space {
    var show = 0
    var textColor = ""
    var textColorNight = ""
    var text = ""
    var spaceUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> show = _fieldValue as Int
            2 -> textColor = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
            4 -> text = _fieldValue as String
            5 -> spaceUrl = _fieldValue as String
        }
    }

    return Space(show, textColor, textColorNight, text,
        spaceUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSportsMatchItem")
public fun SportsMatchItem?.orDefault(): bilibili.polymer.app.search.v1.SportsMatchItem = this ?: SportsMatchItem.defaultInstance

private fun SportsMatchItem.protoMergeImpl(plus: pbandk.Message?): SportsMatchItem = (plus as? SportsMatchItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SportsMatchItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SportsMatchItem {
    var matchId = 0L
    var seasonId = 0L
    var matchName = ""
    var img = ""
    var beginTimeDesc = ""
    var matchStatusDesc = ""
    var subContent = ""
    var subExtraIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> matchId = _fieldValue as Long
            2 -> seasonId = _fieldValue as Long
            3 -> matchName = _fieldValue as String
            4 -> img = _fieldValue as String
            5 -> beginTimeDesc = _fieldValue as String
            6 -> matchStatusDesc = _fieldValue as String
            7 -> subContent = _fieldValue as String
            8 -> subExtraIcon = _fieldValue as String
        }
    }

    return SportsMatchItem(matchId, seasonId, matchName, img,
        beginTimeDesc, matchStatusDesc, subContent, subExtraIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStat")
public fun Stat?.orDefault(): bilibili.polymer.app.search.v1.Stat = this ?: Stat.defaultInstance

private fun Stat.protoMergeImpl(plus: pbandk.Message?): Stat = (plus as? Stat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Stat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Stat {
    var play = 0
    var like = 0
    var reply = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> play = _fieldValue as Int
            2 -> like = _fieldValue as Int
            3 -> reply = _fieldValue as Int
        }
    }

    return Stat(play, like, reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTabInfo")
public fun TabInfo?.orDefault(): bilibili.polymer.app.search.v1.TabInfo = this ?: TabInfo.defaultInstance

private fun TabInfo.protoMergeImpl(plus: pbandk.Message?): TabInfo = (plus as? TabInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TabInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TabInfo {
    var tabName = ""
    var tabUrl = ""
    var sort = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabName = _fieldValue as String
            2 -> tabUrl = _fieldValue as String
            3 -> sort = _fieldValue as Int
        }
    }

    return TabInfo(tabName, tabUrl, sort, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextButton")
public fun TextButton?.orDefault(): bilibili.polymer.app.search.v1.TextButton = this ?: TextButton.defaultInstance

private fun TextButton.protoMergeImpl(plus: pbandk.Message?): TextButton = (plus as? TextButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextButton {
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return TextButton(text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextLabel")
public fun TextLabel?.orDefault(): bilibili.polymer.app.search.v1.TextLabel = this ?: TextLabel.defaultInstance

private fun TextLabel.protoMergeImpl(plus: pbandk.Message?): TextLabel = (plus as? TextLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextLabel {
    var text = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return TextLabel(text, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTexts")
public fun Texts?.orDefault(): bilibili.polymer.app.search.v1.Texts = this ?: Texts.defaultInstance

private fun Texts.protoMergeImpl(plus: pbandk.Message?): Texts = (plus as? Texts)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Texts.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Texts {
    var bookingText = ""
    var unbookingText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bookingText = _fieldValue as String
            2 -> unbookingText = _fieldValue as String
        }
    }

    return Texts(bookingText, unbookingText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePoint")
public fun ThreePoint?.orDefault(): bilibili.polymer.app.search.v1.ThreePoint = this ?: ThreePoint.defaultInstance

private fun ThreePoint.protoMergeImpl(plus: pbandk.Message?): ThreePoint = (plus as? ThreePoint)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePoint.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePoint {
    var type = ""
    var icon = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as String
            2 -> icon = _fieldValue as String
            3 -> title = _fieldValue as String
        }
    }

    return ThreePoint(type, icon, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePoint2")
public fun ThreePoint2?.orDefault(): bilibili.polymer.app.search.v1.ThreePoint2 = this ?: ThreePoint2.defaultInstance

private fun ThreePoint2.protoMergeImpl(plus: pbandk.Message?): ThreePoint2 = (plus as? ThreePoint2)?.let {
    it.copy(
        dislikeReasons = dislikeReasons + plus.dislikeReasons,
        feedbacks = feedbacks + plus.feedbacks,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePoint2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePoint2 {
    var dislikeReasons: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DislikeReason>? = null
    var feedbacks: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DislikeReason>? = null
    var watchLater = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dislikeReasons = (dislikeReasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DislikeReason> }
            2 -> feedbacks = (feedbacks ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DislikeReason> }
            3 -> watchLater = _fieldValue as Int
        }
    }

    return ThreePoint2(pbandk.ListWithSize.Builder.fixed(dislikeReasons), pbandk.ListWithSize.Builder.fixed(feedbacks), watchLater, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV2")
public fun ThreePointV2?.orDefault(): bilibili.polymer.app.search.v1.ThreePointV2 = this ?: ThreePointV2.defaultInstance

private fun ThreePointV2.protoMergeImpl(plus: pbandk.Message?): ThreePointV2 = (plus as? ThreePointV2)?.let {
    it.copy(
        reasons = reasons + plus.reasons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV2 {
    var title = ""
    var subtitle = ""
    var reasons: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DislikeReason>? = null
    var type = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> reasons = (reasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DislikeReason> }
            4 -> type = _fieldValue as String
            5 -> id = _fieldValue as Long
        }
    }

    return ThreePointV2(title, subtitle, pbandk.ListWithSize.Builder.fixed(reasons), type,
        id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV3")
public fun ThreePointV3?.orDefault(): bilibili.polymer.app.search.v1.ThreePointV3 = this ?: ThreePointV3.defaultInstance

private fun ThreePointV3.protoMergeImpl(plus: pbandk.Message?): ThreePointV3 = (plus as? ThreePointV3)?.let {
    it.copy(
        reasons = reasons + plus.reasons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV3 {
    var title = ""
    var selectedTitle = ""
    var subtitle = ""
    var reasons: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.DislikeReason>? = null
    var type = ""
    var id = 0L
    var selected = 0
    var icon = ""
    var selectedIcon = ""
    var url = ""
    var defaultId = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> selectedTitle = _fieldValue as String
            3 -> subtitle = _fieldValue as String
            4 -> reasons = (reasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.DislikeReason> }
            5 -> type = _fieldValue as String
            6 -> id = _fieldValue as Long
            7 -> selected = _fieldValue as Int
            8 -> icon = _fieldValue as String
            9 -> selectedIcon = _fieldValue as String
            10 -> url = _fieldValue as String
            11 -> defaultId = _fieldValue as Int
        }
    }

    return ThreePointV3(title, selectedTitle, subtitle, pbandk.ListWithSize.Builder.fixed(reasons),
        type, id, selected, icon,
        selectedIcon, url, defaultId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV4")
public fun ThreePointV4?.orDefault(): bilibili.polymer.app.search.v1.ThreePointV4 = this ?: ThreePointV4.defaultInstance

private fun ThreePointV4.protoMergeImpl(plus: pbandk.Message?): ThreePointV4 = (plus as? ThreePointV4)?.let {
    it.copy(
        sharePlane = sharePlane?.plus(plus.sharePlane) ?: plus.sharePlane,
        watchLater = watchLater?.plus(plus.watchLater) ?: plus.watchLater,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV4.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV4 {
    var sharePlane: bilibili.polymer.app.search.v1.SharePlane? = null
    var watchLater: bilibili.polymer.app.search.v1.WatchLater? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sharePlane = _fieldValue as bilibili.polymer.app.search.v1.SharePlane
            2 -> watchLater = _fieldValue as bilibili.polymer.app.search.v1.WatchLater
        }
    }

    return ThreePointV4(sharePlane, watchLater, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopGameUI")
public fun TopGameUI?.orDefault(): bilibili.polymer.app.search.v1.TopGameUI = this ?: TopGameUI.defaultInstance

private fun TopGameUI.protoMergeImpl(plus: pbandk.Message?): TopGameUI = (plus as? TopGameUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopGameUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopGameUI {
    var backgroundImage = ""
    var coverDefaultColor = ""
    var gaussianBlurValue = ""
    var maskColorValue = ""
    var maskOpacity = ""
    var moduleColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundImage = _fieldValue as String
            2 -> coverDefaultColor = _fieldValue as String
            3 -> gaussianBlurValue = _fieldValue as String
            4 -> maskColorValue = _fieldValue as String
            5 -> maskOpacity = _fieldValue as String
            6 -> moduleColor = _fieldValue as String
        }
    }

    return TopGameUI(backgroundImage, coverDefaultColor, gaussianBlurValue, maskColorValue,
        maskOpacity, moduleColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTrafficConfig")
public fun TrafficConfig?.orDefault(): bilibili.polymer.app.search.v1.TrafficConfig = this ?: TrafficConfig.defaultInstance

private fun TrafficConfig.protoMergeImpl(plus: pbandk.Message?): TrafficConfig = (plus as? TrafficConfig)?.let {
    it.copy(
        options = options + plus.options,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TrafficConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TrafficConfig {
    var title = ""
    var options: pbandk.ListWithSize.Builder<bilibili.polymer.app.search.v1.TrafficConfigOption>? = null
    var defaultOptionId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> options = (options ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.polymer.app.search.v1.TrafficConfigOption> }
            3 -> defaultOptionId = _fieldValue as Long
        }
    }

    return TrafficConfig(title, pbandk.ListWithSize.Builder.fixed(options), defaultOptionId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTrafficConfigOption")
public fun TrafficConfigOption?.orDefault(): bilibili.polymer.app.search.v1.TrafficConfigOption = this ?: TrafficConfigOption.defaultInstance

private fun TrafficConfigOption.protoMergeImpl(plus: pbandk.Message?): TrafficConfigOption = (plus as? TrafficConfigOption)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TrafficConfigOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TrafficConfigOption {
    var id = 0
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> text = _fieldValue as String
        }
    }

    return TrafficConfigOption(id, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpArgs")
public fun UpArgs?.orDefault(): bilibili.polymer.app.search.v1.UpArgs = this ?: UpArgs.defaultInstance

private fun UpArgs.protoMergeImpl(plus: pbandk.Message?): UpArgs = (plus as? UpArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpArgs {
    var upId = 0L
    var upName = ""
    var upFace = ""
    var selected = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upId = _fieldValue as Long
            2 -> upName = _fieldValue as String
            3 -> upFace = _fieldValue as String
            4 -> selected = _fieldValue as Int
        }
    }

    return UpArgs(upId, upName, upFace, selected, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpper")
public fun Upper?.orDefault(): bilibili.polymer.app.search.v1.Upper = this ?: Upper.defaultInstance

private fun Upper.protoMergeImpl(plus: pbandk.Message?): Upper = (plus as? Upper)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Upper.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Upper {
    var mid = 0L
    var title = ""
    var cover = ""
    var ptimeText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> ptimeText = _fieldValue as String
        }
    }

    return Upper(mid, title, cover, ptimeText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideo")
public fun Video?.orDefault(): bilibili.polymer.app.search.v1.Video = this ?: Video.defaultInstance

private fun Video.protoMergeImpl(plus: pbandk.Message?): Video = (plus as? Video)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Video.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Video {
    var bvid = ""
    var cid = 0L
    var shareSubtitle = ""
    var isHotLabel = false
    var page = 0
    var pageCount = 0
    var shortLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bvid = _fieldValue as String
            2 -> cid = _fieldValue as Long
            3 -> shareSubtitle = _fieldValue as String
            4 -> isHotLabel = _fieldValue as Boolean
            5 -> page = _fieldValue as Int
            6 -> pageCount = _fieldValue as Int
            7 -> shortLink = _fieldValue as String
        }
    }

    return Video(bvid, cid, shareSubtitle, isHotLabel,
        page, pageCount, shortLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipInfo")
public fun VipInfo?.orDefault(): bilibili.polymer.app.search.v1.VipInfo = this ?: VipInfo.defaultInstance

private fun VipInfo.protoMergeImpl(plus: pbandk.Message?): VipInfo = (plus as? VipInfo)?.let {
    it.copy(
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VipInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VipInfo {
    var type = 0
    var status = 0
    var dueDate = 0L
    var vipPayType = 0
    var themeType = 0
    var label: bilibili.polymer.app.search.v1.VipLabel? = null
    var avatarSubscript = 0
    var nicknameColor = ""
    var role = 0L
    var avatarSubscriptUrl = ""
    var tvVipStatus = 0
    var tvVipPayType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> status = _fieldValue as Int
            3 -> dueDate = _fieldValue as Long
            4 -> vipPayType = _fieldValue as Int
            5 -> themeType = _fieldValue as Int
            6 -> label = _fieldValue as bilibili.polymer.app.search.v1.VipLabel
            7 -> avatarSubscript = _fieldValue as Int
            8 -> nicknameColor = _fieldValue as String
            9 -> role = _fieldValue as Long
            10 -> avatarSubscriptUrl = _fieldValue as String
            11 -> tvVipStatus = _fieldValue as Int
            12 -> tvVipPayType = _fieldValue as Int
        }
    }

    return VipInfo(type, status, dueDate, vipPayType,
        themeType, label, avatarSubscript, nicknameColor,
        role, avatarSubscriptUrl, tvVipStatus, tvVipPayType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipLabel")
public fun VipLabel?.orDefault(): bilibili.polymer.app.search.v1.VipLabel = this ?: VipLabel.defaultInstance

private fun VipLabel.protoMergeImpl(plus: pbandk.Message?): VipLabel = (plus as? VipLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VipLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VipLabel {
    var path = ""
    var text = ""
    var labelTheme = ""
    var textColor = ""
    var bgStyle = 0
    var bgColor = ""
    var borderColor = ""
    var useImgLabel = false
    var imgLabelUriHans = ""
    var imgLabelUriHant = ""
    var imgLabelUriHansStatic = ""
    var imgLabelUriHantStatic = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> path = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> labelTheme = _fieldValue as String
            4 -> textColor = _fieldValue as String
            5 -> bgStyle = _fieldValue as Int
            6 -> bgColor = _fieldValue as String
            7 -> borderColor = _fieldValue as String
            8 -> useImgLabel = _fieldValue as Boolean
            9 -> imgLabelUriHans = _fieldValue as String
            10 -> imgLabelUriHant = _fieldValue as String
            11 -> imgLabelUriHansStatic = _fieldValue as String
            12 -> imgLabelUriHantStatic = _fieldValue as String
        }
    }

    return VipLabel(path, text, labelTheme, textColor,
        bgStyle, bgColor, borderColor, useImgLabel,
        imgLabelUriHans, imgLabelUriHant, imgLabelUriHansStatic, imgLabelUriHantStatic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWatchButton")
public fun WatchButton?.orDefault(): bilibili.polymer.app.search.v1.WatchButton = this ?: WatchButton.defaultInstance

private fun WatchButton.protoMergeImpl(plus: pbandk.Message?): WatchButton = (plus as? WatchButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WatchButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WatchButton {
    var title = ""
    var link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> link = _fieldValue as String
        }
    }

    return WatchButton(title, link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWatchedShow")
public fun WatchedShow?.orDefault(): bilibili.polymer.app.search.v1.WatchedShow = this ?: WatchedShow.defaultInstance

private fun WatchedShow.protoMergeImpl(plus: pbandk.Message?): WatchedShow = (plus as? WatchedShow)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WatchedShow.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WatchedShow {
    var switch = false
    var num = 0L
    var textSmall = ""
    var textLarge = ""
    var icon = ""
    var iconLocation = ""
    var iconWeb = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> switch = _fieldValue as Boolean
            2 -> num = _fieldValue as Long
            3 -> textSmall = _fieldValue as String
            4 -> textLarge = _fieldValue as String
            5 -> icon = _fieldValue as String
            6 -> iconLocation = _fieldValue as String
            7 -> iconWeb = _fieldValue as String
        }
    }

    return WatchedShow(switch, num, textSmall, textLarge,
        icon, iconLocation, iconWeb, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWatchLater")
public fun WatchLater?.orDefault(): bilibili.polymer.app.search.v1.WatchLater = this ?: WatchLater.defaultInstance

private fun WatchLater.protoMergeImpl(plus: pbandk.Message?): WatchLater = (plus as? WatchLater)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WatchLater.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WatchLater {
    var aid = 0L
    var bvid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
        }
    }

    return WatchLater(aid, bvid, unknownFields)
}
