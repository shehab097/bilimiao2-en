@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.card.v1

@pbandk.Export
public data class DoubleCards(
    val card: Card<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Card<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class SmallCoverV2(smallCoverV2: bilibili.app.card.v1.SmallCoverV2) : Card<bilibili.app.card.v1.SmallCoverV2>(smallCoverV2)
        public class OnePicV2(onePicV2: bilibili.app.card.v1.OnePicV2) : Card<bilibili.app.card.v1.OnePicV2>(onePicV2)
        public class ThreePicV2(threePicV2: bilibili.app.card.v1.ThreePicV2) : Card<bilibili.app.card.v1.ThreePicV2>(threePicV2)
    }

    val smallCoverV2: bilibili.app.card.v1.SmallCoverV2?
        get() = (card as? Card.SmallCoverV2)?.value
    val onePicV2: bilibili.app.card.v1.OnePicV2?
        get() = (card as? Card.OnePicV2)?.value
    val threePicV2: bilibili.app.card.v1.ThreePicV2?
        get() = (card as? Card.ThreePicV2)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.DoubleCards = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DoubleCards> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.DoubleCards> {
        public val defaultInstance: bilibili.app.card.v1.DoubleCards by lazy { bilibili.app.card.v1.DoubleCards() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.DoubleCards = bilibili.app.card.v1.DoubleCards.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DoubleCards> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.DoubleCards",
            messageClass = bilibili.app.card.v1.DoubleCards::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_cover_v2",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.SmallCoverV2.Companion),
                        oneofMember = true,
                        jsonName = "smallCoverV2",
                        value = bilibili.app.card.v1.DoubleCards::smallCoverV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "one_pic_v2",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.OnePicV2.Companion),
                        oneofMember = true,
                        jsonName = "onePicV2",
                        value = bilibili.app.card.v1.DoubleCards::onePicV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_pic_v2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreePicV2.Companion),
                        oneofMember = true,
                        jsonName = "threePicV2",
                        value = bilibili.app.card.v1.DoubleCards::threePicV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV2(
    val base: bilibili.app.card.v1.Base? = null,
    val coverGif: String = "",
    val coverBlur: Int = 0,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val coverRightBackgroundColor: String = "",
    val subtitle: String = "",
    val badge: String = "",
    val rcmdReason: String = "",
    val desc: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val officialIcon: Int = 0,
    val canPlay: Int = 0,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null,
    val likeButton: bilibili.app.card.v1.LikeButton? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV2> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV2 by lazy { bilibili.app.card.v1.SmallCoverV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV2 = bilibili.app.card.v1.SmallCoverV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV2",
            messageClass = bilibili.app.card.v1.SmallCoverV2::class,
            messageCompanion = this,
            fields = buildList(20) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.SmallCoverV2::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_blur",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverBlur",
                        value = bilibili.app.card.v1.SmallCoverV2::coverBlur
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.SmallCoverV2::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.SmallCoverV2::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.SmallCoverV2::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.SmallCoverV2::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.SmallCoverV2::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.SmallCoverV2::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_background_color",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightBackgroundColor",
                        value = bilibili.app.card.v1.SmallCoverV2::coverRightBackgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.card.v1.SmallCoverV2::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.SmallCoverV2::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.card.v1.SmallCoverV2::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.SmallCoverV2::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.SmallCoverV2::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.SmallCoverV2::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.SmallCoverV2::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV2::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style_v2",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyleV2",
                        value = bilibili.app.card.v1.SmallCoverV2::rcmdReasonStyleV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_button",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.LikeButton.Companion),
                        jsonName = "likeButton",
                        value = bilibili.app.card.v1.SmallCoverV2::likeButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV3(
    val base: bilibili.app.card.v1.Base? = null,
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val coverLeftText: String = "",
    val coverRightButton: bilibili.app.card.v1.Button? = null,
    val rcmdReason: String = "",
    val desc: String = "",
    val officialIcon: Int = 0,
    val canPlay: Int = 0,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV3> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV3 by lazy { bilibili.app.card.v1.SmallCoverV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV3 = bilibili.app.card.v1.SmallCoverV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV3",
            messageClass = bilibili.app.card.v1.SmallCoverV3::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV3::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.SmallCoverV3::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText",
                        value = bilibili.app.card.v1.SmallCoverV3::coverLeftText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Button.Companion),
                        jsonName = "coverRightButton",
                        value = bilibili.app.card.v1.SmallCoverV3::coverRightButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.card.v1.SmallCoverV3::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.SmallCoverV3::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.SmallCoverV3::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.SmallCoverV3::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV3::rcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MiddleCoverV2(
    val base: bilibili.app.card.v1.Base? = null,
    val ratio: Int = 0,
    val desc: String = "",
    val badge: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.MiddleCoverV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MiddleCoverV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.MiddleCoverV2> {
        public val defaultInstance: bilibili.app.card.v1.MiddleCoverV2 by lazy { bilibili.app.card.v1.MiddleCoverV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.MiddleCoverV2 = bilibili.app.card.v1.MiddleCoverV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MiddleCoverV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.MiddleCoverV2",
            messageClass = bilibili.app.card.v1.MiddleCoverV2::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.MiddleCoverV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ratio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ratio",
                        value = bilibili.app.card.v1.MiddleCoverV2::ratio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.MiddleCoverV2::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.MiddleCoverV2::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LargeCoverV2(
    val base: bilibili.app.card.v1.Base? = null,
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val badge: String = "",
    val coverRightButton: bilibili.app.card.v1.Button? = null,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val rcmdReason: String = "",
    val officialIcon: Int = 0,
    val canPlay: Int = 0,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val showTop: Int = 0,
    val showBottom: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.LargeCoverV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.LargeCoverV2> {
        public val defaultInstance: bilibili.app.card.v1.LargeCoverV2 by lazy { bilibili.app.card.v1.LargeCoverV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.LargeCoverV2 = bilibili.app.card.v1.LargeCoverV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.LargeCoverV2",
            messageClass = bilibili.app.card.v1.LargeCoverV2::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.LargeCoverV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.LargeCoverV2::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.LargeCoverV2::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Button.Companion),
                        jsonName = "coverRightButton",
                        value = bilibili.app.card.v1.LargeCoverV2::coverRightButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.LargeCoverV2::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.LargeCoverV2::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.LargeCoverV2::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.LargeCoverV2::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.card.v1.LargeCoverV2::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.LargeCoverV2::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.LargeCoverV2::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.LargeCoverV2::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_top",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showTop",
                        value = bilibili.app.card.v1.LargeCoverV2::showTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_bottom",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showBottom",
                        value = bilibili.app.card.v1.LargeCoverV2::showBottom
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreeItemV2(
    val base: bilibili.app.card.v1.Base? = null,
    val titleIcon: Int = 0,
    val moreUri: String = "",
    val moreText: String = "",
    val items: List<bilibili.app.card.v1.ThreeItemV2Item> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreeItemV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreeItemV2> {
        public val defaultInstance: bilibili.app.card.v1.ThreeItemV2 by lazy { bilibili.app.card.v1.ThreeItemV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreeItemV2 = bilibili.app.card.v1.ThreeItemV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreeItemV2",
            messageClass = bilibili.app.card.v1.ThreeItemV2::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreeItemV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "titleIcon",
                        value = bilibili.app.card.v1.ThreeItemV2::titleIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreUri",
                        value = bilibili.app.card.v1.ThreeItemV2::moreUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreText",
                        value = bilibili.app.card.v1.ThreeItemV2::moreText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.ThreeItemV2Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreeItemV2Item.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.ThreeItemV2::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreeItemV2Item(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftIcon: Int = 0,
    val descText1: String = "",
    val descIcon1: Int = 0,
    val descText2: String = "",
    val descIcon2: Int = 0,
    val badge: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreeItemV2Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV2Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreeItemV2Item> {
        public val defaultInstance: bilibili.app.card.v1.ThreeItemV2Item by lazy { bilibili.app.card.v1.ThreeItemV2Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreeItemV2Item = bilibili.app.card.v1.ThreeItemV2Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV2Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreeItemV2Item",
            messageClass = bilibili.app.card.v1.ThreeItemV2Item::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreeItemV2Item::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon",
                        value = bilibili.app.card.v1.ThreeItemV2Item::coverLeftIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText1",
                        value = bilibili.app.card.v1.ThreeItemV2Item::descText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_icon_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "descIcon1",
                        value = bilibili.app.card.v1.ThreeItemV2Item::descIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText2",
                        value = bilibili.app.card.v1.ThreeItemV2Item::descText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_icon_2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "descIcon2",
                        value = bilibili.app.card.v1.ThreeItemV2Item::descIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.ThreeItemV2Item::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV4(
    val base: bilibili.app.card.v1.Base? = null,
    val coverBadge: String = "",
    val desc: String = "",
    val titleRightText: String = "",
    val titleRightPic: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV4 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV4> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV4> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV4 by lazy { bilibili.app.card.v1.SmallCoverV4() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV4 = bilibili.app.card.v1.SmallCoverV4.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV4> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV4",
            messageClass = bilibili.app.card.v1.SmallCoverV4::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV4::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverBadge",
                        value = bilibili.app.card.v1.SmallCoverV4::coverBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.SmallCoverV4::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_right_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "titleRightText",
                        value = bilibili.app.card.v1.SmallCoverV4::titleRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_right_pic",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "titleRightPic",
                        value = bilibili.app.card.v1.SmallCoverV4::titleRightPic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TwoItemV2(
    val base: bilibili.app.card.v1.Base? = null,
    val items: List<bilibili.app.card.v1.TwoItemV2Item> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.TwoItemV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.TwoItemV2> {
        public val defaultInstance: bilibili.app.card.v1.TwoItemV2 by lazy { bilibili.app.card.v1.TwoItemV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.TwoItemV2 = bilibili.app.card.v1.TwoItemV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.TwoItemV2",
            messageClass = bilibili.app.card.v1.TwoItemV2::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.TwoItemV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.TwoItemV2Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.TwoItemV2Item.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.TwoItemV2::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TwoItemV2Item(
    val base: bilibili.app.card.v1.Base? = null,
    val badge: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.TwoItemV2Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemV2Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.TwoItemV2Item> {
        public val defaultInstance: bilibili.app.card.v1.TwoItemV2Item by lazy { bilibili.app.card.v1.TwoItemV2Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.TwoItemV2Item = bilibili.app.card.v1.TwoItemV2Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemV2Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.TwoItemV2Item",
            messageClass = bilibili.app.card.v1.TwoItemV2Item::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.TwoItemV2Item::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.TwoItemV2Item::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.TwoItemV2Item::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.TwoItemV2Item::coverLeftIcon1
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MultiItem(
    val base: bilibili.app.card.v1.Base? = null,
    val moreUri: String = "",
    val moreText: String = "",
    val items: List<bilibili.app.card.v1.DoubleCards> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.MultiItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MultiItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.MultiItem> {
        public val defaultInstance: bilibili.app.card.v1.MultiItem by lazy { bilibili.app.card.v1.MultiItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.MultiItem = bilibili.app.card.v1.MultiItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MultiItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.MultiItem",
            messageClass = bilibili.app.card.v1.MultiItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.MultiItem::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreUri",
                        value = bilibili.app.card.v1.MultiItem::moreUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreText",
                        value = bilibili.app.card.v1.MultiItem::moreText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.DoubleCards>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DoubleCards.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.MultiItem::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePicV2(
    val base: bilibili.app.card.v1.Base? = null,
    val leftCover: String = "",
    val rightCover1: String = "",
    val rightCover2: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val coverRightBackgroundColor: String = "",
    val badge: String = "",
    val rcmdReason: String = "",
    val desc: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePicV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePicV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePicV2> {
        public val defaultInstance: bilibili.app.card.v1.ThreePicV2 by lazy { bilibili.app.card.v1.ThreePicV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePicV2 = bilibili.app.card.v1.ThreePicV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePicV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePicV2",
            messageClass = bilibili.app.card.v1.ThreePicV2::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreePicV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "leftCover",
                        value = bilibili.app.card.v1.ThreePicV2::leftCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_cover_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightCover1",
                        value = bilibili.app.card.v1.ThreePicV2::rightCover1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_cover_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightCover2",
                        value = bilibili.app.card.v1.ThreePicV2::rightCover2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.ThreePicV2::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.ThreePicV2::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.ThreePicV2::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.ThreePicV2::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.ThreePicV2::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.ThreePicV2::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_background_color",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightBackgroundColor",
                        value = bilibili.app.card.v1.ThreePicV2::coverRightBackgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.ThreePicV2::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.card.v1.ThreePicV2::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.ThreePicV2::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.ThreePicV2::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.ThreePicV2::rcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnePicV2(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val coverRightBackgroundColor: String = "",
    val badge: String = "",
    val rcmdReason: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.OnePicV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.OnePicV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.OnePicV2> {
        public val defaultInstance: bilibili.app.card.v1.OnePicV2 by lazy { bilibili.app.card.v1.OnePicV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.OnePicV2 = bilibili.app.card.v1.OnePicV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.OnePicV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.OnePicV2",
            messageClass = bilibili.app.card.v1.OnePicV2::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.OnePicV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.OnePicV2::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.OnePicV2::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.OnePicV2::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.OnePicV2::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_background_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightBackgroundColor",
                        value = bilibili.app.card.v1.OnePicV2::coverRightBackgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.OnePicV2::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.card.v1.OnePicV2::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.OnePicV2::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.OnePicV2::rcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LargeCoverV3(
    val base: bilibili.app.card.v1.Base? = null,
    val coverGif: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val bottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val desc: String = "",
    val officialIcon: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.LargeCoverV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.LargeCoverV3> {
        public val defaultInstance: bilibili.app.card.v1.LargeCoverV3 by lazy { bilibili.app.card.v1.LargeCoverV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.LargeCoverV3 = bilibili.app.card.v1.LargeCoverV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.LargeCoverV3",
            messageClass = bilibili.app.card.v1.LargeCoverV3::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.LargeCoverV3::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.LargeCoverV3::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.LargeCoverV3::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_rcmd_reason_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "topRcmdReasonStyle",
                        value = bilibili.app.card.v1.LargeCoverV3::topRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_rcmd_reason_style",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "bottomRcmdReasonStyle",
                        value = bilibili.app.card.v1.LargeCoverV3::bottomRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.LargeCoverV3::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.LargeCoverV3::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.LargeCoverV3::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.LargeCoverV3::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.LargeCoverV3::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.LargeCoverV3::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.LargeCoverV3::officialIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePicV3(
    val base: bilibili.app.card.v1.Base? = null,
    val leftCover: String = "",
    val rightCover1: String = "",
    val rightCover2: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val coverRightBackgroundColor: String = "",
    val badge: String = "",
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePicV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePicV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePicV3> {
        public val defaultInstance: bilibili.app.card.v1.ThreePicV3 by lazy { bilibili.app.card.v1.ThreePicV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePicV3 = bilibili.app.card.v1.ThreePicV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePicV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePicV3",
            messageClass = bilibili.app.card.v1.ThreePicV3::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreePicV3::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "leftCover",
                        value = bilibili.app.card.v1.ThreePicV3::leftCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_cover_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightCover1",
                        value = bilibili.app.card.v1.ThreePicV3::rightCover1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_cover_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightCover2",
                        value = bilibili.app.card.v1.ThreePicV3::rightCover2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.ThreePicV3::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.ThreePicV3::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.ThreePicV3::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.ThreePicV3::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.ThreePicV3::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.ThreePicV3::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_background_color",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightBackgroundColor",
                        value = bilibili.app.card.v1.ThreePicV3::coverRightBackgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.ThreePicV3::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.ThreePicV3::rcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnePicV3(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val coverRightBackgroundColor: String = "",
    val badge: String = "",
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.OnePicV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.OnePicV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.OnePicV3> {
        public val defaultInstance: bilibili.app.card.v1.OnePicV3 by lazy { bilibili.app.card.v1.OnePicV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.OnePicV3 = bilibili.app.card.v1.OnePicV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.OnePicV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.OnePicV3",
            messageClass = bilibili.app.card.v1.OnePicV3::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.OnePicV3::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.OnePicV3::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.OnePicV3::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.OnePicV3::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.OnePicV3::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_background_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightBackgroundColor",
                        value = bilibili.app.card.v1.OnePicV3::coverRightBackgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.OnePicV3::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.OnePicV3::rcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV7(
    val base: bilibili.app.card.v1.Base? = null,
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV7 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV7> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV7> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV7 by lazy { bilibili.app.card.v1.SmallCoverV7() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV7 = bilibili.app.card.v1.SmallCoverV7.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV7> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV7",
            messageClass = bilibili.app.card.v1.SmallCoverV7::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV7::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.SmallCoverV7::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV9(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val coverRightIcon: Int = 0,
    val canPlay: Int = 0,
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val up: bilibili.app.card.v1.Up? = null,
    val leftCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val leftBottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV9 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV9> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV9> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV9 by lazy { bilibili.app.card.v1.SmallCoverV9() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV9 = bilibili.app.card.v1.SmallCoverV9.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV9> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV9",
            messageClass = bilibili.app.card.v1.SmallCoverV9::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV9::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.SmallCoverV9::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.SmallCoverV9::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.SmallCoverV9::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.SmallCoverV9::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.SmallCoverV9::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverRightIcon",
                        value = bilibili.app.card.v1.SmallCoverV9::coverRightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.SmallCoverV9::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV9::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Up.Companion),
                        jsonName = "up",
                        value = bilibili.app.card.v1.SmallCoverV9::up
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_cover_badge_style",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "leftCoverBadgeStyle",
                        value = bilibili.app.card.v1.SmallCoverV9::leftCoverBadgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_bottom_rcmd_reason_style",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "leftBottomRcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV9::leftBottomRcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverConvergeV2(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverLeftText2: String = "",
    val coverLeftIcon2: Int = 0,
    val coverRightText: String = "",
    val coverRightTopText: String = "",
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverConvergeV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverConvergeV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverConvergeV2> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverConvergeV2 by lazy { bilibili.app.card.v1.SmallCoverConvergeV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverConvergeV2 = bilibili.app.card.v1.SmallCoverConvergeV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverConvergeV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverConvergeV2",
            messageClass = bilibili.app.card.v1.SmallCoverConvergeV2::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon2",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverLeftIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_top_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightTopText",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::coverRightTopText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style_v2",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyleV2",
                        value = bilibili.app.card.v1.SmallCoverConvergeV2::rcmdReasonStyleV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallChannelSpecial(
    val base: bilibili.app.card.v1.Base? = null,
    val bgCover: String = "",
    val desc1: String = "",
    val desc2: String = "",
    val badge: String = "",
    val rcmdReasonStyle2: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallChannelSpecial = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallChannelSpecial> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallChannelSpecial> {
        public val defaultInstance: bilibili.app.card.v1.SmallChannelSpecial by lazy { bilibili.app.card.v1.SmallChannelSpecial() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallChannelSpecial = bilibili.app.card.v1.SmallChannelSpecial.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallChannelSpecial> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallChannelSpecial",
            messageClass = bilibili.app.card.v1.SmallChannelSpecial::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallChannelSpecial::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgCover",
                        value = bilibili.app.card.v1.SmallChannelSpecial::bgCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc1",
                        value = bilibili.app.card.v1.SmallChannelSpecial::desc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc2",
                        value = bilibili.app.card.v1.SmallChannelSpecial::desc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.SmallChannelSpecial::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style_2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle2",
                        value = bilibili.app.card.v1.SmallChannelSpecial::rcmdReasonStyle2
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForDoubleCards")
public fun DoubleCards?.orDefault(): bilibili.app.card.v1.DoubleCards = this ?: DoubleCards.defaultInstance

private fun DoubleCards.protoMergeImpl(plus: pbandk.Message?): DoubleCards = (plus as? DoubleCards)?.let {
    it.copy(
        card = when {
            card is DoubleCards.Card.SmallCoverV2 && plus.card is DoubleCards.Card.SmallCoverV2 ->
                DoubleCards.Card.SmallCoverV2(card.value + plus.card.value)
            card is DoubleCards.Card.OnePicV2 && plus.card is DoubleCards.Card.OnePicV2 ->
                DoubleCards.Card.OnePicV2(card.value + plus.card.value)
            card is DoubleCards.Card.ThreePicV2 && plus.card is DoubleCards.Card.ThreePicV2 ->
                DoubleCards.Card.ThreePicV2(card.value + plus.card.value)
            else ->
                plus.card ?: card
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DoubleCards.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DoubleCards {
    var card: DoubleCards.Card<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> card = DoubleCards.Card.SmallCoverV2(_fieldValue as bilibili.app.card.v1.SmallCoverV2)
            2 -> card = DoubleCards.Card.OnePicV2(_fieldValue as bilibili.app.card.v1.OnePicV2)
            3 -> card = DoubleCards.Card.ThreePicV2(_fieldValue as bilibili.app.card.v1.ThreePicV2)
        }
    }

    return DoubleCards(card, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV2")
public fun SmallCoverV2?.orDefault(): bilibili.app.card.v1.SmallCoverV2 = this ?: SmallCoverV2.defaultInstance

private fun SmallCoverV2.protoMergeImpl(plus: pbandk.Message?): SmallCoverV2 = (plus as? SmallCoverV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        rcmdReasonStyleV2 = rcmdReasonStyleV2?.plus(plus.rcmdReasonStyleV2) ?: plus.rcmdReasonStyleV2,
        likeButton = likeButton?.plus(plus.likeButton) ?: plus.likeButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV2 {
    var base: bilibili.app.card.v1.Base? = null
    var coverGif = ""
    var coverBlur = 0
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var coverRightIcon = 0
    var coverRightBackgroundColor = ""
    var subtitle = ""
    var badge = ""
    var rcmdReason = ""
    var desc = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var officialIcon = 0
    var canPlay = 0
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null
    var likeButton: bilibili.app.card.v1.LikeButton? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverGif = _fieldValue as String
            3 -> coverBlur = _fieldValue as Int
            4 -> coverLeftText1 = _fieldValue as String
            5 -> coverLeftIcon1 = _fieldValue as Int
            6 -> coverLeftText2 = _fieldValue as String
            7 -> coverLeftIcon2 = _fieldValue as Int
            8 -> coverRightText = _fieldValue as String
            9 -> coverRightIcon = _fieldValue as Int
            10 -> coverRightBackgroundColor = _fieldValue as String
            11 -> subtitle = _fieldValue as String
            12 -> badge = _fieldValue as String
            13 -> rcmdReason = _fieldValue as String
            14 -> desc = _fieldValue as String
            15 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            16 -> officialIcon = _fieldValue as Int
            17 -> canPlay = _fieldValue as Int
            18 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            19 -> rcmdReasonStyleV2 = _fieldValue as bilibili.app.card.v1.ReasonStyle
            20 -> likeButton = _fieldValue as bilibili.app.card.v1.LikeButton
        }
    }

    return SmallCoverV2(base, coverGif, coverBlur, coverLeftText1,
        coverLeftIcon1, coverLeftText2, coverLeftIcon2, coverRightText,
        coverRightIcon, coverRightBackgroundColor, subtitle, badge,
        rcmdReason, desc, avatar, officialIcon,
        canPlay, rcmdReasonStyle, rcmdReasonStyleV2, likeButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV3")
public fun SmallCoverV3?.orDefault(): bilibili.app.card.v1.SmallCoverV3 = this ?: SmallCoverV3.defaultInstance

private fun SmallCoverV3.protoMergeImpl(plus: pbandk.Message?): SmallCoverV3 = (plus as? SmallCoverV3)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        coverRightButton = coverRightButton?.plus(plus.coverRightButton) ?: plus.coverRightButton,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV3 {
    var base: bilibili.app.card.v1.Base? = null
    var avatar: bilibili.app.card.v1.Avatar? = null
    var coverLeftText = ""
    var coverRightButton: bilibili.app.card.v1.Button? = null
    var rcmdReason = ""
    var desc = ""
    var officialIcon = 0
    var canPlay = 0
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            3 -> coverLeftText = _fieldValue as String
            4 -> coverRightButton = _fieldValue as bilibili.app.card.v1.Button
            5 -> rcmdReason = _fieldValue as String
            6 -> desc = _fieldValue as String
            7 -> officialIcon = _fieldValue as Int
            8 -> canPlay = _fieldValue as Int
            9 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return SmallCoverV3(base, avatar, coverLeftText, coverRightButton,
        rcmdReason, desc, officialIcon, canPlay,
        rcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMiddleCoverV2")
public fun MiddleCoverV2?.orDefault(): bilibili.app.card.v1.MiddleCoverV2 = this ?: MiddleCoverV2.defaultInstance

private fun MiddleCoverV2.protoMergeImpl(plus: pbandk.Message?): MiddleCoverV2 = (plus as? MiddleCoverV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MiddleCoverV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MiddleCoverV2 {
    var base: bilibili.app.card.v1.Base? = null
    var ratio = 0
    var desc = ""
    var badge = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> ratio = _fieldValue as Int
            3 -> desc = _fieldValue as String
            4 -> badge = _fieldValue as String
        }
    }

    return MiddleCoverV2(base, ratio, desc, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLargeCoverV2")
public fun LargeCoverV2?.orDefault(): bilibili.app.card.v1.LargeCoverV2 = this ?: LargeCoverV2.defaultInstance

private fun LargeCoverV2.protoMergeImpl(plus: pbandk.Message?): LargeCoverV2 = (plus as? LargeCoverV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        coverRightButton = coverRightButton?.plus(plus.coverRightButton) ?: plus.coverRightButton,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LargeCoverV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LargeCoverV2 {
    var base: bilibili.app.card.v1.Base? = null
    var avatar: bilibili.app.card.v1.Avatar? = null
    var badge = ""
    var coverRightButton: bilibili.app.card.v1.Button? = null
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var rcmdReason = ""
    var officialIcon = 0
    var canPlay = 0
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var showTop = 0
    var showBottom = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            3 -> badge = _fieldValue as String
            4 -> coverRightButton = _fieldValue as bilibili.app.card.v1.Button
            5 -> coverLeftText1 = _fieldValue as String
            6 -> coverLeftIcon1 = _fieldValue as Int
            7 -> coverLeftText2 = _fieldValue as String
            8 -> coverLeftIcon2 = _fieldValue as Int
            9 -> rcmdReason = _fieldValue as String
            10 -> officialIcon = _fieldValue as Int
            11 -> canPlay = _fieldValue as Int
            12 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            13 -> showTop = _fieldValue as Int
            14 -> showBottom = _fieldValue as Int
        }
    }

    return LargeCoverV2(base, avatar, badge, coverRightButton,
        coverLeftText1, coverLeftIcon1, coverLeftText2, coverLeftIcon2,
        rcmdReason, officialIcon, canPlay, rcmdReasonStyle,
        showTop, showBottom, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreeItemV2")
public fun ThreeItemV2?.orDefault(): bilibili.app.card.v1.ThreeItemV2 = this ?: ThreeItemV2.defaultInstance

private fun ThreeItemV2.protoMergeImpl(plus: pbandk.Message?): ThreeItemV2 = (plus as? ThreeItemV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreeItemV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreeItemV2 {
    var base: bilibili.app.card.v1.Base? = null
    var titleIcon = 0
    var moreUri = ""
    var moreText = ""
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.ThreeItemV2Item>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> titleIcon = _fieldValue as Int
            3 -> moreUri = _fieldValue as String
            4 -> moreText = _fieldValue as String
            5 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.ThreeItemV2Item> }
        }
    }

    return ThreeItemV2(base, titleIcon, moreUri, moreText,
        pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreeItemV2Item")
public fun ThreeItemV2Item?.orDefault(): bilibili.app.card.v1.ThreeItemV2Item = this ?: ThreeItemV2Item.defaultInstance

private fun ThreeItemV2Item.protoMergeImpl(plus: pbandk.Message?): ThreeItemV2Item = (plus as? ThreeItemV2Item)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreeItemV2Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreeItemV2Item {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftIcon = 0
    var descText1 = ""
    var descIcon1 = 0
    var descText2 = ""
    var descIcon2 = 0
    var badge = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftIcon = _fieldValue as Int
            3 -> descText1 = _fieldValue as String
            4 -> descIcon1 = _fieldValue as Int
            5 -> descText2 = _fieldValue as String
            6 -> descIcon2 = _fieldValue as Int
            7 -> badge = _fieldValue as String
        }
    }

    return ThreeItemV2Item(base, coverLeftIcon, descText1, descIcon1,
        descText2, descIcon2, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV4")
public fun SmallCoverV4?.orDefault(): bilibili.app.card.v1.SmallCoverV4 = this ?: SmallCoverV4.defaultInstance

private fun SmallCoverV4.protoMergeImpl(plus: pbandk.Message?): SmallCoverV4 = (plus as? SmallCoverV4)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV4.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV4 {
    var base: bilibili.app.card.v1.Base? = null
    var coverBadge = ""
    var desc = ""
    var titleRightText = ""
    var titleRightPic = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverBadge = _fieldValue as String
            3 -> desc = _fieldValue as String
            4 -> titleRightText = _fieldValue as String
            5 -> titleRightPic = _fieldValue as Int
        }
    }

    return SmallCoverV4(base, coverBadge, desc, titleRightText,
        titleRightPic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTwoItemV2")
public fun TwoItemV2?.orDefault(): bilibili.app.card.v1.TwoItemV2 = this ?: TwoItemV2.defaultInstance

private fun TwoItemV2.protoMergeImpl(plus: pbandk.Message?): TwoItemV2 = (plus as? TwoItemV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TwoItemV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TwoItemV2 {
    var base: bilibili.app.card.v1.Base? = null
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.TwoItemV2Item>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.TwoItemV2Item> }
        }
    }

    return TwoItemV2(base, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTwoItemV2Item")
public fun TwoItemV2Item?.orDefault(): bilibili.app.card.v1.TwoItemV2Item = this ?: TwoItemV2Item.defaultInstance

private fun TwoItemV2Item.protoMergeImpl(plus: pbandk.Message?): TwoItemV2Item = (plus as? TwoItemV2Item)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TwoItemV2Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TwoItemV2Item {
    var base: bilibili.app.card.v1.Base? = null
    var badge = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> badge = _fieldValue as String
            3 -> coverLeftText1 = _fieldValue as String
            4 -> coverLeftIcon1 = _fieldValue as Int
        }
    }

    return TwoItemV2Item(base, badge, coverLeftText1, coverLeftIcon1, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMultiItem")
public fun MultiItem?.orDefault(): bilibili.app.card.v1.MultiItem = this ?: MultiItem.defaultInstance

private fun MultiItem.protoMergeImpl(plus: pbandk.Message?): MultiItem = (plus as? MultiItem)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MultiItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MultiItem {
    var base: bilibili.app.card.v1.Base? = null
    var moreUri = ""
    var moreText = ""
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.DoubleCards>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> moreUri = _fieldValue as String
            3 -> moreText = _fieldValue as String
            4 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.DoubleCards> }
        }
    }

    return MultiItem(base, moreUri, moreText, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePicV2")
public fun ThreePicV2?.orDefault(): bilibili.app.card.v1.ThreePicV2 = this ?: ThreePicV2.defaultInstance

private fun ThreePicV2.protoMergeImpl(plus: pbandk.Message?): ThreePicV2 = (plus as? ThreePicV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePicV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePicV2 {
    var base: bilibili.app.card.v1.Base? = null
    var leftCover = ""
    var rightCover1 = ""
    var rightCover2 = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var coverRightIcon = 0
    var coverRightBackgroundColor = ""
    var badge = ""
    var rcmdReason = ""
    var desc = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> leftCover = _fieldValue as String
            3 -> rightCover1 = _fieldValue as String
            4 -> rightCover2 = _fieldValue as String
            5 -> coverLeftText1 = _fieldValue as String
            6 -> coverLeftIcon1 = _fieldValue as Int
            7 -> coverLeftText2 = _fieldValue as String
            8 -> coverLeftIcon2 = _fieldValue as Int
            9 -> coverRightText = _fieldValue as String
            10 -> coverRightIcon = _fieldValue as Int
            11 -> coverRightBackgroundColor = _fieldValue as String
            12 -> badge = _fieldValue as String
            13 -> rcmdReason = _fieldValue as String
            14 -> desc = _fieldValue as String
            15 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            16 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return ThreePicV2(base, leftCover, rightCover1, rightCover2,
        coverLeftText1, coverLeftIcon1, coverLeftText2, coverLeftIcon2,
        coverRightText, coverRightIcon, coverRightBackgroundColor, badge,
        rcmdReason, desc, avatar, rcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnePicV2")
public fun OnePicV2?.orDefault(): bilibili.app.card.v1.OnePicV2 = this ?: OnePicV2.defaultInstance

private fun OnePicV2.protoMergeImpl(plus: pbandk.Message?): OnePicV2 = (plus as? OnePicV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnePicV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnePicV2 {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverRightText = ""
    var coverRightIcon = 0
    var coverRightBackgroundColor = ""
    var badge = ""
    var rcmdReason = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftIcon1 = _fieldValue as Int
            3 -> coverLeftText2 = _fieldValue as String
            4 -> coverRightText = _fieldValue as String
            5 -> coverRightIcon = _fieldValue as Int
            6 -> coverRightBackgroundColor = _fieldValue as String
            7 -> badge = _fieldValue as String
            8 -> rcmdReason = _fieldValue as String
            9 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            10 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return OnePicV2(base, coverLeftIcon1, coverLeftText2, coverRightText,
        coverRightIcon, coverRightBackgroundColor, badge, rcmdReason,
        avatar, rcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLargeCoverV3")
public fun LargeCoverV3?.orDefault(): bilibili.app.card.v1.LargeCoverV3 = this ?: LargeCoverV3.defaultInstance

private fun LargeCoverV3.protoMergeImpl(plus: pbandk.Message?): LargeCoverV3 = (plus as? LargeCoverV3)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        topRcmdReasonStyle = topRcmdReasonStyle?.plus(plus.topRcmdReasonStyle) ?: plus.topRcmdReasonStyle,
        bottomRcmdReasonStyle = bottomRcmdReasonStyle?.plus(plus.bottomRcmdReasonStyle) ?: plus.bottomRcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LargeCoverV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LargeCoverV3 {
    var base: bilibili.app.card.v1.Base? = null
    var coverGif = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var bottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var desc = ""
    var officialIcon = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverGif = _fieldValue as String
            3 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            4 -> topRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            5 -> bottomRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            6 -> coverLeftText1 = _fieldValue as String
            7 -> coverLeftIcon1 = _fieldValue as Int
            8 -> coverLeftText2 = _fieldValue as String
            9 -> coverLeftIcon2 = _fieldValue as Int
            10 -> coverRightText = _fieldValue as String
            11 -> desc = _fieldValue as String
            12 -> officialIcon = _fieldValue as Int
        }
    }

    return LargeCoverV3(base, coverGif, avatar, topRcmdReasonStyle,
        bottomRcmdReasonStyle, coverLeftText1, coverLeftIcon1, coverLeftText2,
        coverLeftIcon2, coverRightText, desc, officialIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePicV3")
public fun ThreePicV3?.orDefault(): bilibili.app.card.v1.ThreePicV3 = this ?: ThreePicV3.defaultInstance

private fun ThreePicV3.protoMergeImpl(plus: pbandk.Message?): ThreePicV3 = (plus as? ThreePicV3)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePicV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePicV3 {
    var base: bilibili.app.card.v1.Base? = null
    var leftCover = ""
    var rightCover1 = ""
    var rightCover2 = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var coverRightIcon = 0
    var coverRightBackgroundColor = ""
    var badge = ""
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> leftCover = _fieldValue as String
            3 -> rightCover1 = _fieldValue as String
            4 -> rightCover2 = _fieldValue as String
            5 -> coverLeftText1 = _fieldValue as String
            6 -> coverLeftIcon1 = _fieldValue as Int
            7 -> coverLeftText2 = _fieldValue as String
            8 -> coverLeftIcon2 = _fieldValue as Int
            9 -> coverRightText = _fieldValue as String
            10 -> coverRightIcon = _fieldValue as Int
            11 -> coverRightBackgroundColor = _fieldValue as String
            12 -> badge = _fieldValue as String
            13 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return ThreePicV3(base, leftCover, rightCover1, rightCover2,
        coverLeftText1, coverLeftIcon1, coverLeftText2, coverLeftIcon2,
        coverRightText, coverRightIcon, coverRightBackgroundColor, badge,
        rcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnePicV3")
public fun OnePicV3?.orDefault(): bilibili.app.card.v1.OnePicV3 = this ?: OnePicV3.defaultInstance

private fun OnePicV3.protoMergeImpl(plus: pbandk.Message?): OnePicV3 = (plus as? OnePicV3)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnePicV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnePicV3 {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverRightText = ""
    var coverRightIcon = 0
    var coverRightBackgroundColor = ""
    var badge = ""
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftText1 = _fieldValue as String
            3 -> coverLeftIcon1 = _fieldValue as Int
            4 -> coverRightText = _fieldValue as String
            5 -> coverRightIcon = _fieldValue as Int
            6 -> coverRightBackgroundColor = _fieldValue as String
            7 -> badge = _fieldValue as String
            8 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return OnePicV3(base, coverLeftText1, coverLeftIcon1, coverRightText,
        coverRightIcon, coverRightBackgroundColor, badge, rcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV7")
public fun SmallCoverV7?.orDefault(): bilibili.app.card.v1.SmallCoverV7 = this ?: SmallCoverV7.defaultInstance

private fun SmallCoverV7.protoMergeImpl(plus: pbandk.Message?): SmallCoverV7 = (plus as? SmallCoverV7)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV7.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV7 {
    var base: bilibili.app.card.v1.Base? = null
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> desc = _fieldValue as String
        }
    }

    return SmallCoverV7(base, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV9")
public fun SmallCoverV9?.orDefault(): bilibili.app.card.v1.SmallCoverV9 = this ?: SmallCoverV9.defaultInstance

private fun SmallCoverV9.protoMergeImpl(plus: pbandk.Message?): SmallCoverV9 = (plus as? SmallCoverV9)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        up = up?.plus(plus.up) ?: plus.up,
        leftCoverBadgeStyle = leftCoverBadgeStyle?.plus(plus.leftCoverBadgeStyle) ?: plus.leftCoverBadgeStyle,
        leftBottomRcmdReasonStyle = leftBottomRcmdReasonStyle?.plus(plus.leftBottomRcmdReasonStyle) ?: plus.leftBottomRcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV9.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV9 {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var coverRightIcon = 0
    var canPlay = 0
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var up: bilibili.app.card.v1.Up? = null
    var leftCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null
    var leftBottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftText1 = _fieldValue as String
            3 -> coverLeftIcon1 = _fieldValue as Int
            4 -> coverLeftText2 = _fieldValue as String
            5 -> coverLeftIcon2 = _fieldValue as Int
            6 -> coverRightText = _fieldValue as String
            7 -> coverRightIcon = _fieldValue as Int
            8 -> canPlay = _fieldValue as Int
            9 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            10 -> up = _fieldValue as bilibili.app.card.v1.Up
            11 -> leftCoverBadgeStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            12 -> leftBottomRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return SmallCoverV9(base, coverLeftText1, coverLeftIcon1, coverLeftText2,
        coverLeftIcon2, coverRightText, coverRightIcon, canPlay,
        rcmdReasonStyle, up, leftCoverBadgeStyle, leftBottomRcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverConvergeV2")
public fun SmallCoverConvergeV2?.orDefault(): bilibili.app.card.v1.SmallCoverConvergeV2 = this ?: SmallCoverConvergeV2.defaultInstance

private fun SmallCoverConvergeV2.protoMergeImpl(plus: pbandk.Message?): SmallCoverConvergeV2 = (plus as? SmallCoverConvergeV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        rcmdReasonStyleV2 = rcmdReasonStyleV2?.plus(plus.rcmdReasonStyleV2) ?: plus.rcmdReasonStyleV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverConvergeV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverConvergeV2 {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverLeftText2 = ""
    var coverLeftIcon2 = 0
    var coverRightText = ""
    var coverRightTopText = ""
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftText1 = _fieldValue as String
            3 -> coverLeftIcon1 = _fieldValue as Int
            4 -> coverLeftText2 = _fieldValue as String
            5 -> coverLeftIcon2 = _fieldValue as Int
            6 -> coverRightText = _fieldValue as String
            7 -> coverRightTopText = _fieldValue as String
            8 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            9 -> rcmdReasonStyleV2 = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return SmallCoverConvergeV2(base, coverLeftText1, coverLeftIcon1, coverLeftText2,
        coverLeftIcon2, coverRightText, coverRightTopText, rcmdReasonStyle,
        rcmdReasonStyleV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallChannelSpecial")
public fun SmallChannelSpecial?.orDefault(): bilibili.app.card.v1.SmallChannelSpecial = this ?: SmallChannelSpecial.defaultInstance

private fun SmallChannelSpecial.protoMergeImpl(plus: pbandk.Message?): SmallChannelSpecial = (plus as? SmallChannelSpecial)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        rcmdReasonStyle2 = rcmdReasonStyle2?.plus(plus.rcmdReasonStyle2) ?: plus.rcmdReasonStyle2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallChannelSpecial.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallChannelSpecial {
    var base: bilibili.app.card.v1.Base? = null
    var bgCover = ""
    var desc1 = ""
    var desc2 = ""
    var badge = ""
    var rcmdReasonStyle2: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> bgCover = _fieldValue as String
            3 -> desc1 = _fieldValue as String
            4 -> desc2 = _fieldValue as String
            5 -> badge = _fieldValue as String
            6 -> rcmdReasonStyle2 = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return SmallChannelSpecial(base, bgCover, desc1, desc2,
        badge, rcmdReasonStyle2, unknownFields)
}
