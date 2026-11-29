@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.interfaces.v1

@pbandk.Export
public sealed class ButType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.interfaces.v1.ButType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ButType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object BUT_INVALID : ButType(0, "BUT_INVALID")
    public object BUT_REDIRECT : ButType(1, "BUT_REDIRECT")
    public object BUT_LIKE : ButType(2, "BUT_LIKE")
    public class UNRECOGNIZED(value: Int) : ButType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.interfaces.v1.ButType> {
        public val values: List<bilibili.app.interfaces.v1.ButType> by lazy { listOf(BUT_INVALID, BUT_REDIRECT, BUT_LIKE) }
        override fun fromValue(value: Int): bilibili.app.interfaces.v1.ButType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.interfaces.v1.ButType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ButType with name: $name")
    }
}

@pbandk.Export
public sealed class TabType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.interfaces.v1.TabType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TabType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TAB_INVALID : TabType(0, "TAB_INVALID")
    public object TAB_OGV_DETAIL : TabType(6, "TAB_OGV_DETAIL")
    public object TAB_OGV_REPLY : TabType(7, "TAB_OGV_REPLY")
    public object TAB_FEED_BID : TabType(8, "TAB_FEED_BID")
    public object TAB_FEED_SMALL : TabType(9, "TAB_FEED_SMALL")
    public class UNRECOGNIZED(value: Int) : TabType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.interfaces.v1.TabType> {
        public val values: List<bilibili.app.interfaces.v1.TabType> by lazy { listOf(TAB_INVALID, TAB_OGV_DETAIL, TAB_OGV_REPLY, TAB_FEED_BID, TAB_FEED_SMALL) }
        override fun fromValue(value: Int): bilibili.app.interfaces.v1.TabType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.interfaces.v1.TabType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TabType with name: $name")
    }
}

@pbandk.Export
public data class BigItem(
    val title: String = "",
    val coverImageUri: String = "",
    val uri: String = "",
    val coverRightText: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Long = 0L,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Long = 0L,
    val userCard: bilibili.app.interfaces.v1.UserCard? = null,
    val likeButton: bilibili.app.interfaces.v1.LikeButton? = null,
    val param: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.BigItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.BigItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.BigItem> {
        public val defaultInstance: bilibili.app.interfaces.v1.BigItem by lazy { bilibili.app.interfaces.v1.BigItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.BigItem = bilibili.app.interfaces.v1.BigItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.BigItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.BigItem",
            messageClass = bilibili.app.interfaces.v1.BigItem::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.BigItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_image_uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverImageUri",
                        value = bilibili.app.interfaces.v1.BigItem::coverImageUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.BigItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.interfaces.v1.BigItem::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.interfaces.v1.BigItem::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.interfaces.v1.BigItem::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.interfaces.v1.BigItem::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.interfaces.v1.BigItem::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_card",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.UserCard.Companion),
                        jsonName = "userCard",
                        value = bilibili.app.interfaces.v1.BigItem::userCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_button",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.LikeButton.Companion),
                        jsonName = "likeButton",
                        value = bilibili.app.interfaces.v1.BigItem::likeButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "param",
                        value = bilibili.app.interfaces.v1.BigItem::param
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val title: String = "",
    val link: String = "",
    val id: String = "",
    val icon: Long = 0L,
    val butType: bilibili.app.interfaces.v1.ButType = bilibili.app.interfaces.v1.ButType.fromValue(0),
    val followState: Int = 0,
    val hasTitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Button> {
        public val defaultInstance: bilibili.app.interfaces.v1.Button by lazy { bilibili.app.interfaces.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Button = bilibili.app.interfaces.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Button",
            messageClass = bilibili.app.interfaces.v1.Button::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.Button::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.app.interfaces.v1.Button::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.app.interfaces.v1.Button::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "icon",
                        value = bilibili.app.interfaces.v1.Button::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "but_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.interfaces.v1.ButType.Companion),
                        jsonName = "butType",
                        value = bilibili.app.interfaces.v1.Button::butType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_state",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "followState",
                        value = bilibili.app.interfaces.v1.Button::followState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hasTitle",
                        value = bilibili.app.interfaces.v1.Button::hasTitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Cast(
    val person: List<bilibili.app.interfaces.v1.MediaPerson> = emptyList(),
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Cast = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Cast> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Cast> {
        public val defaultInstance: bilibili.app.interfaces.v1.Cast by lazy { bilibili.app.interfaces.v1.Cast() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Cast = bilibili.app.interfaces.v1.Cast.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Cast> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Cast",
            messageClass = bilibili.app.interfaces.v1.Cast::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "person",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.MediaPerson>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.MediaPerson.Companion)),
                        jsonName = "person",
                        value = bilibili.app.interfaces.v1.Cast::person
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.Cast::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ChannelInfo(
    val channelId: Long = 0L,
    val subscribed: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.ChannelInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ChannelInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.ChannelInfo> {
        public val defaultInstance: bilibili.app.interfaces.v1.ChannelInfo by lazy { bilibili.app.interfaces.v1.ChannelInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.ChannelInfo = bilibili.app.interfaces.v1.ChannelInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ChannelInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.ChannelInfo",
            messageClass = bilibili.app.interfaces.v1.ChannelInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "channelId",
                        value = bilibili.app.interfaces.v1.ChannelInfo::channelId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subscribed",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "subscribed",
                        value = bilibili.app.interfaces.v1.ChannelInfo::subscribed
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeButton(
    val aid: Long = 0L,
    val count: Int = 0,
    val showCount: Boolean = false,
    val event: String = "",
    val selected: Int = 0,
    val eventV2: String = "",
    val likeResource: bilibili.app.interfaces.v1.LikeButtonResource? = null,
    val disLikeResource: bilibili.app.interfaces.v1.LikeButtonResource? = null,
    val likeNightResource: bilibili.app.interfaces.v1.LikeButtonResource? = null,
    val disLikeNightResource: bilibili.app.interfaces.v1.LikeButtonResource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.LikeButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.LikeButton> {
        public val defaultInstance: bilibili.app.interfaces.v1.LikeButton by lazy { bilibili.app.interfaces.v1.LikeButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.LikeButton = bilibili.app.interfaces.v1.LikeButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.LikeButton",
            messageClass = bilibili.app.interfaces.v1.LikeButton::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.interfaces.v1.LikeButton::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "count",
                        value = bilibili.app.interfaces.v1.LikeButton::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_count",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showCount",
                        value = bilibili.app.interfaces.v1.LikeButton::showCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.app.interfaces.v1.LikeButton::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.app.interfaces.v1.LikeButton::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.app.interfaces.v1.LikeButton::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_resource",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.LikeButtonResource.Companion),
                        jsonName = "likeResource",
                        value = bilibili.app.interfaces.v1.LikeButton::likeResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dis_like_resource",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.LikeButtonResource.Companion),
                        jsonName = "disLikeResource",
                        value = bilibili.app.interfaces.v1.LikeButton::disLikeResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_night_resource",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.LikeButtonResource.Companion),
                        jsonName = "likeNightResource",
                        value = bilibili.app.interfaces.v1.LikeButton::likeNightResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dis_like_night_resource",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.LikeButtonResource.Companion),
                        jsonName = "disLikeNightResource",
                        value = bilibili.app.interfaces.v1.LikeButton::disLikeNightResource
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeButtonResource(
    val url: String = "",
    val hash: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.LikeButtonResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeButtonResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.LikeButtonResource> {
        public val defaultInstance: bilibili.app.interfaces.v1.LikeButtonResource by lazy { bilibili.app.interfaces.v1.LikeButtonResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.LikeButtonResource = bilibili.app.interfaces.v1.LikeButtonResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeButtonResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.LikeButtonResource",
            messageClass = bilibili.app.interfaces.v1.LikeButtonResource::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.interfaces.v1.LikeButtonResource::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hash",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hash",
                        value = bilibili.app.interfaces.v1.LikeButtonResource::hash
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeCard(
    val like: Long = 0L,
    val isFollow: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.LikeCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.LikeCard> {
        public val defaultInstance: bilibili.app.interfaces.v1.LikeCard by lazy { bilibili.app.interfaces.v1.LikeCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.LikeCard = bilibili.app.interfaces.v1.LikeCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LikeCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.LikeCard",
            messageClass = bilibili.app.interfaces.v1.LikeCard::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "like",
                        value = bilibili.app.interfaces.v1.LikeCard::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFollow",
                        value = bilibili.app.interfaces.v1.LikeCard::isFollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaCard(
    val cover: String = "",
    val curTitle: String = "",
    val style: String = "",
    val label: String = "",
    val butFirst: bilibili.app.interfaces.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaCard> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaCard by lazy { bilibili.app.interfaces.v1.MediaCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaCard = bilibili.app.interfaces.v1.MediaCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaCard",
            messageClass = bilibili.app.interfaces.v1.MediaCard::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.MediaCard::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cur_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "curTitle",
                        value = bilibili.app.interfaces.v1.MediaCard::curTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "style",
                        value = bilibili.app.interfaces.v1.MediaCard::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.app.interfaces.v1.MediaCard::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "but_first",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Button.Companion),
                        jsonName = "butFirst",
                        value = bilibili.app.interfaces.v1.MediaCard::butFirst
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaCommentReply(
    val errMsg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaCommentReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCommentReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaCommentReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaCommentReply by lazy { bilibili.app.interfaces.v1.MediaCommentReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaCommentReply = bilibili.app.interfaces.v1.MediaCommentReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCommentReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaCommentReply",
            messageClass = bilibili.app.interfaces.v1.MediaCommentReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "err_msg",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "errMsg",
                        value = bilibili.app.interfaces.v1.MediaCommentReply::errMsg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaCommentReq(
    val id: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaCommentReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCommentReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaCommentReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaCommentReq by lazy { bilibili.app.interfaces.v1.MediaCommentReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaCommentReq = bilibili.app.interfaces.v1.MediaCommentReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaCommentReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaCommentReq",
            messageClass = bilibili.app.interfaces.v1.MediaCommentReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.app.interfaces.v1.MediaCommentReq::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaDetailReply(
    val cast: bilibili.app.interfaces.v1.Cast? = null,
    val staff: bilibili.app.interfaces.v1.Staff? = null,
    val overview: bilibili.app.interfaces.v1.Overview? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaDetailReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaDetailReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaDetailReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaDetailReply by lazy { bilibili.app.interfaces.v1.MediaDetailReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaDetailReply = bilibili.app.interfaces.v1.MediaDetailReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaDetailReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaDetailReply",
            messageClass = bilibili.app.interfaces.v1.MediaDetailReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cast",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Cast.Companion),
                        jsonName = "cast",
                        value = bilibili.app.interfaces.v1.MediaDetailReply::cast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Staff.Companion),
                        jsonName = "staff",
                        value = bilibili.app.interfaces.v1.MediaDetailReply::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "overview",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Overview.Companion),
                        jsonName = "overview",
                        value = bilibili.app.interfaces.v1.MediaDetailReply::overview
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaDetailReq(
    val bizId: Long = 0L,
    val bizType: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaDetailReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaDetailReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaDetailReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaDetailReq by lazy { bilibili.app.interfaces.v1.MediaDetailReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaDetailReq = bilibili.app.interfaces.v1.MediaDetailReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaDetailReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaDetailReq",
            messageClass = bilibili.app.interfaces.v1.MediaDetailReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.app.interfaces.v1.MediaDetailReq::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizType",
                        value = bilibili.app.interfaces.v1.MediaDetailReq::bizType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaFollowReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaFollowReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaFollowReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaFollowReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaFollowReply by lazy { bilibili.app.interfaces.v1.MediaFollowReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaFollowReply = bilibili.app.interfaces.v1.MediaFollowReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaFollowReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaFollowReply",
            messageClass = bilibili.app.interfaces.v1.MediaFollowReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class MediaFollowReq(
    val id: String = "",
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaFollowReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaFollowReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaFollowReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaFollowReq by lazy { bilibili.app.interfaces.v1.MediaFollowReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaFollowReq = bilibili.app.interfaces.v1.MediaFollowReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaFollowReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaFollowReq",
            messageClass = bilibili.app.interfaces.v1.MediaFollowReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.app.interfaces.v1.MediaFollowReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.interfaces.v1.MediaFollowReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaPerson(
    val realName: String = "",
    val squareUrl: String = "",
    val character: String = "",
    val personId: Long = 0L,
    val type: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaPerson = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaPerson> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaPerson> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaPerson by lazy { bilibili.app.interfaces.v1.MediaPerson() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaPerson = bilibili.app.interfaces.v1.MediaPerson.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaPerson> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaPerson",
            messageClass = bilibili.app.interfaces.v1.MediaPerson::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "real_name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "realName",
                        value = bilibili.app.interfaces.v1.MediaPerson::realName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "square_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "squareUrl",
                        value = bilibili.app.interfaces.v1.MediaPerson::squareUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "character",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "character",
                        value = bilibili.app.interfaces.v1.MediaPerson::character
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "person_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "personId",
                        value = bilibili.app.interfaces.v1.MediaPerson::personId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.interfaces.v1.MediaPerson::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaRelationReply(
    val offset: String = "",
    val hasMore: Boolean = false,
    val list: List<bilibili.app.interfaces.v1.SmallItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaRelationReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaRelationReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaRelationReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaRelationReply by lazy { bilibili.app.interfaces.v1.MediaRelationReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaRelationReply = bilibili.app.interfaces.v1.MediaRelationReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaRelationReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaRelationReply",
            messageClass = bilibili.app.interfaces.v1.MediaRelationReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.interfaces.v1.MediaRelationReply::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.interfaces.v1.MediaRelationReply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.SmallItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.SmallItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.interfaces.v1.MediaRelationReply::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaRelationReq(
    val bizId: Long = 0L,
    val bizType: Long = 0L,
    val feedId: Long = 0L,
    val offset: String = "",
    val ps: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaRelationReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaRelationReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaRelationReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaRelationReq by lazy { bilibili.app.interfaces.v1.MediaRelationReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaRelationReq = bilibili.app.interfaces.v1.MediaRelationReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaRelationReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaRelationReq",
            messageClass = bilibili.app.interfaces.v1.MediaRelationReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.app.interfaces.v1.MediaRelationReq::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizType",
                        value = bilibili.app.interfaces.v1.MediaRelationReq::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feed_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "feedId",
                        value = bilibili.app.interfaces.v1.MediaRelationReq::feedId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.interfaces.v1.MediaRelationReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.app.interfaces.v1.MediaRelationReq::ps
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaTabReply(
    val mediaCard: bilibili.app.interfaces.v1.MediaCard? = null,
    val tab: List<bilibili.app.interfaces.v1.ShowTab> = emptyList(),
    val defaultTabIndex: Long = 0L,
    val channelInfo: bilibili.app.interfaces.v1.ChannelInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaTabReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaTabReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaTabReply by lazy { bilibili.app.interfaces.v1.MediaTabReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaTabReply = bilibili.app.interfaces.v1.MediaTabReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaTabReply",
            messageClass = bilibili.app.interfaces.v1.MediaTabReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "media_card",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.MediaCard.Companion),
                        jsonName = "mediaCard",
                        value = bilibili.app.interfaces.v1.MediaTabReply::mediaCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.ShowTab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.ShowTab.Companion)),
                        jsonName = "tab",
                        value = bilibili.app.interfaces.v1.MediaTabReply::tab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_tab_index",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "defaultTabIndex",
                        value = bilibili.app.interfaces.v1.MediaTabReply::defaultTabIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_info",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.ChannelInfo.Companion),
                        jsonName = "channelInfo",
                        value = bilibili.app.interfaces.v1.MediaTabReply::channelInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaTabReq(
    val bizId: Long = 0L,
    val bizType: Long = 0L,
    val source: String = "",
    val spmid: String = "",
    val args: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaTabReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaTabReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaTabReq by lazy { bilibili.app.interfaces.v1.MediaTabReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaTabReq = bilibili.app.interfaces.v1.MediaTabReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaTabReq",
            messageClass = bilibili.app.interfaces.v1.MediaTabReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.app.interfaces.v1.MediaTabReq::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizType",
                        value = bilibili.app.interfaces.v1.MediaTabReq::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "source",
                        value = bilibili.app.interfaces.v1.MediaTabReq::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.interfaces.v1.MediaTabReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "args",
                        value = bilibili.app.interfaces.v1.MediaTabReq::args
                    )
                )
            }
        )
    }

    public data class ArgsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry> {
            public val defaultInstance: bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry by lazy { bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry = bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.interface.v1.MediaTabReq.ArgsEntry",
                messageClass = bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class MediaVideoReply(
    val offset: String = "",
    val hasMore: Boolean = false,
    val list: List<bilibili.app.interfaces.v1.BigItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaVideoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaVideoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaVideoReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaVideoReply by lazy { bilibili.app.interfaces.v1.MediaVideoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaVideoReply = bilibili.app.interfaces.v1.MediaVideoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaVideoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaVideoReply",
            messageClass = bilibili.app.interfaces.v1.MediaVideoReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.interfaces.v1.MediaVideoReply::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.interfaces.v1.MediaVideoReply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.BigItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.BigItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.interfaces.v1.MediaVideoReply::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MediaVideoReq(
    val bizId: Long = 0L,
    val bizType: Long = 0L,
    val feedId: Long = 0L,
    val offset: String = "",
    val ps: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.MediaVideoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaVideoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.MediaVideoReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.MediaVideoReq by lazy { bilibili.app.interfaces.v1.MediaVideoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.MediaVideoReq = bilibili.app.interfaces.v1.MediaVideoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.MediaVideoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.MediaVideoReq",
            messageClass = bilibili.app.interfaces.v1.MediaVideoReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.app.interfaces.v1.MediaVideoReq::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizType",
                        value = bilibili.app.interfaces.v1.MediaVideoReq::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feed_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "feedId",
                        value = bilibili.app.interfaces.v1.MediaVideoReq::feedId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.interfaces.v1.MediaVideoReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ps",
                        value = bilibili.app.interfaces.v1.MediaVideoReq::ps
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Overview(
    val title: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Overview = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Overview> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Overview> {
        public val defaultInstance: bilibili.app.interfaces.v1.Overview by lazy { bilibili.app.interfaces.v1.Overview() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Overview = bilibili.app.interfaces.v1.Overview.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Overview> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Overview",
            messageClass = bilibili.app.interfaces.v1.Overview::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.Overview::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.interfaces.v1.Overview::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShowTab(
    val tabType: bilibili.app.interfaces.v1.TabType = bilibili.app.interfaces.v1.TabType.fromValue(0),
    val title: String = "",
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.ShowTab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ShowTab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.ShowTab> {
        public val defaultInstance: bilibili.app.interfaces.v1.ShowTab by lazy { bilibili.app.interfaces.v1.ShowTab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.ShowTab = bilibili.app.interfaces.v1.ShowTab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ShowTab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.ShowTab",
            messageClass = bilibili.app.interfaces.v1.ShowTab::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.interfaces.v1.TabType.Companion),
                        jsonName = "tabType",
                        value = bilibili.app.interfaces.v1.ShowTab::tabType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.ShowTab::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.interfaces.v1.ShowTab::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallItem(
    val title: String = "",
    val coverImageUri: String = "",
    val uri: String = "",
    val coverRightText: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Long = 0L,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Long = 0L,
    val param: Long = 0L,
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SmallItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SmallItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SmallItem> {
        public val defaultInstance: bilibili.app.interfaces.v1.SmallItem by lazy { bilibili.app.interfaces.v1.SmallItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SmallItem = bilibili.app.interfaces.v1.SmallItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SmallItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SmallItem",
            messageClass = bilibili.app.interfaces.v1.SmallItem::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.SmallItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_image_uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverImageUri",
                        value = bilibili.app.interfaces.v1.SmallItem::coverImageUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.SmallItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.interfaces.v1.SmallItem::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.interfaces.v1.SmallItem::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.interfaces.v1.SmallItem::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.interfaces.v1.SmallItem::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.interfaces.v1.SmallItem::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "param",
                        value = bilibili.app.interfaces.v1.SmallItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.SmallItem::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Staff(
    val title: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Staff = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Staff> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Staff> {
        public val defaultInstance: bilibili.app.interfaces.v1.Staff by lazy { bilibili.app.interfaces.v1.Staff() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Staff = bilibili.app.interfaces.v1.Staff.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Staff> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Staff",
            messageClass = bilibili.app.interfaces.v1.Staff::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.Staff::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.interfaces.v1.Staff::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserCard(
    val userName: String = "",
    val userFace: String = "",
    val userUrl: String = "",
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.UserCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.UserCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.UserCard> {
        public val defaultInstance: bilibili.app.interfaces.v1.UserCard by lazy { bilibili.app.interfaces.v1.UserCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.UserCard = bilibili.app.interfaces.v1.UserCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.UserCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.UserCard",
            messageClass = bilibili.app.interfaces.v1.UserCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "userName",
                        value = bilibili.app.interfaces.v1.UserCard::userName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_face",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "userFace",
                        value = bilibili.app.interfaces.v1.UserCard::userFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "userUrl",
                        value = bilibili.app.interfaces.v1.UserCard::userUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.UserCard::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForBigItem")
public fun BigItem?.orDefault(): bilibili.app.interfaces.v1.BigItem = this ?: BigItem.defaultInstance

private fun BigItem.protoMergeImpl(plus: pbandk.Message?): BigItem = (plus as? BigItem)?.let {
    it.copy(
        userCard = userCard?.plus(plus.userCard) ?: plus.userCard,
        likeButton = likeButton?.plus(plus.likeButton) ?: plus.likeButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BigItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BigItem {
    var title = ""
    var coverImageUri = ""
    var uri = ""
    var coverRightText = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0L
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0L
    var userCard: bilibili.app.interfaces.v1.UserCard? = null
    var likeButton: bilibili.app.interfaces.v1.LikeButton? = null
    var param = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> coverImageUri = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> coverRightText = _fieldValue as String
            5 -> coverLeftText1 = _fieldValue as String
            6 -> coverLeftIcon1 = _fieldValue as Long
            7 -> coverLeftText2 = _fieldValue as String
            8 -> coverLeftIcon2 = _fieldValue as Long
            9 -> userCard = _fieldValue as bilibili.app.interfaces.v1.UserCard
            10 -> likeButton = _fieldValue as bilibili.app.interfaces.v1.LikeButton
            11 -> param = _fieldValue as Long
        }
    }

    return BigItem(title, coverImageUri, uri, coverRightText,
        coverLeftText1, coverLeftIcon1, coverLeftText2, coverLeftIcon2,
        userCard, likeButton, param, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.app.interfaces.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var title = ""
    var link = ""
    var id = ""
    var icon = 0L
    var butType: bilibili.app.interfaces.v1.ButType = bilibili.app.interfaces.v1.ButType.fromValue(0)
    var followState = 0
    var hasTitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> link = _fieldValue as String
            3 -> id = _fieldValue as String
            4 -> icon = _fieldValue as Long
            5 -> butType = _fieldValue as bilibili.app.interfaces.v1.ButType
            6 -> followState = _fieldValue as Int
            7 -> hasTitle = _fieldValue as String
        }
    }

    return Button(title, link, id, icon,
        butType, followState, hasTitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCast")
public fun Cast?.orDefault(): bilibili.app.interfaces.v1.Cast = this ?: Cast.defaultInstance

private fun Cast.protoMergeImpl(plus: pbandk.Message?): Cast = (plus as? Cast)?.let {
    it.copy(
        person = person + plus.person,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Cast.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Cast {
    var person: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.MediaPerson>? = null
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> person = (person ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.MediaPerson> }
            2 -> title = _fieldValue as String
        }
    }

    return Cast(pbandk.ListWithSize.Builder.fixed(person), title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChannelInfo")
public fun ChannelInfo?.orDefault(): bilibili.app.interfaces.v1.ChannelInfo = this ?: ChannelInfo.defaultInstance

private fun ChannelInfo.protoMergeImpl(plus: pbandk.Message?): ChannelInfo = (plus as? ChannelInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ChannelInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ChannelInfo {
    var channelId = 0L
    var subscribed = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> channelId = _fieldValue as Long
            2 -> subscribed = _fieldValue as Boolean
        }
    }

    return ChannelInfo(channelId, subscribed, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeButton")
public fun LikeButton?.orDefault(): bilibili.app.interfaces.v1.LikeButton = this ?: LikeButton.defaultInstance

private fun LikeButton.protoMergeImpl(plus: pbandk.Message?): LikeButton = (plus as? LikeButton)?.let {
    it.copy(
        likeResource = likeResource?.plus(plus.likeResource) ?: plus.likeResource,
        disLikeResource = disLikeResource?.plus(plus.disLikeResource) ?: plus.disLikeResource,
        likeNightResource = likeNightResource?.plus(plus.likeNightResource) ?: plus.likeNightResource,
        disLikeNightResource = disLikeNightResource?.plus(plus.disLikeNightResource) ?: plus.disLikeNightResource,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeButton {
    var aid = 0L
    var count = 0
    var showCount = false
    var event = ""
    var selected = 0
    var eventV2 = ""
    var likeResource: bilibili.app.interfaces.v1.LikeButtonResource? = null
    var disLikeResource: bilibili.app.interfaces.v1.LikeButtonResource? = null
    var likeNightResource: bilibili.app.interfaces.v1.LikeButtonResource? = null
    var disLikeNightResource: bilibili.app.interfaces.v1.LikeButtonResource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> count = _fieldValue as Int
            3 -> showCount = _fieldValue as Boolean
            4 -> event = _fieldValue as String
            5 -> selected = _fieldValue as Int
            6 -> eventV2 = _fieldValue as String
            7 -> likeResource = _fieldValue as bilibili.app.interfaces.v1.LikeButtonResource
            8 -> disLikeResource = _fieldValue as bilibili.app.interfaces.v1.LikeButtonResource
            9 -> likeNightResource = _fieldValue as bilibili.app.interfaces.v1.LikeButtonResource
            10 -> disLikeNightResource = _fieldValue as bilibili.app.interfaces.v1.LikeButtonResource
        }
    }

    return LikeButton(aid, count, showCount, event,
        selected, eventV2, likeResource, disLikeResource,
        likeNightResource, disLikeNightResource, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeButtonResource")
public fun LikeButtonResource?.orDefault(): bilibili.app.interfaces.v1.LikeButtonResource = this ?: LikeButtonResource.defaultInstance

private fun LikeButtonResource.protoMergeImpl(plus: pbandk.Message?): LikeButtonResource = (plus as? LikeButtonResource)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeButtonResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeButtonResource {
    var url = ""
    var hash = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> hash = _fieldValue as String
        }
    }

    return LikeButtonResource(url, hash, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeCard")
public fun LikeCard?.orDefault(): bilibili.app.interfaces.v1.LikeCard = this ?: LikeCard.defaultInstance

private fun LikeCard.protoMergeImpl(plus: pbandk.Message?): LikeCard = (plus as? LikeCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeCard {
    var like = 0L
    var isFollow = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> like = _fieldValue as Long
            2 -> isFollow = _fieldValue as Boolean
        }
    }

    return LikeCard(like, isFollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaCard")
public fun MediaCard?.orDefault(): bilibili.app.interfaces.v1.MediaCard = this ?: MediaCard.defaultInstance

private fun MediaCard.protoMergeImpl(plus: pbandk.Message?): MediaCard = (plus as? MediaCard)?.let {
    it.copy(
        butFirst = butFirst?.plus(plus.butFirst) ?: plus.butFirst,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaCard {
    var cover = ""
    var curTitle = ""
    var style = ""
    var label = ""
    var butFirst: bilibili.app.interfaces.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> curTitle = _fieldValue as String
            3 -> style = _fieldValue as String
            4 -> label = _fieldValue as String
            5 -> butFirst = _fieldValue as bilibili.app.interfaces.v1.Button
        }
    }

    return MediaCard(cover, curTitle, style, label,
        butFirst, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaCommentReply")
public fun MediaCommentReply?.orDefault(): bilibili.app.interfaces.v1.MediaCommentReply = this ?: MediaCommentReply.defaultInstance

private fun MediaCommentReply.protoMergeImpl(plus: pbandk.Message?): MediaCommentReply = (plus as? MediaCommentReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaCommentReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaCommentReply {
    var errMsg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> errMsg = _fieldValue as String
        }
    }

    return MediaCommentReply(errMsg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaCommentReq")
public fun MediaCommentReq?.orDefault(): bilibili.app.interfaces.v1.MediaCommentReq = this ?: MediaCommentReq.defaultInstance

private fun MediaCommentReq.protoMergeImpl(plus: pbandk.Message?): MediaCommentReq = (plus as? MediaCommentReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaCommentReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaCommentReq {
    var id = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as String
        }
    }

    return MediaCommentReq(id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaDetailReply")
public fun MediaDetailReply?.orDefault(): bilibili.app.interfaces.v1.MediaDetailReply = this ?: MediaDetailReply.defaultInstance

private fun MediaDetailReply.protoMergeImpl(plus: pbandk.Message?): MediaDetailReply = (plus as? MediaDetailReply)?.let {
    it.copy(
        cast = cast?.plus(plus.cast) ?: plus.cast,
        staff = staff?.plus(plus.staff) ?: plus.staff,
        overview = overview?.plus(plus.overview) ?: plus.overview,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaDetailReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaDetailReply {
    var cast: bilibili.app.interfaces.v1.Cast? = null
    var staff: bilibili.app.interfaces.v1.Staff? = null
    var overview: bilibili.app.interfaces.v1.Overview? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cast = _fieldValue as bilibili.app.interfaces.v1.Cast
            2 -> staff = _fieldValue as bilibili.app.interfaces.v1.Staff
            3 -> overview = _fieldValue as bilibili.app.interfaces.v1.Overview
        }
    }

    return MediaDetailReply(cast, staff, overview, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaDetailReq")
public fun MediaDetailReq?.orDefault(): bilibili.app.interfaces.v1.MediaDetailReq = this ?: MediaDetailReq.defaultInstance

private fun MediaDetailReq.protoMergeImpl(plus: pbandk.Message?): MediaDetailReq = (plus as? MediaDetailReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaDetailReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaDetailReq {
    var bizId = 0L
    var bizType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizId = _fieldValue as Long
            2 -> bizType = _fieldValue as Long
        }
    }

    return MediaDetailReq(bizId, bizType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaFollowReply")
public fun MediaFollowReply?.orDefault(): bilibili.app.interfaces.v1.MediaFollowReply = this ?: MediaFollowReply.defaultInstance

private fun MediaFollowReply.protoMergeImpl(plus: pbandk.Message?): MediaFollowReply = (plus as? MediaFollowReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaFollowReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaFollowReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return MediaFollowReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaFollowReq")
public fun MediaFollowReq?.orDefault(): bilibili.app.interfaces.v1.MediaFollowReq = this ?: MediaFollowReq.defaultInstance

private fun MediaFollowReq.protoMergeImpl(plus: pbandk.Message?): MediaFollowReq = (plus as? MediaFollowReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaFollowReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaFollowReq {
    var id = ""
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as String
            2 -> type = _fieldValue as Int
        }
    }

    return MediaFollowReq(id, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaPerson")
public fun MediaPerson?.orDefault(): bilibili.app.interfaces.v1.MediaPerson = this ?: MediaPerson.defaultInstance

private fun MediaPerson.protoMergeImpl(plus: pbandk.Message?): MediaPerson = (plus as? MediaPerson)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaPerson.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaPerson {
    var realName = ""
    var squareUrl = ""
    var character = ""
    var personId = 0L
    var type = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> realName = _fieldValue as String
            2 -> squareUrl = _fieldValue as String
            3 -> character = _fieldValue as String
            4 -> personId = _fieldValue as Long
            5 -> type = _fieldValue as String
        }
    }

    return MediaPerson(realName, squareUrl, character, personId,
        type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaRelationReply")
public fun MediaRelationReply?.orDefault(): bilibili.app.interfaces.v1.MediaRelationReply = this ?: MediaRelationReply.defaultInstance

private fun MediaRelationReply.protoMergeImpl(plus: pbandk.Message?): MediaRelationReply = (plus as? MediaRelationReply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaRelationReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaRelationReply {
    var offset = ""
    var hasMore = false
    var list: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.SmallItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> offset = _fieldValue as String
            2 -> hasMore = _fieldValue as Boolean
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.SmallItem> }
        }
    }

    return MediaRelationReply(offset, hasMore, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaRelationReq")
public fun MediaRelationReq?.orDefault(): bilibili.app.interfaces.v1.MediaRelationReq = this ?: MediaRelationReq.defaultInstance

private fun MediaRelationReq.protoMergeImpl(plus: pbandk.Message?): MediaRelationReq = (plus as? MediaRelationReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaRelationReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaRelationReq {
    var bizId = 0L
    var bizType = 0L
    var feedId = 0L
    var offset = ""
    var ps = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizId = _fieldValue as Long
            2 -> bizType = _fieldValue as Long
            3 -> feedId = _fieldValue as Long
            5 -> offset = _fieldValue as String
            6 -> ps = _fieldValue as Int
        }
    }

    return MediaRelationReq(bizId, bizType, feedId, offset,
        ps, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaTabReply")
public fun MediaTabReply?.orDefault(): bilibili.app.interfaces.v1.MediaTabReply = this ?: MediaTabReply.defaultInstance

private fun MediaTabReply.protoMergeImpl(plus: pbandk.Message?): MediaTabReply = (plus as? MediaTabReply)?.let {
    it.copy(
        mediaCard = mediaCard?.plus(plus.mediaCard) ?: plus.mediaCard,
        tab = tab + plus.tab,
        channelInfo = channelInfo?.plus(plus.channelInfo) ?: plus.channelInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaTabReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaTabReply {
    var mediaCard: bilibili.app.interfaces.v1.MediaCard? = null
    var tab: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.ShowTab>? = null
    var defaultTabIndex = 0L
    var channelInfo: bilibili.app.interfaces.v1.ChannelInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mediaCard = _fieldValue as bilibili.app.interfaces.v1.MediaCard
            2 -> tab = (tab ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.ShowTab> }
            3 -> defaultTabIndex = _fieldValue as Long
            4 -> channelInfo = _fieldValue as bilibili.app.interfaces.v1.ChannelInfo
        }
    }

    return MediaTabReply(mediaCard, pbandk.ListWithSize.Builder.fixed(tab), defaultTabIndex, channelInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaTabReq")
public fun MediaTabReq?.orDefault(): bilibili.app.interfaces.v1.MediaTabReq = this ?: MediaTabReq.defaultInstance

private fun MediaTabReq.protoMergeImpl(plus: pbandk.Message?): MediaTabReq = (plus as? MediaTabReq)?.let {
    it.copy(
        args = args + plus.args,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaTabReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaTabReq {
    var bizId = 0L
    var bizType = 0L
    var source = ""
    var spmid = ""
    var args: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizId = _fieldValue as Long
            2 -> bizType = _fieldValue as Long
            3 -> source = _fieldValue as String
            4 -> spmid = _fieldValue as String
            5 -> args = (args ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return MediaTabReq(bizId, bizType, source, spmid,
        pbandk.MessageMap.Builder.fixed(args), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaTabReqArgsEntry")
public fun MediaTabReq.ArgsEntry?.orDefault(): bilibili.app.interfaces.v1.MediaTabReq.ArgsEntry = this ?: MediaTabReq.ArgsEntry.defaultInstance

private fun MediaTabReq.ArgsEntry.protoMergeImpl(plus: pbandk.Message?): MediaTabReq.ArgsEntry = (plus as? MediaTabReq.ArgsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaTabReq.ArgsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaTabReq.ArgsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return MediaTabReq.ArgsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaVideoReply")
public fun MediaVideoReply?.orDefault(): bilibili.app.interfaces.v1.MediaVideoReply = this ?: MediaVideoReply.defaultInstance

private fun MediaVideoReply.protoMergeImpl(plus: pbandk.Message?): MediaVideoReply = (plus as? MediaVideoReply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaVideoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaVideoReply {
    var offset = ""
    var hasMore = false
    var list: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.BigItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> offset = _fieldValue as String
            2 -> hasMore = _fieldValue as Boolean
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.BigItem> }
        }
    }

    return MediaVideoReply(offset, hasMore, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMediaVideoReq")
public fun MediaVideoReq?.orDefault(): bilibili.app.interfaces.v1.MediaVideoReq = this ?: MediaVideoReq.defaultInstance

private fun MediaVideoReq.protoMergeImpl(plus: pbandk.Message?): MediaVideoReq = (plus as? MediaVideoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MediaVideoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MediaVideoReq {
    var bizId = 0L
    var bizType = 0L
    var feedId = 0L
    var offset = ""
    var ps = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizId = _fieldValue as Long
            2 -> bizType = _fieldValue as Long
            3 -> feedId = _fieldValue as Long
            5 -> offset = _fieldValue as String
            6 -> ps = _fieldValue as Int
        }
    }

    return MediaVideoReq(bizId, bizType, feedId, offset,
        ps, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOverview")
public fun Overview?.orDefault(): bilibili.app.interfaces.v1.Overview = this ?: Overview.defaultInstance

private fun Overview.protoMergeImpl(plus: pbandk.Message?): Overview = (plus as? Overview)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Overview.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Overview {
    var title = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> text = _fieldValue as String
        }
    }

    return Overview(title, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShowTab")
public fun ShowTab?.orDefault(): bilibili.app.interfaces.v1.ShowTab = this ?: ShowTab.defaultInstance

private fun ShowTab.protoMergeImpl(plus: pbandk.Message?): ShowTab = (plus as? ShowTab)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShowTab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShowTab {
    var tabType: bilibili.app.interfaces.v1.TabType = bilibili.app.interfaces.v1.TabType.fromValue(0)
    var title = ""
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabType = _fieldValue as bilibili.app.interfaces.v1.TabType
            2 -> title = _fieldValue as String
            3 -> url = _fieldValue as String
        }
    }

    return ShowTab(tabType, title, url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallItem")
public fun SmallItem?.orDefault(): bilibili.app.interfaces.v1.SmallItem = this ?: SmallItem.defaultInstance

private fun SmallItem.protoMergeImpl(plus: pbandk.Message?): SmallItem = (plus as? SmallItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallItem {
    var title = ""
    var coverImageUri = ""
    var uri = ""
    var coverRightText = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0L
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0L
    var param = 0L
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> coverImageUri = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> coverRightText = _fieldValue as String
            5 -> coverLeftText1 = _fieldValue as String
            6 -> coverLeftIcon1 = _fieldValue as Long
            7 -> coverLeftText2 = _fieldValue as String
            8 -> coverLeftIcon2 = _fieldValue as Long
            9 -> param = _fieldValue as Long
            10 -> mid = _fieldValue as Long
        }
    }

    return SmallItem(title, coverImageUri, uri, coverRightText,
        coverLeftText1, coverLeftIcon1, coverLeftText2, coverLeftIcon2,
        param, mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStaff")
public fun Staff?.orDefault(): bilibili.app.interfaces.v1.Staff = this ?: Staff.defaultInstance

private fun Staff.protoMergeImpl(plus: pbandk.Message?): Staff = (plus as? Staff)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Staff.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Staff {
    var title = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> text = _fieldValue as String
        }
    }

    return Staff(title, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserCard")
public fun UserCard?.orDefault(): bilibili.app.interfaces.v1.UserCard = this ?: UserCard.defaultInstance

private fun UserCard.protoMergeImpl(plus: pbandk.Message?): UserCard = (plus as? UserCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserCard {
    var userName = ""
    var userFace = ""
    var userUrl = ""
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> userName = _fieldValue as String
            2 -> userFace = _fieldValue as String
            3 -> userUrl = _fieldValue as String
            4 -> mid = _fieldValue as Long
        }
    }

    return UserCard(userName, userFace, userUrl, mid, unknownFields)
}
