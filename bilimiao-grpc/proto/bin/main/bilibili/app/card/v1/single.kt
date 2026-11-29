@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.card.v1

@pbandk.Export
public data class SmallCoverV5(
    val base: bilibili.app.card.v1.Base? = null,
    val coverGif: String = "",
    val up: bilibili.app.card.v1.Up? = null,
    val coverRightText1: String = "",
    val rightDesc1: String = "",
    val rightDesc2: String = "",
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val hotwordEntrance: bilibili.app.card.v1.HotwordEntrance? = null,
    val cornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rightIcon1: Int = 0,
    val rightIcon2: Int = 0,
    val leftCornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val coverRightTextContentDescription: String = "",
    val rightDesc1ContentDescription: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV5 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV5> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV5> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV5 by lazy { bilibili.app.card.v1.SmallCoverV5() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV5 = bilibili.app.card.v1.SmallCoverV5.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV5> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV5",
            messageClass = bilibili.app.card.v1.SmallCoverV5::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV5::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.SmallCoverV5::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Up.Companion),
                        jsonName = "up",
                        value = bilibili.app.card.v1.SmallCoverV5::up
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText1",
                        value = bilibili.app.card.v1.SmallCoverV5::coverRightText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1",
                        value = bilibili.app.card.v1.SmallCoverV5::rightDesc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc_2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc2",
                        value = bilibili.app.card.v1.SmallCoverV5::rightDesc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV5::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hotword_entrance",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.HotwordEntrance.Companion),
                        jsonName = "hotwordEntrance",
                        value = bilibili.app.card.v1.SmallCoverV5::hotwordEntrance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "corner_mark_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "cornerMarkStyle",
                        value = bilibili.app.card.v1.SmallCoverV5::cornerMarkStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_icon_1",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon1",
                        value = bilibili.app.card.v1.SmallCoverV5::rightIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_icon_2",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon2",
                        value = bilibili.app.card.v1.SmallCoverV5::rightIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_corner_mark_style",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "leftCornerMarkStyle",
                        value = bilibili.app.card.v1.SmallCoverV5::leftCornerMarkStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text_content_description",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightTextContentDescription",
                        value = bilibili.app.card.v1.SmallCoverV5::coverRightTextContentDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc1_content_description",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1ContentDescription",
                        value = bilibili.app.card.v1.SmallCoverV5::rightDesc1ContentDescription
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverV5Ad(
    val base: bilibili.app.card.v1.Base? = null,
    val coverGif: String = "",
    val up: bilibili.app.card.v1.Up? = null,
    val coverRightText1: String = "",
    val rightDesc1: String = "",
    val rightDesc2: String = "",
    val rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val hotwordEntrance: bilibili.app.card.v1.HotwordEntrance? = null,
    val cornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rightIcon1: Int = 0,
    val rightIcon2: Int = 0,
    val leftCornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val coverRightTextContentDescription: String = "",
    val rightDesc1ContentDescription: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverV5Ad = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV5Ad> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverV5Ad> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverV5Ad by lazy { bilibili.app.card.v1.SmallCoverV5Ad() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverV5Ad = bilibili.app.card.v1.SmallCoverV5Ad.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverV5Ad> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverV5Ad",
            messageClass = bilibili.app.card.v1.SmallCoverV5Ad::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Up.Companion),
                        jsonName = "up",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::up
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText1",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::coverRightText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rightDesc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc2",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rightDesc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hotword_entrance",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.HotwordEntrance.Companion),
                        jsonName = "hotwordEntrance",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::hotwordEntrance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "corner_mark_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "cornerMarkStyle",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::cornerMarkStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_icon1",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon1",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rightIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_icon2",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon2",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rightIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_corner_mark_style",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "leftCornerMarkStyle",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::leftCornerMarkStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text_content_description",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightTextContentDescription",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::coverRightTextContentDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc1_content_description",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1ContentDescription",
                        value = bilibili.app.card.v1.SmallCoverV5Ad::rightDesc1ContentDescription
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HotwordEntrance(
    val hotwordId: Long = 0L,
    val hotText: String = "",
    val h5Url: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.HotwordEntrance = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotwordEntrance> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.HotwordEntrance> {
        public val defaultInstance: bilibili.app.card.v1.HotwordEntrance by lazy { bilibili.app.card.v1.HotwordEntrance() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.HotwordEntrance = bilibili.app.card.v1.HotwordEntrance.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotwordEntrance> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.HotwordEntrance",
            messageClass = bilibili.app.card.v1.HotwordEntrance::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hotword_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hotwordId",
                        value = bilibili.app.card.v1.HotwordEntrance::hotwordId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hot_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hotText",
                        value = bilibili.app.card.v1.HotwordEntrance::hotText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "h5_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "h5Url",
                        value = bilibili.app.card.v1.HotwordEntrance::h5Url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.card.v1.HotwordEntrance::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LargeCoverV1(
    val base: bilibili.app.card.v1.Base? = null,
    val coverGif: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val coverLeftText3: String = "",
    val coverBadge: String = "",
    val topRcmdReason: String = "",
    val bottomRcmdReason: String = "",
    val desc: String = "",
    val officialIcon: Int = 0,
    val canPlay: Int = 0,
    val topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val bottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null,
    val leftCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val rightCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val coverBadge2: String = "",
    val likeButton: bilibili.app.card.v1.LikeButton? = null,
    val titleSingleLine: Int = 0,
    val coverRightText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.LargeCoverV1 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV1> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.LargeCoverV1> {
        public val defaultInstance: bilibili.app.card.v1.LargeCoverV1 by lazy { bilibili.app.card.v1.LargeCoverV1() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.LargeCoverV1 = bilibili.app.card.v1.LargeCoverV1.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV1> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.LargeCoverV1",
            messageClass = bilibili.app.card.v1.LargeCoverV1::class,
            messageCompanion = this,
            fields = buildList(21) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.LargeCoverV1::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.LargeCoverV1::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.LargeCoverV1::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.LargeCoverV1::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.LargeCoverV1::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_3",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText3",
                        value = bilibili.app.card.v1.LargeCoverV1::coverLeftText3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverBadge",
                        value = bilibili.app.card.v1.LargeCoverV1::coverBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_rcmd_reason",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "topRcmdReason",
                        value = bilibili.app.card.v1.LargeCoverV1::topRcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_rcmd_reason",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bottomRcmdReason",
                        value = bilibili.app.card.v1.LargeCoverV1::bottomRcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.LargeCoverV1::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.LargeCoverV1::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.LargeCoverV1::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_rcmd_reason_style",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "topRcmdReasonStyle",
                        value = bilibili.app.card.v1.LargeCoverV1::topRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_rcmd_reason_style",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "bottomRcmdReasonStyle",
                        value = bilibili.app.card.v1.LargeCoverV1::bottomRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style_v2",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyleV2",
                        value = bilibili.app.card.v1.LargeCoverV1::rcmdReasonStyleV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_cover_badge_style",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "leftCoverBadgeStyle",
                        value = bilibili.app.card.v1.LargeCoverV1::leftCoverBadgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_cover_badge_style",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "rightCoverBadgeStyle",
                        value = bilibili.app.card.v1.LargeCoverV1::rightCoverBadgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge_2",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverBadge2",
                        value = bilibili.app.card.v1.LargeCoverV1::coverBadge2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_button",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.LikeButton.Companion),
                        jsonName = "likeButton",
                        value = bilibili.app.card.v1.LargeCoverV1::likeButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_single_line",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "titleSingleLine",
                        value = bilibili.app.card.v1.LargeCoverV1::titleSingleLine
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.LargeCoverV1::coverRightText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreeItemAllV2(
    val base: bilibili.app.card.v1.Base? = null,
    val topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val item: List<bilibili.app.card.v1.TwoItemHV1Item> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreeItemAllV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemAllV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreeItemAllV2> {
        public val defaultInstance: bilibili.app.card.v1.ThreeItemAllV2 by lazy { bilibili.app.card.v1.ThreeItemAllV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreeItemAllV2 = bilibili.app.card.v1.ThreeItemAllV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemAllV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreeItemAllV2",
            messageClass = bilibili.app.card.v1.ThreeItemAllV2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreeItemAllV2::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_rcmd_reason_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "topRcmdReasonStyle",
                        value = bilibili.app.card.v1.ThreeItemAllV2::topRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.TwoItemHV1Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.TwoItemHV1Item.Companion)),
                        jsonName = "item",
                        value = bilibili.app.card.v1.ThreeItemAllV2::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TwoItemHV1Item(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val param: String = "",
    val args: bilibili.app.card.v1.Args? = null,
    val goto: String = "",
    val coverLeftText1: String = "",
    val coverLeftIcon1: Int = 0,
    val coverRightText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.TwoItemHV1Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemHV1Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.TwoItemHV1Item> {
        public val defaultInstance: bilibili.app.card.v1.TwoItemHV1Item by lazy { bilibili.app.card.v1.TwoItemHV1Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.TwoItemHV1Item = bilibili.app.card.v1.TwoItemHV1Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.TwoItemHV1Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.TwoItemHV1Item",
            messageClass = bilibili.app.card.v1.TwoItemHV1Item::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.TwoItemHV1Item::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.TwoItemHV1Item::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.TwoItemHV1Item::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.card.v1.TwoItemHV1Item::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Args.Companion),
                        jsonName = "args",
                        value = bilibili.app.card.v1.TwoItemHV1Item::args
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.card.v1.TwoItemHV1Item::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.TwoItemHV1Item::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_icon_1",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon1",
                        value = bilibili.app.card.v1.TwoItemHV1Item::coverLeftIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.TwoItemHV1Item::coverRightText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RcmdOneItem(
    val base: bilibili.app.card.v1.Base? = null,
    val topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    val item: bilibili.app.card.v1.SmallCoverRcmdItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.RcmdOneItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.RcmdOneItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.RcmdOneItem> {
        public val defaultInstance: bilibili.app.card.v1.RcmdOneItem by lazy { bilibili.app.card.v1.RcmdOneItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.RcmdOneItem = bilibili.app.card.v1.RcmdOneItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.RcmdOneItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.RcmdOneItem",
            messageClass = bilibili.app.card.v1.RcmdOneItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.RcmdOneItem::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topRcmdReasonStyle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "topRcmdReasonStyle",
                        value = bilibili.app.card.v1.RcmdOneItem::topRcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.SmallCoverRcmdItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.card.v1.RcmdOneItem::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SmallCoverRcmdItem(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val param: String = "",
    val goto: String = "",
    val coverRightText1: String = "",
    val rightDesc1: String = "",
    val rightDesc2: String = "",
    val coverGif: String = "",
    val rightIcon1: Int = 0,
    val rightIcon2: Int = 0,
    val coverRightTextContentDescription: String = "",
    val rightDesc1ContentDescription: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SmallCoverRcmdItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverRcmdItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SmallCoverRcmdItem> {
        public val defaultInstance: bilibili.app.card.v1.SmallCoverRcmdItem by lazy { bilibili.app.card.v1.SmallCoverRcmdItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SmallCoverRcmdItem = bilibili.app.card.v1.SmallCoverRcmdItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SmallCoverRcmdItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SmallCoverRcmdItem",
            messageClass = bilibili.app.card.v1.SmallCoverRcmdItem::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coverRightText1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText1",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::coverRightText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rightDesc1",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::rightDesc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rightDesc2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc2",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::rightDesc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coverGif",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rightIcon1",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon1",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::rightIcon1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rightIcon2",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIcon2",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::rightIcon2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text_content_description",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightTextContentDescription",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::coverRightTextContentDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_desc1_content_description",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightDesc1ContentDescription",
                        value = bilibili.app.card.v1.SmallCoverRcmdItem::rightDesc1ContentDescription
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreeItemV1(
    val base: bilibili.app.card.v1.Base? = null,
    val titleIcon: Int = 0,
    val moreUri: String = "",
    val moreText: String = "",
    val items: List<bilibili.app.card.v1.ThreeItemV1Item> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreeItemV1 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV1> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreeItemV1> {
        public val defaultInstance: bilibili.app.card.v1.ThreeItemV1 by lazy { bilibili.app.card.v1.ThreeItemV1() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreeItemV1 = bilibili.app.card.v1.ThreeItemV1.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV1> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreeItemV1",
            messageClass = bilibili.app.card.v1.ThreeItemV1::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreeItemV1::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "titleIcon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "titleIcon",
                        value = bilibili.app.card.v1.ThreeItemV1::titleIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "moreUri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreUri",
                        value = bilibili.app.card.v1.ThreeItemV1::moreUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "moreText",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreText",
                        value = bilibili.app.card.v1.ThreeItemV1::moreText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.ThreeItemV1Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreeItemV1Item.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.ThreeItemV1::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreeItemV1Item(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftText: String = "",
    val coverLeftIcon: Int = 0,
    val desc1: String = "",
    val desc2: String = "",
    val badge: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreeItemV1Item = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV1Item> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreeItemV1Item> {
        public val defaultInstance: bilibili.app.card.v1.ThreeItemV1Item by lazy { bilibili.app.card.v1.ThreeItemV1Item() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreeItemV1Item = bilibili.app.card.v1.ThreeItemV1Item.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreeItemV1Item> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreeItemV1Item",
            messageClass = bilibili.app.card.v1.ThreeItemV1Item::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.ThreeItemV1Item::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coverLeftText",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText",
                        value = bilibili.app.card.v1.ThreeItemV1Item::coverLeftText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coverLeftIcon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverLeftIcon",
                        value = bilibili.app.card.v1.ThreeItemV1Item::coverLeftIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc1",
                        value = bilibili.app.card.v1.ThreeItemV1Item::desc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc2",
                        value = bilibili.app.card.v1.ThreeItemV1Item::desc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.card.v1.ThreeItemV1Item::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HotTopicItem(
    val cover: String = "",
    val uri: String = "",
    val param: String = "",
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.HotTopicItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotTopicItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.HotTopicItem> {
        public val defaultInstance: bilibili.app.card.v1.HotTopicItem by lazy { bilibili.app.card.v1.HotTopicItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.HotTopicItem = bilibili.app.card.v1.HotTopicItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotTopicItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.HotTopicItem",
            messageClass = bilibili.app.card.v1.HotTopicItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.HotTopicItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.HotTopicItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.card.v1.HotTopicItem::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.card.v1.HotTopicItem::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HotTopic(
    val base: bilibili.app.card.v1.Base? = null,
    val desc: String = "",
    val items: List<bilibili.app.card.v1.HotTopicItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.HotTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.HotTopic> {
        public val defaultInstance: bilibili.app.card.v1.HotTopic by lazy { bilibili.app.card.v1.HotTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.HotTopic = bilibili.app.card.v1.HotTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.HotTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.HotTopic",
            messageClass = bilibili.app.card.v1.HotTopic::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.HotTopic::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.HotTopic::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.HotTopicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.HotTopicItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.HotTopic::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicHot(
    val base: bilibili.app.card.v1.Base? = null,
    val topLeftTitle: String = "",
    val desc1: String = "",
    val desc2: String = "",
    val moreUri: String = "",
    val moreText: String = "",
    val covers: List<String> = emptyList(),
    val coverRightText: String = "",
    val topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.DynamicHot = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DynamicHot> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.DynamicHot> {
        public val defaultInstance: bilibili.app.card.v1.DynamicHot by lazy { bilibili.app.card.v1.DynamicHot() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.DynamicHot = bilibili.app.card.v1.DynamicHot.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DynamicHot> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.DynamicHot",
            messageClass = bilibili.app.card.v1.DynamicHot::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.DynamicHot::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_left_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "topLeftTitle",
                        value = bilibili.app.card.v1.DynamicHot::topLeftTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc1",
                        value = bilibili.app.card.v1.DynamicHot::desc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc2",
                        value = bilibili.app.card.v1.DynamicHot::desc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreUri",
                        value = bilibili.app.card.v1.DynamicHot::moreUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moreText",
                        value = bilibili.app.card.v1.DynamicHot::moreText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "covers",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "covers",
                        value = bilibili.app.card.v1.DynamicHot::covers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_right_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.card.v1.DynamicHot::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_rcmd_reason_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "topRcmdReasonStyle",
                        value = bilibili.app.card.v1.DynamicHot::topRcmdReasonStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MiddleCoverV3(
    val base: bilibili.app.card.v1.Base? = null,
    val desc1: String = "",
    val desc2: String = "",
    val coverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.MiddleCoverV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MiddleCoverV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.MiddleCoverV3> {
        public val defaultInstance: bilibili.app.card.v1.MiddleCoverV3 by lazy { bilibili.app.card.v1.MiddleCoverV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.MiddleCoverV3 = bilibili.app.card.v1.MiddleCoverV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.MiddleCoverV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.MiddleCoverV3",
            messageClass = bilibili.app.card.v1.MiddleCoverV3::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.MiddleCoverV3::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc1",
                        value = bilibili.app.card.v1.MiddleCoverV3::desc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc2",
                        value = bilibili.app.card.v1.MiddleCoverV3::desc2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ReasonStyle.Companion),
                        jsonName = "coverBadgeStyle",
                        value = bilibili.app.card.v1.MiddleCoverV3::coverBadgeStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LargeCoverV4(
    val base: bilibili.app.card.v1.Base? = null,
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val coverLeftText3: String = "",
    val coverBadge: String = "",
    val canPlay: Int = 0,
    val up: bilibili.app.card.v1.Up? = null,
    val shortLink: String = "",
    val shareSubtitle: String = "",
    val playNumber: String = "",
    val bvid: String = "",
    val subParam: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.LargeCoverV4 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV4> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.LargeCoverV4> {
        public val defaultInstance: bilibili.app.card.v1.LargeCoverV4 by lazy { bilibili.app.card.v1.LargeCoverV4() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.LargeCoverV4 = bilibili.app.card.v1.LargeCoverV4.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LargeCoverV4> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.LargeCoverV4",
            messageClass = bilibili.app.card.v1.LargeCoverV4::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.LargeCoverV4::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.app.card.v1.LargeCoverV4::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.app.card.v1.LargeCoverV4::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_3",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText3",
                        value = bilibili.app.card.v1.LargeCoverV4::coverLeftText3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_badge",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverBadge",
                        value = bilibili.app.card.v1.LargeCoverV4::coverBadge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canPlay",
                        value = bilibili.app.card.v1.LargeCoverV4::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Up.Companion),
                        jsonName = "up",
                        value = bilibili.app.card.v1.LargeCoverV4::up
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.card.v1.LargeCoverV4::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.card.v1.LargeCoverV4::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_number",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playNumber",
                        value = bilibili.app.card.v1.LargeCoverV4::playNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.card.v1.LargeCoverV4::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_param",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subParam",
                        value = bilibili.app.card.v1.LargeCoverV4::subParam
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PopularTopEntrance(
    val base: bilibili.app.card.v1.Base? = null,
    val items: List<bilibili.app.card.v1.EntranceItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.PopularTopEntrance = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.PopularTopEntrance> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.PopularTopEntrance> {
        public val defaultInstance: bilibili.app.card.v1.PopularTopEntrance by lazy { bilibili.app.card.v1.PopularTopEntrance() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.PopularTopEntrance = bilibili.app.card.v1.PopularTopEntrance.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.PopularTopEntrance> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.PopularTopEntrance",
            messageClass = bilibili.app.card.v1.PopularTopEntrance::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Base.Companion),
                        jsonName = "base",
                        value = bilibili.app.card.v1.PopularTopEntrance::base
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.EntranceItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.EntranceItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.card.v1.PopularTopEntrance::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EntranceItem(
    val goto: String = "",
    val icon: String = "",
    val title: String = "",
    val moduleId: String = "",
    val uri: String = "",
    val entranceId: Long = 0L,
    val bubble: bilibili.app.card.v1.Bubble? = null,
    val entranceType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.EntranceItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.EntranceItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.EntranceItem> {
        public val defaultInstance: bilibili.app.card.v1.EntranceItem by lazy { bilibili.app.card.v1.EntranceItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.EntranceItem = bilibili.app.card.v1.EntranceItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.EntranceItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.EntranceItem",
            messageClass = bilibili.app.card.v1.EntranceItem::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.card.v1.EntranceItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.card.v1.EntranceItem::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.EntranceItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleId",
                        value = bilibili.app.card.v1.EntranceItem::moduleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.EntranceItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "entranceId",
                        value = bilibili.app.card.v1.EntranceItem::entranceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Bubble.Companion),
                        jsonName = "bubble",
                        value = bilibili.app.card.v1.EntranceItem::bubble
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "entranceType",
                        value = bilibili.app.card.v1.EntranceItem::entranceType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Bubble(
    val bubbleContent: String = "",
    val version: Int = 0,
    val stime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Bubble = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Bubble> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Bubble> {
        public val defaultInstance: bilibili.app.card.v1.Bubble by lazy { bilibili.app.card.v1.Bubble() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Bubble = bilibili.app.card.v1.Bubble.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Bubble> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Bubble",
            messageClass = bilibili.app.card.v1.Bubble::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bubbleContent",
                        value = bilibili.app.card.v1.Bubble::bubbleContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "version",
                        value = bilibili.app.card.v1.Bubble::version
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.app.card.v1.Bubble::stime
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV5")
public fun SmallCoverV5?.orDefault(): bilibili.app.card.v1.SmallCoverV5 = this ?: SmallCoverV5.defaultInstance

private fun SmallCoverV5.protoMergeImpl(plus: pbandk.Message?): SmallCoverV5 = (plus as? SmallCoverV5)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        up = up?.plus(plus.up) ?: plus.up,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        hotwordEntrance = hotwordEntrance?.plus(plus.hotwordEntrance) ?: plus.hotwordEntrance,
        cornerMarkStyle = cornerMarkStyle?.plus(plus.cornerMarkStyle) ?: plus.cornerMarkStyle,
        leftCornerMarkStyle = leftCornerMarkStyle?.plus(plus.leftCornerMarkStyle) ?: plus.leftCornerMarkStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV5.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV5 {
    var base: bilibili.app.card.v1.Base? = null
    var coverGif = ""
    var up: bilibili.app.card.v1.Up? = null
    var coverRightText1 = ""
    var rightDesc1 = ""
    var rightDesc2 = ""
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var hotwordEntrance: bilibili.app.card.v1.HotwordEntrance? = null
    var cornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rightIcon1 = 0
    var rightIcon2 = 0
    var leftCornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null
    var coverRightTextContentDescription = ""
    var rightDesc1ContentDescription = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverGif = _fieldValue as String
            3 -> up = _fieldValue as bilibili.app.card.v1.Up
            4 -> coverRightText1 = _fieldValue as String
            5 -> rightDesc1 = _fieldValue as String
            6 -> rightDesc2 = _fieldValue as String
            7 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            8 -> hotwordEntrance = _fieldValue as bilibili.app.card.v1.HotwordEntrance
            9 -> cornerMarkStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            10 -> rightIcon1 = _fieldValue as Int
            11 -> rightIcon2 = _fieldValue as Int
            12 -> leftCornerMarkStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            13 -> coverRightTextContentDescription = _fieldValue as String
            14 -> rightDesc1ContentDescription = _fieldValue as String
        }
    }

    return SmallCoverV5(base, coverGif, up, coverRightText1,
        rightDesc1, rightDesc2, rcmdReasonStyle, hotwordEntrance,
        cornerMarkStyle, rightIcon1, rightIcon2, leftCornerMarkStyle,
        coverRightTextContentDescription, rightDesc1ContentDescription, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverV5Ad")
public fun SmallCoverV5Ad?.orDefault(): bilibili.app.card.v1.SmallCoverV5Ad = this ?: SmallCoverV5Ad.defaultInstance

private fun SmallCoverV5Ad.protoMergeImpl(plus: pbandk.Message?): SmallCoverV5Ad = (plus as? SmallCoverV5Ad)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        up = up?.plus(plus.up) ?: plus.up,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        hotwordEntrance = hotwordEntrance?.plus(plus.hotwordEntrance) ?: plus.hotwordEntrance,
        cornerMarkStyle = cornerMarkStyle?.plus(plus.cornerMarkStyle) ?: plus.cornerMarkStyle,
        leftCornerMarkStyle = leftCornerMarkStyle?.plus(plus.leftCornerMarkStyle) ?: plus.leftCornerMarkStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverV5Ad.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverV5Ad {
    var base: bilibili.app.card.v1.Base? = null
    var coverGif = ""
    var up: bilibili.app.card.v1.Up? = null
    var coverRightText1 = ""
    var rightDesc1 = ""
    var rightDesc2 = ""
    var rcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var hotwordEntrance: bilibili.app.card.v1.HotwordEntrance? = null
    var cornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rightIcon1 = 0
    var rightIcon2 = 0
    var leftCornerMarkStyle: bilibili.app.card.v1.ReasonStyle? = null
    var coverRightTextContentDescription = ""
    var rightDesc1ContentDescription = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverGif = _fieldValue as String
            3 -> up = _fieldValue as bilibili.app.card.v1.Up
            4 -> coverRightText1 = _fieldValue as String
            5 -> rightDesc1 = _fieldValue as String
            6 -> rightDesc2 = _fieldValue as String
            7 -> rcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            8 -> hotwordEntrance = _fieldValue as bilibili.app.card.v1.HotwordEntrance
            9 -> cornerMarkStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            10 -> rightIcon1 = _fieldValue as Int
            11 -> rightIcon2 = _fieldValue as Int
            12 -> leftCornerMarkStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            13 -> coverRightTextContentDescription = _fieldValue as String
            14 -> rightDesc1ContentDescription = _fieldValue as String
        }
    }

    return SmallCoverV5Ad(base, coverGif, up, coverRightText1,
        rightDesc1, rightDesc2, rcmdReasonStyle, hotwordEntrance,
        cornerMarkStyle, rightIcon1, rightIcon2, leftCornerMarkStyle,
        coverRightTextContentDescription, rightDesc1ContentDescription, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotwordEntrance")
public fun HotwordEntrance?.orDefault(): bilibili.app.card.v1.HotwordEntrance = this ?: HotwordEntrance.defaultInstance

private fun HotwordEntrance.protoMergeImpl(plus: pbandk.Message?): HotwordEntrance = (plus as? HotwordEntrance)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotwordEntrance.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotwordEntrance {
    var hotwordId = 0L
    var hotText = ""
    var h5Url = ""
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hotwordId = _fieldValue as Long
            2 -> hotText = _fieldValue as String
            3 -> h5Url = _fieldValue as String
            4 -> icon = _fieldValue as String
        }
    }

    return HotwordEntrance(hotwordId, hotText, h5Url, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLargeCoverV1")
public fun LargeCoverV1?.orDefault(): bilibili.app.card.v1.LargeCoverV1 = this ?: LargeCoverV1.defaultInstance

private fun LargeCoverV1.protoMergeImpl(plus: pbandk.Message?): LargeCoverV1 = (plus as? LargeCoverV1)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        topRcmdReasonStyle = topRcmdReasonStyle?.plus(plus.topRcmdReasonStyle) ?: plus.topRcmdReasonStyle,
        bottomRcmdReasonStyle = bottomRcmdReasonStyle?.plus(plus.bottomRcmdReasonStyle) ?: plus.bottomRcmdReasonStyle,
        rcmdReasonStyleV2 = rcmdReasonStyleV2?.plus(plus.rcmdReasonStyleV2) ?: plus.rcmdReasonStyleV2,
        leftCoverBadgeStyle = leftCoverBadgeStyle?.plus(plus.leftCoverBadgeStyle) ?: plus.leftCoverBadgeStyle,
        rightCoverBadgeStyle = rightCoverBadgeStyle?.plus(plus.rightCoverBadgeStyle) ?: plus.rightCoverBadgeStyle,
        likeButton = likeButton?.plus(plus.likeButton) ?: plus.likeButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LargeCoverV1.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LargeCoverV1 {
    var base: bilibili.app.card.v1.Base? = null
    var coverGif = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var coverLeftText3 = ""
    var coverBadge = ""
    var topRcmdReason = ""
    var bottomRcmdReason = ""
    var desc = ""
    var officialIcon = 0
    var canPlay = 0
    var topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var bottomRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rcmdReasonStyleV2: bilibili.app.card.v1.ReasonStyle? = null
    var leftCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null
    var rightCoverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null
    var coverBadge2 = ""
    var likeButton: bilibili.app.card.v1.LikeButton? = null
    var titleSingleLine = 0
    var coverRightText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverGif = _fieldValue as String
            3 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            4 -> coverLeftText1 = _fieldValue as String
            5 -> coverLeftText2 = _fieldValue as String
            6 -> coverLeftText3 = _fieldValue as String
            7 -> coverBadge = _fieldValue as String
            8 -> topRcmdReason = _fieldValue as String
            9 -> bottomRcmdReason = _fieldValue as String
            10 -> desc = _fieldValue as String
            11 -> officialIcon = _fieldValue as Int
            12 -> canPlay = _fieldValue as Int
            13 -> topRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            14 -> bottomRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            15 -> rcmdReasonStyleV2 = _fieldValue as bilibili.app.card.v1.ReasonStyle
            16 -> leftCoverBadgeStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            17 -> rightCoverBadgeStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            18 -> coverBadge2 = _fieldValue as String
            19 -> likeButton = _fieldValue as bilibili.app.card.v1.LikeButton
            20 -> titleSingleLine = _fieldValue as Int
            21 -> coverRightText = _fieldValue as String
        }
    }

    return LargeCoverV1(base, coverGif, avatar, coverLeftText1,
        coverLeftText2, coverLeftText3, coverBadge, topRcmdReason,
        bottomRcmdReason, desc, officialIcon, canPlay,
        topRcmdReasonStyle, bottomRcmdReasonStyle, rcmdReasonStyleV2, leftCoverBadgeStyle,
        rightCoverBadgeStyle, coverBadge2, likeButton, titleSingleLine,
        coverRightText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreeItemAllV2")
public fun ThreeItemAllV2?.orDefault(): bilibili.app.card.v1.ThreeItemAllV2 = this ?: ThreeItemAllV2.defaultInstance

private fun ThreeItemAllV2.protoMergeImpl(plus: pbandk.Message?): ThreeItemAllV2 = (plus as? ThreeItemAllV2)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        topRcmdReasonStyle = topRcmdReasonStyle?.plus(plus.topRcmdReasonStyle) ?: plus.topRcmdReasonStyle,
        item = item + plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreeItemAllV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreeItemAllV2 {
    var base: bilibili.app.card.v1.Base? = null
    var topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var item: pbandk.ListWithSize.Builder<bilibili.app.card.v1.TwoItemHV1Item>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> topRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            3 -> item = (item ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.TwoItemHV1Item> }
        }
    }

    return ThreeItemAllV2(base, topRcmdReasonStyle, pbandk.ListWithSize.Builder.fixed(item), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTwoItemHV1Item")
public fun TwoItemHV1Item?.orDefault(): bilibili.app.card.v1.TwoItemHV1Item = this ?: TwoItemHV1Item.defaultInstance

private fun TwoItemHV1Item.protoMergeImpl(plus: pbandk.Message?): TwoItemHV1Item = (plus as? TwoItemHV1Item)?.let {
    it.copy(
        args = args?.plus(plus.args) ?: plus.args,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TwoItemHV1Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TwoItemHV1Item {
    var title = ""
    var cover = ""
    var uri = ""
    var param = ""
    var args: bilibili.app.card.v1.Args? = null
    var goto = ""
    var coverLeftText1 = ""
    var coverLeftIcon1 = 0
    var coverRightText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> param = _fieldValue as String
            5 -> args = _fieldValue as bilibili.app.card.v1.Args
            6 -> goto = _fieldValue as String
            7 -> coverLeftText1 = _fieldValue as String
            8 -> coverLeftIcon1 = _fieldValue as Int
            9 -> coverRightText = _fieldValue as String
        }
    }

    return TwoItemHV1Item(title, cover, uri, param,
        args, goto, coverLeftText1, coverLeftIcon1,
        coverRightText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRcmdOneItem")
public fun RcmdOneItem?.orDefault(): bilibili.app.card.v1.RcmdOneItem = this ?: RcmdOneItem.defaultInstance

private fun RcmdOneItem.protoMergeImpl(plus: pbandk.Message?): RcmdOneItem = (plus as? RcmdOneItem)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        topRcmdReasonStyle = topRcmdReasonStyle?.plus(plus.topRcmdReasonStyle) ?: plus.topRcmdReasonStyle,
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RcmdOneItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RcmdOneItem {
    var base: bilibili.app.card.v1.Base? = null
    var topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null
    var item: bilibili.app.card.v1.SmallCoverRcmdItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> topRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
            3 -> item = _fieldValue as bilibili.app.card.v1.SmallCoverRcmdItem
        }
    }

    return RcmdOneItem(base, topRcmdReasonStyle, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSmallCoverRcmdItem")
public fun SmallCoverRcmdItem?.orDefault(): bilibili.app.card.v1.SmallCoverRcmdItem = this ?: SmallCoverRcmdItem.defaultInstance

private fun SmallCoverRcmdItem.protoMergeImpl(plus: pbandk.Message?): SmallCoverRcmdItem = (plus as? SmallCoverRcmdItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SmallCoverRcmdItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SmallCoverRcmdItem {
    var title = ""
    var cover = ""
    var uri = ""
    var param = ""
    var goto = ""
    var coverRightText1 = ""
    var rightDesc1 = ""
    var rightDesc2 = ""
    var coverGif = ""
    var rightIcon1 = 0
    var rightIcon2 = 0
    var coverRightTextContentDescription = ""
    var rightDesc1ContentDescription = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> param = _fieldValue as String
            5 -> goto = _fieldValue as String
            6 -> coverRightText1 = _fieldValue as String
            7 -> rightDesc1 = _fieldValue as String
            8 -> rightDesc2 = _fieldValue as String
            9 -> coverGif = _fieldValue as String
            10 -> rightIcon1 = _fieldValue as Int
            11 -> rightIcon2 = _fieldValue as Int
            12 -> coverRightTextContentDescription = _fieldValue as String
            13 -> rightDesc1ContentDescription = _fieldValue as String
        }
    }

    return SmallCoverRcmdItem(title, cover, uri, param,
        goto, coverRightText1, rightDesc1, rightDesc2,
        coverGif, rightIcon1, rightIcon2, coverRightTextContentDescription,
        rightDesc1ContentDescription, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreeItemV1")
public fun ThreeItemV1?.orDefault(): bilibili.app.card.v1.ThreeItemV1 = this ?: ThreeItemV1.defaultInstance

private fun ThreeItemV1.protoMergeImpl(plus: pbandk.Message?): ThreeItemV1 = (plus as? ThreeItemV1)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreeItemV1.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreeItemV1 {
    var base: bilibili.app.card.v1.Base? = null
    var titleIcon = 0
    var moreUri = ""
    var moreText = ""
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.ThreeItemV1Item>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> titleIcon = _fieldValue as Int
            3 -> moreUri = _fieldValue as String
            4 -> moreText = _fieldValue as String
            5 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.ThreeItemV1Item> }
        }
    }

    return ThreeItemV1(base, titleIcon, moreUri, moreText,
        pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreeItemV1Item")
public fun ThreeItemV1Item?.orDefault(): bilibili.app.card.v1.ThreeItemV1Item = this ?: ThreeItemV1Item.defaultInstance

private fun ThreeItemV1Item.protoMergeImpl(plus: pbandk.Message?): ThreeItemV1Item = (plus as? ThreeItemV1Item)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreeItemV1Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreeItemV1Item {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftText = ""
    var coverLeftIcon = 0
    var desc1 = ""
    var desc2 = ""
    var badge = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftText = _fieldValue as String
            3 -> coverLeftIcon = _fieldValue as Int
            4 -> desc1 = _fieldValue as String
            5 -> desc2 = _fieldValue as String
            6 -> badge = _fieldValue as String
        }
    }

    return ThreeItemV1Item(base, coverLeftText, coverLeftIcon, desc1,
        desc2, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotTopicItem")
public fun HotTopicItem?.orDefault(): bilibili.app.card.v1.HotTopicItem = this ?: HotTopicItem.defaultInstance

private fun HotTopicItem.protoMergeImpl(plus: pbandk.Message?): HotTopicItem = (plus as? HotTopicItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotTopicItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotTopicItem {
    var cover = ""
    var uri = ""
    var param = ""
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> param = _fieldValue as String
            4 -> name = _fieldValue as String
        }
    }

    return HotTopicItem(cover, uri, param, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotTopic")
public fun HotTopic?.orDefault(): bilibili.app.card.v1.HotTopic = this ?: HotTopic.defaultInstance

private fun HotTopic.protoMergeImpl(plus: pbandk.Message?): HotTopic = (plus as? HotTopic)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotTopic {
    var base: bilibili.app.card.v1.Base? = null
    var desc = ""
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.HotTopicItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> desc = _fieldValue as String
            3 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.HotTopicItem> }
        }
    }

    return HotTopic(base, desc, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicHot")
public fun DynamicHot?.orDefault(): bilibili.app.card.v1.DynamicHot = this ?: DynamicHot.defaultInstance

private fun DynamicHot.protoMergeImpl(plus: pbandk.Message?): DynamicHot = (plus as? DynamicHot)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        covers = covers + plus.covers,
        topRcmdReasonStyle = topRcmdReasonStyle?.plus(plus.topRcmdReasonStyle) ?: plus.topRcmdReasonStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicHot.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicHot {
    var base: bilibili.app.card.v1.Base? = null
    var topLeftTitle = ""
    var desc1 = ""
    var desc2 = ""
    var moreUri = ""
    var moreText = ""
    var covers: pbandk.ListWithSize.Builder<String>? = null
    var coverRightText = ""
    var topRcmdReasonStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> topLeftTitle = _fieldValue as String
            3 -> desc1 = _fieldValue as String
            4 -> desc2 = _fieldValue as String
            5 -> moreUri = _fieldValue as String
            6 -> moreText = _fieldValue as String
            7 -> covers = (covers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            8 -> coverRightText = _fieldValue as String
            9 -> topRcmdReasonStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return DynamicHot(base, topLeftTitle, desc1, desc2,
        moreUri, moreText, pbandk.ListWithSize.Builder.fixed(covers), coverRightText,
        topRcmdReasonStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMiddleCoverV3")
public fun MiddleCoverV3?.orDefault(): bilibili.app.card.v1.MiddleCoverV3 = this ?: MiddleCoverV3.defaultInstance

private fun MiddleCoverV3.protoMergeImpl(plus: pbandk.Message?): MiddleCoverV3 = (plus as? MiddleCoverV3)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        coverBadgeStyle = coverBadgeStyle?.plus(plus.coverBadgeStyle) ?: plus.coverBadgeStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MiddleCoverV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MiddleCoverV3 {
    var base: bilibili.app.card.v1.Base? = null
    var desc1 = ""
    var desc2 = ""
    var coverBadgeStyle: bilibili.app.card.v1.ReasonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> desc1 = _fieldValue as String
            3 -> desc2 = _fieldValue as String
            4 -> coverBadgeStyle = _fieldValue as bilibili.app.card.v1.ReasonStyle
        }
    }

    return MiddleCoverV3(base, desc1, desc2, coverBadgeStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLargeCoverV4")
public fun LargeCoverV4?.orDefault(): bilibili.app.card.v1.LargeCoverV4 = this ?: LargeCoverV4.defaultInstance

private fun LargeCoverV4.protoMergeImpl(plus: pbandk.Message?): LargeCoverV4 = (plus as? LargeCoverV4)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        up = up?.plus(plus.up) ?: plus.up,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LargeCoverV4.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LargeCoverV4 {
    var base: bilibili.app.card.v1.Base? = null
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var coverLeftText3 = ""
    var coverBadge = ""
    var canPlay = 0
    var up: bilibili.app.card.v1.Up? = null
    var shortLink = ""
    var shareSubtitle = ""
    var playNumber = ""
    var bvid = ""
    var subParam = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> coverLeftText1 = _fieldValue as String
            3 -> coverLeftText2 = _fieldValue as String
            4 -> coverLeftText3 = _fieldValue as String
            5 -> coverBadge = _fieldValue as String
            6 -> canPlay = _fieldValue as Int
            7 -> up = _fieldValue as bilibili.app.card.v1.Up
            8 -> shortLink = _fieldValue as String
            9 -> shareSubtitle = _fieldValue as String
            10 -> playNumber = _fieldValue as String
            11 -> bvid = _fieldValue as String
            12 -> subParam = _fieldValue as String
        }
    }

    return LargeCoverV4(base, coverLeftText1, coverLeftText2, coverLeftText3,
        coverBadge, canPlay, up, shortLink,
        shareSubtitle, playNumber, bvid, subParam, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPopularTopEntrance")
public fun PopularTopEntrance?.orDefault(): bilibili.app.card.v1.PopularTopEntrance = this ?: PopularTopEntrance.defaultInstance

private fun PopularTopEntrance.protoMergeImpl(plus: pbandk.Message?): PopularTopEntrance = (plus as? PopularTopEntrance)?.let {
    it.copy(
        base = base?.plus(plus.base) ?: plus.base,
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PopularTopEntrance.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PopularTopEntrance {
    var base: bilibili.app.card.v1.Base? = null
    var items: pbandk.ListWithSize.Builder<bilibili.app.card.v1.EntranceItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> base = _fieldValue as bilibili.app.card.v1.Base
            2 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.EntranceItem> }
        }
    }

    return PopularTopEntrance(base, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEntranceItem")
public fun EntranceItem?.orDefault(): bilibili.app.card.v1.EntranceItem = this ?: EntranceItem.defaultInstance

private fun EntranceItem.protoMergeImpl(plus: pbandk.Message?): EntranceItem = (plus as? EntranceItem)?.let {
    it.copy(
        bubble = bubble?.plus(plus.bubble) ?: plus.bubble,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EntranceItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EntranceItem {
    var goto = ""
    var icon = ""
    var title = ""
    var moduleId = ""
    var uri = ""
    var entranceId = 0L
    var bubble: bilibili.app.card.v1.Bubble? = null
    var entranceType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> goto = _fieldValue as String
            2 -> icon = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> moduleId = _fieldValue as String
            5 -> uri = _fieldValue as String
            6 -> entranceId = _fieldValue as Long
            7 -> bubble = _fieldValue as bilibili.app.card.v1.Bubble
            8 -> entranceType = _fieldValue as Int
        }
    }

    return EntranceItem(goto, icon, title, moduleId,
        uri, entranceId, bubble, entranceType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBubble")
public fun Bubble?.orDefault(): bilibili.app.card.v1.Bubble = this ?: Bubble.defaultInstance

private fun Bubble.protoMergeImpl(plus: pbandk.Message?): Bubble = (plus as? Bubble)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Bubble.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Bubble {
    var bubbleContent = ""
    var version = 0
    var stime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bubbleContent = _fieldValue as String
            2 -> version = _fieldValue as Int
            3 -> stime = _fieldValue as Long
        }
    }

    return Bubble(bubbleContent, version, stime, unknownFields)
}
