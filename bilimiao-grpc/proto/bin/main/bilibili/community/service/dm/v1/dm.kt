@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.community.service.dm.v1

@pbandk.Export
public sealed class AvatarType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.AvatarType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AvatarType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : AvatarType(0, "AvatarTypeNone")
    public object NFT : AvatarType(1, "AvatarTypeNFT")
    public class UNRECOGNIZED(value: Int) : AvatarType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.AvatarType> {
        public val values: List<bilibili.community.service.dm.v1.AvatarType> by lazy { listOf(NONE, NFT) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.AvatarType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.AvatarType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AvatarType with name: $name")
    }
}

@pbandk.Export
public sealed class BubbleType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.BubbleType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "BubbleType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : BubbleType(0, "BubbleTypeNone")
    public object CLICK_BUTTON : BubbleType(1, "BubbleTypeClickButton")
    public object DM_SETTING_PANEL : BubbleType(2, "BubbleTypeDmSettingPanel")
    public class UNRECOGNIZED(value: Int) : BubbleType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.BubbleType> {
        public val values: List<bilibili.community.service.dm.v1.BubbleType> by lazy { listOf(NONE, CLICK_BUTTON, DM_SETTING_PANEL) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.BubbleType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.BubbleType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No BubbleType with name: $name")
    }
}

@pbandk.Export
public sealed class CheckboxType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.CheckboxType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CheckboxType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : CheckboxType(0, "CheckboxTypeNone")
    public object ENCOURAGE : CheckboxType(1, "CheckboxTypeEncourage")
    public object COLOR_DM : CheckboxType(2, "CheckboxTypeColorDM")
    public class UNRECOGNIZED(value: Int) : CheckboxType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.CheckboxType> {
        public val values: List<bilibili.community.service.dm.v1.CheckboxType> by lazy { listOf(NONE, ENCOURAGE, COLOR_DM) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.CheckboxType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.CheckboxType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CheckboxType with name: $name")
    }
}

@pbandk.Export
public sealed class DMAttrBit(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.DMAttrBit && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DMAttrBit.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object PROTECT : DMAttrBit(0, "DMAttrBitProtect")
    public object FROM_LIVE : DMAttrBit(1, "DMAttrBitFromLive")
    public object DMATTR_HIGH_LIKE : DMAttrBit(2, "DMAttrHighLike")
    public class UNRECOGNIZED(value: Int) : DMAttrBit(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.DMAttrBit> {
        public val values: List<bilibili.community.service.dm.v1.DMAttrBit> by lazy { listOf(PROTECT, FROM_LIVE, DMATTR_HIGH_LIKE) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.DMAttrBit = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.DMAttrBit = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DMAttrBit with name: $name")
    }
}

@pbandk.Export
public sealed class DmColorfulType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.DmColorfulType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DmColorfulType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE_TYPE : DmColorfulType(0, "NoneType")
    public object VIP_GRADUAL_COLOR : DmColorfulType(60001, "VipGradualColor")
    public class UNRECOGNIZED(value: Int) : DmColorfulType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.DmColorfulType> {
        public val values: List<bilibili.community.service.dm.v1.DmColorfulType> by lazy { listOf(NONE_TYPE, VIP_GRADUAL_COLOR) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.DmColorfulType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.DmColorfulType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DmColorfulType with name: $name")
    }
}

@pbandk.Export
public sealed class ExposureType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.ExposureType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ExposureType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ExposureType(0, "ExposureTypeNone")
    public object DMSEND : ExposureType(1, "ExposureTypeDMSend")
    public class UNRECOGNIZED(value: Int) : ExposureType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.ExposureType> {
        public val values: List<bilibili.community.service.dm.v1.ExposureType> by lazy { listOf(NONE, DMSEND) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.ExposureType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.ExposureType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ExposureType with name: $name")
    }
}

@pbandk.Export
public sealed class PostPanelBizType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.PostPanelBizType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PostPanelBizType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : PostPanelBizType(0, "PostPanelBizTypeNone")
    public object ENCOURAGE : PostPanelBizType(1, "PostPanelBizTypeEncourage")
    public object COLOR_DM : PostPanelBizType(2, "PostPanelBizTypeColorDM")
    public object NFTDM : PostPanelBizType(3, "PostPanelBizTypeNFTDM")
    public object FRAG_CLOSE : PostPanelBizType(4, "PostPanelBizTypeFragClose")
    public object RECOMMEND : PostPanelBizType(5, "PostPanelBizTypeRecommend")
    public class UNRECOGNIZED(value: Int) : PostPanelBizType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.PostPanelBizType> {
        public val values: List<bilibili.community.service.dm.v1.PostPanelBizType> by lazy { listOf(NONE, ENCOURAGE, COLOR_DM, NFTDM, FRAG_CLOSE, RECOMMEND) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.PostPanelBizType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.PostPanelBizType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PostPanelBizType with name: $name")
    }
}

@pbandk.Export
public sealed class PostStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.PostStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PostStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NORMAL : PostStatus(0, "PostStatusNormal")
    public object CLOSED : PostStatus(1, "PostStatusClosed")
    public class UNRECOGNIZED(value: Int) : PostStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.PostStatus> {
        public val values: List<bilibili.community.service.dm.v1.PostStatus> by lazy { listOf(NORMAL, CLOSED) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.PostStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.PostStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PostStatus with name: $name")
    }
}

@pbandk.Export
public sealed class RenderType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.RenderType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "RenderType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : RenderType(0, "RenderTypeNone")
    public object SINGLE : RenderType(1, "RenderTypeSingle")
    public object ROTATION : RenderType(2, "RenderTypeRotation")
    public class UNRECOGNIZED(value: Int) : RenderType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.RenderType> {
        public val values: List<bilibili.community.service.dm.v1.RenderType> by lazy { listOf(NONE, SINGLE, ROTATION) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.RenderType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.RenderType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RenderType with name: $name")
    }
}

@pbandk.Export
public sealed class SubtitleAiStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.SubtitleAiStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SubtitleAiStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : SubtitleAiStatus(0, "None")
    public object EXPOSURE : SubtitleAiStatus(1, "Exposure")
    public object ASSIST : SubtitleAiStatus(2, "Assist")
    public class UNRECOGNIZED(value: Int) : SubtitleAiStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.SubtitleAiStatus> {
        public val values: List<bilibili.community.service.dm.v1.SubtitleAiStatus> by lazy { listOf(NONE, EXPOSURE, ASSIST) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.SubtitleAiStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.SubtitleAiStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SubtitleAiStatus with name: $name")
    }
}

@pbandk.Export
public sealed class SubtitleAiType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.SubtitleAiType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SubtitleAiType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NORMAL : SubtitleAiType(0, "Normal")
    public object TRANSLATE : SubtitleAiType(1, "Translate")
    public class UNRECOGNIZED(value: Int) : SubtitleAiType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.SubtitleAiType> {
        public val values: List<bilibili.community.service.dm.v1.SubtitleAiType> by lazy { listOf(NORMAL, TRANSLATE) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.SubtitleAiType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.SubtitleAiType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SubtitleAiType with name: $name")
    }
}

@pbandk.Export
public sealed class SubtitleType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.SubtitleType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SubtitleType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CC : SubtitleType(0, "CC")
    public object AI : SubtitleType(1, "AI")
    public class UNRECOGNIZED(value: Int) : SubtitleType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.SubtitleType> {
        public val values: List<bilibili.community.service.dm.v1.SubtitleType> by lazy { listOf(CC, AI) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.SubtitleType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.SubtitleType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SubtitleType with name: $name")
    }
}

@pbandk.Export
public sealed class ToastFunctionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.community.service.dm.v1.ToastFunctionType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ToastFunctionType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ToastFunctionType(0, "ToastFunctionTypeNone")
    public object POST_PANEL : ToastFunctionType(1, "ToastFunctionTypePostPanel")
    public class UNRECOGNIZED(value: Int) : ToastFunctionType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.community.service.dm.v1.ToastFunctionType> {
        public val values: List<bilibili.community.service.dm.v1.ToastFunctionType> by lazy { listOf(NONE, POST_PANEL) }
        override fun fromValue(value: Int): bilibili.community.service.dm.v1.ToastFunctionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.community.service.dm.v1.ToastFunctionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ToastFunctionType with name: $name")
    }
}

@pbandk.Export
public data class Avatar(
    val id: String = "",
    val url: String = "",
    val avatarType: bilibili.community.service.dm.v1.AvatarType = bilibili.community.service.dm.v1.AvatarType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Avatar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Avatar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Avatar> {
        public val defaultInstance: bilibili.community.service.dm.v1.Avatar by lazy { bilibili.community.service.dm.v1.Avatar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Avatar = bilibili.community.service.dm.v1.Avatar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Avatar> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Avatar",
            messageClass = bilibili.community.service.dm.v1.Avatar::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.community.service.dm.v1.Avatar::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.community.service.dm.v1.Avatar::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.AvatarType.Companion),
                        jsonName = "avatarType",
                        value = bilibili.community.service.dm.v1.Avatar::avatarType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Bubble(
    val text: String = "",
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Bubble = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Bubble> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Bubble> {
        public val defaultInstance: bilibili.community.service.dm.v1.Bubble by lazy { bilibili.community.service.dm.v1.Bubble() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Bubble = bilibili.community.service.dm.v1.Bubble.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Bubble> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Bubble",
            messageClass = bilibili.community.service.dm.v1.Bubble::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.Bubble::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.community.service.dm.v1.Bubble::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BubbleV2(
    val text: String = "",
    val url: String = "",
    val bubbleType: bilibili.community.service.dm.v1.BubbleType = bilibili.community.service.dm.v1.BubbleType.fromValue(0),
    val exposureOnce: Boolean = false,
    val exposureType: bilibili.community.service.dm.v1.ExposureType = bilibili.community.service.dm.v1.ExposureType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.BubbleV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BubbleV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.BubbleV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.BubbleV2 by lazy { bilibili.community.service.dm.v1.BubbleV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.BubbleV2 = bilibili.community.service.dm.v1.BubbleV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BubbleV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.BubbleV2",
            messageClass = bilibili.community.service.dm.v1.BubbleV2::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.BubbleV2::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.community.service.dm.v1.BubbleV2::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.BubbleType.Companion),
                        jsonName = "bubbleType",
                        value = bilibili.community.service.dm.v1.BubbleV2::bubbleType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_once",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "exposureOnce",
                        value = bilibili.community.service.dm.v1.BubbleV2::exposureOnce
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.ExposureType.Companion),
                        jsonName = "exposureType",
                        value = bilibili.community.service.dm.v1.BubbleV2::exposureType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val text: String = "",
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Button> {
        public val defaultInstance: bilibili.community.service.dm.v1.Button by lazy { bilibili.community.service.dm.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Button = bilibili.community.service.dm.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Button",
            messageClass = bilibili.community.service.dm.v1.Button::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.Button::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.community.service.dm.v1.Button::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BuzzwordConfig(
    val keywords: List<bilibili.community.service.dm.v1.BuzzwordShowConfig> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.BuzzwordConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BuzzwordConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.BuzzwordConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.BuzzwordConfig by lazy { bilibili.community.service.dm.v1.BuzzwordConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.BuzzwordConfig = bilibili.community.service.dm.v1.BuzzwordConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BuzzwordConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.BuzzwordConfig",
            messageClass = bilibili.community.service.dm.v1.BuzzwordConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keywords",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.BuzzwordShowConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.BuzzwordShowConfig.Companion)),
                        jsonName = "keywords",
                        value = bilibili.community.service.dm.v1.BuzzwordConfig::keywords
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BuzzwordShowConfig(
    val name: String = "",
    val schema: String = "",
    val source: Int = 0,
    val id: Long = 0L,
    val buzzwordId: Long = 0L,
    val schemaType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.BuzzwordShowConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BuzzwordShowConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.BuzzwordShowConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.BuzzwordShowConfig by lazy { bilibili.community.service.dm.v1.BuzzwordShowConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.BuzzwordShowConfig = bilibili.community.service.dm.v1.BuzzwordShowConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.BuzzwordShowConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.BuzzwordShowConfig",
            messageClass = bilibili.community.service.dm.v1.BuzzwordShowConfig::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schema",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::schema
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "source",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buzzword_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "buzzwordId",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::buzzwordId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "schemaType",
                        value = bilibili.community.service.dm.v1.BuzzwordShowConfig::schemaType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CheckBox(
    val text: String = "",
    val type: bilibili.community.service.dm.v1.CheckboxType = bilibili.community.service.dm.v1.CheckboxType.fromValue(0),
    val defaultValue: Boolean = false,
    val show: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.CheckBox = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CheckBox> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.CheckBox> {
        public val defaultInstance: bilibili.community.service.dm.v1.CheckBox by lazy { bilibili.community.service.dm.v1.CheckBox() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.CheckBox = bilibili.community.service.dm.v1.CheckBox.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CheckBox> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.CheckBox",
            messageClass = bilibili.community.service.dm.v1.CheckBox::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.CheckBox::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.CheckboxType.Companion),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.CheckBox::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "defaultValue",
                        value = bilibili.community.service.dm.v1.CheckBox::defaultValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.community.service.dm.v1.CheckBox::show
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CheckBoxV2(
    val text: String = "",
    val type: Int = 0,
    val defaultValue: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.CheckBoxV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CheckBoxV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.CheckBoxV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.CheckBoxV2 by lazy { bilibili.community.service.dm.v1.CheckBoxV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.CheckBoxV2 = bilibili.community.service.dm.v1.CheckBoxV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CheckBoxV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.CheckBoxV2",
            messageClass = bilibili.community.service.dm.v1.CheckBoxV2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.CheckBoxV2::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.CheckBoxV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "defaultValue",
                        value = bilibili.community.service.dm.v1.CheckBoxV2::defaultValue
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickButton(
    val portraitText: List<String> = emptyList(),
    val landscapeText: List<String> = emptyList(),
    val portraitTextFocus: List<String> = emptyList(),
    val landscapeTextFocus: List<String> = emptyList(),
    val renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0),
    val show: Boolean = false,
    val bubble: bilibili.community.service.dm.v1.Bubble? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.ClickButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ClickButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.ClickButton> {
        public val defaultInstance: bilibili.community.service.dm.v1.ClickButton by lazy { bilibili.community.service.dm.v1.ClickButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.ClickButton = bilibili.community.service.dm.v1.ClickButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ClickButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.ClickButton",
            messageClass = bilibili.community.service.dm.v1.ClickButton::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitText",
                        value = bilibili.community.service.dm.v1.ClickButton::portraitText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapeText",
                        value = bilibili.community.service.dm.v1.ClickButton::landscapeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_text_focus",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitTextFocus",
                        value = bilibili.community.service.dm.v1.ClickButton::portraitTextFocus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_text_focus",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapeTextFocus",
                        value = bilibili.community.service.dm.v1.ClickButton::landscapeTextFocus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "render_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.RenderType.Companion),
                        jsonName = "renderType",
                        value = bilibili.community.service.dm.v1.ClickButton::renderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.community.service.dm.v1.ClickButton::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Bubble.Companion),
                        jsonName = "bubble",
                        value = bilibili.community.service.dm.v1.ClickButton::bubble
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickButtonV2(
    val portraitText: List<String> = emptyList(),
    val landscapeText: List<String> = emptyList(),
    val portraitTextFocus: List<String> = emptyList(),
    val landscapeTextFocus: List<String> = emptyList(),
    val renderType: Int = 0,
    val textInputPost: Boolean = false,
    val exposureOnce: Boolean = false,
    val exposureType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.ClickButtonV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ClickButtonV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.ClickButtonV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.ClickButtonV2 by lazy { bilibili.community.service.dm.v1.ClickButtonV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.ClickButtonV2 = bilibili.community.service.dm.v1.ClickButtonV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ClickButtonV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.ClickButtonV2",
            messageClass = bilibili.community.service.dm.v1.ClickButtonV2::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitText",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::portraitText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapeText",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::landscapeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_text_focus",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitTextFocus",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::portraitTextFocus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_text_focus",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapeTextFocus",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::landscapeTextFocus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "render_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "renderType",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::renderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_input_post",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "textInputPost",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::textInputPost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_once",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "exposureOnce",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::exposureOnce
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "exposureType",
                        value = bilibili.community.service.dm.v1.ClickButtonV2::exposureType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CommandDm(
    val id: Long = 0L,
    val oid: Long = 0L,
    val mid: String = "",
    val command: String = "",
    val content: String = "",
    val progress: Int = 0,
    val ctime: String = "",
    val mtime: String = "",
    val extra: String = "",
    val idStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.CommandDm = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CommandDm> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.CommandDm> {
        public val defaultInstance: bilibili.community.service.dm.v1.CommandDm by lazy { bilibili.community.service.dm.v1.CommandDm() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.CommandDm = bilibili.community.service.dm.v1.CommandDm.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.CommandDm> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.CommandDm",
            messageClass = bilibili.community.service.dm.v1.CommandDm::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.community.service.dm.v1.CommandDm::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.CommandDm::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mid",
                        value = bilibili.community.service.dm.v1.CommandDm::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "command",
                        value = bilibili.community.service.dm.v1.CommandDm::command
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.community.service.dm.v1.CommandDm::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.community.service.dm.v1.CommandDm::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctime",
                        value = bilibili.community.service.dm.v1.CommandDm::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mtime",
                        value = bilibili.community.service.dm.v1.CommandDm::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extra",
                        value = bilibili.community.service.dm.v1.CommandDm::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idStr",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.community.service.dm.v1.CommandDm::idStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmakuAIFlag(
    val dmFlags: List<bilibili.community.service.dm.v1.DanmakuFlag> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmakuAIFlag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuAIFlag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmakuAIFlag> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmakuAIFlag by lazy { bilibili.community.service.dm.v1.DanmakuAIFlag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmakuAIFlag = bilibili.community.service.dm.v1.DanmakuAIFlag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuAIFlag> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmakuAIFlag",
            messageClass = bilibili.community.service.dm.v1.DanmakuAIFlag::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm_flags",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DanmakuFlag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuFlag.Companion)),
                        jsonName = "dmFlags",
                        value = bilibili.community.service.dm.v1.DanmakuAIFlag::dmFlags
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmakuElem(
    val id: Long = 0L,
    val progress: Int = 0,
    val mode: Int = 0,
    val fontsize: Int = 0,
    val color: Int = 0,
    val midHash: String = "",
    val content: String = "",
    val ctime: Long = 0L,
    val weight: Int = 0,
    val action: String = "",
    val pool: Int = 0,
    val idStr: String = "",
    val attr: Int = 0,
    val animation: String = "",
    val colorful: bilibili.community.service.dm.v1.DmColorfulType = bilibili.community.service.dm.v1.DmColorfulType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmakuElem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuElem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmakuElem> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmakuElem by lazy { bilibili.community.service.dm.v1.DanmakuElem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmakuElem = bilibili.community.service.dm.v1.DanmakuElem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuElem> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmakuElem",
            messageClass = bilibili.community.service.dm.v1.DanmakuElem::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.community.service.dm.v1.DanmakuElem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.community.service.dm.v1.DanmakuElem::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "mode",
                        value = bilibili.community.service.dm.v1.DanmakuElem::mode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fontsize",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fontsize",
                        value = bilibili.community.service.dm.v1.DanmakuElem::fontsize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "color",
                        value = bilibili.community.service.dm.v1.DanmakuElem::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "midHash",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "midHash",
                        value = bilibili.community.service.dm.v1.DanmakuElem::midHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.community.service.dm.v1.DanmakuElem::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.community.service.dm.v1.DanmakuElem::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weight",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "weight",
                        value = bilibili.community.service.dm.v1.DanmakuElem::weight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "action",
                        value = bilibili.community.service.dm.v1.DanmakuElem::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pool",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pool",
                        value = bilibili.community.service.dm.v1.DanmakuElem::pool
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idStr",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.community.service.dm.v1.DanmakuElem::idStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attr",
                        value = bilibili.community.service.dm.v1.DanmakuElem::attr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "animation",
                        value = bilibili.community.service.dm.v1.DanmakuElem::animation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "colorful",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.DmColorfulType.Companion),
                        jsonName = "colorful",
                        value = bilibili.community.service.dm.v1.DanmakuElem::colorful
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmakuFlag(
    val dmid: Long = 0L,
    val flag: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmakuFlag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuFlag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmakuFlag> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmakuFlag by lazy { bilibili.community.service.dm.v1.DanmakuFlag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmakuFlag = bilibili.community.service.dm.v1.DanmakuFlag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuFlag> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmakuFlag",
            messageClass = bilibili.community.service.dm.v1.DanmakuFlag::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dmid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dmid",
                        value = bilibili.community.service.dm.v1.DanmakuFlag::dmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flag",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "flag",
                        value = bilibili.community.service.dm.v1.DanmakuFlag::flag
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmakuFlagConfig(
    val recFlag: Int = 0,
    val recText: String = "",
    val recSwitch: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmakuFlagConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuFlagConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmakuFlagConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmakuFlagConfig by lazy { bilibili.community.service.dm.v1.DanmakuFlagConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmakuFlagConfig = bilibili.community.service.dm.v1.DanmakuFlagConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmakuFlagConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmakuFlagConfig",
            messageClass = bilibili.community.service.dm.v1.DanmakuFlagConfig::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_flag",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "recFlag",
                        value = bilibili.community.service.dm.v1.DanmakuFlagConfig::recFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "recText",
                        value = bilibili.community.service.dm.v1.DanmakuFlagConfig::recText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_switch",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "recSwitch",
                        value = bilibili.community.service.dm.v1.DanmakuFlagConfig::recSwitch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmuDefaultPlayerConfig(
    val playerDanmakuUseDefaultConfig: Boolean = false,
    val playerDanmakuAiRecommendedSwitch: Boolean = false,
    val playerDanmakuAiRecommendedLevel: Int = 0,
    val playerDanmakuBlocktop: Boolean = false,
    val playerDanmakuBlockscroll: Boolean = false,
    val playerDanmakuBlockbottom: Boolean = false,
    val playerDanmakuBlockcolorful: Boolean = false,
    val playerDanmakuBlockrepeat: Boolean = false,
    val playerDanmakuBlockspecial: Boolean = false,
    val playerDanmakuOpacity: Float = 0.0F,
    val playerDanmakuScalingfactor: Float = 0.0F,
    val playerDanmakuDomain: Float = 0.0F,
    val playerDanmakuSpeed: Int = 0,
    val inlinePlayerDanmakuSwitch: Boolean = false,
    val playerDanmakuSeniorModeSwitch: Int = 0,
    val playerDanmakuAiRecommendedLevelV2: Int = 0,
    val playerDanmakuAiRecommendedLevelV2Map: Map<Int, Int> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig by lazy { bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig",
            messageClass = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::class,
            messageCompanion = this,
            fields = buildList(17) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_use_default_config",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuUseDefaultConfig",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuUseDefaultConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_switch",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuAiRecommendedSwitch",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevel",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blocktop",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlocktop",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockscroll",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockscroll",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockbottom",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockbottom",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockcolorful",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockcolorful",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockcolorful
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockrepeat",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockrepeat",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockrepeat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockspecial",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockspecial",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_opacity",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuOpacity",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_scalingfactor",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuScalingfactor",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuScalingfactor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuDomain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_speed",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSpeed",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuSpeed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_switch",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "inlinePlayerDanmakuSwitch",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::inlinePlayerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_senior_mode_switch",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSeniorModeSwitch",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuSeniorModeSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level_v2",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevelV2",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedLevelV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level_v2_map",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Map<Int, Int>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int32()),
                        jsonName = "playerDanmakuAiRecommendedLevelV2Map",
                        value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedLevelV2Map
                    )
                )
            }
        )
    }

    public data class PlayerDanmakuAiRecommendedLevelV2MapEntry(
        override val key: Int = 0,
        override val value: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, Int> {
        override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> {
            public val defaultInstance: bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry by lazy { bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry",
                messageClass = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "value",
                            value = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class DanmuPlayerConfig(
    val playerDanmakuSwitch: Boolean = false,
    val playerDanmakuSwitchSave: Boolean = false,
    val playerDanmakuUseDefaultConfig: Boolean = false,
    val playerDanmakuAiRecommendedSwitch: Boolean = false,
    val playerDanmakuAiRecommendedLevel: Int = 0,
    val playerDanmakuBlocktop: Boolean = false,
    val playerDanmakuBlockscroll: Boolean = false,
    val playerDanmakuBlockbottom: Boolean = false,
    val playerDanmakuBlockcolorful: Boolean = false,
    val playerDanmakuBlockrepeat: Boolean = false,
    val playerDanmakuBlockspecial: Boolean = false,
    val playerDanmakuOpacity: Float = 0.0F,
    val playerDanmakuScalingfactor: Float = 0.0F,
    val playerDanmakuDomain: Float = 0.0F,
    val playerDanmakuSpeed: Int = 0,
    val playerDanmakuEnableblocklist: Boolean = false,
    val inlinePlayerDanmakuSwitch: Boolean = false,
    val inlinePlayerDanmakuConfig: Int = 0,
    val playerDanmakuIosSwitchSave: Int = 0,
    val playerDanmakuSeniorModeSwitch: Int = 0,
    val playerDanmakuAiRecommendedLevelV2: Int = 0,
    val playerDanmakuAiRecommendedLevelV2Map: Map<Int, Int> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuPlayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuPlayerConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuPlayerConfig by lazy { bilibili.community.service.dm.v1.DanmuPlayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuPlayerConfig = bilibili.community.service.dm.v1.DanmuPlayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuPlayerConfig",
            messageClass = bilibili.community.service.dm.v1.DanmuPlayerConfig::class,
            messageCompanion = this,
            fields = buildList(22) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuSwitch",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_switch_save",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuSwitchSave",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuSwitchSave
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_use_default_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuUseDefaultConfig",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuUseDefaultConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_switch",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuAiRecommendedSwitch",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevel",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blocktop",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlocktop",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockscroll",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockscroll",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockbottom",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockbottom",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockcolorful",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockcolorful",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlockcolorful
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockrepeat",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockrepeat",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlockrepeat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockspecial",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockspecial",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuBlockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_opacity",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuOpacity",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_scalingfactor",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuScalingfactor",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuScalingfactor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuDomain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_speed",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSpeed",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuSpeed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_enableblocklist",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuEnableblocklist",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuEnableblocklist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_switch",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "inlinePlayerDanmakuSwitch",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::inlinePlayerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_config",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "inlinePlayerDanmakuConfig",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::inlinePlayerDanmakuConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ios_switch_save",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuIosSwitchSave",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuIosSwitchSave
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_senior_mode_switch",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSeniorModeSwitch",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuSeniorModeSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level_v2",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevelV2",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedLevelV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level_v2_map",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Map<Int, Int>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int32()),
                        jsonName = "playerDanmakuAiRecommendedLevelV2Map",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedLevelV2Map
                    )
                )
            }
        )
    }

    public data class PlayerDanmakuAiRecommendedLevelV2MapEntry(
        override val key: Int = 0,
        override val value: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, Int> {
        override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> {
            public val defaultInstance: bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry by lazy { bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry",
                messageClass = bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "value",
                            value = bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class DanmuPlayerConfigPanel(
    val selectionText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuPlayerConfigPanel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfigPanel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuPlayerConfigPanel> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuPlayerConfigPanel by lazy { bilibili.community.service.dm.v1.DanmuPlayerConfigPanel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuPlayerConfigPanel = bilibili.community.service.dm.v1.DanmuPlayerConfigPanel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerConfigPanel> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuPlayerConfigPanel",
            messageClass = bilibili.community.service.dm.v1.DanmuPlayerConfigPanel::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selection_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectionText",
                        value = bilibili.community.service.dm.v1.DanmuPlayerConfigPanel::selectionText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmuPlayerDynamicConfig(
    val progress: Int = 0,
    val playerDanmakuDomain: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig by lazy { bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig = bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig",
            messageClass = bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig::playerDanmakuDomain
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmuPlayerViewConfig(
    val danmukuDefaultPlayerConfig: bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig? = null,
    val danmukuPlayerConfig: bilibili.community.service.dm.v1.DanmuPlayerConfig? = null,
    val danmukuPlayerDynamicConfig: List<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig> = emptyList(),
    val danmukuPlayerConfigPanel: bilibili.community.service.dm.v1.DanmuPlayerConfigPanel? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuPlayerViewConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerViewConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuPlayerViewConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuPlayerViewConfig by lazy { bilibili.community.service.dm.v1.DanmuPlayerViewConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuPlayerViewConfig = bilibili.community.service.dm.v1.DanmuPlayerViewConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuPlayerViewConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuPlayerViewConfig",
            messageClass = bilibili.community.service.dm.v1.DanmuPlayerViewConfig::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_default_player_config",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.Companion),
                        jsonName = "danmukuDefaultPlayerConfig",
                        value = bilibili.community.service.dm.v1.DanmuPlayerViewConfig::danmukuDefaultPlayerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_player_config",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuPlayerConfig.Companion),
                        jsonName = "danmukuPlayerConfig",
                        value = bilibili.community.service.dm.v1.DanmuPlayerViewConfig::danmukuPlayerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_player_dynamic_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig.Companion)),
                        jsonName = "danmukuPlayerDynamicConfig",
                        value = bilibili.community.service.dm.v1.DanmuPlayerViewConfig::danmukuPlayerDynamicConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_player_config_panel",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuPlayerConfigPanel.Companion),
                        jsonName = "danmukuPlayerConfigPanel",
                        value = bilibili.community.service.dm.v1.DanmuPlayerViewConfig::danmukuPlayerConfigPanel
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmuWebPlayerConfig(
    val dmSwitch: Boolean = false,
    val aiSwitch: Boolean = false,
    val aiLevel: Int = 0,
    val blocktop: Boolean = false,
    val blockscroll: Boolean = false,
    val blockbottom: Boolean = false,
    val blockcolor: Boolean = false,
    val blockspecial: Boolean = false,
    val preventshade: Boolean = false,
    val dmask: Boolean = false,
    val opacity: Float = 0.0F,
    val dmarea: Int = 0,
    val speedplus: Float = 0.0F,
    val fontsize: Float = 0.0F,
    val screensync: Boolean = false,
    val speedsync: Boolean = false,
    val fontfamily: String = "",
    val bold: Boolean = false,
    val fontborder: Int = 0,
    val drawType: String = "",
    val seniorModeSwitch: Int = 0,
    val aiLevelV2: Int = 0,
    val aiLevelV2Map: Map<Int, Int> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuWebPlayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuWebPlayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuWebPlayerConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DanmuWebPlayerConfig by lazy { bilibili.community.service.dm.v1.DanmuWebPlayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuWebPlayerConfig = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuWebPlayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DanmuWebPlayerConfig",
            messageClass = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::class,
            messageCompanion = this,
            fields = buildList(23) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm_switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dmSwitch",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::dmSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_switch",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "aiSwitch",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::aiSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_level",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "aiLevel",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::aiLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blocktop",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blocktop",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::blocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockscroll",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blockscroll",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::blockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockbottom",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blockbottom",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::blockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockcolor",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blockcolor",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::blockcolor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockspecial",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "blockspecial",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::blockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "preventshade",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "preventshade",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::preventshade
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dmask",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dmask",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::dmask
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opacity",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "opacity",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::opacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dmarea",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dmarea",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::dmarea
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "speedplus",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "speedplus",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::speedplus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fontsize",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "fontsize",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::fontsize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screensync",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "screensync",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::screensync
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "speedsync",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "speedsync",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::speedsync
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fontfamily",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fontfamily",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::fontfamily
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bold",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "bold",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::bold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fontborder",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fontborder",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::fontborder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "draw_type",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "drawType",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::drawType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "senior_mode_switch",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seniorModeSwitch",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::seniorModeSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_level_v2",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "aiLevelV2",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::aiLevelV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_level_v2_map",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Map<Int, Int>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int32()),
                        jsonName = "aiLevelV2Map",
                        value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig::aiLevelV2Map
                    )
                )
            }
        )
    }

    public data class AiLevelV2MapEntry(
        override val key: Int = 0,
        override val value: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, Int> {
        override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry> {
            public val defaultInstance: bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry by lazy { bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry",
                messageClass = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "value",
                            value = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class DmColorful(
    val type: bilibili.community.service.dm.v1.DmColorfulType = bilibili.community.service.dm.v1.DmColorfulType.fromValue(0),
    val src: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmColorful = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmColorful> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmColorful> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmColorful by lazy { bilibili.community.service.dm.v1.DmColorful() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmColorful = bilibili.community.service.dm.v1.DmColorful.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmColorful> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmColorful",
            messageClass = bilibili.community.service.dm.v1.DmColorful::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.DmColorfulType.Companion),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.DmColorful::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "src",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "src",
                        value = bilibili.community.service.dm.v1.DmColorful::src
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmExpoReportReq(
    val sessionId: String = "",
    val oid: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmExpoReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmExpoReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmExpoReportReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmExpoReportReq by lazy { bilibili.community.service.dm.v1.DmExpoReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmExpoReportReq = bilibili.community.service.dm.v1.DmExpoReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmExpoReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmExpoReportReq",
            messageClass = bilibili.community.service.dm.v1.DmExpoReportReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.community.service.dm.v1.DmExpoReportReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.DmExpoReportReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.community.service.dm.v1.DmExpoReportReq::spmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmExpoReportRes(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmExpoReportRes = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmExpoReportRes> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmExpoReportRes> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmExpoReportRes by lazy { bilibili.community.service.dm.v1.DmExpoReportRes() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmExpoReportRes = bilibili.community.service.dm.v1.DmExpoReportRes.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmExpoReportRes> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmExpoReportRes",
            messageClass = bilibili.community.service.dm.v1.DmExpoReportRes::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class DmPlayerConfigReq(
    val ts: Long = 0L,
    val switch: bilibili.community.service.dm.v1.PlayerDanmakuSwitch? = null,
    val switchSave: bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave? = null,
    val useDefaultConfig: bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig? = null,
    val aiRecommendedSwitch: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch? = null,
    val aiRecommendedLevel: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel? = null,
    val blocktop: bilibili.community.service.dm.v1.PlayerDanmakuBlocktop? = null,
    val blockscroll: bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll? = null,
    val blockbottom: bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom? = null,
    val blockcolorful: bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful? = null,
    val blockrepeat: bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat? = null,
    val blockspecial: bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial? = null,
    val opacity: bilibili.community.service.dm.v1.PlayerDanmakuOpacity? = null,
    val scalingfactor: bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor? = null,
    val domain: bilibili.community.service.dm.v1.PlayerDanmakuDomain? = null,
    val speed: bilibili.community.service.dm.v1.PlayerDanmakuSpeed? = null,
    val enableblocklist: bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist? = null,
    val inlinePlayerDanmakuSwitch: bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch? = null,
    val seniorModeSwitch: bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch? = null,
    val aiRecommendedLevelV2: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmPlayerConfigReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmPlayerConfigReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmPlayerConfigReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmPlayerConfigReq by lazy { bilibili.community.service.dm.v1.DmPlayerConfigReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmPlayerConfigReq = bilibili.community.service.dm.v1.DmPlayerConfigReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmPlayerConfigReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmPlayerConfigReq",
            messageClass = bilibili.community.service.dm.v1.DmPlayerConfigReq::class,
            messageCompanion = this,
            fields = buildList(20) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ts",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::ts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switch",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuSwitch.Companion),
                        jsonName = "switch",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::switch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switch_save",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave.Companion),
                        jsonName = "switchSave",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::switchSave
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "use_default_config",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig.Companion),
                        jsonName = "useDefaultConfig",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::useDefaultConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_recommended_switch",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch.Companion),
                        jsonName = "aiRecommendedSwitch",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::aiRecommendedSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_recommended_level",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel.Companion),
                        jsonName = "aiRecommendedLevel",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::aiRecommendedLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blocktop",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlocktop.Companion),
                        jsonName = "blocktop",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockscroll",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll.Companion),
                        jsonName = "blockscroll",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockbottom",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom.Companion),
                        jsonName = "blockbottom",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockcolorful",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful.Companion),
                        jsonName = "blockcolorful",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blockcolorful
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockrepeat",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat.Companion),
                        jsonName = "blockrepeat",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blockrepeat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "blockspecial",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial.Companion),
                        jsonName = "blockspecial",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::blockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opacity",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuOpacity.Companion),
                        jsonName = "opacity",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::opacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scalingfactor",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor.Companion),
                        jsonName = "scalingfactor",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::scalingfactor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "domain",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuDomain.Companion),
                        jsonName = "domain",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::domain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "speed",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuSpeed.Companion),
                        jsonName = "speed",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::speed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "enableblocklist",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist.Companion),
                        jsonName = "enableblocklist",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::enableblocklist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inlinePlayerDanmakuSwitch",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch.Companion),
                        jsonName = "inlinePlayerDanmakuSwitch",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::inlinePlayerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "senior_mode_switch",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch.Companion),
                        jsonName = "seniorModeSwitch",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::seniorModeSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_recommended_level_v2",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2.Companion),
                        jsonName = "aiRecommendedLevelV2",
                        value = bilibili.community.service.dm.v1.DmPlayerConfigReq::aiRecommendedLevelV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegConfig(
    val pageSize: Long = 0L,
    val total: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegConfig by lazy { bilibili.community.service.dm.v1.DmSegConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegConfig = bilibili.community.service.dm.v1.DmSegConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegConfig",
            messageClass = bilibili.community.service.dm.v1.DmSegConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pageSize",
                        value = bilibili.community.service.dm.v1.DmSegConfig::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.community.service.dm.v1.DmSegConfig::total
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegMobileReply(
    val elems: List<bilibili.community.service.dm.v1.DanmakuElem> = emptyList(),
    val state: Int = 0,
    val aiFlag: bilibili.community.service.dm.v1.DanmakuAIFlag? = null,
    val colorfulSrc: List<bilibili.community.service.dm.v1.DmColorful> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegMobileReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegMobileReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegMobileReply> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegMobileReply by lazy { bilibili.community.service.dm.v1.DmSegMobileReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegMobileReply = bilibili.community.service.dm.v1.DmSegMobileReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegMobileReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegMobileReply",
            messageClass = bilibili.community.service.dm.v1.DmSegMobileReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elems",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DanmakuElem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuElem.Companion)),
                        jsonName = "elems",
                        value = bilibili.community.service.dm.v1.DmSegMobileReply::elems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.community.service.dm.v1.DmSegMobileReply::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_flag",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuAIFlag.Companion),
                        jsonName = "aiFlag",
                        value = bilibili.community.service.dm.v1.DmSegMobileReply::aiFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "colorfulSrc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DmColorful>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DmColorful.Companion)),
                        jsonName = "colorfulSrc",
                        value = bilibili.community.service.dm.v1.DmSegMobileReply::colorfulSrc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegMobileReq(
    val pid: Long = 0L,
    val oid: Long = 0L,
    val type: Int = 0,
    val segmentIndex: Long = 0L,
    val teenagersMode: Int = 0,
    val ps: Long = 0L,
    val pe: Long = 0L,
    val pullMode: Int = 0,
    val fromScene: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegMobileReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegMobileReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegMobileReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegMobileReq by lazy { bilibili.community.service.dm.v1.DmSegMobileReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegMobileReq = bilibili.community.service.dm.v1.DmSegMobileReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegMobileReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegMobileReq",
            messageClass = bilibili.community.service.dm.v1.DmSegMobileReq::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_index",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "segmentIndex",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::segmentIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ps",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::ps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pe",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pe",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::pe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pull_mode",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pullMode",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::pullMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_scene",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fromScene",
                        value = bilibili.community.service.dm.v1.DmSegMobileReq::fromScene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegOttReply(
    val closed: Boolean = false,
    val elems: List<bilibili.community.service.dm.v1.DanmakuElem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegOttReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegOttReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegOttReply> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegOttReply by lazy { bilibili.community.service.dm.v1.DmSegOttReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegOttReply = bilibili.community.service.dm.v1.DmSegOttReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegOttReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegOttReply",
            messageClass = bilibili.community.service.dm.v1.DmSegOttReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "closed",
                        value = bilibili.community.service.dm.v1.DmSegOttReply::closed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elems",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DanmakuElem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuElem.Companion)),
                        jsonName = "elems",
                        value = bilibili.community.service.dm.v1.DmSegOttReply::elems
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegOttReq(
    val pid: Long = 0L,
    val oid: Long = 0L,
    val type: Int = 0,
    val segmentIndex: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegOttReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegOttReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegOttReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegOttReq by lazy { bilibili.community.service.dm.v1.DmSegOttReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegOttReq = bilibili.community.service.dm.v1.DmSegOttReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegOttReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegOttReq",
            messageClass = bilibili.community.service.dm.v1.DmSegOttReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.community.service.dm.v1.DmSegOttReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.DmSegOttReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.DmSegOttReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_index",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "segmentIndex",
                        value = bilibili.community.service.dm.v1.DmSegOttReq::segmentIndex
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegSDKReply(
    val closed: Boolean = false,
    val elems: List<bilibili.community.service.dm.v1.DanmakuElem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegSDKReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegSDKReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegSDKReply> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegSDKReply by lazy { bilibili.community.service.dm.v1.DmSegSDKReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegSDKReply = bilibili.community.service.dm.v1.DmSegSDKReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegSDKReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegSDKReply",
            messageClass = bilibili.community.service.dm.v1.DmSegSDKReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "closed",
                        value = bilibili.community.service.dm.v1.DmSegSDKReply::closed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elems",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.DanmakuElem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuElem.Companion)),
                        jsonName = "elems",
                        value = bilibili.community.service.dm.v1.DmSegSDKReply::elems
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegSDKReq(
    val pid: Long = 0L,
    val oid: Long = 0L,
    val type: Int = 0,
    val segmentIndex: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmSegSDKReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegSDKReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmSegSDKReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmSegSDKReq by lazy { bilibili.community.service.dm.v1.DmSegSDKReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmSegSDKReq = bilibili.community.service.dm.v1.DmSegSDKReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmSegSDKReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmSegSDKReq",
            messageClass = bilibili.community.service.dm.v1.DmSegSDKReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.community.service.dm.v1.DmSegSDKReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.DmSegSDKReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.DmSegSDKReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_index",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "segmentIndex",
                        value = bilibili.community.service.dm.v1.DmSegSDKReq::segmentIndex
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmViewReply(
    val closed: Boolean = false,
    val mask: bilibili.community.service.dm.v1.VideoMask? = null,
    val subtitle: bilibili.community.service.dm.v1.VideoSubtitle? = null,
    val specialDms: List<String> = emptyList(),
    val aiFlag: bilibili.community.service.dm.v1.DanmakuFlagConfig? = null,
    val playerConfig: bilibili.community.service.dm.v1.DanmuPlayerViewConfig? = null,
    val sendBoxStyle: Int = 0,
    val allow: Boolean = false,
    val checkBox: String = "",
    val checkBoxShowMsg: String = "",
    val textPlaceholder: String = "",
    val inputPlaceholder: String = "",
    val reportFilterContent: List<String> = emptyList(),
    val expoReport: bilibili.community.service.dm.v1.ExpoReport? = null,
    val buzzwordConfig: bilibili.community.service.dm.v1.BuzzwordConfig? = null,
    val expressions: List<bilibili.community.service.dm.v1.Expressions> = emptyList(),
    val postPanel: List<bilibili.community.service.dm.v1.PostPanel> = emptyList(),
    val activityMeta: List<String> = emptyList(),
    val postPanel2: List<bilibili.community.service.dm.v1.PostPanelV2> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmViewReply> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmViewReply by lazy { bilibili.community.service.dm.v1.DmViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmViewReply = bilibili.community.service.dm.v1.DmViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmViewReply",
            messageClass = bilibili.community.service.dm.v1.DmViewReply::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "closed",
                        value = bilibili.community.service.dm.v1.DmViewReply::closed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.VideoMask.Companion),
                        jsonName = "mask",
                        value = bilibili.community.service.dm.v1.DmViewReply::mask
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.VideoSubtitle.Companion),
                        jsonName = "subtitle",
                        value = bilibili.community.service.dm.v1.DmViewReply::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_dms",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "specialDms",
                        value = bilibili.community.service.dm.v1.DmViewReply::specialDms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_flag",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuFlagConfig.Companion),
                        jsonName = "aiFlag",
                        value = bilibili.community.service.dm.v1.DmViewReply::aiFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_config",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuPlayerViewConfig.Companion),
                        jsonName = "playerConfig",
                        value = bilibili.community.service.dm.v1.DmViewReply::playerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "send_box_style",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sendBoxStyle",
                        value = bilibili.community.service.dm.v1.DmViewReply::sendBoxStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "allow",
                        value = bilibili.community.service.dm.v1.DmViewReply::allow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkBox",
                        value = bilibili.community.service.dm.v1.DmViewReply::checkBox
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box_show_msg",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkBoxShowMsg",
                        value = bilibili.community.service.dm.v1.DmViewReply::checkBoxShowMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_placeholder",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textPlaceholder",
                        value = bilibili.community.service.dm.v1.DmViewReply::textPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "input_placeholder",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inputPlaceholder",
                        value = bilibili.community.service.dm.v1.DmViewReply::inputPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_filter_content",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "reportFilterContent",
                        value = bilibili.community.service.dm.v1.DmViewReply::reportFilterContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expo_report",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.ExpoReport.Companion),
                        jsonName = "expoReport",
                        value = bilibili.community.service.dm.v1.DmViewReply::expoReport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buzzword_config",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.BuzzwordConfig.Companion),
                        jsonName = "buzzwordConfig",
                        value = bilibili.community.service.dm.v1.DmViewReply::buzzwordConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expressions",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Expressions>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Expressions.Companion)),
                        jsonName = "expressions",
                        value = bilibili.community.service.dm.v1.DmViewReply::expressions
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "post_panel",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.PostPanel>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PostPanel.Companion)),
                        jsonName = "postPanel",
                        value = bilibili.community.service.dm.v1.DmViewReply::postPanel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_meta",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "activityMeta",
                        value = bilibili.community.service.dm.v1.DmViewReply::activityMeta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "post_panel2",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.PostPanelV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PostPanelV2.Companion)),
                        jsonName = "postPanel2",
                        value = bilibili.community.service.dm.v1.DmViewReply::postPanel2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmViewReq(
    val pid: Long = 0L,
    val oid: Long = 0L,
    val type: Int = 0,
    val spmid: String = "",
    val isHardBoot: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmViewReq> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmViewReq by lazy { bilibili.community.service.dm.v1.DmViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmViewReq = bilibili.community.service.dm.v1.DmViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmViewReq",
            messageClass = bilibili.community.service.dm.v1.DmViewReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.community.service.dm.v1.DmViewReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.dm.v1.DmViewReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.DmViewReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.community.service.dm.v1.DmViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_hard_boot",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isHardBoot",
                        value = bilibili.community.service.dm.v1.DmViewReq::isHardBoot
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmWebViewReply(
    val state: Int = 0,
    val text: String = "",
    val textSide: String = "",
    val dmSge: bilibili.community.service.dm.v1.DmSegConfig? = null,
    val flag: bilibili.community.service.dm.v1.DanmakuFlagConfig? = null,
    val specialDms: List<String> = emptyList(),
    val checkBox: Boolean = false,
    val count: Long = 0L,
    val commandDms: List<bilibili.community.service.dm.v1.CommandDm> = emptyList(),
    val playerConfig: bilibili.community.service.dm.v1.DanmuWebPlayerConfig? = null,
    val reportFilterContent: List<String> = emptyList(),
    val expressions: List<bilibili.community.service.dm.v1.Expressions> = emptyList(),
    val postPanel: List<bilibili.community.service.dm.v1.PostPanel> = emptyList(),
    val activityMeta: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.DmWebViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmWebViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.DmWebViewReply> {
        public val defaultInstance: bilibili.community.service.dm.v1.DmWebViewReply by lazy { bilibili.community.service.dm.v1.DmWebViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.DmWebViewReply = bilibili.community.service.dm.v1.DmWebViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.DmWebViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.DmWebViewReply",
            messageClass = bilibili.community.service.dm.v1.DmWebViewReply::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_side",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textSide",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::textSide
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm_sge",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DmSegConfig.Companion),
                        jsonName = "dmSge",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::dmSge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flag",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmakuFlagConfig.Companion),
                        jsonName = "flag",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::flag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_dms",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "specialDms",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::specialDms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "checkBox",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::checkBox
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commandDms",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.CommandDm>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.CommandDm.Companion)),
                        jsonName = "commandDms",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::commandDms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_config",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.DanmuWebPlayerConfig.Companion),
                        jsonName = "playerConfig",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::playerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_filter_content",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "reportFilterContent",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::reportFilterContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expressions",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Expressions>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Expressions.Companion)),
                        jsonName = "expressions",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::expressions
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "post_panel",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.PostPanel>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.PostPanel.Companion)),
                        jsonName = "postPanel",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::postPanel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_meta",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "activityMeta",
                        value = bilibili.community.service.dm.v1.DmWebViewReply::activityMeta
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExpoReport(
    val shouldReportAtEnd: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.ExpoReport = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ExpoReport> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.ExpoReport> {
        public val defaultInstance: bilibili.community.service.dm.v1.ExpoReport by lazy { bilibili.community.service.dm.v1.ExpoReport() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.ExpoReport = bilibili.community.service.dm.v1.ExpoReport.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ExpoReport> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.ExpoReport",
            messageClass = bilibili.community.service.dm.v1.ExpoReport::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "should_report_at_end",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "shouldReportAtEnd",
                        value = bilibili.community.service.dm.v1.ExpoReport::shouldReportAtEnd
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Expression(
    val keyword: List<String> = emptyList(),
    val url: String = "",
    val period: List<bilibili.community.service.dm.v1.Period> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Expression = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Expression> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Expression> {
        public val defaultInstance: bilibili.community.service.dm.v1.Expression by lazy { bilibili.community.service.dm.v1.Expression() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Expression = bilibili.community.service.dm.v1.Expression.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Expression> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Expression",
            messageClass = bilibili.community.service.dm.v1.Expression::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "keyword",
                        value = bilibili.community.service.dm.v1.Expression::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.community.service.dm.v1.Expression::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "period",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Period>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Period.Companion)),
                        jsonName = "period",
                        value = bilibili.community.service.dm.v1.Expression::period
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Expressions(
    val data: List<bilibili.community.service.dm.v1.Expression> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Expressions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Expressions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Expressions> {
        public val defaultInstance: bilibili.community.service.dm.v1.Expressions by lazy { bilibili.community.service.dm.v1.Expressions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Expressions = bilibili.community.service.dm.v1.Expressions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Expressions> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Expressions",
            messageClass = bilibili.community.service.dm.v1.Expressions::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "data",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Expression>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Expression.Companion)),
                        jsonName = "data",
                        value = bilibili.community.service.dm.v1.Expressions::data
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class InlinePlayerDanmakuSwitch(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch> {
        public val defaultInstance: bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch by lazy { bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch = bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch",
            messageClass = bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Label(
    val title: String = "",
    val content: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Label = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Label> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Label> {
        public val defaultInstance: bilibili.community.service.dm.v1.Label by lazy { bilibili.community.service.dm.v1.Label() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Label = bilibili.community.service.dm.v1.Label.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Label> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Label",
            messageClass = bilibili.community.service.dm.v1.Label::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.community.service.dm.v1.Label::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "content",
                        value = bilibili.community.service.dm.v1.Label::content
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LabelV2(
    val title: String = "",
    val content: List<String> = emptyList(),
    val exposureOnce: Boolean = false,
    val exposureType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.LabelV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.LabelV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.LabelV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.LabelV2 by lazy { bilibili.community.service.dm.v1.LabelV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.LabelV2 = bilibili.community.service.dm.v1.LabelV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.LabelV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.LabelV2",
            messageClass = bilibili.community.service.dm.v1.LabelV2::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.community.service.dm.v1.LabelV2::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "content",
                        value = bilibili.community.service.dm.v1.LabelV2::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_once",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "exposureOnce",
                        value = bilibili.community.service.dm.v1.LabelV2::exposureOnce
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exposure_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "exposureType",
                        value = bilibili.community.service.dm.v1.LabelV2::exposureType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Period(
    val start: Long = 0L,
    val end: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Period = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Period> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Period> {
        public val defaultInstance: bilibili.community.service.dm.v1.Period by lazy { bilibili.community.service.dm.v1.Period() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Period = bilibili.community.service.dm.v1.Period.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Period> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Period",
            messageClass = bilibili.community.service.dm.v1.Period::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "start",
                        value = bilibili.community.service.dm.v1.Period::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "end",
                        value = bilibili.community.service.dm.v1.Period::end
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuAiRecommendedLevel(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel by lazy { bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuAiRecommendedLevelV2(
    val value: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2 by lazy { bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2 = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuAiRecommendedSwitch(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch by lazy { bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlockbottom(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom = bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlockcolorful(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful = bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlockrepeat(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat = bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlockscroll(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll = bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlockspecial(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial = bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuBlocktop(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuBlocktop = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlocktop> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuBlocktop> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuBlocktop by lazy { bilibili.community.service.dm.v1.PlayerDanmakuBlocktop() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuBlocktop = bilibili.community.service.dm.v1.PlayerDanmakuBlocktop.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuBlocktop> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuBlocktop",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuBlocktop::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuBlocktop::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuDomain(
    val value: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuDomain = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuDomain> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuDomain> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuDomain by lazy { bilibili.community.service.dm.v1.PlayerDanmakuDomain() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuDomain = bilibili.community.service.dm.v1.PlayerDanmakuDomain.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuDomain> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuDomain",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuDomain::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuDomain::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuEnableblocklist(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist by lazy { bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist = bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuOpacity(
    val value: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuOpacity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuOpacity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuOpacity> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuOpacity by lazy { bilibili.community.service.dm.v1.PlayerDanmakuOpacity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuOpacity = bilibili.community.service.dm.v1.PlayerDanmakuOpacity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuOpacity> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuOpacity",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuOpacity::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuOpacity::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuScalingfactor(
    val value: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor by lazy { bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor = bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuSeniorModeSwitch(
    val value: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch by lazy { bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch = bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuSpeed(
    val value: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuSpeed = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSpeed> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuSpeed> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuSpeed by lazy { bilibili.community.service.dm.v1.PlayerDanmakuSpeed() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuSpeed = bilibili.community.service.dm.v1.PlayerDanmakuSpeed.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSpeed> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuSpeed",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuSpeed::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuSpeed::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuSwitch(
    val value: Boolean = false,
    val canIgnore: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuSwitch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSwitch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuSwitch> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuSwitch by lazy { bilibili.community.service.dm.v1.PlayerDanmakuSwitch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuSwitch = bilibili.community.service.dm.v1.PlayerDanmakuSwitch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSwitch> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuSwitch",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuSwitch::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuSwitch::value
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_ignore",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "canIgnore",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuSwitch::canIgnore
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuSwitchSave(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave by lazy { bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave = bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerDanmakuUseDefaultConfig(
    val value: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig> {
        public val defaultInstance: bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig by lazy { bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig = bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig",
            messageClass = bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "value",
                        value = bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PostPanel(
    val start: Long = 0L,
    val end: Long = 0L,
    val priority: Long = 0L,
    val bizId: Long = 0L,
    val bizType: bilibili.community.service.dm.v1.PostPanelBizType = bilibili.community.service.dm.v1.PostPanelBizType.fromValue(0),
    val clickButton: bilibili.community.service.dm.v1.ClickButton? = null,
    val textInput: bilibili.community.service.dm.v1.TextInput? = null,
    val checkBox: bilibili.community.service.dm.v1.CheckBox? = null,
    val toast: bilibili.community.service.dm.v1.Toast? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PostPanel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PostPanel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PostPanel> {
        public val defaultInstance: bilibili.community.service.dm.v1.PostPanel by lazy { bilibili.community.service.dm.v1.PostPanel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PostPanel = bilibili.community.service.dm.v1.PostPanel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PostPanel> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PostPanel",
            messageClass = bilibili.community.service.dm.v1.PostPanel::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "start",
                        value = bilibili.community.service.dm.v1.PostPanel::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "end",
                        value = bilibili.community.service.dm.v1.PostPanel::end
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "priority",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "priority",
                        value = bilibili.community.service.dm.v1.PostPanel::priority
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.community.service.dm.v1.PostPanel::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.PostPanelBizType.Companion),
                        jsonName = "bizType",
                        value = bilibili.community.service.dm.v1.PostPanel::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_button",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.ClickButton.Companion),
                        jsonName = "clickButton",
                        value = bilibili.community.service.dm.v1.PostPanel::clickButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_input",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.TextInput.Companion),
                        jsonName = "textInput",
                        value = bilibili.community.service.dm.v1.PostPanel::textInput
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.CheckBox.Companion),
                        jsonName = "checkBox",
                        value = bilibili.community.service.dm.v1.PostPanel::checkBox
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Toast.Companion),
                        jsonName = "toast",
                        value = bilibili.community.service.dm.v1.PostPanel::toast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PostPanelV2(
    val start: Long = 0L,
    val end: Long = 0L,
    val bizType: Int = 0,
    val clickButton: bilibili.community.service.dm.v1.ClickButtonV2? = null,
    val textInput: bilibili.community.service.dm.v1.TextInputV2? = null,
    val checkBox: bilibili.community.service.dm.v1.CheckBoxV2? = null,
    val toast: bilibili.community.service.dm.v1.ToastV2? = null,
    val bubble: bilibili.community.service.dm.v1.BubbleV2? = null,
    val label: bilibili.community.service.dm.v1.LabelV2? = null,
    val postStatus: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.PostPanelV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PostPanelV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.PostPanelV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.PostPanelV2 by lazy { bilibili.community.service.dm.v1.PostPanelV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.PostPanelV2 = bilibili.community.service.dm.v1.PostPanelV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.PostPanelV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.PostPanelV2",
            messageClass = bilibili.community.service.dm.v1.PostPanelV2::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "start",
                        value = bilibili.community.service.dm.v1.PostPanelV2::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "end",
                        value = bilibili.community.service.dm.v1.PostPanelV2::end
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.community.service.dm.v1.PostPanelV2::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.ClickButtonV2.Companion),
                        jsonName = "clickButton",
                        value = bilibili.community.service.dm.v1.PostPanelV2::clickButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_input",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.TextInputV2.Companion),
                        jsonName = "textInput",
                        value = bilibili.community.service.dm.v1.PostPanelV2::textInput
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.CheckBoxV2.Companion),
                        jsonName = "checkBox",
                        value = bilibili.community.service.dm.v1.PostPanelV2::checkBox
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.ToastV2.Companion),
                        jsonName = "toast",
                        value = bilibili.community.service.dm.v1.PostPanelV2::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bubble",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.BubbleV2.Companion),
                        jsonName = "bubble",
                        value = bilibili.community.service.dm.v1.PostPanelV2::bubble
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.LabelV2.Companion),
                        jsonName = "label",
                        value = bilibili.community.service.dm.v1.PostPanelV2::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "post_status",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "postStatus",
                        value = bilibili.community.service.dm.v1.PostPanelV2::postStatus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Response(
    val code: Int = 0,
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Response = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Response> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Response> {
        public val defaultInstance: bilibili.community.service.dm.v1.Response by lazy { bilibili.community.service.dm.v1.Response() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Response = bilibili.community.service.dm.v1.Response.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Response> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Response",
            messageClass = bilibili.community.service.dm.v1.Response::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "code",
                        value = bilibili.community.service.dm.v1.Response::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.community.service.dm.v1.Response::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubtitleItem(
    val id: Long = 0L,
    val idStr: String = "",
    val lan: String = "",
    val lanDoc: String = "",
    val subtitleUrl: String = "",
    val author: bilibili.community.service.dm.v1.UserInfo? = null,
    val type: bilibili.community.service.dm.v1.SubtitleType = bilibili.community.service.dm.v1.SubtitleType.fromValue(0),
    val lanDocBrief: String = "",
    val aiType: bilibili.community.service.dm.v1.SubtitleAiType = bilibili.community.service.dm.v1.SubtitleAiType.fromValue(0),
    val aiStatus: bilibili.community.service.dm.v1.SubtitleAiStatus = bilibili.community.service.dm.v1.SubtitleAiStatus.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.SubtitleItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.SubtitleItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.SubtitleItem> {
        public val defaultInstance: bilibili.community.service.dm.v1.SubtitleItem by lazy { bilibili.community.service.dm.v1.SubtitleItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.SubtitleItem = bilibili.community.service.dm.v1.SubtitleItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.SubtitleItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.SubtitleItem",
            messageClass = bilibili.community.service.dm.v1.SubtitleItem::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.community.service.dm.v1.SubtitleItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id_str",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.community.service.dm.v1.SubtitleItem::idStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lan",
                        value = bilibili.community.service.dm.v1.SubtitleItem::lan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan_doc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDoc",
                        value = bilibili.community.service.dm.v1.SubtitleItem::lanDoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitleUrl",
                        value = bilibili.community.service.dm.v1.SubtitleItem::subtitleUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.UserInfo.Companion),
                        jsonName = "author",
                        value = bilibili.community.service.dm.v1.SubtitleItem::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.SubtitleType.Companion),
                        jsonName = "type",
                        value = bilibili.community.service.dm.v1.SubtitleItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan_doc_brief",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDocBrief",
                        value = bilibili.community.service.dm.v1.SubtitleItem::lanDocBrief
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.SubtitleAiType.Companion),
                        jsonName = "aiType",
                        value = bilibili.community.service.dm.v1.SubtitleItem::aiType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_status",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.SubtitleAiStatus.Companion),
                        jsonName = "aiStatus",
                        value = bilibili.community.service.dm.v1.SubtitleItem::aiStatus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextInput(
    val portraitPlaceholder: List<String> = emptyList(),
    val landscapePlaceholder: List<String> = emptyList(),
    val renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0),
    val placeholderPost: Boolean = false,
    val show: Boolean = false,
    val avatar: List<bilibili.community.service.dm.v1.Avatar> = emptyList(),
    val postStatus: bilibili.community.service.dm.v1.PostStatus = bilibili.community.service.dm.v1.PostStatus.fromValue(0),
    val label: bilibili.community.service.dm.v1.Label? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.TextInput = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.TextInput> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.TextInput> {
        public val defaultInstance: bilibili.community.service.dm.v1.TextInput by lazy { bilibili.community.service.dm.v1.TextInput() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.TextInput = bilibili.community.service.dm.v1.TextInput.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.TextInput> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.TextInput",
            messageClass = bilibili.community.service.dm.v1.TextInput::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_placeholder",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitPlaceholder",
                        value = bilibili.community.service.dm.v1.TextInput::portraitPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_placeholder",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapePlaceholder",
                        value = bilibili.community.service.dm.v1.TextInput::landscapePlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "render_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.RenderType.Companion),
                        jsonName = "renderType",
                        value = bilibili.community.service.dm.v1.TextInput::renderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "placeholder_post",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "placeholderPost",
                        value = bilibili.community.service.dm.v1.TextInput::placeholderPost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.community.service.dm.v1.TextInput::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Avatar>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Avatar.Companion)),
                        jsonName = "avatar",
                        value = bilibili.community.service.dm.v1.TextInput::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "post_status",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.PostStatus.Companion),
                        jsonName = "postStatus",
                        value = bilibili.community.service.dm.v1.TextInput::postStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Label.Companion),
                        jsonName = "label",
                        value = bilibili.community.service.dm.v1.TextInput::label
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextInputV2(
    val portraitPlaceholder: List<String> = emptyList(),
    val landscapePlaceholder: List<String> = emptyList(),
    val renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0),
    val placeholderPost: Boolean = false,
    val avatar: List<bilibili.community.service.dm.v1.Avatar> = emptyList(),
    val textInputLimit: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.TextInputV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.TextInputV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.TextInputV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.TextInputV2 by lazy { bilibili.community.service.dm.v1.TextInputV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.TextInputV2 = bilibili.community.service.dm.v1.TextInputV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.TextInputV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.TextInputV2",
            messageClass = bilibili.community.service.dm.v1.TextInputV2::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait_placeholder",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "portraitPlaceholder",
                        value = bilibili.community.service.dm.v1.TextInputV2::portraitPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_placeholder",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "landscapePlaceholder",
                        value = bilibili.community.service.dm.v1.TextInputV2::landscapePlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "render_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.community.service.dm.v1.RenderType.Companion),
                        jsonName = "renderType",
                        value = bilibili.community.service.dm.v1.TextInputV2::renderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "placeholder_post",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "placeholderPost",
                        value = bilibili.community.service.dm.v1.TextInputV2::placeholderPost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.Avatar>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Avatar.Companion)),
                        jsonName = "avatar",
                        value = bilibili.community.service.dm.v1.TextInputV2::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_input_limit",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "textInputLimit",
                        value = bilibili.community.service.dm.v1.TextInputV2::textInputLimit
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Toast(
    val text: String = "",
    val duration: Int = 0,
    val show: Boolean = false,
    val button: bilibili.community.service.dm.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.Toast = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Toast> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.Toast> {
        public val defaultInstance: bilibili.community.service.dm.v1.Toast by lazy { bilibili.community.service.dm.v1.Toast() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.Toast = bilibili.community.service.dm.v1.Toast.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.Toast> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.Toast",
            messageClass = bilibili.community.service.dm.v1.Toast::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.Toast::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.community.service.dm.v1.Toast::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.community.service.dm.v1.Toast::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.community.service.dm.v1.Toast::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ToastButtonV2(
    val text: String = "",
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.ToastButtonV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ToastButtonV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.ToastButtonV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.ToastButtonV2 by lazy { bilibili.community.service.dm.v1.ToastButtonV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.ToastButtonV2 = bilibili.community.service.dm.v1.ToastButtonV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ToastButtonV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.ToastButtonV2",
            messageClass = bilibili.community.service.dm.v1.ToastButtonV2::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.ToastButtonV2::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.community.service.dm.v1.ToastButtonV2::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ToastV2(
    val text: String = "",
    val duration: Int = 0,
    val toastButtonV2: bilibili.community.service.dm.v1.ToastButtonV2? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.ToastV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ToastV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.ToastV2> {
        public val defaultInstance: bilibili.community.service.dm.v1.ToastV2 by lazy { bilibili.community.service.dm.v1.ToastV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.ToastV2 = bilibili.community.service.dm.v1.ToastV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.ToastV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.ToastV2",
            messageClass = bilibili.community.service.dm.v1.ToastV2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.community.service.dm.v1.ToastV2::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.community.service.dm.v1.ToastV2::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast_button_v2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.ToastButtonV2.Companion),
                        jsonName = "toastButtonV2",
                        value = bilibili.community.service.dm.v1.ToastV2::toastButtonV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserInfo(
    val mid: Long = 0L,
    val name: String = "",
    val sex: String = "",
    val face: String = "",
    val sign: String = "",
    val rank: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.UserInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.UserInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.UserInfo> {
        public val defaultInstance: bilibili.community.service.dm.v1.UserInfo by lazy { bilibili.community.service.dm.v1.UserInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.UserInfo = bilibili.community.service.dm.v1.UserInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.UserInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.UserInfo",
            messageClass = bilibili.community.service.dm.v1.UserInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.community.service.dm.v1.UserInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.community.service.dm.v1.UserInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.community.service.dm.v1.UserInfo::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.community.service.dm.v1.UserInfo::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.community.service.dm.v1.UserInfo::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rank",
                        value = bilibili.community.service.dm.v1.UserInfo::rank
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoMask(
    val cid: Long = 0L,
    val plat: Int = 0,
    val fps: Int = 0,
    val time: Long = 0L,
    val maskUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.VideoMask = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.VideoMask> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.VideoMask> {
        public val defaultInstance: bilibili.community.service.dm.v1.VideoMask by lazy { bilibili.community.service.dm.v1.VideoMask() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.VideoMask = bilibili.community.service.dm.v1.VideoMask.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.VideoMask> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.VideoMask",
            messageClass = bilibili.community.service.dm.v1.VideoMask::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.community.service.dm.v1.VideoMask::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plat",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "plat",
                        value = bilibili.community.service.dm.v1.VideoMask::plat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fps",
                        value = bilibili.community.service.dm.v1.VideoMask::fps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.community.service.dm.v1.VideoMask::time
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskUrl",
                        value = bilibili.community.service.dm.v1.VideoMask::maskUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoSubtitle(
    val lan: String = "",
    val lanDoc: String = "",
    val subtitles: List<bilibili.community.service.dm.v1.SubtitleItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.dm.v1.VideoSubtitle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.VideoSubtitle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.dm.v1.VideoSubtitle> {
        public val defaultInstance: bilibili.community.service.dm.v1.VideoSubtitle by lazy { bilibili.community.service.dm.v1.VideoSubtitle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.dm.v1.VideoSubtitle = bilibili.community.service.dm.v1.VideoSubtitle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.dm.v1.VideoSubtitle> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.dm.v1.VideoSubtitle",
            messageClass = bilibili.community.service.dm.v1.VideoSubtitle::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lan",
                        value = bilibili.community.service.dm.v1.VideoSubtitle::lan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lanDoc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDoc",
                        value = bilibili.community.service.dm.v1.VideoSubtitle::lanDoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitles",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.community.service.dm.v1.SubtitleItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.dm.v1.SubtitleItem.Companion)),
                        jsonName = "subtitles",
                        value = bilibili.community.service.dm.v1.VideoSubtitle::subtitles
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAvatar")
public fun Avatar?.orDefault(): bilibili.community.service.dm.v1.Avatar = this ?: Avatar.defaultInstance

private fun Avatar.protoMergeImpl(plus: pbandk.Message?): Avatar = (plus as? Avatar)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Avatar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Avatar {
    var id = ""
    var url = ""
    var avatarType: bilibili.community.service.dm.v1.AvatarType = bilibili.community.service.dm.v1.AvatarType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> avatarType = _fieldValue as bilibili.community.service.dm.v1.AvatarType
        }
    }

    return Avatar(id, url, avatarType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBubble")
public fun Bubble?.orDefault(): bilibili.community.service.dm.v1.Bubble = this ?: Bubble.defaultInstance

private fun Bubble.protoMergeImpl(plus: pbandk.Message?): Bubble = (plus as? Bubble)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Bubble.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Bubble {
    var text = ""
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> url = _fieldValue as String
        }
    }

    return Bubble(text, url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBubbleV2")
public fun BubbleV2?.orDefault(): bilibili.community.service.dm.v1.BubbleV2 = this ?: BubbleV2.defaultInstance

private fun BubbleV2.protoMergeImpl(plus: pbandk.Message?): BubbleV2 = (plus as? BubbleV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BubbleV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BubbleV2 {
    var text = ""
    var url = ""
    var bubbleType: bilibili.community.service.dm.v1.BubbleType = bilibili.community.service.dm.v1.BubbleType.fromValue(0)
    var exposureOnce = false
    var exposureType: bilibili.community.service.dm.v1.ExposureType = bilibili.community.service.dm.v1.ExposureType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> bubbleType = _fieldValue as bilibili.community.service.dm.v1.BubbleType
            4 -> exposureOnce = _fieldValue as Boolean
            5 -> exposureType = _fieldValue as bilibili.community.service.dm.v1.ExposureType
        }
    }

    return BubbleV2(text, url, bubbleType, exposureOnce,
        exposureType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.community.service.dm.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var text = ""
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> action = _fieldValue as Int
        }
    }

    return Button(text, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBuzzwordConfig")
public fun BuzzwordConfig?.orDefault(): bilibili.community.service.dm.v1.BuzzwordConfig = this ?: BuzzwordConfig.defaultInstance

private fun BuzzwordConfig.protoMergeImpl(plus: pbandk.Message?): BuzzwordConfig = (plus as? BuzzwordConfig)?.let {
    it.copy(
        keywords = keywords + plus.keywords,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BuzzwordConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BuzzwordConfig {
    var keywords: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.BuzzwordShowConfig>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keywords = (keywords ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.BuzzwordShowConfig> }
        }
    }

    return BuzzwordConfig(pbandk.ListWithSize.Builder.fixed(keywords), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBuzzwordShowConfig")
public fun BuzzwordShowConfig?.orDefault(): bilibili.community.service.dm.v1.BuzzwordShowConfig = this ?: BuzzwordShowConfig.defaultInstance

private fun BuzzwordShowConfig.protoMergeImpl(plus: pbandk.Message?): BuzzwordShowConfig = (plus as? BuzzwordShowConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BuzzwordShowConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BuzzwordShowConfig {
    var name = ""
    var schema = ""
    var source = 0
    var id = 0L
    var buzzwordId = 0L
    var schemaType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> schema = _fieldValue as String
            3 -> source = _fieldValue as Int
            4 -> id = _fieldValue as Long
            5 -> buzzwordId = _fieldValue as Long
            6 -> schemaType = _fieldValue as Int
        }
    }

    return BuzzwordShowConfig(name, schema, source, id,
        buzzwordId, schemaType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCheckBox")
public fun CheckBox?.orDefault(): bilibili.community.service.dm.v1.CheckBox = this ?: CheckBox.defaultInstance

private fun CheckBox.protoMergeImpl(plus: pbandk.Message?): CheckBox = (plus as? CheckBox)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CheckBox.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CheckBox {
    var text = ""
    var type: bilibili.community.service.dm.v1.CheckboxType = bilibili.community.service.dm.v1.CheckboxType.fromValue(0)
    var defaultValue = false
    var show = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> type = _fieldValue as bilibili.community.service.dm.v1.CheckboxType
            3 -> defaultValue = _fieldValue as Boolean
            4 -> show = _fieldValue as Boolean
        }
    }

    return CheckBox(text, type, defaultValue, show, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCheckBoxV2")
public fun CheckBoxV2?.orDefault(): bilibili.community.service.dm.v1.CheckBoxV2 = this ?: CheckBoxV2.defaultInstance

private fun CheckBoxV2.protoMergeImpl(plus: pbandk.Message?): CheckBoxV2 = (plus as? CheckBoxV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CheckBoxV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CheckBoxV2 {
    var text = ""
    var type = 0
    var defaultValue = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> type = _fieldValue as Int
            3 -> defaultValue = _fieldValue as Boolean
        }
    }

    return CheckBoxV2(text, type, defaultValue, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickButton")
public fun ClickButton?.orDefault(): bilibili.community.service.dm.v1.ClickButton = this ?: ClickButton.defaultInstance

private fun ClickButton.protoMergeImpl(plus: pbandk.Message?): ClickButton = (plus as? ClickButton)?.let {
    it.copy(
        portraitText = portraitText + plus.portraitText,
        landscapeText = landscapeText + plus.landscapeText,
        portraitTextFocus = portraitTextFocus + plus.portraitTextFocus,
        landscapeTextFocus = landscapeTextFocus + plus.landscapeTextFocus,
        bubble = bubble?.plus(plus.bubble) ?: plus.bubble,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickButton {
    var portraitText: pbandk.ListWithSize.Builder<String>? = null
    var landscapeText: pbandk.ListWithSize.Builder<String>? = null
    var portraitTextFocus: pbandk.ListWithSize.Builder<String>? = null
    var landscapeTextFocus: pbandk.ListWithSize.Builder<String>? = null
    var renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0)
    var show = false
    var bubble: bilibili.community.service.dm.v1.Bubble? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> portraitText = (portraitText ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> landscapeText = (landscapeText ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> portraitTextFocus = (portraitTextFocus ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            4 -> landscapeTextFocus = (landscapeTextFocus ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            5 -> renderType = _fieldValue as bilibili.community.service.dm.v1.RenderType
            6 -> show = _fieldValue as Boolean
            7 -> bubble = _fieldValue as bilibili.community.service.dm.v1.Bubble
        }
    }

    return ClickButton(pbandk.ListWithSize.Builder.fixed(portraitText), pbandk.ListWithSize.Builder.fixed(landscapeText), pbandk.ListWithSize.Builder.fixed(portraitTextFocus), pbandk.ListWithSize.Builder.fixed(landscapeTextFocus),
        renderType, show, bubble, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickButtonV2")
public fun ClickButtonV2?.orDefault(): bilibili.community.service.dm.v1.ClickButtonV2 = this ?: ClickButtonV2.defaultInstance

private fun ClickButtonV2.protoMergeImpl(plus: pbandk.Message?): ClickButtonV2 = (plus as? ClickButtonV2)?.let {
    it.copy(
        portraitText = portraitText + plus.portraitText,
        landscapeText = landscapeText + plus.landscapeText,
        portraitTextFocus = portraitTextFocus + plus.portraitTextFocus,
        landscapeTextFocus = landscapeTextFocus + plus.landscapeTextFocus,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickButtonV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickButtonV2 {
    var portraitText: pbandk.ListWithSize.Builder<String>? = null
    var landscapeText: pbandk.ListWithSize.Builder<String>? = null
    var portraitTextFocus: pbandk.ListWithSize.Builder<String>? = null
    var landscapeTextFocus: pbandk.ListWithSize.Builder<String>? = null
    var renderType = 0
    var textInputPost = false
    var exposureOnce = false
    var exposureType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> portraitText = (portraitText ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> landscapeText = (landscapeText ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> portraitTextFocus = (portraitTextFocus ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            4 -> landscapeTextFocus = (landscapeTextFocus ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            5 -> renderType = _fieldValue as Int
            6 -> textInputPost = _fieldValue as Boolean
            7 -> exposureOnce = _fieldValue as Boolean
            8 -> exposureType = _fieldValue as Int
        }
    }

    return ClickButtonV2(pbandk.ListWithSize.Builder.fixed(portraitText), pbandk.ListWithSize.Builder.fixed(landscapeText), pbandk.ListWithSize.Builder.fixed(portraitTextFocus), pbandk.ListWithSize.Builder.fixed(landscapeTextFocus),
        renderType, textInputPost, exposureOnce, exposureType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommandDm")
public fun CommandDm?.orDefault(): bilibili.community.service.dm.v1.CommandDm = this ?: CommandDm.defaultInstance

private fun CommandDm.protoMergeImpl(plus: pbandk.Message?): CommandDm = (plus as? CommandDm)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommandDm.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommandDm {
    var id = 0L
    var oid = 0L
    var mid = ""
    var command = ""
    var content = ""
    var progress = 0
    var ctime = ""
    var mtime = ""
    var extra = ""
    var idStr = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> mid = _fieldValue as String
            4 -> command = _fieldValue as String
            5 -> content = _fieldValue as String
            6 -> progress = _fieldValue as Int
            7 -> ctime = _fieldValue as String
            8 -> mtime = _fieldValue as String
            9 -> extra = _fieldValue as String
            10 -> idStr = _fieldValue as String
        }
    }

    return CommandDm(id, oid, mid, command,
        content, progress, ctime, mtime,
        extra, idStr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuAIFlag")
public fun DanmakuAIFlag?.orDefault(): bilibili.community.service.dm.v1.DanmakuAIFlag = this ?: DanmakuAIFlag.defaultInstance

private fun DanmakuAIFlag.protoMergeImpl(plus: pbandk.Message?): DanmakuAIFlag = (plus as? DanmakuAIFlag)?.let {
    it.copy(
        dmFlags = dmFlags + plus.dmFlags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmakuAIFlag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmakuAIFlag {
    var dmFlags: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DanmakuFlag>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dmFlags = (dmFlags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DanmakuFlag> }
        }
    }

    return DanmakuAIFlag(pbandk.ListWithSize.Builder.fixed(dmFlags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuElem")
public fun DanmakuElem?.orDefault(): bilibili.community.service.dm.v1.DanmakuElem = this ?: DanmakuElem.defaultInstance

private fun DanmakuElem.protoMergeImpl(plus: pbandk.Message?): DanmakuElem = (plus as? DanmakuElem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmakuElem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmakuElem {
    var id = 0L
    var progress = 0
    var mode = 0
    var fontsize = 0
    var color = 0
    var midHash = ""
    var content = ""
    var ctime = 0L
    var weight = 0
    var action = ""
    var pool = 0
    var idStr = ""
    var attr = 0
    var animation = ""
    var colorful: bilibili.community.service.dm.v1.DmColorfulType = bilibili.community.service.dm.v1.DmColorfulType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> progress = _fieldValue as Int
            3 -> mode = _fieldValue as Int
            4 -> fontsize = _fieldValue as Int
            5 -> color = _fieldValue as Int
            6 -> midHash = _fieldValue as String
            7 -> content = _fieldValue as String
            8 -> ctime = _fieldValue as Long
            9 -> weight = _fieldValue as Int
            10 -> action = _fieldValue as String
            11 -> pool = _fieldValue as Int
            12 -> idStr = _fieldValue as String
            13 -> attr = _fieldValue as Int
            22 -> animation = _fieldValue as String
            24 -> colorful = _fieldValue as bilibili.community.service.dm.v1.DmColorfulType
        }
    }

    return DanmakuElem(id, progress, mode, fontsize,
        color, midHash, content, ctime,
        weight, action, pool, idStr,
        attr, animation, colorful, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuFlag")
public fun DanmakuFlag?.orDefault(): bilibili.community.service.dm.v1.DanmakuFlag = this ?: DanmakuFlag.defaultInstance

private fun DanmakuFlag.protoMergeImpl(plus: pbandk.Message?): DanmakuFlag = (plus as? DanmakuFlag)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmakuFlag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmakuFlag {
    var dmid = 0L
    var flag = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dmid = _fieldValue as Long
            2 -> flag = _fieldValue as Int
        }
    }

    return DanmakuFlag(dmid, flag, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuFlagConfig")
public fun DanmakuFlagConfig?.orDefault(): bilibili.community.service.dm.v1.DanmakuFlagConfig = this ?: DanmakuFlagConfig.defaultInstance

private fun DanmakuFlagConfig.protoMergeImpl(plus: pbandk.Message?): DanmakuFlagConfig = (plus as? DanmakuFlagConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmakuFlagConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmakuFlagConfig {
    var recFlag = 0
    var recText = ""
    var recSwitch = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> recFlag = _fieldValue as Int
            2 -> recText = _fieldValue as String
            3 -> recSwitch = _fieldValue as Int
        }
    }

    return DanmakuFlagConfig(recFlag, recText, recSwitch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuDefaultPlayerConfig")
public fun DanmuDefaultPlayerConfig?.orDefault(): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig = this ?: DanmuDefaultPlayerConfig.defaultInstance

private fun DanmuDefaultPlayerConfig.protoMergeImpl(plus: pbandk.Message?): DanmuDefaultPlayerConfig = (plus as? DanmuDefaultPlayerConfig)?.let {
    it.copy(
        playerDanmakuAiRecommendedLevelV2Map = playerDanmakuAiRecommendedLevelV2Map + plus.playerDanmakuAiRecommendedLevelV2Map,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuDefaultPlayerConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuDefaultPlayerConfig {
    var playerDanmakuUseDefaultConfig = false
    var playerDanmakuAiRecommendedSwitch = false
    var playerDanmakuAiRecommendedLevel = 0
    var playerDanmakuBlocktop = false
    var playerDanmakuBlockscroll = false
    var playerDanmakuBlockbottom = false
    var playerDanmakuBlockcolorful = false
    var playerDanmakuBlockrepeat = false
    var playerDanmakuBlockspecial = false
    var playerDanmakuOpacity = 0.0F
    var playerDanmakuScalingfactor = 0.0F
    var playerDanmakuDomain = 0.0F
    var playerDanmakuSpeed = 0
    var inlinePlayerDanmakuSwitch = false
    var playerDanmakuSeniorModeSwitch = 0
    var playerDanmakuAiRecommendedLevelV2 = 0
    var playerDanmakuAiRecommendedLevelV2Map: pbandk.MessageMap.Builder<Int, Int>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playerDanmakuUseDefaultConfig = _fieldValue as Boolean
            4 -> playerDanmakuAiRecommendedSwitch = _fieldValue as Boolean
            5 -> playerDanmakuAiRecommendedLevel = _fieldValue as Int
            6 -> playerDanmakuBlocktop = _fieldValue as Boolean
            7 -> playerDanmakuBlockscroll = _fieldValue as Boolean
            8 -> playerDanmakuBlockbottom = _fieldValue as Boolean
            9 -> playerDanmakuBlockcolorful = _fieldValue as Boolean
            10 -> playerDanmakuBlockrepeat = _fieldValue as Boolean
            11 -> playerDanmakuBlockspecial = _fieldValue as Boolean
            12 -> playerDanmakuOpacity = _fieldValue as Float
            13 -> playerDanmakuScalingfactor = _fieldValue as Float
            14 -> playerDanmakuDomain = _fieldValue as Float
            15 -> playerDanmakuSpeed = _fieldValue as Int
            16 -> inlinePlayerDanmakuSwitch = _fieldValue as Boolean
            17 -> playerDanmakuSeniorModeSwitch = _fieldValue as Int
            18 -> playerDanmakuAiRecommendedLevelV2 = _fieldValue as Int
            19 -> playerDanmakuAiRecommendedLevelV2Map = (playerDanmakuAiRecommendedLevelV2Map ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, Int>> }
        }
    }

    return DanmuDefaultPlayerConfig(playerDanmakuUseDefaultConfig, playerDanmakuAiRecommendedSwitch, playerDanmakuAiRecommendedLevel, playerDanmakuBlocktop,
        playerDanmakuBlockscroll, playerDanmakuBlockbottom, playerDanmakuBlockcolorful, playerDanmakuBlockrepeat,
        playerDanmakuBlockspecial, playerDanmakuOpacity, playerDanmakuScalingfactor, playerDanmakuDomain,
        playerDanmakuSpeed, inlinePlayerDanmakuSwitch, playerDanmakuSeniorModeSwitch, playerDanmakuAiRecommendedLevelV2,
        pbandk.MessageMap.Builder.fixed(playerDanmakuAiRecommendedLevelV2Map), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuDefaultPlayerConfigPlayerDanmakuAiRecommendedLevelV2MapEntry")
public fun DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry?.orDefault(): bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = this ?: DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.defaultInstance

private fun DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.protoMergeImpl(plus: pbandk.Message?): DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = (plus as? DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry {
    var key = 0
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as Int
        }
    }

    return DanmuDefaultPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerConfig")
public fun DanmuPlayerConfig?.orDefault(): bilibili.community.service.dm.v1.DanmuPlayerConfig = this ?: DanmuPlayerConfig.defaultInstance

private fun DanmuPlayerConfig.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerConfig = (plus as? DanmuPlayerConfig)?.let {
    it.copy(
        playerDanmakuAiRecommendedLevelV2Map = playerDanmakuAiRecommendedLevelV2Map + plus.playerDanmakuAiRecommendedLevelV2Map,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerConfig {
    var playerDanmakuSwitch = false
    var playerDanmakuSwitchSave = false
    var playerDanmakuUseDefaultConfig = false
    var playerDanmakuAiRecommendedSwitch = false
    var playerDanmakuAiRecommendedLevel = 0
    var playerDanmakuBlocktop = false
    var playerDanmakuBlockscroll = false
    var playerDanmakuBlockbottom = false
    var playerDanmakuBlockcolorful = false
    var playerDanmakuBlockrepeat = false
    var playerDanmakuBlockspecial = false
    var playerDanmakuOpacity = 0.0F
    var playerDanmakuScalingfactor = 0.0F
    var playerDanmakuDomain = 0.0F
    var playerDanmakuSpeed = 0
    var playerDanmakuEnableblocklist = false
    var inlinePlayerDanmakuSwitch = false
    var inlinePlayerDanmakuConfig = 0
    var playerDanmakuIosSwitchSave = 0
    var playerDanmakuSeniorModeSwitch = 0
    var playerDanmakuAiRecommendedLevelV2 = 0
    var playerDanmakuAiRecommendedLevelV2Map: pbandk.MessageMap.Builder<Int, Int>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playerDanmakuSwitch = _fieldValue as Boolean
            2 -> playerDanmakuSwitchSave = _fieldValue as Boolean
            3 -> playerDanmakuUseDefaultConfig = _fieldValue as Boolean
            4 -> playerDanmakuAiRecommendedSwitch = _fieldValue as Boolean
            5 -> playerDanmakuAiRecommendedLevel = _fieldValue as Int
            6 -> playerDanmakuBlocktop = _fieldValue as Boolean
            7 -> playerDanmakuBlockscroll = _fieldValue as Boolean
            8 -> playerDanmakuBlockbottom = _fieldValue as Boolean
            9 -> playerDanmakuBlockcolorful = _fieldValue as Boolean
            10 -> playerDanmakuBlockrepeat = _fieldValue as Boolean
            11 -> playerDanmakuBlockspecial = _fieldValue as Boolean
            12 -> playerDanmakuOpacity = _fieldValue as Float
            13 -> playerDanmakuScalingfactor = _fieldValue as Float
            14 -> playerDanmakuDomain = _fieldValue as Float
            15 -> playerDanmakuSpeed = _fieldValue as Int
            16 -> playerDanmakuEnableblocklist = _fieldValue as Boolean
            17 -> inlinePlayerDanmakuSwitch = _fieldValue as Boolean
            18 -> inlinePlayerDanmakuConfig = _fieldValue as Int
            19 -> playerDanmakuIosSwitchSave = _fieldValue as Int
            20 -> playerDanmakuSeniorModeSwitch = _fieldValue as Int
            21 -> playerDanmakuAiRecommendedLevelV2 = _fieldValue as Int
            22 -> playerDanmakuAiRecommendedLevelV2Map = (playerDanmakuAiRecommendedLevelV2Map ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, Int>> }
        }
    }

    return DanmuPlayerConfig(playerDanmakuSwitch, playerDanmakuSwitchSave, playerDanmakuUseDefaultConfig, playerDanmakuAiRecommendedSwitch,
        playerDanmakuAiRecommendedLevel, playerDanmakuBlocktop, playerDanmakuBlockscroll, playerDanmakuBlockbottom,
        playerDanmakuBlockcolorful, playerDanmakuBlockrepeat, playerDanmakuBlockspecial, playerDanmakuOpacity,
        playerDanmakuScalingfactor, playerDanmakuDomain, playerDanmakuSpeed, playerDanmakuEnableblocklist,
        inlinePlayerDanmakuSwitch, inlinePlayerDanmakuConfig, playerDanmakuIosSwitchSave, playerDanmakuSeniorModeSwitch,
        playerDanmakuAiRecommendedLevelV2, pbandk.MessageMap.Builder.fixed(playerDanmakuAiRecommendedLevelV2Map), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerConfigPlayerDanmakuAiRecommendedLevelV2MapEntry")
public fun DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry?.orDefault(): bilibili.community.service.dm.v1.DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = this ?: DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.defaultInstance

private fun DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry = (plus as? DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry {
    var key = 0
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as Int
        }
    }

    return DanmuPlayerConfig.PlayerDanmakuAiRecommendedLevelV2MapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerConfigPanel")
public fun DanmuPlayerConfigPanel?.orDefault(): bilibili.community.service.dm.v1.DanmuPlayerConfigPanel = this ?: DanmuPlayerConfigPanel.defaultInstance

private fun DanmuPlayerConfigPanel.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerConfigPanel = (plus as? DanmuPlayerConfigPanel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerConfigPanel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerConfigPanel {
    var selectionText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> selectionText = _fieldValue as String
        }
    }

    return DanmuPlayerConfigPanel(selectionText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerDynamicConfig")
public fun DanmuPlayerDynamicConfig?.orDefault(): bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig = this ?: DanmuPlayerDynamicConfig.defaultInstance

private fun DanmuPlayerDynamicConfig.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerDynamicConfig = (plus as? DanmuPlayerDynamicConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerDynamicConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerDynamicConfig {
    var progress = 0
    var playerDanmakuDomain = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> progress = _fieldValue as Int
            14 -> playerDanmakuDomain = _fieldValue as Float
        }
    }

    return DanmuPlayerDynamicConfig(progress, playerDanmakuDomain, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerViewConfig")
public fun DanmuPlayerViewConfig?.orDefault(): bilibili.community.service.dm.v1.DanmuPlayerViewConfig = this ?: DanmuPlayerViewConfig.defaultInstance

private fun DanmuPlayerViewConfig.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerViewConfig = (plus as? DanmuPlayerViewConfig)?.let {
    it.copy(
        danmukuDefaultPlayerConfig = danmukuDefaultPlayerConfig?.plus(plus.danmukuDefaultPlayerConfig) ?: plus.danmukuDefaultPlayerConfig,
        danmukuPlayerConfig = danmukuPlayerConfig?.plus(plus.danmukuPlayerConfig) ?: plus.danmukuPlayerConfig,
        danmukuPlayerDynamicConfig = danmukuPlayerDynamicConfig + plus.danmukuPlayerDynamicConfig,
        danmukuPlayerConfigPanel = danmukuPlayerConfigPanel?.plus(plus.danmukuPlayerConfigPanel) ?: plus.danmukuPlayerConfigPanel,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerViewConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerViewConfig {
    var danmukuDefaultPlayerConfig: bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig? = null
    var danmukuPlayerConfig: bilibili.community.service.dm.v1.DanmuPlayerConfig? = null
    var danmukuPlayerDynamicConfig: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig>? = null
    var danmukuPlayerConfigPanel: bilibili.community.service.dm.v1.DanmuPlayerConfigPanel? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> danmukuDefaultPlayerConfig = _fieldValue as bilibili.community.service.dm.v1.DanmuDefaultPlayerConfig
            2 -> danmukuPlayerConfig = _fieldValue as bilibili.community.service.dm.v1.DanmuPlayerConfig
            3 -> danmukuPlayerDynamicConfig = (danmukuPlayerDynamicConfig ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DanmuPlayerDynamicConfig> }
            4 -> danmukuPlayerConfigPanel = _fieldValue as bilibili.community.service.dm.v1.DanmuPlayerConfigPanel
        }
    }

    return DanmuPlayerViewConfig(danmukuDefaultPlayerConfig, danmukuPlayerConfig, pbandk.ListWithSize.Builder.fixed(danmukuPlayerDynamicConfig), danmukuPlayerConfigPanel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuWebPlayerConfig")
public fun DanmuWebPlayerConfig?.orDefault(): bilibili.community.service.dm.v1.DanmuWebPlayerConfig = this ?: DanmuWebPlayerConfig.defaultInstance

private fun DanmuWebPlayerConfig.protoMergeImpl(plus: pbandk.Message?): DanmuWebPlayerConfig = (plus as? DanmuWebPlayerConfig)?.let {
    it.copy(
        aiLevelV2Map = aiLevelV2Map + plus.aiLevelV2Map,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuWebPlayerConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuWebPlayerConfig {
    var dmSwitch = false
    var aiSwitch = false
    var aiLevel = 0
    var blocktop = false
    var blockscroll = false
    var blockbottom = false
    var blockcolor = false
    var blockspecial = false
    var preventshade = false
    var dmask = false
    var opacity = 0.0F
    var dmarea = 0
    var speedplus = 0.0F
    var fontsize = 0.0F
    var screensync = false
    var speedsync = false
    var fontfamily = ""
    var bold = false
    var fontborder = 0
    var drawType = ""
    var seniorModeSwitch = 0
    var aiLevelV2 = 0
    var aiLevelV2Map: pbandk.MessageMap.Builder<Int, Int>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dmSwitch = _fieldValue as Boolean
            2 -> aiSwitch = _fieldValue as Boolean
            3 -> aiLevel = _fieldValue as Int
            4 -> blocktop = _fieldValue as Boolean
            5 -> blockscroll = _fieldValue as Boolean
            6 -> blockbottom = _fieldValue as Boolean
            7 -> blockcolor = _fieldValue as Boolean
            8 -> blockspecial = _fieldValue as Boolean
            9 -> preventshade = _fieldValue as Boolean
            10 -> dmask = _fieldValue as Boolean
            11 -> opacity = _fieldValue as Float
            12 -> dmarea = _fieldValue as Int
            13 -> speedplus = _fieldValue as Float
            14 -> fontsize = _fieldValue as Float
            15 -> screensync = _fieldValue as Boolean
            16 -> speedsync = _fieldValue as Boolean
            17 -> fontfamily = _fieldValue as String
            18 -> bold = _fieldValue as Boolean
            19 -> fontborder = _fieldValue as Int
            20 -> drawType = _fieldValue as String
            21 -> seniorModeSwitch = _fieldValue as Int
            22 -> aiLevelV2 = _fieldValue as Int
            23 -> aiLevelV2Map = (aiLevelV2Map ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, Int>> }
        }
    }

    return DanmuWebPlayerConfig(dmSwitch, aiSwitch, aiLevel, blocktop,
        blockscroll, blockbottom, blockcolor, blockspecial,
        preventshade, dmask, opacity, dmarea,
        speedplus, fontsize, screensync, speedsync,
        fontfamily, bold, fontborder, drawType,
        seniorModeSwitch, aiLevelV2, pbandk.MessageMap.Builder.fixed(aiLevelV2Map), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuWebPlayerConfigAiLevelV2MapEntry")
public fun DanmuWebPlayerConfig.AiLevelV2MapEntry?.orDefault(): bilibili.community.service.dm.v1.DanmuWebPlayerConfig.AiLevelV2MapEntry = this ?: DanmuWebPlayerConfig.AiLevelV2MapEntry.defaultInstance

private fun DanmuWebPlayerConfig.AiLevelV2MapEntry.protoMergeImpl(plus: pbandk.Message?): DanmuWebPlayerConfig.AiLevelV2MapEntry = (plus as? DanmuWebPlayerConfig.AiLevelV2MapEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuWebPlayerConfig.AiLevelV2MapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuWebPlayerConfig.AiLevelV2MapEntry {
    var key = 0
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as Int
        }
    }

    return DanmuWebPlayerConfig.AiLevelV2MapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmColorful")
public fun DmColorful?.orDefault(): bilibili.community.service.dm.v1.DmColorful = this ?: DmColorful.defaultInstance

private fun DmColorful.protoMergeImpl(plus: pbandk.Message?): DmColorful = (plus as? DmColorful)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmColorful.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmColorful {
    var type: bilibili.community.service.dm.v1.DmColorfulType = bilibili.community.service.dm.v1.DmColorfulType.fromValue(0)
    var src = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.community.service.dm.v1.DmColorfulType
            2 -> src = _fieldValue as String
        }
    }

    return DmColorful(type, src, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmExpoReportReq")
public fun DmExpoReportReq?.orDefault(): bilibili.community.service.dm.v1.DmExpoReportReq = this ?: DmExpoReportReq.defaultInstance

private fun DmExpoReportReq.protoMergeImpl(plus: pbandk.Message?): DmExpoReportReq = (plus as? DmExpoReportReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmExpoReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmExpoReportReq {
    var sessionId = ""
    var oid = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessionId = _fieldValue as String
            2 -> oid = _fieldValue as Long
            4 -> spmid = _fieldValue as String
        }
    }

    return DmExpoReportReq(sessionId, oid, spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmExpoReportRes")
public fun DmExpoReportRes?.orDefault(): bilibili.community.service.dm.v1.DmExpoReportRes = this ?: DmExpoReportRes.defaultInstance

private fun DmExpoReportRes.protoMergeImpl(plus: pbandk.Message?): DmExpoReportRes = (plus as? DmExpoReportRes)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmExpoReportRes.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmExpoReportRes {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return DmExpoReportRes(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmPlayerConfigReq")
public fun DmPlayerConfigReq?.orDefault(): bilibili.community.service.dm.v1.DmPlayerConfigReq = this ?: DmPlayerConfigReq.defaultInstance

private fun DmPlayerConfigReq.protoMergeImpl(plus: pbandk.Message?): DmPlayerConfigReq = (plus as? DmPlayerConfigReq)?.let {
    it.copy(
        switch = switch?.plus(plus.switch) ?: plus.switch,
        switchSave = switchSave?.plus(plus.switchSave) ?: plus.switchSave,
        useDefaultConfig = useDefaultConfig?.plus(plus.useDefaultConfig) ?: plus.useDefaultConfig,
        aiRecommendedSwitch = aiRecommendedSwitch?.plus(plus.aiRecommendedSwitch) ?: plus.aiRecommendedSwitch,
        aiRecommendedLevel = aiRecommendedLevel?.plus(plus.aiRecommendedLevel) ?: plus.aiRecommendedLevel,
        blocktop = blocktop?.plus(plus.blocktop) ?: plus.blocktop,
        blockscroll = blockscroll?.plus(plus.blockscroll) ?: plus.blockscroll,
        blockbottom = blockbottom?.plus(plus.blockbottom) ?: plus.blockbottom,
        blockcolorful = blockcolorful?.plus(plus.blockcolorful) ?: plus.blockcolorful,
        blockrepeat = blockrepeat?.plus(plus.blockrepeat) ?: plus.blockrepeat,
        blockspecial = blockspecial?.plus(plus.blockspecial) ?: plus.blockspecial,
        opacity = opacity?.plus(plus.opacity) ?: plus.opacity,
        scalingfactor = scalingfactor?.plus(plus.scalingfactor) ?: plus.scalingfactor,
        domain = domain?.plus(plus.domain) ?: plus.domain,
        speed = speed?.plus(plus.speed) ?: plus.speed,
        enableblocklist = enableblocklist?.plus(plus.enableblocklist) ?: plus.enableblocklist,
        inlinePlayerDanmakuSwitch = inlinePlayerDanmakuSwitch?.plus(plus.inlinePlayerDanmakuSwitch) ?: plus.inlinePlayerDanmakuSwitch,
        seniorModeSwitch = seniorModeSwitch?.plus(plus.seniorModeSwitch) ?: plus.seniorModeSwitch,
        aiRecommendedLevelV2 = aiRecommendedLevelV2?.plus(plus.aiRecommendedLevelV2) ?: plus.aiRecommendedLevelV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmPlayerConfigReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmPlayerConfigReq {
    var ts = 0L
    var switch: bilibili.community.service.dm.v1.PlayerDanmakuSwitch? = null
    var switchSave: bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave? = null
    var useDefaultConfig: bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig? = null
    var aiRecommendedSwitch: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch? = null
    var aiRecommendedLevel: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel? = null
    var blocktop: bilibili.community.service.dm.v1.PlayerDanmakuBlocktop? = null
    var blockscroll: bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll? = null
    var blockbottom: bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom? = null
    var blockcolorful: bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful? = null
    var blockrepeat: bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat? = null
    var blockspecial: bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial? = null
    var opacity: bilibili.community.service.dm.v1.PlayerDanmakuOpacity? = null
    var scalingfactor: bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor? = null
    var domain: bilibili.community.service.dm.v1.PlayerDanmakuDomain? = null
    var speed: bilibili.community.service.dm.v1.PlayerDanmakuSpeed? = null
    var enableblocklist: bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist? = null
    var inlinePlayerDanmakuSwitch: bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch? = null
    var seniorModeSwitch: bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch? = null
    var aiRecommendedLevelV2: bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ts = _fieldValue as Long
            2 -> switch = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuSwitch
            3 -> switchSave = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave
            4 -> useDefaultConfig = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig
            5 -> aiRecommendedSwitch = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch
            6 -> aiRecommendedLevel = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel
            7 -> blocktop = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlocktop
            8 -> blockscroll = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll
            9 -> blockbottom = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom
            10 -> blockcolorful = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful
            11 -> blockrepeat = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat
            12 -> blockspecial = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial
            13 -> opacity = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuOpacity
            14 -> scalingfactor = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor
            15 -> domain = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuDomain
            16 -> speed = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuSpeed
            17 -> enableblocklist = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist
            18 -> inlinePlayerDanmakuSwitch = _fieldValue as bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch
            19 -> seniorModeSwitch = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch
            20 -> aiRecommendedLevelV2 = _fieldValue as bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2
        }
    }

    return DmPlayerConfigReq(ts, switch, switchSave, useDefaultConfig,
        aiRecommendedSwitch, aiRecommendedLevel, blocktop, blockscroll,
        blockbottom, blockcolorful, blockrepeat, blockspecial,
        opacity, scalingfactor, domain, speed,
        enableblocklist, inlinePlayerDanmakuSwitch, seniorModeSwitch, aiRecommendedLevelV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegConfig")
public fun DmSegConfig?.orDefault(): bilibili.community.service.dm.v1.DmSegConfig = this ?: DmSegConfig.defaultInstance

private fun DmSegConfig.protoMergeImpl(plus: pbandk.Message?): DmSegConfig = (plus as? DmSegConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegConfig {
    var pageSize = 0L
    var total = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pageSize = _fieldValue as Long
            2 -> total = _fieldValue as Long
        }
    }

    return DmSegConfig(pageSize, total, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegMobileReply")
public fun DmSegMobileReply?.orDefault(): bilibili.community.service.dm.v1.DmSegMobileReply = this ?: DmSegMobileReply.defaultInstance

private fun DmSegMobileReply.protoMergeImpl(plus: pbandk.Message?): DmSegMobileReply = (plus as? DmSegMobileReply)?.let {
    it.copy(
        elems = elems + plus.elems,
        aiFlag = aiFlag?.plus(plus.aiFlag) ?: plus.aiFlag,
        colorfulSrc = colorfulSrc + plus.colorfulSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegMobileReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegMobileReply {
    var elems: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DanmakuElem>? = null
    var state = 0
    var aiFlag: bilibili.community.service.dm.v1.DanmakuAIFlag? = null
    var colorfulSrc: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DmColorful>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> elems = (elems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DanmakuElem> }
            2 -> state = _fieldValue as Int
            3 -> aiFlag = _fieldValue as bilibili.community.service.dm.v1.DanmakuAIFlag
            5 -> colorfulSrc = (colorfulSrc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DmColorful> }
        }
    }

    return DmSegMobileReply(pbandk.ListWithSize.Builder.fixed(elems), state, aiFlag, pbandk.ListWithSize.Builder.fixed(colorfulSrc), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegMobileReq")
public fun DmSegMobileReq?.orDefault(): bilibili.community.service.dm.v1.DmSegMobileReq = this ?: DmSegMobileReq.defaultInstance

private fun DmSegMobileReq.protoMergeImpl(plus: pbandk.Message?): DmSegMobileReq = (plus as? DmSegMobileReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegMobileReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegMobileReq {
    var pid = 0L
    var oid = 0L
    var type = 0
    var segmentIndex = 0L
    var teenagersMode = 0
    var ps = 0L
    var pe = 0L
    var pullMode = 0
    var fromScene = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> segmentIndex = _fieldValue as Long
            5 -> teenagersMode = _fieldValue as Int
            6 -> ps = _fieldValue as Long
            7 -> pe = _fieldValue as Long
            8 -> pullMode = _fieldValue as Int
            9 -> fromScene = _fieldValue as Int
        }
    }

    return DmSegMobileReq(pid, oid, type, segmentIndex,
        teenagersMode, ps, pe, pullMode,
        fromScene, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegOttReply")
public fun DmSegOttReply?.orDefault(): bilibili.community.service.dm.v1.DmSegOttReply = this ?: DmSegOttReply.defaultInstance

private fun DmSegOttReply.protoMergeImpl(plus: pbandk.Message?): DmSegOttReply = (plus as? DmSegOttReply)?.let {
    it.copy(
        elems = elems + plus.elems,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegOttReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegOttReply {
    var closed = false
    var elems: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DanmakuElem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> closed = _fieldValue as Boolean
            2 -> elems = (elems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DanmakuElem> }
        }
    }

    return DmSegOttReply(closed, pbandk.ListWithSize.Builder.fixed(elems), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegOttReq")
public fun DmSegOttReq?.orDefault(): bilibili.community.service.dm.v1.DmSegOttReq = this ?: DmSegOttReq.defaultInstance

private fun DmSegOttReq.protoMergeImpl(plus: pbandk.Message?): DmSegOttReq = (plus as? DmSegOttReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegOttReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegOttReq {
    var pid = 0L
    var oid = 0L
    var type = 0
    var segmentIndex = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> segmentIndex = _fieldValue as Long
        }
    }

    return DmSegOttReq(pid, oid, type, segmentIndex, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegSDKReply")
public fun DmSegSDKReply?.orDefault(): bilibili.community.service.dm.v1.DmSegSDKReply = this ?: DmSegSDKReply.defaultInstance

private fun DmSegSDKReply.protoMergeImpl(plus: pbandk.Message?): DmSegSDKReply = (plus as? DmSegSDKReply)?.let {
    it.copy(
        elems = elems + plus.elems,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegSDKReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegSDKReply {
    var closed = false
    var elems: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.DanmakuElem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> closed = _fieldValue as Boolean
            2 -> elems = (elems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.DanmakuElem> }
        }
    }

    return DmSegSDKReply(closed, pbandk.ListWithSize.Builder.fixed(elems), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegSDKReq")
public fun DmSegSDKReq?.orDefault(): bilibili.community.service.dm.v1.DmSegSDKReq = this ?: DmSegSDKReq.defaultInstance

private fun DmSegSDKReq.protoMergeImpl(plus: pbandk.Message?): DmSegSDKReq = (plus as? DmSegSDKReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegSDKReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegSDKReq {
    var pid = 0L
    var oid = 0L
    var type = 0
    var segmentIndex = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> segmentIndex = _fieldValue as Long
        }
    }

    return DmSegSDKReq(pid, oid, type, segmentIndex, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmViewReply")
public fun DmViewReply?.orDefault(): bilibili.community.service.dm.v1.DmViewReply = this ?: DmViewReply.defaultInstance

private fun DmViewReply.protoMergeImpl(plus: pbandk.Message?): DmViewReply = (plus as? DmViewReply)?.let {
    it.copy(
        mask = mask?.plus(plus.mask) ?: plus.mask,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        specialDms = specialDms + plus.specialDms,
        aiFlag = aiFlag?.plus(plus.aiFlag) ?: plus.aiFlag,
        playerConfig = playerConfig?.plus(plus.playerConfig) ?: plus.playerConfig,
        reportFilterContent = reportFilterContent + plus.reportFilterContent,
        expoReport = expoReport?.plus(plus.expoReport) ?: plus.expoReport,
        buzzwordConfig = buzzwordConfig?.plus(plus.buzzwordConfig) ?: plus.buzzwordConfig,
        expressions = expressions + plus.expressions,
        postPanel = postPanel + plus.postPanel,
        activityMeta = activityMeta + plus.activityMeta,
        postPanel2 = postPanel2 + plus.postPanel2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmViewReply {
    var closed = false
    var mask: bilibili.community.service.dm.v1.VideoMask? = null
    var subtitle: bilibili.community.service.dm.v1.VideoSubtitle? = null
    var specialDms: pbandk.ListWithSize.Builder<String>? = null
    var aiFlag: bilibili.community.service.dm.v1.DanmakuFlagConfig? = null
    var playerConfig: bilibili.community.service.dm.v1.DanmuPlayerViewConfig? = null
    var sendBoxStyle = 0
    var allow = false
    var checkBox = ""
    var checkBoxShowMsg = ""
    var textPlaceholder = ""
    var inputPlaceholder = ""
    var reportFilterContent: pbandk.ListWithSize.Builder<String>? = null
    var expoReport: bilibili.community.service.dm.v1.ExpoReport? = null
    var buzzwordConfig: bilibili.community.service.dm.v1.BuzzwordConfig? = null
    var expressions: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Expressions>? = null
    var postPanel: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.PostPanel>? = null
    var activityMeta: pbandk.ListWithSize.Builder<String>? = null
    var postPanel2: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.PostPanelV2>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> closed = _fieldValue as Boolean
            2 -> mask = _fieldValue as bilibili.community.service.dm.v1.VideoMask
            3 -> subtitle = _fieldValue as bilibili.community.service.dm.v1.VideoSubtitle
            4 -> specialDms = (specialDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            5 -> aiFlag = _fieldValue as bilibili.community.service.dm.v1.DanmakuFlagConfig
            6 -> playerConfig = _fieldValue as bilibili.community.service.dm.v1.DanmuPlayerViewConfig
            7 -> sendBoxStyle = _fieldValue as Int
            8 -> allow = _fieldValue as Boolean
            9 -> checkBox = _fieldValue as String
            10 -> checkBoxShowMsg = _fieldValue as String
            11 -> textPlaceholder = _fieldValue as String
            12 -> inputPlaceholder = _fieldValue as String
            13 -> reportFilterContent = (reportFilterContent ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            14 -> expoReport = _fieldValue as bilibili.community.service.dm.v1.ExpoReport
            15 -> buzzwordConfig = _fieldValue as bilibili.community.service.dm.v1.BuzzwordConfig
            16 -> expressions = (expressions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Expressions> }
            17 -> postPanel = (postPanel ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.PostPanel> }
            18 -> activityMeta = (activityMeta ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            19 -> postPanel2 = (postPanel2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.PostPanelV2> }
        }
    }

    return DmViewReply(closed, mask, subtitle, pbandk.ListWithSize.Builder.fixed(specialDms),
        aiFlag, playerConfig, sendBoxStyle, allow,
        checkBox, checkBoxShowMsg, textPlaceholder, inputPlaceholder,
        pbandk.ListWithSize.Builder.fixed(reportFilterContent), expoReport, buzzwordConfig, pbandk.ListWithSize.Builder.fixed(expressions),
        pbandk.ListWithSize.Builder.fixed(postPanel), pbandk.ListWithSize.Builder.fixed(activityMeta), pbandk.ListWithSize.Builder.fixed(postPanel2), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmViewReq")
public fun DmViewReq?.orDefault(): bilibili.community.service.dm.v1.DmViewReq = this ?: DmViewReq.defaultInstance

private fun DmViewReq.protoMergeImpl(plus: pbandk.Message?): DmViewReq = (plus as? DmViewReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmViewReq {
    var pid = 0L
    var oid = 0L
    var type = 0
    var spmid = ""
    var isHardBoot = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> spmid = _fieldValue as String
            5 -> isHardBoot = _fieldValue as Int
        }
    }

    return DmViewReq(pid, oid, type, spmid,
        isHardBoot, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmWebViewReply")
public fun DmWebViewReply?.orDefault(): bilibili.community.service.dm.v1.DmWebViewReply = this ?: DmWebViewReply.defaultInstance

private fun DmWebViewReply.protoMergeImpl(plus: pbandk.Message?): DmWebViewReply = (plus as? DmWebViewReply)?.let {
    it.copy(
        dmSge = dmSge?.plus(plus.dmSge) ?: plus.dmSge,
        flag = flag?.plus(plus.flag) ?: plus.flag,
        specialDms = specialDms + plus.specialDms,
        commandDms = commandDms + plus.commandDms,
        playerConfig = playerConfig?.plus(plus.playerConfig) ?: plus.playerConfig,
        reportFilterContent = reportFilterContent + plus.reportFilterContent,
        expressions = expressions + plus.expressions,
        postPanel = postPanel + plus.postPanel,
        activityMeta = activityMeta + plus.activityMeta,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmWebViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmWebViewReply {
    var state = 0
    var text = ""
    var textSide = ""
    var dmSge: bilibili.community.service.dm.v1.DmSegConfig? = null
    var flag: bilibili.community.service.dm.v1.DanmakuFlagConfig? = null
    var specialDms: pbandk.ListWithSize.Builder<String>? = null
    var checkBox = false
    var count = 0L
    var commandDms: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.CommandDm>? = null
    var playerConfig: bilibili.community.service.dm.v1.DanmuWebPlayerConfig? = null
    var reportFilterContent: pbandk.ListWithSize.Builder<String>? = null
    var expressions: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Expressions>? = null
    var postPanel: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.PostPanel>? = null
    var activityMeta: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> state = _fieldValue as Int
            2 -> text = _fieldValue as String
            3 -> textSide = _fieldValue as String
            4 -> dmSge = _fieldValue as bilibili.community.service.dm.v1.DmSegConfig
            5 -> flag = _fieldValue as bilibili.community.service.dm.v1.DanmakuFlagConfig
            6 -> specialDms = (specialDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            7 -> checkBox = _fieldValue as Boolean
            8 -> count = _fieldValue as Long
            9 -> commandDms = (commandDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.CommandDm> }
            10 -> playerConfig = _fieldValue as bilibili.community.service.dm.v1.DanmuWebPlayerConfig
            11 -> reportFilterContent = (reportFilterContent ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            12 -> expressions = (expressions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Expressions> }
            13 -> postPanel = (postPanel ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.PostPanel> }
            14 -> activityMeta = (activityMeta ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return DmWebViewReply(state, text, textSide, dmSge,
        flag, pbandk.ListWithSize.Builder.fixed(specialDms), checkBox, count,
        pbandk.ListWithSize.Builder.fixed(commandDms), playerConfig, pbandk.ListWithSize.Builder.fixed(reportFilterContent), pbandk.ListWithSize.Builder.fixed(expressions),
        pbandk.ListWithSize.Builder.fixed(postPanel), pbandk.ListWithSize.Builder.fixed(activityMeta), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExpoReport")
public fun ExpoReport?.orDefault(): bilibili.community.service.dm.v1.ExpoReport = this ?: ExpoReport.defaultInstance

private fun ExpoReport.protoMergeImpl(plus: pbandk.Message?): ExpoReport = (plus as? ExpoReport)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExpoReport.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExpoReport {
    var shouldReportAtEnd = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> shouldReportAtEnd = _fieldValue as Boolean
        }
    }

    return ExpoReport(shouldReportAtEnd, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExpression")
public fun Expression?.orDefault(): bilibili.community.service.dm.v1.Expression = this ?: Expression.defaultInstance

private fun Expression.protoMergeImpl(plus: pbandk.Message?): Expression = (plus as? Expression)?.let {
    it.copy(
        keyword = keyword + plus.keyword,
        period = period + plus.period,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Expression.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Expression {
    var keyword: pbandk.ListWithSize.Builder<String>? = null
    var url = ""
    var period: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Period>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = (keyword ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> url = _fieldValue as String
            3 -> period = (period ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Period> }
        }
    }

    return Expression(pbandk.ListWithSize.Builder.fixed(keyword), url, pbandk.ListWithSize.Builder.fixed(period), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExpressions")
public fun Expressions?.orDefault(): bilibili.community.service.dm.v1.Expressions = this ?: Expressions.defaultInstance

private fun Expressions.protoMergeImpl(plus: pbandk.Message?): Expressions = (plus as? Expressions)?.let {
    it.copy(
        data = data + plus.data,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Expressions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Expressions {
    var data: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Expression>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> data = (data ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Expression> }
        }
    }

    return Expressions(pbandk.ListWithSize.Builder.fixed(data), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInlinePlayerDanmakuSwitch")
public fun InlinePlayerDanmakuSwitch?.orDefault(): bilibili.community.service.dm.v1.InlinePlayerDanmakuSwitch = this ?: InlinePlayerDanmakuSwitch.defaultInstance

private fun InlinePlayerDanmakuSwitch.protoMergeImpl(plus: pbandk.Message?): InlinePlayerDanmakuSwitch = (plus as? InlinePlayerDanmakuSwitch)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun InlinePlayerDanmakuSwitch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): InlinePlayerDanmakuSwitch {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return InlinePlayerDanmakuSwitch(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLabel")
public fun Label?.orDefault(): bilibili.community.service.dm.v1.Label = this ?: Label.defaultInstance

private fun Label.protoMergeImpl(plus: pbandk.Message?): Label = (plus as? Label)?.let {
    it.copy(
        content = content + plus.content,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Label.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Label {
    var title = ""
    var content: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> content = (content ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return Label(title, pbandk.ListWithSize.Builder.fixed(content), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLabelV2")
public fun LabelV2?.orDefault(): bilibili.community.service.dm.v1.LabelV2 = this ?: LabelV2.defaultInstance

private fun LabelV2.protoMergeImpl(plus: pbandk.Message?): LabelV2 = (plus as? LabelV2)?.let {
    it.copy(
        content = content + plus.content,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LabelV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LabelV2 {
    var title = ""
    var content: pbandk.ListWithSize.Builder<String>? = null
    var exposureOnce = false
    var exposureType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> content = (content ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> exposureOnce = _fieldValue as Boolean
            4 -> exposureType = _fieldValue as Int
        }
    }

    return LabelV2(title, pbandk.ListWithSize.Builder.fixed(content), exposureOnce, exposureType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPeriod")
public fun Period?.orDefault(): bilibili.community.service.dm.v1.Period = this ?: Period.defaultInstance

private fun Period.protoMergeImpl(plus: pbandk.Message?): Period = (plus as? Period)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Period.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Period {
    var start = 0L
    var end = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> start = _fieldValue as Long
            2 -> end = _fieldValue as Long
        }
    }

    return Period(start, end, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuAiRecommendedLevel")
public fun PlayerDanmakuAiRecommendedLevel?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevel = this ?: PlayerDanmakuAiRecommendedLevel.defaultInstance

private fun PlayerDanmakuAiRecommendedLevel.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuAiRecommendedLevel = (plus as? PlayerDanmakuAiRecommendedLevel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuAiRecommendedLevel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuAiRecommendedLevel {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuAiRecommendedLevel(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuAiRecommendedLevelV2")
public fun PlayerDanmakuAiRecommendedLevelV2?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedLevelV2 = this ?: PlayerDanmakuAiRecommendedLevelV2.defaultInstance

private fun PlayerDanmakuAiRecommendedLevelV2.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuAiRecommendedLevelV2 = (plus as? PlayerDanmakuAiRecommendedLevelV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuAiRecommendedLevelV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuAiRecommendedLevelV2 {
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Int
        }
    }

    return PlayerDanmakuAiRecommendedLevelV2(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuAiRecommendedSwitch")
public fun PlayerDanmakuAiRecommendedSwitch?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuAiRecommendedSwitch = this ?: PlayerDanmakuAiRecommendedSwitch.defaultInstance

private fun PlayerDanmakuAiRecommendedSwitch.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuAiRecommendedSwitch = (plus as? PlayerDanmakuAiRecommendedSwitch)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuAiRecommendedSwitch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuAiRecommendedSwitch {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuAiRecommendedSwitch(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlockbottom")
public fun PlayerDanmakuBlockbottom?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlockbottom = this ?: PlayerDanmakuBlockbottom.defaultInstance

private fun PlayerDanmakuBlockbottom.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlockbottom = (plus as? PlayerDanmakuBlockbottom)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlockbottom.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlockbottom {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlockbottom(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlockcolorful")
public fun PlayerDanmakuBlockcolorful?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlockcolorful = this ?: PlayerDanmakuBlockcolorful.defaultInstance

private fun PlayerDanmakuBlockcolorful.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlockcolorful = (plus as? PlayerDanmakuBlockcolorful)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlockcolorful.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlockcolorful {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlockcolorful(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlockrepeat")
public fun PlayerDanmakuBlockrepeat?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlockrepeat = this ?: PlayerDanmakuBlockrepeat.defaultInstance

private fun PlayerDanmakuBlockrepeat.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlockrepeat = (plus as? PlayerDanmakuBlockrepeat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlockrepeat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlockrepeat {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlockrepeat(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlockscroll")
public fun PlayerDanmakuBlockscroll?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlockscroll = this ?: PlayerDanmakuBlockscroll.defaultInstance

private fun PlayerDanmakuBlockscroll.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlockscroll = (plus as? PlayerDanmakuBlockscroll)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlockscroll.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlockscroll {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlockscroll(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlockspecial")
public fun PlayerDanmakuBlockspecial?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlockspecial = this ?: PlayerDanmakuBlockspecial.defaultInstance

private fun PlayerDanmakuBlockspecial.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlockspecial = (plus as? PlayerDanmakuBlockspecial)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlockspecial.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlockspecial {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlockspecial(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuBlocktop")
public fun PlayerDanmakuBlocktop?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuBlocktop = this ?: PlayerDanmakuBlocktop.defaultInstance

private fun PlayerDanmakuBlocktop.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuBlocktop = (plus as? PlayerDanmakuBlocktop)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuBlocktop.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuBlocktop {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuBlocktop(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuDomain")
public fun PlayerDanmakuDomain?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuDomain = this ?: PlayerDanmakuDomain.defaultInstance

private fun PlayerDanmakuDomain.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuDomain = (plus as? PlayerDanmakuDomain)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuDomain.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuDomain {
    var value = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Float
        }
    }

    return PlayerDanmakuDomain(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuEnableblocklist")
public fun PlayerDanmakuEnableblocklist?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuEnableblocklist = this ?: PlayerDanmakuEnableblocklist.defaultInstance

private fun PlayerDanmakuEnableblocklist.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuEnableblocklist = (plus as? PlayerDanmakuEnableblocklist)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuEnableblocklist.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuEnableblocklist {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuEnableblocklist(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuOpacity")
public fun PlayerDanmakuOpacity?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuOpacity = this ?: PlayerDanmakuOpacity.defaultInstance

private fun PlayerDanmakuOpacity.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuOpacity = (plus as? PlayerDanmakuOpacity)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuOpacity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuOpacity {
    var value = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Float
        }
    }

    return PlayerDanmakuOpacity(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuScalingfactor")
public fun PlayerDanmakuScalingfactor?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuScalingfactor = this ?: PlayerDanmakuScalingfactor.defaultInstance

private fun PlayerDanmakuScalingfactor.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuScalingfactor = (plus as? PlayerDanmakuScalingfactor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuScalingfactor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuScalingfactor {
    var value = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Float
        }
    }

    return PlayerDanmakuScalingfactor(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuSeniorModeSwitch")
public fun PlayerDanmakuSeniorModeSwitch?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuSeniorModeSwitch = this ?: PlayerDanmakuSeniorModeSwitch.defaultInstance

private fun PlayerDanmakuSeniorModeSwitch.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuSeniorModeSwitch = (plus as? PlayerDanmakuSeniorModeSwitch)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuSeniorModeSwitch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuSeniorModeSwitch {
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Int
        }
    }

    return PlayerDanmakuSeniorModeSwitch(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuSpeed")
public fun PlayerDanmakuSpeed?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuSpeed = this ?: PlayerDanmakuSpeed.defaultInstance

private fun PlayerDanmakuSpeed.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuSpeed = (plus as? PlayerDanmakuSpeed)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuSpeed.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuSpeed {
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Int
        }
    }

    return PlayerDanmakuSpeed(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuSwitch")
public fun PlayerDanmakuSwitch?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuSwitch = this ?: PlayerDanmakuSwitch.defaultInstance

private fun PlayerDanmakuSwitch.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuSwitch = (plus as? PlayerDanmakuSwitch)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuSwitch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuSwitch {
    var value = false
    var canIgnore = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
            2 -> canIgnore = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuSwitch(value, canIgnore, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuSwitchSave")
public fun PlayerDanmakuSwitchSave?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuSwitchSave = this ?: PlayerDanmakuSwitchSave.defaultInstance

private fun PlayerDanmakuSwitchSave.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuSwitchSave = (plus as? PlayerDanmakuSwitchSave)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuSwitchSave.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuSwitchSave {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuSwitchSave(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerDanmakuUseDefaultConfig")
public fun PlayerDanmakuUseDefaultConfig?.orDefault(): bilibili.community.service.dm.v1.PlayerDanmakuUseDefaultConfig = this ?: PlayerDanmakuUseDefaultConfig.defaultInstance

private fun PlayerDanmakuUseDefaultConfig.protoMergeImpl(plus: pbandk.Message?): PlayerDanmakuUseDefaultConfig = (plus as? PlayerDanmakuUseDefaultConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerDanmakuUseDefaultConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerDanmakuUseDefaultConfig {
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = _fieldValue as Boolean
        }
    }

    return PlayerDanmakuUseDefaultConfig(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPostPanel")
public fun PostPanel?.orDefault(): bilibili.community.service.dm.v1.PostPanel = this ?: PostPanel.defaultInstance

private fun PostPanel.protoMergeImpl(plus: pbandk.Message?): PostPanel = (plus as? PostPanel)?.let {
    it.copy(
        clickButton = clickButton?.plus(plus.clickButton) ?: plus.clickButton,
        textInput = textInput?.plus(plus.textInput) ?: plus.textInput,
        checkBox = checkBox?.plus(plus.checkBox) ?: plus.checkBox,
        toast = toast?.plus(plus.toast) ?: plus.toast,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PostPanel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PostPanel {
    var start = 0L
    var end = 0L
    var priority = 0L
    var bizId = 0L
    var bizType: bilibili.community.service.dm.v1.PostPanelBizType = bilibili.community.service.dm.v1.PostPanelBizType.fromValue(0)
    var clickButton: bilibili.community.service.dm.v1.ClickButton? = null
    var textInput: bilibili.community.service.dm.v1.TextInput? = null
    var checkBox: bilibili.community.service.dm.v1.CheckBox? = null
    var toast: bilibili.community.service.dm.v1.Toast? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> start = _fieldValue as Long
            2 -> end = _fieldValue as Long
            3 -> priority = _fieldValue as Long
            4 -> bizId = _fieldValue as Long
            5 -> bizType = _fieldValue as bilibili.community.service.dm.v1.PostPanelBizType
            6 -> clickButton = _fieldValue as bilibili.community.service.dm.v1.ClickButton
            7 -> textInput = _fieldValue as bilibili.community.service.dm.v1.TextInput
            8 -> checkBox = _fieldValue as bilibili.community.service.dm.v1.CheckBox
            9 -> toast = _fieldValue as bilibili.community.service.dm.v1.Toast
        }
    }

    return PostPanel(start, end, priority, bizId,
        bizType, clickButton, textInput, checkBox,
        toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPostPanelV2")
public fun PostPanelV2?.orDefault(): bilibili.community.service.dm.v1.PostPanelV2 = this ?: PostPanelV2.defaultInstance

private fun PostPanelV2.protoMergeImpl(plus: pbandk.Message?): PostPanelV2 = (plus as? PostPanelV2)?.let {
    it.copy(
        clickButton = clickButton?.plus(plus.clickButton) ?: plus.clickButton,
        textInput = textInput?.plus(plus.textInput) ?: plus.textInput,
        checkBox = checkBox?.plus(plus.checkBox) ?: plus.checkBox,
        toast = toast?.plus(plus.toast) ?: plus.toast,
        bubble = bubble?.plus(plus.bubble) ?: plus.bubble,
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PostPanelV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PostPanelV2 {
    var start = 0L
    var end = 0L
    var bizType = 0
    var clickButton: bilibili.community.service.dm.v1.ClickButtonV2? = null
    var textInput: bilibili.community.service.dm.v1.TextInputV2? = null
    var checkBox: bilibili.community.service.dm.v1.CheckBoxV2? = null
    var toast: bilibili.community.service.dm.v1.ToastV2? = null
    var bubble: bilibili.community.service.dm.v1.BubbleV2? = null
    var label: bilibili.community.service.dm.v1.LabelV2? = null
    var postStatus = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> start = _fieldValue as Long
            2 -> end = _fieldValue as Long
            3 -> bizType = _fieldValue as Int
            4 -> clickButton = _fieldValue as bilibili.community.service.dm.v1.ClickButtonV2
            5 -> textInput = _fieldValue as bilibili.community.service.dm.v1.TextInputV2
            6 -> checkBox = _fieldValue as bilibili.community.service.dm.v1.CheckBoxV2
            7 -> toast = _fieldValue as bilibili.community.service.dm.v1.ToastV2
            8 -> bubble = _fieldValue as bilibili.community.service.dm.v1.BubbleV2
            9 -> label = _fieldValue as bilibili.community.service.dm.v1.LabelV2
            10 -> postStatus = _fieldValue as Int
        }
    }

    return PostPanelV2(start, end, bizType, clickButton,
        textInput, checkBox, toast, bubble,
        label, postStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResponse")
public fun Response?.orDefault(): bilibili.community.service.dm.v1.Response = this ?: Response.defaultInstance

private fun Response.protoMergeImpl(plus: pbandk.Message?): Response = (plus as? Response)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Response.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Response {
    var code = 0
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Int
            2 -> message = _fieldValue as String
        }
    }

    return Response(code, message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubtitleItem")
public fun SubtitleItem?.orDefault(): bilibili.community.service.dm.v1.SubtitleItem = this ?: SubtitleItem.defaultInstance

private fun SubtitleItem.protoMergeImpl(plus: pbandk.Message?): SubtitleItem = (plus as? SubtitleItem)?.let {
    it.copy(
        author = author?.plus(plus.author) ?: plus.author,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubtitleItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubtitleItem {
    var id = 0L
    var idStr = ""
    var lan = ""
    var lanDoc = ""
    var subtitleUrl = ""
    var author: bilibili.community.service.dm.v1.UserInfo? = null
    var type: bilibili.community.service.dm.v1.SubtitleType = bilibili.community.service.dm.v1.SubtitleType.fromValue(0)
    var lanDocBrief = ""
    var aiType: bilibili.community.service.dm.v1.SubtitleAiType = bilibili.community.service.dm.v1.SubtitleAiType.fromValue(0)
    var aiStatus: bilibili.community.service.dm.v1.SubtitleAiStatus = bilibili.community.service.dm.v1.SubtitleAiStatus.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> idStr = _fieldValue as String
            3 -> lan = _fieldValue as String
            4 -> lanDoc = _fieldValue as String
            5 -> subtitleUrl = _fieldValue as String
            6 -> author = _fieldValue as bilibili.community.service.dm.v1.UserInfo
            7 -> type = _fieldValue as bilibili.community.service.dm.v1.SubtitleType
            8 -> lanDocBrief = _fieldValue as String
            9 -> aiType = _fieldValue as bilibili.community.service.dm.v1.SubtitleAiType
            10 -> aiStatus = _fieldValue as bilibili.community.service.dm.v1.SubtitleAiStatus
        }
    }

    return SubtitleItem(id, idStr, lan, lanDoc,
        subtitleUrl, author, type, lanDocBrief,
        aiType, aiStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextInput")
public fun TextInput?.orDefault(): bilibili.community.service.dm.v1.TextInput = this ?: TextInput.defaultInstance

private fun TextInput.protoMergeImpl(plus: pbandk.Message?): TextInput = (plus as? TextInput)?.let {
    it.copy(
        portraitPlaceholder = portraitPlaceholder + plus.portraitPlaceholder,
        landscapePlaceholder = landscapePlaceholder + plus.landscapePlaceholder,
        avatar = avatar + plus.avatar,
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextInput.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextInput {
    var portraitPlaceholder: pbandk.ListWithSize.Builder<String>? = null
    var landscapePlaceholder: pbandk.ListWithSize.Builder<String>? = null
    var renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0)
    var placeholderPost = false
    var show = false
    var avatar: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Avatar>? = null
    var postStatus: bilibili.community.service.dm.v1.PostStatus = bilibili.community.service.dm.v1.PostStatus.fromValue(0)
    var label: bilibili.community.service.dm.v1.Label? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> portraitPlaceholder = (portraitPlaceholder ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> landscapePlaceholder = (landscapePlaceholder ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> renderType = _fieldValue as bilibili.community.service.dm.v1.RenderType
            4 -> placeholderPost = _fieldValue as Boolean
            5 -> show = _fieldValue as Boolean
            6 -> avatar = (avatar ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Avatar> }
            7 -> postStatus = _fieldValue as bilibili.community.service.dm.v1.PostStatus
            8 -> label = _fieldValue as bilibili.community.service.dm.v1.Label
        }
    }

    return TextInput(pbandk.ListWithSize.Builder.fixed(portraitPlaceholder), pbandk.ListWithSize.Builder.fixed(landscapePlaceholder), renderType, placeholderPost,
        show, pbandk.ListWithSize.Builder.fixed(avatar), postStatus, label, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextInputV2")
public fun TextInputV2?.orDefault(): bilibili.community.service.dm.v1.TextInputV2 = this ?: TextInputV2.defaultInstance

private fun TextInputV2.protoMergeImpl(plus: pbandk.Message?): TextInputV2 = (plus as? TextInputV2)?.let {
    it.copy(
        portraitPlaceholder = portraitPlaceholder + plus.portraitPlaceholder,
        landscapePlaceholder = landscapePlaceholder + plus.landscapePlaceholder,
        avatar = avatar + plus.avatar,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextInputV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextInputV2 {
    var portraitPlaceholder: pbandk.ListWithSize.Builder<String>? = null
    var landscapePlaceholder: pbandk.ListWithSize.Builder<String>? = null
    var renderType: bilibili.community.service.dm.v1.RenderType = bilibili.community.service.dm.v1.RenderType.fromValue(0)
    var placeholderPost = false
    var avatar: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.Avatar>? = null
    var textInputLimit = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> portraitPlaceholder = (portraitPlaceholder ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> landscapePlaceholder = (landscapePlaceholder ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> renderType = _fieldValue as bilibili.community.service.dm.v1.RenderType
            4 -> placeholderPost = _fieldValue as Boolean
            5 -> avatar = (avatar ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.Avatar> }
            6 -> textInputLimit = _fieldValue as Int
        }
    }

    return TextInputV2(pbandk.ListWithSize.Builder.fixed(portraitPlaceholder), pbandk.ListWithSize.Builder.fixed(landscapePlaceholder), renderType, placeholderPost,
        pbandk.ListWithSize.Builder.fixed(avatar), textInputLimit, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForToast")
public fun Toast?.orDefault(): bilibili.community.service.dm.v1.Toast = this ?: Toast.defaultInstance

private fun Toast.protoMergeImpl(plus: pbandk.Message?): Toast = (plus as? Toast)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Toast.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Toast {
    var text = ""
    var duration = 0
    var show = false
    var button: bilibili.community.service.dm.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> duration = _fieldValue as Int
            3 -> show = _fieldValue as Boolean
            4 -> button = _fieldValue as bilibili.community.service.dm.v1.Button
        }
    }

    return Toast(text, duration, show, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForToastButtonV2")
public fun ToastButtonV2?.orDefault(): bilibili.community.service.dm.v1.ToastButtonV2 = this ?: ToastButtonV2.defaultInstance

private fun ToastButtonV2.protoMergeImpl(plus: pbandk.Message?): ToastButtonV2 = (plus as? ToastButtonV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ToastButtonV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ToastButtonV2 {
    var text = ""
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> action = _fieldValue as Int
        }
    }

    return ToastButtonV2(text, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForToastV2")
public fun ToastV2?.orDefault(): bilibili.community.service.dm.v1.ToastV2 = this ?: ToastV2.defaultInstance

private fun ToastV2.protoMergeImpl(plus: pbandk.Message?): ToastV2 = (plus as? ToastV2)?.let {
    it.copy(
        toastButtonV2 = toastButtonV2?.plus(plus.toastButtonV2) ?: plus.toastButtonV2,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ToastV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ToastV2 {
    var text = ""
    var duration = 0
    var toastButtonV2: bilibili.community.service.dm.v1.ToastButtonV2? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> duration = _fieldValue as Int
            3 -> toastButtonV2 = _fieldValue as bilibili.community.service.dm.v1.ToastButtonV2
        }
    }

    return ToastV2(text, duration, toastButtonV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserInfo")
public fun UserInfo?.orDefault(): bilibili.community.service.dm.v1.UserInfo = this ?: UserInfo.defaultInstance

private fun UserInfo.protoMergeImpl(plus: pbandk.Message?): UserInfo = (plus as? UserInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserInfo {
    var mid = 0L
    var name = ""
    var sex = ""
    var face = ""
    var sign = ""
    var rank = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> sex = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> sign = _fieldValue as String
            6 -> rank = _fieldValue as Int
        }
    }

    return UserInfo(mid, name, sex, face,
        sign, rank, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoMask")
public fun VideoMask?.orDefault(): bilibili.community.service.dm.v1.VideoMask = this ?: VideoMask.defaultInstance

private fun VideoMask.protoMergeImpl(plus: pbandk.Message?): VideoMask = (plus as? VideoMask)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoMask.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoMask {
    var cid = 0L
    var plat = 0
    var fps = 0
    var time = 0L
    var maskUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> plat = _fieldValue as Int
            3 -> fps = _fieldValue as Int
            4 -> time = _fieldValue as Long
            5 -> maskUrl = _fieldValue as String
        }
    }

    return VideoMask(cid, plat, fps, time,
        maskUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoSubtitle")
public fun VideoSubtitle?.orDefault(): bilibili.community.service.dm.v1.VideoSubtitle = this ?: VideoSubtitle.defaultInstance

private fun VideoSubtitle.protoMergeImpl(plus: pbandk.Message?): VideoSubtitle = (plus as? VideoSubtitle)?.let {
    it.copy(
        subtitles = subtitles + plus.subtitles,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoSubtitle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoSubtitle {
    var lan = ""
    var lanDoc = ""
    var subtitles: pbandk.ListWithSize.Builder<bilibili.community.service.dm.v1.SubtitleItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lan = _fieldValue as String
            2 -> lanDoc = _fieldValue as String
            3 -> subtitles = (subtitles ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.community.service.dm.v1.SubtitleItem> }
        }
    }

    return VideoSubtitle(lan, lanDoc, pbandk.ListWithSize.Builder.fixed(subtitles), unknownFields)
}
