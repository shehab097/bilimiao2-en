@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.pgc.gateway.player.v2

@pbandk.Export
public sealed class ClipType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.ClipType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ClipType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NT_UNKNOWN : ClipType(0, "NT_UNKNOWN")
    public object OP : ClipType(1, "CLIP_TYPE_OP")
    public object ED : ClipType(2, "CLIP_TYPE_ED")
    public object HE : ClipType(3, "CLIP_TYPE_HE")
    public object MULTI_VIEW : ClipType(4, "CLIP_TYPE_MULTI_VIEW")
    public object AD : ClipType(5, "CLIP_TYPE_AD")
    public class UNRECOGNIZED(value: Int) : ClipType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.ClipType> {
        public val values: List<bilibili.pgc.gateway.player.v2.ClipType> by lazy { listOf(NT_UNKNOWN, OP, ED, HE, MULTI_VIEW, AD) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.ClipType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.ClipType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ClipType with name: $name")
    }
}

@pbandk.Export
public sealed class CodeType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.CodeType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CodeType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NOCODE : CodeType(0, "NOCODE")
    public object CODE264 : CodeType(1, "CODE264")
    public object CODE265 : CodeType(2, "CODE265")
    public class UNRECOGNIZED(value: Int) : CodeType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.CodeType> {
        public val values: List<bilibili.pgc.gateway.player.v2.CodeType> by lazy { listOf(NOCODE, CODE264, CODE265) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.CodeType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.CodeType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CodeType with name: $name")
    }
}

@pbandk.Export
public sealed class DrmTechType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.DrmTechType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DrmTechType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NON : DrmTechType(0, "NON")
    public object FAIR_PLAY : DrmTechType(1, "FAIR_PLAY")
    public object WIDE_VINE : DrmTechType(2, "WIDE_VINE")
    public object BILI_DRM : DrmTechType(3, "BILI_DRM")
    public class UNRECOGNIZED(value: Int) : DrmTechType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.DrmTechType> {
        public val values: List<bilibili.pgc.gateway.player.v2.DrmTechType> by lazy { listOf(NON, FAIR_PLAY, WIDE_VINE, BILI_DRM) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.DrmTechType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.DrmTechType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DrmTechType with name: $name")
    }
}

@pbandk.Export
public sealed class EpPublicityVideoType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.EpPublicityVideoType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "EpPublicityVideoType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object PRE : EpPublicityVideoType(0, "PRE")
    public object INLINE : EpPublicityVideoType(1, "INLINE")
    public class UNRECOGNIZED(value: Int) : EpPublicityVideoType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.EpPublicityVideoType> {
        public val values: List<bilibili.pgc.gateway.player.v2.EpPublicityVideoType> by lazy { listOf(PRE, INLINE) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.EpPublicityVideoType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.EpPublicityVideoType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No EpPublicityVideoType with name: $name")
    }
}

@pbandk.Export
public sealed class InlineScene(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.InlineScene && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "InlineScene.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : InlineScene(0, "UNKNOWN")
    public object RELATED_EP : InlineScene(1, "RELATED_EP")
    public object HE : InlineScene(2, "HE")
    public object SKIP : InlineScene(3, "SKIP")
    public class UNRECOGNIZED(value: Int) : InlineScene(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.InlineScene> {
        public val values: List<bilibili.pgc.gateway.player.v2.InlineScene> by lazy { listOf(UNKNOWN, RELATED_EP, HE, SKIP) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.InlineScene = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.InlineScene = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No InlineScene with name: $name")
    }
}

@pbandk.Export
public sealed class InlineType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.InlineType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "InlineType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TYPE_UNKNOWN : InlineType(0, "TYPE_UNKNOWN")
    public object TYPE_WHOLE : InlineType(1, "TYPE_WHOLE")
    public object TYPE_HE_CLIP : InlineType(2, "TYPE_HE_CLIP")
    public object TYPE_PREVIEW : InlineType(3, "TYPE_PREVIEW")
    public class UNRECOGNIZED(value: Int) : InlineType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.InlineType> {
        public val values: List<bilibili.pgc.gateway.player.v2.InlineType> by lazy { listOf(TYPE_UNKNOWN, TYPE_WHOLE, TYPE_HE_CLIP, TYPE_PREVIEW) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.InlineType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.InlineType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No InlineType with name: $name")
    }
}

@pbandk.Export
public sealed class LimitActionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.LimitActionType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "LimitActionType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object LAT_UNKNOWN : LimitActionType(0, "LAT_UNKNOWN")
    public object SHOW_LIMIT_DIALOG : LimitActionType(1, "SHOW_LIMIT_DIALOG")
    public object SKIP_CURRENT_EP : LimitActionType(2, "SKIP_CURRENT_EP")
    public class UNRECOGNIZED(value: Int) : LimitActionType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.LimitActionType> {
        public val values: List<bilibili.pgc.gateway.player.v2.LimitActionType> by lazy { listOf(LAT_UNKNOWN, SHOW_LIMIT_DIALOG, SKIP_CURRENT_EP) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.LimitActionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.LimitActionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No LimitActionType with name: $name")
    }
}

@pbandk.Export
public sealed class PlayErr(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.PlayErr && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PlayErr.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NO_ERR : PlayErr(0, "NoErr")
    public object WITH_MULTI_DEVICE_LOGIN_ERR : PlayErr(1, "WithMultiDeviceLoginErr")
    public class UNRECOGNIZED(value: Int) : PlayErr(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.PlayErr> {
        public val values: List<bilibili.pgc.gateway.player.v2.PlayErr> by lazy { listOf(NO_ERR, WITH_MULTI_DEVICE_LOGIN_ERR) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.PlayErr = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.PlayErr = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PlayErr with name: $name")
    }
}

@pbandk.Export
public sealed class SecurityLevel(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.SecurityLevel && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SecurityLevel.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object LEVEL_UNKNOWN : SecurityLevel(0, "LEVEL_UNKNOWN")
    public object LEVEL_L1 : SecurityLevel(1, "LEVEL_L1")
    public object LEVEL_L2 : SecurityLevel(2, "LEVEL_L2")
    public object LEVEL_L3 : SecurityLevel(3, "LEVEL_L3")
    public class UNRECOGNIZED(value: Int) : SecurityLevel(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.SecurityLevel> {
        public val values: List<bilibili.pgc.gateway.player.v2.SecurityLevel> by lazy { listOf(LEVEL_UNKNOWN, LEVEL_L1, LEVEL_L2, LEVEL_L3) }
        override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.SecurityLevel = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.pgc.gateway.player.v2.SecurityLevel = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SecurityLevel with name: $name")
    }
}

@pbandk.Export
public data class Animation(
    val qnSvgaAnimationMap: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Animation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Animation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Animation> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Animation by lazy { bilibili.pgc.gateway.player.v2.Animation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Animation = bilibili.pgc.gateway.player.v2.Animation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Animation> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Animation",
            messageClass = bilibili.pgc.gateway.player.v2.Animation::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn_svga_animation_map",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "qnSvgaAnimationMap",
                        value = bilibili.pgc.gateway.player.v2.Animation::qnSvgaAnimationMap
                    )
                )
            }
        )
    }

    public data class QnSvgaAnimationMapEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry by lazy { bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry = bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry",
                messageClass = bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class AudioMaterialProto(
    val audioId: String = "",
    val title: String = "",
    val edition: String = "",
    val personId: Long = 0L,
    val personName: String = "",
    val personAvatar: String = "",
    val audio: List<bilibili.pgc.gateway.player.v2.DashItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.AudioMaterialProto = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.AudioMaterialProto> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.AudioMaterialProto> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.AudioMaterialProto by lazy { bilibili.pgc.gateway.player.v2.AudioMaterialProto() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.AudioMaterialProto = bilibili.pgc.gateway.player.v2.AudioMaterialProto.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.AudioMaterialProto> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.AudioMaterialProto",
            messageClass = bilibili.pgc.gateway.player.v2.AudioMaterialProto::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "audioId",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::audioId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edition",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "edition",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::edition
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "person_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "personId",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::personId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "person_name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "personName",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::personName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "person_avatar",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "personAvatar",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::personAvatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DashItem.Companion)),
                        jsonName = "audio",
                        value = bilibili.pgc.gateway.player.v2.AudioMaterialProto::audio
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BadgeInfo(
    val text: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val textColor: String = "",
    val bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null,
    val img: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.BadgeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.BadgeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.BadgeInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.BadgeInfo by lazy { bilibili.pgc.gateway.player.v2.BadgeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.BadgeInfo = bilibili.pgc.gateway.player.v2.BadgeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.BadgeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.BadgeInfo",
            messageClass = bilibili.pgc.gateway.player.v2.BadgeInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_gradient_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.GradientColor.Companion),
                        jsonName = "bgGradientColor",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::bgGradientColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.pgc.gateway.player.v2.BadgeInfo::img
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BottomDisplay(
    val title: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.BottomDisplay = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.BottomDisplay> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.BottomDisplay> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.BottomDisplay by lazy { bilibili.pgc.gateway.player.v2.BottomDisplay() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.BottomDisplay = bilibili.pgc.gateway.player.v2.BottomDisplay.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.BottomDisplay> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.BottomDisplay",
            messageClass = bilibili.pgc.gateway.player.v2.BottomDisplay::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.BottomDisplay::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.pgc.gateway.player.v2.BottomDisplay::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ButtonInfo(
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val link: String = "",
    val actionType: String = "",
    val badgeInfo: bilibili.pgc.gateway.player.v2.BadgeInfo? = null,
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val leftStrikethroughText: String = "",
    val simpleTextInfo: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val simpleBgColor: String = "",
    val simpleBgColorNight: String = "",
    val bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null,
    val orderReportParams: Map<String, String> = emptyMap(),
    val taskParam: bilibili.pgc.gateway.player.v2.TaskParam? = null,
    val pcLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ButtonInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ButtonInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ButtonInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ButtonInfo by lazy { bilibili.pgc.gateway.player.v2.ButtonInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ButtonInfo = bilibili.pgc.gateway.player.v2.ButtonInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ButtonInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ButtonInfo",
            messageClass = bilibili.pgc.gateway.player.v2.ButtonInfo::class,
            messageCompanion = this,
            fields = buildList(17) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "actionType",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::actionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_info",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.BadgeInfo.Companion),
                        jsonName = "badgeInfo",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::badgeInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_strikethrough_text",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "leftStrikethroughText",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::leftStrikethroughText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "simple_text_info",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "simpleTextInfo",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::simpleTextInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "simple_bg_color",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "simpleBgColor",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::simpleBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "simple_bg_color_night",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "simpleBgColorNight",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::simpleBgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_gradient_color",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.GradientColor.Companion),
                        jsonName = "bgGradientColor",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::bgGradientColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_report_params",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "orderReportParams",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::orderReportParams
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "task_param",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TaskParam.Companion),
                        jsonName = "taskParam",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::taskParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pc_link",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pcLink",
                        value = bilibili.pgc.gateway.player.v2.ButtonInfo::pcLink
                    )
                )
            }
        )
    }

    public data class OrderReportParamsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry by lazy { bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry = bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry",
                messageClass = bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class CastTips(
    val code: Int = 0,
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.CastTips = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CastTips> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.CastTips> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.CastTips by lazy { bilibili.pgc.gateway.player.v2.CastTips() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.CastTips = bilibili.pgc.gateway.player.v2.CastTips.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CastTips> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.CastTips",
            messageClass = bilibili.pgc.gateway.player.v2.CastTips::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "code",
                        value = bilibili.pgc.gateway.player.v2.CastTips::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.pgc.gateway.player.v2.CastTips::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClipInfo(
    val materialNo: Long = 0L,
    val start: Int = 0,
    val end: Int = 0,
    val clipType: bilibili.pgc.gateway.player.v2.ClipType = bilibili.pgc.gateway.player.v2.ClipType.fromValue(0),
    val toastText: String = "",
    val multiView: bilibili.pgc.gateway.player.v2.MultiView? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ClipInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ClipInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ClipInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ClipInfo by lazy { bilibili.pgc.gateway.player.v2.ClipInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ClipInfo = bilibili.pgc.gateway.player.v2.ClipInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ClipInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ClipInfo",
            messageClass = bilibili.pgc.gateway.player.v2.ClipInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_no",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "materialNo",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::materialNo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "start",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "end",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::end
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "clip_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.ClipType.Companion),
                        jsonName = "clipType",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::clipType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toastText",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::toastText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "multi_view",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.MultiView.Companion),
                        jsonName = "multiView",
                        value = bilibili.pgc.gateway.player.v2.ClipInfo::multiView
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ContinuePlayInfo(
    val continuePlayEpId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ContinuePlayInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ContinuePlayInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ContinuePlayInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ContinuePlayInfo by lazy { bilibili.pgc.gateway.player.v2.ContinuePlayInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ContinuePlayInfo = bilibili.pgc.gateway.player.v2.ContinuePlayInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ContinuePlayInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ContinuePlayInfo",
            messageClass = bilibili.pgc.gateway.player.v2.ContinuePlayInfo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "continue_play_ep_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "continuePlayEpId",
                        value = bilibili.pgc.gateway.player.v2.ContinuePlayInfo::continuePlayEpId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Coupon(
    val couponToken: String = "",
    val type: Long = 0L,
    val value: String = "",
    val useDesc: String = "",
    val title: String = "",
    val desc: String = "",
    val payButtonText: String = "",
    val payButtonTextLineThrough: String = "",
    val realAmount: String = "",
    val expireTime: com.google.protobuf.Timestamp? = null,
    val otype: Long = 0L,
    val amount: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Coupon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Coupon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Coupon> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Coupon by lazy { bilibili.pgc.gateway.player.v2.Coupon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Coupon = bilibili.pgc.gateway.player.v2.Coupon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Coupon> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Coupon",
            messageClass = bilibili.pgc.gateway.player.v2.Coupon::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coupon_token",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "couponToken",
                        value = bilibili.pgc.gateway.player.v2.Coupon::couponToken
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.Coupon::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "value",
                        value = bilibili.pgc.gateway.player.v2.Coupon::value
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "use_desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "useDesc",
                        value = bilibili.pgc.gateway.player.v2.Coupon::useDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.Coupon::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.pgc.gateway.player.v2.Coupon::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_button_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "payButtonText",
                        value = bilibili.pgc.gateway.player.v2.Coupon::payButtonText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_button_text_line_through",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "payButtonTextLineThrough",
                        value = bilibili.pgc.gateway.player.v2.Coupon::payButtonTextLineThrough
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "real_amount",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "realAmount",
                        value = bilibili.pgc.gateway.player.v2.Coupon::realAmount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expire_time",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Timestamp.Companion),
                        jsonName = "expireTime",
                        value = bilibili.pgc.gateway.player.v2.Coupon::expireTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "otype",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "otype",
                        value = bilibili.pgc.gateway.player.v2.Coupon::otype
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "amount",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "amount",
                        value = bilibili.pgc.gateway.player.v2.Coupon::amount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CouponInfo(
    val toast: bilibili.pgc.gateway.player.v2.CouponToast? = null,
    val popWin: bilibili.pgc.gateway.player.v2.PopWin? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.CouponInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.CouponInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.CouponInfo by lazy { bilibili.pgc.gateway.player.v2.CouponInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.CouponInfo = bilibili.pgc.gateway.player.v2.CouponInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.CouponInfo",
            messageClass = bilibili.pgc.gateway.player.v2.CouponInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.CouponToast.Companion),
                        jsonName = "toast",
                        value = bilibili.pgc.gateway.player.v2.CouponInfo::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_win",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PopWin.Companion),
                        jsonName = "popWin",
                        value = bilibili.pgc.gateway.player.v2.CouponInfo::popWin
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CouponTextInfo(
    val positivePreview: String = "",
    val section: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.CouponTextInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponTextInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.CouponTextInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.CouponTextInfo by lazy { bilibili.pgc.gateway.player.v2.CouponTextInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.CouponTextInfo = bilibili.pgc.gateway.player.v2.CouponTextInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponTextInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.CouponTextInfo",
            messageClass = bilibili.pgc.gateway.player.v2.CouponTextInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "positive_preview",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "positivePreview",
                        value = bilibili.pgc.gateway.player.v2.CouponTextInfo::positivePreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "section",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "section",
                        value = bilibili.pgc.gateway.player.v2.CouponTextInfo::section
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CouponToast(
    val textInfo: bilibili.pgc.gateway.player.v2.CouponTextInfo? = null,
    val button: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.CouponToast = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponToast> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.CouponToast> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.CouponToast by lazy { bilibili.pgc.gateway.player.v2.CouponToast() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.CouponToast = bilibili.pgc.gateway.player.v2.CouponToast.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.CouponToast> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.CouponToast",
            messageClass = bilibili.pgc.gateway.player.v2.CouponToast::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.CouponTextInfo.Companion),
                        jsonName = "textInfo",
                        value = bilibili.pgc.gateway.player.v2.CouponToast::textInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.CouponToast::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DashItem(
    val id: Int = 0,
    val baseUrl: String = "",
    val backupUrl: List<String> = emptyList(),
    val bandwidth: Int = 0,
    val codecid: Int = 0,
    val md5: String = "",
    val size: Long = 0L,
    val frameRate: String = "",
    val widevinePssh: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.DashItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DashItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.DashItem> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.DashItem by lazy { bilibili.pgc.gateway.player.v2.DashItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.DashItem = bilibili.pgc.gateway.player.v2.DashItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DashItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.DashItem",
            messageClass = bilibili.pgc.gateway.player.v2.DashItem::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "id",
                        value = bilibili.pgc.gateway.player.v2.DashItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseUrl",
                        value = bilibili.pgc.gateway.player.v2.DashItem::baseUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.pgc.gateway.player.v2.DashItem::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bandwidth",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "bandwidth",
                        value = bilibili.pgc.gateway.player.v2.DashItem::bandwidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "codecid",
                        value = bilibili.pgc.gateway.player.v2.DashItem::codecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.pgc.gateway.player.v2.DashItem::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.pgc.gateway.player.v2.DashItem::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "frame_rate",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "frameRate",
                        value = bilibili.pgc.gateway.player.v2.DashItem::frameRate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "widevine_pssh",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "widevinePssh",
                        value = bilibili.pgc.gateway.player.v2.DashItem::widevinePssh
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DashVideo(
    val baseUrl: String = "",
    val backupUrl: List<String> = emptyList(),
    val bandwidth: Int = 0,
    val codecid: Int = 0,
    val md5: String = "",
    val size: Long = 0L,
    val audioId: Int = 0,
    val noRexcode: Boolean = false,
    val frameRate: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val widevinePssh: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.DashVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DashVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.DashVideo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.DashVideo by lazy { bilibili.pgc.gateway.player.v2.DashVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.DashVideo = bilibili.pgc.gateway.player.v2.DashVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DashVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.DashVideo",
            messageClass = bilibili.pgc.gateway.player.v2.DashVideo::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseUrl",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::baseUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bandwidth",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "bandwidth",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::bandwidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "codecid",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::codecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "audioId",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::audioId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_rexcode",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noRexcode",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::noRexcode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "frame_rate",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "frameRate",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::frameRate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "widevine_pssh",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "widevinePssh",
                        value = bilibili.pgc.gateway.player.v2.DashVideo::widevinePssh
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DataControl(
    val needWatchProgress: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.DataControl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DataControl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.DataControl> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.DataControl by lazy { bilibili.pgc.gateway.player.v2.DataControl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.DataControl = bilibili.pgc.gateway.player.v2.DataControl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DataControl> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.DataControl",
            messageClass = bilibili.pgc.gateway.player.v2.DataControl::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_watch_progress",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needWatchProgress",
                        value = bilibili.pgc.gateway.player.v2.DataControl::needWatchProgress
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dialog(
    val code: Long = 0L,
    val msg: String = "",
    val type: String = "",
    val styleType: String = "",
    val config: bilibili.pgc.gateway.player.v2.DialogConfig? = null,
    val title: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val subtitle: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val image: bilibili.pgc.gateway.player.v2.ImageInfo? = null,
    val button: List<bilibili.pgc.gateway.player.v2.ButtonInfo> = emptyList(),
    val bottomDesc: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val countDownSec: Int = 0,
    val rightBottomDesc: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val bottomDisplay: List<bilibili.pgc.gateway.player.v2.BottomDisplay> = emptyList(),
    val playList: List<bilibili.pgc.gateway.player.v2.PlayList> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Dialog = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Dialog> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Dialog> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Dialog by lazy { bilibili.pgc.gateway.player.v2.Dialog() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Dialog = bilibili.pgc.gateway.player.v2.Dialog.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Dialog> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Dialog",
            messageClass = bilibili.pgc.gateway.player.v2.Dialog::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "code",
                        value = bilibili.pgc.gateway.player.v2.Dialog::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msg",
                        value = bilibili.pgc.gateway.player.v2.Dialog::msg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.Dialog::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "styleType",
                        value = bilibili.pgc.gateway.player.v2.Dialog::styleType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DialogConfig.Companion),
                        jsonName = "config",
                        value = bilibili.pgc.gateway.player.v2.Dialog::config
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.Dialog::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "subtitle",
                        value = bilibili.pgc.gateway.player.v2.Dialog::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ImageInfo.Companion),
                        jsonName = "image",
                        value = bilibili.pgc.gateway.player.v2.Dialog::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ButtonInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion)),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.Dialog::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "bottomDesc",
                        value = bilibili.pgc.gateway.player.v2.Dialog::bottomDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.Dialog::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count_down_sec",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "countDownSec",
                        value = bilibili.pgc.gateway.player.v2.Dialog::countDownSec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_bottom_desc",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "rightBottomDesc",
                        value = bilibili.pgc.gateway.player.v2.Dialog::rightBottomDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_display",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.BottomDisplay>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.BottomDisplay.Companion)),
                        jsonName = "bottomDisplay",
                        value = bilibili.pgc.gateway.player.v2.Dialog::bottomDisplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_list",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.PlayList>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayList.Companion)),
                        jsonName = "playList",
                        value = bilibili.pgc.gateway.player.v2.Dialog::playList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DialogConfig(
    val isShowCover: Boolean = false,
    val isOrientationEnable: Boolean = false,
    val isNestedScrollEnable: Boolean = false,
    val isForceHalfscreenEnable: Boolean = false,
    val isBackgroundTranslucentEnable: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.DialogConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DialogConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.DialogConfig> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.DialogConfig by lazy { bilibili.pgc.gateway.player.v2.DialogConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.DialogConfig = bilibili.pgc.gateway.player.v2.DialogConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DialogConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.DialogConfig",
            messageClass = bilibili.pgc.gateway.player.v2.DialogConfig::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_show_cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isShowCover",
                        value = bilibili.pgc.gateway.player.v2.DialogConfig::isShowCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_orientation_enable",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isOrientationEnable",
                        value = bilibili.pgc.gateway.player.v2.DialogConfig::isOrientationEnable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_nested_scroll_enable",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isNestedScrollEnable",
                        value = bilibili.pgc.gateway.player.v2.DialogConfig::isNestedScrollEnable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_force_halfscreen_enable",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isForceHalfscreenEnable",
                        value = bilibili.pgc.gateway.player.v2.DialogConfig::isForceHalfscreenEnable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_background_translucent_enable",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isBackgroundTranslucentEnable",
                        value = bilibili.pgc.gateway.player.v2.DialogConfig::isBackgroundTranslucentEnable
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dimension(
    val width: Int = 0,
    val height: Int = 0,
    val rotate: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Dimension = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Dimension> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Dimension> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Dimension by lazy { bilibili.pgc.gateway.player.v2.Dimension() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Dimension = bilibili.pgc.gateway.player.v2.Dimension.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Dimension> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Dimension",
            messageClass = bilibili.pgc.gateway.player.v2.Dimension::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.pgc.gateway.player.v2.Dimension::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.pgc.gateway.player.v2.Dimension::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rotate",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rotate",
                        value = bilibili.pgc.gateway.player.v2.Dimension::rotate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DolbyItem(
    val type: bilibili.pgc.gateway.player.v2.DolbyItem.Type = bilibili.pgc.gateway.player.v2.DolbyItem.Type.fromValue(0),
    val audio: bilibili.pgc.gateway.player.v2.DashItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.DolbyItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DolbyItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.DolbyItem> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.DolbyItem by lazy { bilibili.pgc.gateway.player.v2.DolbyItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.DolbyItem = bilibili.pgc.gateway.player.v2.DolbyItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.DolbyItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.DolbyItem",
            messageClass = bilibili.pgc.gateway.player.v2.DolbyItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.DolbyItem.Type.Companion),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.DolbyItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DashItem.Companion),
                        jsonName = "audio",
                        value = bilibili.pgc.gateway.player.v2.DolbyItem::audio
                    )
                )
            }
        )
    }

    public sealed class Type(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.DolbyItem.Type && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "DolbyItem.Type.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object NONE : Type(0, "NONE")
        public object COMMON : Type(1, "COMMON")
        public object ATMOS : Type(2, "ATMOS")
        public class UNRECOGNIZED(value: Int) : Type(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.DolbyItem.Type> {
            public val values: List<bilibili.pgc.gateway.player.v2.DolbyItem.Type> by lazy { listOf(NONE, COMMON, ATMOS) }
            override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.DolbyItem.Type = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.pgc.gateway.player.v2.DolbyItem.Type = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Type with name: $name")
        }
    }
}

@pbandk.Export
public data class EndPage(
    val dialog: bilibili.pgc.gateway.player.v2.Dialog? = null,
    val hide: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EndPage = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EndPage> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EndPage> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EndPage by lazy { bilibili.pgc.gateway.player.v2.EndPage() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EndPage = bilibili.pgc.gateway.player.v2.EndPage.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EndPage> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EndPage",
            messageClass = bilibili.pgc.gateway.player.v2.EndPage::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dialog",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Dialog.Companion),
                        jsonName = "dialog",
                        value = bilibili.pgc.gateway.player.v2.EndPage::dialog
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hide",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hide",
                        value = bilibili.pgc.gateway.player.v2.EndPage::hide
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpInlineVideo(
    val materialNo: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EpInlineVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpInlineVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EpInlineVideo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EpInlineVideo by lazy { bilibili.pgc.gateway.player.v2.EpInlineVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EpInlineVideo = bilibili.pgc.gateway.player.v2.EpInlineVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpInlineVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EpInlineVideo",
            messageClass = bilibili.pgc.gateway.player.v2.EpInlineVideo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_no",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "materialNo",
                        value = bilibili.pgc.gateway.player.v2.EpInlineVideo::materialNo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.pgc.gateway.player.v2.EpInlineVideo::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.EpInlineVideo::cid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpisodeAdvertisementInfo(
    val aid: Long = 0L,
    val title: String = "",
    val link: String = "",
    val followVideoBntFlag: Int = 0,
    val nextVideoTitle: String = "",
    val nextVideoLink: String = "",
    val cid: Long = 0L,
    val seasonId: Int = 0,
    val follow: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo by lazy { bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo",
            messageClass = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_video_bnt_flag",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "followVideoBntFlag",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::followVideoBntFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_video_title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nextVideoTitle",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::nextVideoTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_video_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nextVideoLink",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::nextVideoLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonId",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "follow",
                        value = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo::follow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpisodeInfo(
    val epId: Int = 0,
    val cid: Long = 0L,
    val aid: Long = 0L,
    val epStatus: Long = 0L,
    val seasonInfo: bilibili.pgc.gateway.player.v2.SeasonInfo? = null,
    val cover: String = "",
    val title: String = "",
    val interaction: bilibili.pgc.gateway.player.v2.Interaction? = null,
    val longTitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EpisodeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpisodeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EpisodeInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EpisodeInfo by lazy { bilibili.pgc.gateway.player.v2.EpisodeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EpisodeInfo = bilibili.pgc.gateway.player.v2.EpisodeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpisodeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EpisodeInfo",
            messageClass = bilibili.pgc.gateway.player.v2.EpisodeInfo::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "epId",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epStatus",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::epStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_info",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.SeasonInfo.Companion),
                        jsonName = "seasonInfo",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::seasonInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interaction",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Interaction.Companion),
                        jsonName = "interaction",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::interaction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "long_title",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "longTitle",
                        value = bilibili.pgc.gateway.player.v2.EpisodeInfo::longTitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpPreVideo(
    val aid: Long = 0L,
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EpPreVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpPreVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EpPreVideo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EpPreVideo by lazy { bilibili.pgc.gateway.player.v2.EpPreVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EpPreVideo = bilibili.pgc.gateway.player.v2.EpPreVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpPreVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EpPreVideo",
            messageClass = bilibili.pgc.gateway.player.v2.EpPreVideo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.pgc.gateway.player.v2.EpPreVideo::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.EpPreVideo::cid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EpPublicityVideo(
    val type: bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type = bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type.fromValue(0),
    val data: Data<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Data<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class EpPreVideo(epPreVideo: bilibili.pgc.gateway.player.v2.EpPreVideo) : Data<bilibili.pgc.gateway.player.v2.EpPreVideo>(epPreVideo)
        public class EpInlineVideo(epInlineVideo: bilibili.pgc.gateway.player.v2.EpInlineVideo) : Data<bilibili.pgc.gateway.player.v2.EpInlineVideo>(epInlineVideo)
    }

    val epPreVideo: bilibili.pgc.gateway.player.v2.EpPreVideo?
        get() = (data as? Data.EpPreVideo)?.value
    val epInlineVideo: bilibili.pgc.gateway.player.v2.EpInlineVideo?
        get() = (data as? Data.EpInlineVideo)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.EpPublicityVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpPublicityVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.EpPublicityVideo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.EpPublicityVideo by lazy { bilibili.pgc.gateway.player.v2.EpPublicityVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.EpPublicityVideo = bilibili.pgc.gateway.player.v2.EpPublicityVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.EpPublicityVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.EpPublicityVideo",
            messageClass = bilibili.pgc.gateway.player.v2.EpPublicityVideo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type.Companion),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.EpPublicityVideo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_pre_video",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.EpPreVideo.Companion),
                        oneofMember = true,
                        jsonName = "epPreVideo",
                        value = bilibili.pgc.gateway.player.v2.EpPublicityVideo::epPreVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_inline_video",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.EpInlineVideo.Companion),
                        oneofMember = true,
                        jsonName = "epInlineVideo",
                        value = bilibili.pgc.gateway.player.v2.EpPublicityVideo::epInlineVideo
                    )
                )
            }
        )
    }

    public sealed class Type(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "EpPublicityVideo.Type.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object DATA_NOT_SET : Type(0, "DATA_NOT_SET")
        public object EP_PRE_VIDEO : Type(2, "EP_PRE_VIDEO")
        public object EP_INLINE : Type(3, "EP_INLINE")
        public class UNRECOGNIZED(value: Int) : Type(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type> {
            public val values: List<bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type> by lazy { listOf(DATA_NOT_SET, EP_PRE_VIDEO, EP_INLINE) }
            override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Type with name: $name")
        }
    }
}

@pbandk.Export
public data class Event(
    val shake: bilibili.pgc.gateway.player.v2.Shake? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Event = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Event> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Event> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Event by lazy { bilibili.pgc.gateway.player.v2.Event() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Event = bilibili.pgc.gateway.player.v2.Event.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Event> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Event",
            messageClass = bilibili.pgc.gateway.player.v2.Event::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shake",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Shake.Companion),
                        jsonName = "shake",
                        value = bilibili.pgc.gateway.player.v2.Event::shake
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FreyaConfig(
    val desc: String = "",
    val type: Int = 0,
    val issuedCnt: Int = 0,
    val isAlwaysShow: Boolean = false,
    val screenNumber: Int = 0,
    val fullScreenNumber: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.FreyaConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.FreyaConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.FreyaConfig> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.FreyaConfig by lazy { bilibili.pgc.gateway.player.v2.FreyaConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.FreyaConfig = bilibili.pgc.gateway.player.v2.FreyaConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.FreyaConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.FreyaConfig",
            messageClass = bilibili.pgc.gateway.player.v2.FreyaConfig::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "issued_cnt",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "issuedCnt",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::issuedCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_always_show",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAlwaysShow",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::isAlwaysShow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_number",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "screenNumber",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::screenNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_screen_number",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fullScreenNumber",
                        value = bilibili.pgc.gateway.player.v2.FreyaConfig::fullScreenNumber
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GradientColor(
    val startColor: String = "",
    val endColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.GradientColor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.GradientColor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.GradientColor> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.GradientColor by lazy { bilibili.pgc.gateway.player.v2.GradientColor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.GradientColor = bilibili.pgc.gateway.player.v2.GradientColor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.GradientColor> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.GradientColor",
            messageClass = bilibili.pgc.gateway.player.v2.GradientColor::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_color",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "startColor",
                        value = bilibili.pgc.gateway.player.v2.GradientColor::startColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "endColor",
                        value = bilibili.pgc.gateway.player.v2.GradientColor::endColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HighDefinitionTrialInfo(
    val trialAble: Boolean = false,
    val remainingTimes: Int = 0,
    val start: Int = 0,
    val timeLength: Int = 0,
    val startToast: bilibili.pgc.gateway.player.v2.Toast? = null,
    val endToast: bilibili.pgc.gateway.player.v2.Toast? = null,
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val qualityOpenTipBtn: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    val noLongerTrialBtn: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo by lazy { bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo",
            messageClass = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trial_able",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "trialAble",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::trialAble
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "remaining_times",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "remainingTimes",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::remainingTimes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "start",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_length",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "timeLength",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::timeLength
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_toast",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                        jsonName = "startToast",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::startToast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_toast",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                        jsonName = "endToast",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::endToast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality_open_tip_btn",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "qualityOpenTipBtn",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::qualityOpenTipBtn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_longer_trial_btn",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "noLongerTrialBtn",
                        value = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo::noLongerTrialBtn
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HistoryNode(
    val nodeId: Long = 0L,
    val title: String = "",
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.HistoryNode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.HistoryNode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.HistoryNode> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.HistoryNode by lazy { bilibili.pgc.gateway.player.v2.HistoryNode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.HistoryNode = bilibili.pgc.gateway.player.v2.HistoryNode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.HistoryNode> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.HistoryNode",
            messageClass = bilibili.pgc.gateway.player.v2.HistoryNode::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "node_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nodeId",
                        value = bilibili.pgc.gateway.player.v2.HistoryNode::nodeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.HistoryNode::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.HistoryNode::cid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ImageInfo(
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ImageInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ImageInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ImageInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ImageInfo by lazy { bilibili.pgc.gateway.player.v2.ImageInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ImageInfo = bilibili.pgc.gateway.player.v2.ImageInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ImageInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ImageInfo",
            messageClass = bilibili.pgc.gateway.player.v2.ImageInfo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.pgc.gateway.player.v2.ImageInfo::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Interaction(
    val historyNode: bilibili.pgc.gateway.player.v2.HistoryNode? = null,
    val graphVersion: Long = 0L,
    val msg: String = "",
    val isInteraction: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Interaction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Interaction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Interaction> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Interaction by lazy { bilibili.pgc.gateway.player.v2.Interaction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Interaction = bilibili.pgc.gateway.player.v2.Interaction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Interaction> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Interaction",
            messageClass = bilibili.pgc.gateway.player.v2.Interaction::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_node",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.HistoryNode.Companion),
                        jsonName = "historyNode",
                        value = bilibili.pgc.gateway.player.v2.Interaction::historyNode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "graph_version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "graphVersion",
                        value = bilibili.pgc.gateway.player.v2.Interaction::graphVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msg",
                        value = bilibili.pgc.gateway.player.v2.Interaction::msg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_interaction",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isInteraction",
                        value = bilibili.pgc.gateway.player.v2.Interaction::isInteraction
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MultiView(
    val buttonMaterial: String = "",
    val epId: Long = 0L,
    val cid: Long = 0L,
    val avid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.MultiView = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.MultiView> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.MultiView> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.MultiView by lazy { bilibili.pgc.gateway.player.v2.MultiView() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.MultiView = bilibili.pgc.gateway.player.v2.MultiView.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.MultiView> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.MultiView",
            messageClass = bilibili.pgc.gateway.player.v2.MultiView::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_material",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonMaterial",
                        value = bilibili.pgc.gateway.player.v2.MultiView::buttonMaterial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epId",
                        value = bilibili.pgc.gateway.player.v2.MultiView::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.MultiView::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "avid",
                        value = bilibili.pgc.gateway.player.v2.MultiView::avid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PayTip(
    val title: String = "",
    val url: String = "",
    val icon: String = "",
    val type: Int = 0,
    val showType: Int = 0,
    val img: String = "",
    val bgDayColor: String = "",
    val bgNightColor: String = "",
    val bgLineColor: String = "",
    val bgNightLineColor: String = "",
    val textColor: String = "",
    val textNightColor: String = "",
    val viewStartTime: Long = 0L,
    val button: List<bilibili.pgc.gateway.player.v2.ButtonInfo> = emptyList(),
    val urlOpenType: Int = 0,
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val angleStyle: Int = 0,
    val reportType: Int = 0,
    val orderReportParams: Map<String, String> = emptyMap(),
    val giantScreenImg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PayTip = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PayTip> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PayTip> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PayTip by lazy { bilibili.pgc.gateway.player.v2.PayTip() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PayTip = bilibili.pgc.gateway.player.v2.PayTip.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PayTip> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PayTip",
            messageClass = bilibili.pgc.gateway.player.v2.PayTip::class,
            messageCompanion = this,
            fields = buildList(20) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.PayTip::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.pgc.gateway.player.v2.PayTip::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.pgc.gateway.player.v2.PayTip::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.pgc.gateway.player.v2.PayTip::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showType",
                        value = bilibili.pgc.gateway.player.v2.PayTip::showType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.pgc.gateway.player.v2.PayTip::img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_day_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgDayColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::bgDayColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_night_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgNightColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::bgNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_line_color",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgLineColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::bgLineColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_night_line_color",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgNightLineColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::bgNightLineColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_night_color",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textNightColor",
                        value = bilibili.pgc.gateway.player.v2.PayTip::textNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view_start_time",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "viewStartTime",
                        value = bilibili.pgc.gateway.player.v2.PayTip::viewStartTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ButtonInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion)),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.PayTip::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url_open_type",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "urlOpenType",
                        value = bilibili.pgc.gateway.player.v2.PayTip::urlOpenType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.PayTip::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "angle_style",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "angleStyle",
                        value = bilibili.pgc.gateway.player.v2.PayTip::angleStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report_type",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reportType",
                        value = bilibili.pgc.gateway.player.v2.PayTip::reportType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_report_params",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "orderReportParams",
                        value = bilibili.pgc.gateway.player.v2.PayTip::orderReportParams
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "giant_screen_img",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "giantScreenImg",
                        value = bilibili.pgc.gateway.player.v2.PayTip::giantScreenImg
                    )
                )
            }
        )
    }

    public data class OrderReportParamsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry by lazy { bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry = bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry",
                messageClass = bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class PlayAbilityConf(
    val backgroundPlayDisable: Boolean = false,
    val flipDisable: Boolean = false,
    val castDisable: Boolean = false,
    val feedbackDisable: Boolean = false,
    val subtitleDisable: Boolean = false,
    val playbackRateDisable: Boolean = false,
    val timeUpDisable: Boolean = false,
    val playbackModeDisable: Boolean = false,
    val scaleModeDisable: Boolean = false,
    val likeDisable: Boolean = false,
    val dislikeDisable: Boolean = false,
    val coinDisable: Boolean = false,
    val elecDisable: Boolean = false,
    val shareDisable: Boolean = false,
    val screenShotDisable: Boolean = false,
    val lockScreenDisable: Boolean = false,
    val recommendDisable: Boolean = false,
    val playbackSpeedDisable: Boolean = false,
    val definitionDisable: Boolean = false,
    val selectionsDisable: Boolean = false,
    val nextDisable: Boolean = false,
    val editDmDisable: Boolean = false,
    val smallWindowDisable: Boolean = false,
    val shakeDisable: Boolean = false,
    val outerDmDisable: Boolean = false,
    val innerDmDisable: Boolean = false,
    val freyaEnterDisable: Boolean = false,
    val dolbyDisable: Boolean = false,
    val freyaFullDisable: Boolean = false,
    val skipOpedSwitchDisable: Boolean = false,
    val recordScreenDisable: Boolean = false,
    val colorOptimizeDisable: Boolean = false,
    val dubbingDisable: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayAbilityConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayAbilityConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayAbilityConf> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayAbilityConf by lazy { bilibili.pgc.gateway.player.v2.PlayAbilityConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayAbilityConf = bilibili.pgc.gateway.player.v2.PlayAbilityConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayAbilityConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayAbilityConf",
            messageClass = bilibili.pgc.gateway.player.v2.PlayAbilityConf::class,
            messageCompanion = this,
            fields = buildList(33) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_play_disable",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "backgroundPlayDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::backgroundPlayDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flip_disable",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "flipDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::flipDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cast_disable",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "castDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::castDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedback_disable",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "feedbackDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::feedbackDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_disable",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "subtitleDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::subtitleDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_rate_disable",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playbackRateDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::playbackRateDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_up_disable",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "timeUpDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::timeUpDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_mode_disable",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playbackModeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::playbackModeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scale_mode_disable",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "scaleModeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::scaleModeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_disable",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "likeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::likeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_disable",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dislikeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::dislikeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin_disable",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "coinDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::coinDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_disable",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "elecDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::elecDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_disable",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "shareDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::shareDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_shot_disable",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "screenShotDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::screenShotDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lock_screen_disable",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "lockScreenDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::lockScreenDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recommend_disable",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "recommendDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::recommendDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_speed_disable",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playbackSpeedDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::playbackSpeedDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "definition_disable",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "definitionDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::definitionDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selections_disable",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "selectionsDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::selectionsDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_disable",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "nextDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::nextDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edit_dm_disable",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "editDmDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::editDmDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_window_disable",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "smallWindowDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::smallWindowDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shake_disable",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "shakeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::shakeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "outer_dm_disable",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "outerDmDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::outerDmDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inner_dm_disable",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "innerDmDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::innerDmDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "freya_enter_disable",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "freyaEnterDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::freyaEnterDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dolby_disable",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dolbyDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::dolbyDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "freya_full_disable",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "freyaFullDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::freyaFullDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "skip_oped_switch_disable",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "skipOpedSwitchDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::skipOpedSwitchDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "record_screen_disable",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "recordScreenDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::recordScreenDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_optimize_disable",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "colorOptimizeDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::colorOptimizeDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dubbing_disable",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "dubbingDisable",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityConf::dubbingDisable
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayAbilityExtConf(
    val allowCloseSubtitle: Boolean = false,
    val freyaConfig: bilibili.pgc.gateway.player.v2.FreyaConfig? = null,
    val castTips: bilibili.pgc.gateway.player.v2.CastTips? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayAbilityExtConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayAbilityExtConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayAbilityExtConf> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayAbilityExtConf by lazy { bilibili.pgc.gateway.player.v2.PlayAbilityExtConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayAbilityExtConf = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayAbilityExtConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayAbilityExtConf",
            messageClass = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow_close_subtitle",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "allowCloseSubtitle",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf::allowCloseSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "freya_config",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.FreyaConfig.Companion),
                        jsonName = "freyaConfig",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf::freyaConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cast_tips",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.CastTips.Companion),
                        jsonName = "castTips",
                        value = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf::castTips
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayDubbingInfo(
    val backgroundAudio: bilibili.pgc.gateway.player.v2.AudioMaterialProto? = null,
    val roleAudioList: List<bilibili.pgc.gateway.player.v2.RoleAudioProto> = emptyList(),
    val guideText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayDubbingInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayDubbingInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayDubbingInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayDubbingInfo by lazy { bilibili.pgc.gateway.player.v2.PlayDubbingInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayDubbingInfo = bilibili.pgc.gateway.player.v2.PlayDubbingInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayDubbingInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayDubbingInfo",
            messageClass = bilibili.pgc.gateway.player.v2.PlayDubbingInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_audio",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.AudioMaterialProto.Companion),
                        jsonName = "backgroundAudio",
                        value = bilibili.pgc.gateway.player.v2.PlayDubbingInfo::backgroundAudio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role_audio_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.RoleAudioProto>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.RoleAudioProto.Companion)),
                        jsonName = "roleAudioList",
                        value = bilibili.pgc.gateway.player.v2.PlayDubbingInfo::roleAudioList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guide_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "guideText",
                        value = bilibili.pgc.gateway.player.v2.PlayDubbingInfo::guideText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayExtInfo(
    val playDubbingInfo: bilibili.pgc.gateway.player.v2.PlayDubbingInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayExtInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayExtInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayExtInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayExtInfo by lazy { bilibili.pgc.gateway.player.v2.PlayExtInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayExtInfo = bilibili.pgc.gateway.player.v2.PlayExtInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayExtInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayExtInfo",
            messageClass = bilibili.pgc.gateway.player.v2.PlayExtInfo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_dubbing_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayDubbingInfo.Companion),
                        jsonName = "playDubbingInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayExtInfo::playDubbingInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayList(
    val seasonId: Int = 0,
    val title: String = "",
    val cover: String = "",
    val link: String = "",
    val badgeInfo: bilibili.pgc.gateway.player.v2.BadgeInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayList> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayList by lazy { bilibili.pgc.gateway.player.v2.PlayList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayList = bilibili.pgc.gateway.player.v2.PlayList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayList> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayList",
            messageClass = bilibili.pgc.gateway.player.v2.PlayList::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonId",
                        value = bilibili.pgc.gateway.player.v2.PlayList::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.PlayList::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.pgc.gateway.player.v2.PlayList::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.pgc.gateway.player.v2.PlayList::link
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_info",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.BadgeInfo.Companion),
                        jsonName = "badgeInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayList::badgeInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayViewBusinessInfo(
    val isPreview: Boolean = false,
    val bp: Boolean = false,
    val marlinToken: String = "",
    val playbackSpeedColor: String = "",
    val continuePlayInfo: bilibili.pgc.gateway.player.v2.ContinuePlayInfo? = null,
    val clipInfo: List<bilibili.pgc.gateway.player.v2.ClipInfo> = emptyList(),
    val inlineType: bilibili.pgc.gateway.player.v2.InlineType = bilibili.pgc.gateway.player.v2.InlineType.fromValue(0),
    val epWholeDuration: Int = 0,
    val dimension: bilibili.pgc.gateway.player.v2.Dimension? = null,
    val qualityExtMap: Map<Int, bilibili.pgc.gateway.player.v2.QualityExtInfo?> = emptyMap(),
    val expMap: Map<String, Int> = emptyMap(),
    val drmTechType: bilibili.pgc.gateway.player.v2.DrmTechType = bilibili.pgc.gateway.player.v2.DrmTechType.fromValue(0),
    val limitActionType: Int = 0,
    val isDrm: Boolean = false,
    val recordInfo: bilibili.pgc.gateway.player.v2.RecordInfo? = null,
    val vipStatus: Int = 0,
    val isLivePre: Boolean = false,
    val episodeInfo: bilibili.pgc.gateway.player.v2.EpisodeInfo? = null,
    val episodeAdvertisementInfo: bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo? = null,
    val userStatus: bilibili.pgc.gateway.player.v2.UserStatus? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo by lazy { bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo",
            messageClass = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::class,
            messageCompanion = this,
            fields = buildList(20) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPreview",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bp",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "bp",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::bp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "marlin_token",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "marlinToken",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::marlinToken
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_speed_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playbackSpeedColor",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::playbackSpeedColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "continue_play_info",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ContinuePlayInfo.Companion),
                        jsonName = "continuePlayInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::continuePlayInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "clip_info",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ClipInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ClipInfo.Companion)),
                        jsonName = "clipInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::clipInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.InlineType.Companion),
                        jsonName = "inlineType",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::inlineType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_whole_duration",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "epWholeDuration",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::epWholeDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality_ext_map",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Map<Int, bilibili.pgc.gateway.player.v2.QualityExtInfo?>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.QualityExtInfo.Companion)),
                        jsonName = "qualityExtMap",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::qualityExtMap
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_map",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Map<String, Int>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int32()),
                        jsonName = "expMap",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::expMap
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "drm_tech_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.DrmTechType.Companion),
                        jsonName = "drmTechType",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::drmTechType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit_action_type",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "limitActionType",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::limitActionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_drm",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isDrm",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::isDrm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "record_info",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.RecordInfo.Companion),
                        jsonName = "recordInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::recordInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipStatus",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::vipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_live_pre",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLivePre",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::isLivePre
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episode_info",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.EpisodeInfo.Companion),
                        jsonName = "episodeInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::episodeInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episode_advertisement_info",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo.Companion),
                        jsonName = "episodeAdvertisementInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::episodeAdvertisementInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_status",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.UserStatus.Companion),
                        jsonName = "userStatus",
                        value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo::userStatus
                    )
                )
            }
        )
    }

    public data class QualityExtMapEntry(
        override val key: Int = 0,
        override val value: bilibili.pgc.gateway.player.v2.QualityExtInfo? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, bilibili.pgc.gateway.player.v2.QualityExtInfo?> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry by lazy { bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry",
                messageClass = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.QualityExtInfo.Companion),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class ExpMapEntry(
        override val key: String = "",
        override val value: Int = 0,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Int> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry by lazy { bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry",
                messageClass = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class PlayViewReply(
    val videoInfo: bilibili.pgc.gateway.player.v2.VideoInfo? = null,
    val playConf: bilibili.pgc.gateway.player.v2.PlayAbilityConf? = null,
    val business: bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo? = null,
    val event: bilibili.pgc.gateway.player.v2.Event? = null,
    val viewInfo: bilibili.pgc.gateway.player.v2.ViewInfo? = null,
    val playExtConf: bilibili.pgc.gateway.player.v2.PlayAbilityExtConf? = null,
    val playExtInfo: bilibili.pgc.gateway.player.v2.PlayExtInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayViewReply> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayViewReply by lazy { bilibili.pgc.gateway.player.v2.PlayViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayViewReply = bilibili.pgc.gateway.player.v2.PlayViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayViewReply",
            messageClass = bilibili.pgc.gateway.player.v2.PlayViewReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.VideoInfo.Companion),
                        jsonName = "videoInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::videoInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_conf",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayAbilityConf.Companion),
                        jsonName = "playConf",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::playConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.Companion),
                        jsonName = "business",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Event.Companion),
                        jsonName = "event",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view_info",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ViewInfo.Companion),
                        jsonName = "viewInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::viewInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_ext_conf",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayAbilityExtConf.Companion),
                        jsonName = "playExtConf",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::playExtConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_ext_info",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PlayExtInfo.Companion),
                        jsonName = "playExtInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReply::playExtInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayViewReq(
    val epid: Long = 0L,
    val cid: Long = 0L,
    val qn: Long = 0L,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val download: Int = 0,
    val forceHost: Int = 0,
    val fourk: Boolean = false,
    val spmid: String = "",
    val fromSpmid: String = "",
    val teenagersMode: Int = 0,
    val preferCodecType: bilibili.pgc.gateway.player.v2.CodeType = bilibili.pgc.gateway.player.v2.CodeType.fromValue(0),
    val isPreview: Boolean = false,
    val roomId: Long = 0L,
    val isNeedViewInfo: Boolean = false,
    val sceneControl: bilibili.pgc.gateway.player.v2.SceneControl? = null,
    val inlineScene: bilibili.pgc.gateway.player.v2.InlineScene = bilibili.pgc.gateway.player.v2.InlineScene.fromValue(0),
    val materialNo: Long = 0L,
    val securityLevel: Int = 0,
    val seasonId: Long = 0L,
    val dataControl: bilibili.pgc.gateway.player.v2.DataControl? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PlayViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PlayViewReq> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PlayViewReq by lazy { bilibili.pgc.gateway.player.v2.PlayViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PlayViewReq = bilibili.pgc.gateway.player.v2.PlayViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PlayViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PlayViewReq",
            messageClass = bilibili.pgc.gateway.player.v2.PlayViewReq::class,
            messageCompanion = this,
            fields = buildList(21) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epid",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::epid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "download",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "fourk",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prefer_codec_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.CodeType.Companion),
                        jsonName = "preferCodecType",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::preferCodecType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPreview",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_need_view_info",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isNeedViewInfo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::isNeedViewInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene_control",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.SceneControl.Companion),
                        jsonName = "sceneControl",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::sceneControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_scene",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.InlineScene.Companion),
                        jsonName = "inlineScene",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::inlineScene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_no",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "materialNo",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::materialNo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "security_level",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "securityLevel",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::securityLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "data_control",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DataControl.Companion),
                        jsonName = "dataControl",
                        value = bilibili.pgc.gateway.player.v2.PlayViewReq::dataControl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PopWin(
    val title: String = "",
    val coupon: List<bilibili.pgc.gateway.player.v2.Coupon> = emptyList(),
    val button: List<bilibili.pgc.gateway.player.v2.ButtonInfo> = emptyList(),
    val bottomText: String = "",
    val popTitle: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val subtitle: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val bottomDesc: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    val cover: String = "",
    val popType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PopWin = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PopWin> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PopWin> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PopWin by lazy { bilibili.pgc.gateway.player.v2.PopWin() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PopWin = bilibili.pgc.gateway.player.v2.PopWin.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PopWin> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PopWin",
            messageClass = bilibili.pgc.gateway.player.v2.PopWin::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.PopWin::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coupon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.Coupon>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Coupon.Companion)),
                        jsonName = "coupon",
                        value = bilibili.pgc.gateway.player.v2.PopWin::coupon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ButtonInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion)),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.PopWin::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bottomText",
                        value = bilibili.pgc.gateway.player.v2.PopWin::bottomText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "popTitle",
                        value = bilibili.pgc.gateway.player.v2.PopWin::popTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "subtitle",
                        value = bilibili.pgc.gateway.player.v2.PopWin::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_desc",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "bottomDesc",
                        value = bilibili.pgc.gateway.player.v2.PopWin::bottomDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.pgc.gateway.player.v2.PopWin::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popType",
                        value = bilibili.pgc.gateway.player.v2.PopWin::popType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PromptBar(
    val title: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val subTitle: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val subTitleIcon: String = "",
    val bgImage: String = "",
    val bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null,
    val button: List<bilibili.pgc.gateway.player.v2.ButtonInfo> = emptyList(),
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val fullScreenIpIcon: String = "",
    val fullScreenBgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.PromptBar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PromptBar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.PromptBar> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.PromptBar by lazy { bilibili.pgc.gateway.player.v2.PromptBar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.PromptBar = bilibili.pgc.gateway.player.v2.PromptBar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.PromptBar> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.PromptBar",
            messageClass = bilibili.pgc.gateway.player.v2.PromptBar::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "subTitle",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitleIcon",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::subTitleIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_image",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgImage",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::bgImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_gradient_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.GradientColor.Companion),
                        jsonName = "bgGradientColor",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::bgGradientColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ButtonInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion)),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_screen_ip_icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fullScreenIpIcon",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::fullScreenIpIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_screen_bg_gradient_color",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.GradientColor.Companion),
                        jsonName = "fullScreenBgGradientColor",
                        value = bilibili.pgc.gateway.player.v2.PromptBar::fullScreenBgGradientColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class QualityExtInfo(
    val trialSupport: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.QualityExtInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.QualityExtInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.QualityExtInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.QualityExtInfo by lazy { bilibili.pgc.gateway.player.v2.QualityExtInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.QualityExtInfo = bilibili.pgc.gateway.player.v2.QualityExtInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.QualityExtInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.QualityExtInfo",
            messageClass = bilibili.pgc.gateway.player.v2.QualityExtInfo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trial_support",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "trialSupport",
                        value = bilibili.pgc.gateway.player.v2.QualityExtInfo::trialSupport
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RecordInfo(
    val record: String = "",
    val recordIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.RecordInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.RecordInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.RecordInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.RecordInfo by lazy { bilibili.pgc.gateway.player.v2.RecordInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.RecordInfo = bilibili.pgc.gateway.player.v2.RecordInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.RecordInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.RecordInfo",
            messageClass = bilibili.pgc.gateway.player.v2.RecordInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "record",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "record",
                        value = bilibili.pgc.gateway.player.v2.RecordInfo::record
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "record_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "recordIcon",
                        value = bilibili.pgc.gateway.player.v2.RecordInfo::recordIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Report(
    val showEventId: String = "",
    val clickEventId: String = "",
    val extends: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Report = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Report> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Report> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Report by lazy { bilibili.pgc.gateway.player.v2.Report() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Report = bilibili.pgc.gateway.player.v2.Report.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Report> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Report",
            messageClass = bilibili.pgc.gateway.player.v2.Report::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_event_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showEventId",
                        value = bilibili.pgc.gateway.player.v2.Report::showEventId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_event_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickEventId",
                        value = bilibili.pgc.gateway.player.v2.Report::clickEventId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extends",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extends",
                        value = bilibili.pgc.gateway.player.v2.Report::extends
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResponseUrl(
    val order: Int = 0,
    val length: Long = 0L,
    val size: Long = 0L,
    val url: String = "",
    val backupUrl: List<String> = emptyList(),
    val md5: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ResponseUrl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ResponseUrl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ResponseUrl> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ResponseUrl by lazy { bilibili.pgc.gateway.player.v2.ResponseUrl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ResponseUrl = bilibili.pgc.gateway.player.v2.ResponseUrl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ResponseUrl> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ResponseUrl",
            messageClass = bilibili.pgc.gateway.player.v2.ResponseUrl::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "order",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "length",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "length",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::length
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.pgc.gateway.player.v2.ResponseUrl::md5
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Rights(
    val canWatch: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Rights = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Rights> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Rights> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Rights by lazy { bilibili.pgc.gateway.player.v2.Rights() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Rights = bilibili.pgc.gateway.player.v2.Rights.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Rights> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Rights",
            messageClass = bilibili.pgc.gateway.player.v2.Rights::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_watch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "canWatch",
                        value = bilibili.pgc.gateway.player.v2.Rights::canWatch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RoleAudioProto(
    val roleId: Long = 0L,
    val roleName: String = "",
    val roleAvatar: String = "",
    val audioMaterialList: List<bilibili.pgc.gateway.player.v2.AudioMaterialProto> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.RoleAudioProto = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.RoleAudioProto> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.RoleAudioProto> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.RoleAudioProto by lazy { bilibili.pgc.gateway.player.v2.RoleAudioProto() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.RoleAudioProto = bilibili.pgc.gateway.player.v2.RoleAudioProto.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.RoleAudioProto> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.RoleAudioProto",
            messageClass = bilibili.pgc.gateway.player.v2.RoleAudioProto::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roleId",
                        value = bilibili.pgc.gateway.player.v2.RoleAudioProto::roleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "roleName",
                        value = bilibili.pgc.gateway.player.v2.RoleAudioProto::roleName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "role_avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "roleAvatar",
                        value = bilibili.pgc.gateway.player.v2.RoleAudioProto::roleAvatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio_material_list",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.AudioMaterialProto>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.AudioMaterialProto.Companion)),
                        jsonName = "audioMaterialList",
                        value = bilibili.pgc.gateway.player.v2.RoleAudioProto::audioMaterialList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SceneControl(
    val favPlaylist: Boolean = false,
    val smallWindow: Boolean = false,
    val pip: Boolean = false,
    val wasHeInline: Boolean = false,
    val isNeedTrial: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.SceneControl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SceneControl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.SceneControl> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.SceneControl by lazy { bilibili.pgc.gateway.player.v2.SceneControl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.SceneControl = bilibili.pgc.gateway.player.v2.SceneControl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SceneControl> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.SceneControl",
            messageClass = bilibili.pgc.gateway.player.v2.SceneControl::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_playlist",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "favPlaylist",
                        value = bilibili.pgc.gateway.player.v2.SceneControl::favPlaylist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_window",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "smallWindow",
                        value = bilibili.pgc.gateway.player.v2.SceneControl::smallWindow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pip",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "pip",
                        value = bilibili.pgc.gateway.player.v2.SceneControl::pip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "was_he_inline",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "wasHeInline",
                        value = bilibili.pgc.gateway.player.v2.SceneControl::wasHeInline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_need_trial",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isNeedTrial",
                        value = bilibili.pgc.gateway.player.v2.SceneControl::isNeedTrial
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Scheme(
    val actionType: bilibili.pgc.gateway.player.v2.Scheme.ActionType = bilibili.pgc.gateway.player.v2.Scheme.ActionType.fromValue(0),
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Scheme = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Scheme> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Scheme> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Scheme by lazy { bilibili.pgc.gateway.player.v2.Scheme() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Scheme = bilibili.pgc.gateway.player.v2.Scheme.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Scheme> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Scheme",
            messageClass = bilibili.pgc.gateway.player.v2.Scheme::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.pgc.gateway.player.v2.Scheme.ActionType.Companion),
                        jsonName = "actionType",
                        value = bilibili.pgc.gateway.player.v2.Scheme::actionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.pgc.gateway.player.v2.Scheme::toast
                    )
                )
            }
        )
    }

    public sealed class ActionType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.pgc.gateway.player.v2.Scheme.ActionType && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "Scheme.ActionType.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object UNKNOWN : ActionType(0, "UNKNOWN")
        public object SHOW_TOAST : ActionType(1, "SHOW_TOAST")
        public class UNRECOGNIZED(value: Int) : ActionType(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.pgc.gateway.player.v2.Scheme.ActionType> {
            public val values: List<bilibili.pgc.gateway.player.v2.Scheme.ActionType> by lazy { listOf(UNKNOWN, SHOW_TOAST) }
            override fun fromValue(value: Int): bilibili.pgc.gateway.player.v2.Scheme.ActionType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.pgc.gateway.player.v2.Scheme.ActionType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ActionType with name: $name")
        }
    }
}

@pbandk.Export
public data class SeasonInfo(
    val seasonId: Int = 0,
    val seasonType: Int = 0,
    val seasonStatus: Int = 0,
    val cover: String = "",
    val title: String = "",
    val rights: bilibili.pgc.gateway.player.v2.Rights? = null,
    val mode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.SeasonInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SeasonInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.SeasonInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.SeasonInfo by lazy { bilibili.pgc.gateway.player.v2.SeasonInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.SeasonInfo = bilibili.pgc.gateway.player.v2.SeasonInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SeasonInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.SeasonInfo",
            messageClass = bilibili.pgc.gateway.player.v2.SeasonInfo::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonId",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonType",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::seasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonStatus",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::seasonStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rights",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Rights.Companion),
                        jsonName = "rights",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::rights
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "mode",
                        value = bilibili.pgc.gateway.player.v2.SeasonInfo::mode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SegmentVideo(
    val segment: List<bilibili.pgc.gateway.player.v2.ResponseUrl> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.SegmentVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SegmentVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.SegmentVideo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.SegmentVideo by lazy { bilibili.pgc.gateway.player.v2.SegmentVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.SegmentVideo = bilibili.pgc.gateway.player.v2.SegmentVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.SegmentVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.SegmentVideo",
            messageClass = bilibili.pgc.gateway.player.v2.SegmentVideo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.ResponseUrl>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ResponseUrl.Companion)),
                        jsonName = "segment",
                        value = bilibili.pgc.gateway.player.v2.SegmentVideo::segment
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Shake(
    val file: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Shake = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Shake> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Shake> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Shake by lazy { bilibili.pgc.gateway.player.v2.Shake() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Shake = bilibili.pgc.gateway.player.v2.Shake.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Shake> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Shake",
            messageClass = bilibili.pgc.gateway.player.v2.Shake::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "file",
                        value = bilibili.pgc.gateway.player.v2.Shake::file
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Stream(
    val info: bilibili.pgc.gateway.player.v2.StreamInfo? = null,
    val content: Content<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Content<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class DashVideo(dashVideo: bilibili.pgc.gateway.player.v2.DashVideo) : Content<bilibili.pgc.gateway.player.v2.DashVideo>(dashVideo)
        public class SegmentVideo(segmentVideo: bilibili.pgc.gateway.player.v2.SegmentVideo) : Content<bilibili.pgc.gateway.player.v2.SegmentVideo>(segmentVideo)
    }

    val dashVideo: bilibili.pgc.gateway.player.v2.DashVideo?
        get() = (content as? Content.DashVideo)?.value
    val segmentVideo: bilibili.pgc.gateway.player.v2.SegmentVideo?
        get() = (content as? Content.SegmentVideo)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Stream = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Stream> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Stream> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Stream by lazy { bilibili.pgc.gateway.player.v2.Stream() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Stream = bilibili.pgc.gateway.player.v2.Stream.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Stream> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Stream",
            messageClass = bilibili.pgc.gateway.player.v2.Stream::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.StreamInfo.Companion),
                        jsonName = "info",
                        value = bilibili.pgc.gateway.player.v2.Stream::info
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dash_video",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DashVideo.Companion),
                        oneofMember = true,
                        jsonName = "dashVideo",
                        value = bilibili.pgc.gateway.player.v2.Stream::dashVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_video",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.SegmentVideo.Companion),
                        oneofMember = true,
                        jsonName = "segmentVideo",
                        value = bilibili.pgc.gateway.player.v2.Stream::segmentVideo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StreamInfo(
    val quality: Int = 0,
    val format: String = "",
    val description: String = "",
    val errCode: Int = 0,
    val limit: bilibili.pgc.gateway.player.v2.StreamLimit? = null,
    val needVip: Boolean = false,
    val needLogin: Boolean = false,
    val intact: Boolean = false,
    val attribute: Long = 0L,
    val newDescription: String = "",
    val displayDesc: String = "",
    val superscript: String = "",
    val scheme: bilibili.pgc.gateway.player.v2.Scheme? = null,
    val supportDrm: Boolean = false,
    val subtitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.StreamInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.StreamInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.StreamInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.StreamInfo by lazy { bilibili.pgc.gateway.player.v2.StreamInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.StreamInfo = bilibili.pgc.gateway.player.v2.StreamInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.StreamInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.StreamInfo",
            messageClass = bilibili.pgc.gateway.player.v2.StreamInfo::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "quality",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "err_code",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "errCode",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::errCode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.StreamLimit.Companion),
                        jsonName = "limit",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::limit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_vip",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needVip",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::needVip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_login",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needLogin",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::needLogin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intact",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "intact",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::intact
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_description",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "newDescription",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::newDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_desc",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayDesc",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::displayDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "superscript",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "superscript",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::superscript
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scheme",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Scheme.Companion),
                        jsonName = "scheme",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::scheme
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "support_drm",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "supportDrm",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::supportDrm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.pgc.gateway.player.v2.StreamInfo::subtitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StreamLimit(
    val title: String = "",
    val uri: String = "",
    val msg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.StreamLimit = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.StreamLimit> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.StreamLimit> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.StreamLimit by lazy { bilibili.pgc.gateway.player.v2.StreamLimit() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.StreamLimit = bilibili.pgc.gateway.player.v2.StreamLimit.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.StreamLimit> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.StreamLimit",
            messageClass = bilibili.pgc.gateway.player.v2.StreamLimit::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.pgc.gateway.player.v2.StreamLimit::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.pgc.gateway.player.v2.StreamLimit::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msg",
                        value = bilibili.pgc.gateway.player.v2.StreamLimit::msg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TaskParam(
    val taskType: String = "",
    val activityId: Long = 0L,
    val tipsId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.TaskParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.TaskParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.TaskParam> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.TaskParam by lazy { bilibili.pgc.gateway.player.v2.TaskParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.TaskParam = bilibili.pgc.gateway.player.v2.TaskParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.TaskParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.TaskParam",
            messageClass = bilibili.pgc.gateway.player.v2.TaskParam::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "task_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "taskType",
                        value = bilibili.pgc.gateway.player.v2.TaskParam::taskType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.pgc.gateway.player.v2.TaskParam::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tips_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tipsId",
                        value = bilibili.pgc.gateway.player.v2.TaskParam::tipsId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TextInfo(
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.TextInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.TextInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.TextInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.TextInfo by lazy { bilibili.pgc.gateway.player.v2.TextInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.TextInfo = bilibili.pgc.gateway.player.v2.TextInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.TextInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.TextInfo",
            messageClass = bilibili.pgc.gateway.player.v2.TextInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.pgc.gateway.player.v2.TextInfo::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.pgc.gateway.player.v2.TextInfo::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.pgc.gateway.player.v2.TextInfo::textColorNight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Toast(
    val text: String = "",
    val button: bilibili.pgc.gateway.player.v2.ButtonInfo? = null,
    val showStyleType: Int = 0,
    val icon: String = "",
    val toastText: bilibili.pgc.gateway.player.v2.TextInfo? = null,
    val report: bilibili.pgc.gateway.player.v2.Report? = null,
    val orderReportParams: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Toast = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Toast> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Toast> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.Toast by lazy { bilibili.pgc.gateway.player.v2.Toast() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Toast = bilibili.pgc.gateway.player.v2.Toast.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Toast> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.Toast",
            messageClass = bilibili.pgc.gateway.player.v2.Toast::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.pgc.gateway.player.v2.Toast::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.ButtonInfo.Companion),
                        jsonName = "button",
                        value = bilibili.pgc.gateway.player.v2.Toast::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_style_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showStyleType",
                        value = bilibili.pgc.gateway.player.v2.Toast::showStyleType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.pgc.gateway.player.v2.Toast::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.TextInfo.Companion),
                        jsonName = "toastText",
                        value = bilibili.pgc.gateway.player.v2.Toast::toastText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "report",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Report.Companion),
                        jsonName = "report",
                        value = bilibili.pgc.gateway.player.v2.Toast::report
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_report_params",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "orderReportParams",
                        value = bilibili.pgc.gateway.player.v2.Toast::orderReportParams
                    )
                )
            }
        )
    }

    public data class OrderReportParamsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry by lazy { bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry = bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry",
                messageClass = bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class UserStatus(
    val payCheck: Boolean = false,
    val sponsor: Boolean = false,
    val watchProgress: bilibili.pgc.gateway.player.v2.WatchProgress? = null,
    val aidWatchProgress: bilibili.pgc.gateway.player.v2.WatchProgress? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.UserStatus = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.UserStatus> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.UserStatus> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.UserStatus by lazy { bilibili.pgc.gateway.player.v2.UserStatus() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.UserStatus = bilibili.pgc.gateway.player.v2.UserStatus.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.UserStatus> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.UserStatus",
            messageClass = bilibili.pgc.gateway.player.v2.UserStatus::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_check",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "payCheck",
                        value = bilibili.pgc.gateway.player.v2.UserStatus::payCheck
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sponsor",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "sponsor",
                        value = bilibili.pgc.gateway.player.v2.UserStatus::sponsor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_progress",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.WatchProgress.Companion),
                        jsonName = "watchProgress",
                        value = bilibili.pgc.gateway.player.v2.UserStatus::watchProgress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid_watch_progress",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.WatchProgress.Companion),
                        jsonName = "aidWatchProgress",
                        value = bilibili.pgc.gateway.player.v2.UserStatus::aidWatchProgress
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoInfo(
    val quality: Int = 0,
    val format: String = "",
    val timelength: Long = 0L,
    val videoCodecid: Int = 0,
    val streamList: List<bilibili.pgc.gateway.player.v2.Stream> = emptyList(),
    val dashAudio: List<bilibili.pgc.gateway.player.v2.DashItem> = emptyList(),
    val dolby: bilibili.pgc.gateway.player.v2.DolbyItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.VideoInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.VideoInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.VideoInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.VideoInfo by lazy { bilibili.pgc.gateway.player.v2.VideoInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.VideoInfo = bilibili.pgc.gateway.player.v2.VideoInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.VideoInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.VideoInfo",
            messageClass = bilibili.pgc.gateway.player.v2.VideoInfo::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "quality",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timelength",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "timelength",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::timelength
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_codecid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "videoCodecid",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::videoCodecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stream_list",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.Stream>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Stream.Companion)),
                        jsonName = "streamList",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::streamList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dash_audio",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.pgc.gateway.player.v2.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DashItem.Companion)),
                        jsonName = "dashAudio",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::dashAudio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dolby",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.DolbyItem.Companion),
                        jsonName = "dolby",
                        value = bilibili.pgc.gateway.player.v2.VideoInfo::dolby
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewInfo(
    val dialog: bilibili.pgc.gateway.player.v2.Dialog? = null,
    val toast: bilibili.pgc.gateway.player.v2.Toast? = null,
    val couponInfo: bilibili.pgc.gateway.player.v2.CouponInfo? = null,
    val demandNoPayEpids: List<Long> = emptyList(),
    val endPage: bilibili.pgc.gateway.player.v2.EndPage? = null,
    val expConfig: Map<String, Boolean> = emptyMap(),
    val popWin: bilibili.pgc.gateway.player.v2.PopWin? = null,
    val tryWatchPromptBar: bilibili.pgc.gateway.player.v2.PromptBar? = null,
    val payTip: bilibili.pgc.gateway.player.v2.PayTip? = null,
    val highDefinitionTrialInfo: bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo? = null,
    val extDialog: Map<String, bilibili.pgc.gateway.player.v2.Dialog?> = emptyMap(),
    val animation: bilibili.pgc.gateway.player.v2.Animation? = null,
    val extToast: Map<String, bilibili.pgc.gateway.player.v2.Toast?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ViewInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ViewInfo> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.ViewInfo by lazy { bilibili.pgc.gateway.player.v2.ViewInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ViewInfo = bilibili.pgc.gateway.player.v2.ViewInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.ViewInfo",
            messageClass = bilibili.pgc.gateway.player.v2.ViewInfo::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dialog",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Dialog.Companion),
                        jsonName = "dialog",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::dialog
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                        jsonName = "toast",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coupon_info",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.CouponInfo.Companion),
                        jsonName = "couponInfo",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::couponInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "demand_no_pay_epids",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "demandNoPayEpids",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::demandNoPayEpids
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_page",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.EndPage.Companion),
                        jsonName = "endPage",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::endPage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "exp_config",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Map<String, Boolean>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Bool()),
                        jsonName = "expConfig",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::expConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pop_win",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PopWin.Companion),
                        jsonName = "popWin",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::popWin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "try_watch_prompt_bar",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PromptBar.Companion),
                        jsonName = "tryWatchPromptBar",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::tryWatchPromptBar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_tip",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.PayTip.Companion),
                        jsonName = "payTip",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::payTip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "high_definition_trial_info",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo.Companion),
                        jsonName = "highDefinitionTrialInfo",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::highDefinitionTrialInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_dialog",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.pgc.gateway.player.v2.Dialog?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Dialog.Companion)),
                        jsonName = "extDialog",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::extDialog
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Animation.Companion),
                        jsonName = "animation",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::animation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_toast",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.pgc.gateway.player.v2.Toast?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion)),
                        jsonName = "extToast",
                        value = bilibili.pgc.gateway.player.v2.ViewInfo::extToast
                    )
                )
            }
        )
    }

    public data class ExpConfigEntry(
        override val key: String = "",
        override val value: Boolean = false,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Boolean> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry by lazy { bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry = bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry",
                messageClass = bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class ExtDialogEntry(
        override val key: String = "",
        override val value: bilibili.pgc.gateway.player.v2.Dialog? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.pgc.gateway.player.v2.Dialog?> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry by lazy { bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry = bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry",
                messageClass = bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Dialog.Companion),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class ExtToastEntry(
        override val key: String = "",
        override val value: bilibili.pgc.gateway.player.v2.Toast? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.pgc.gateway.player.v2.Toast?> {
        override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry> {
            public val defaultInstance: bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry by lazy { bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry = bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry",
                messageClass = bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                            jsonName = "value",
                            value = bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class WatchProgress(
    val lastEpId: Int = 0,
    val lastEpIndex: String = "",
    val progress: Long = 0L,
    val lastPlayCid: Long = 0L,
    val toast: bilibili.pgc.gateway.player.v2.Toast? = null,
    val toastWithoutTime: bilibili.pgc.gateway.player.v2.Toast? = null,
    val lastPlayAid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pgc.gateway.player.v2.WatchProgress = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.WatchProgress> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pgc.gateway.player.v2.WatchProgress> {
        public val defaultInstance: bilibili.pgc.gateway.player.v2.WatchProgress by lazy { bilibili.pgc.gateway.player.v2.WatchProgress() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pgc.gateway.player.v2.WatchProgress = bilibili.pgc.gateway.player.v2.WatchProgress.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pgc.gateway.player.v2.WatchProgress> = pbandk.MessageDescriptor(
            fullName = "bilibili.pgc.gateway.player.v2.WatchProgress",
            messageClass = bilibili.pgc.gateway.player.v2.WatchProgress::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_ep_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "lastEpId",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::lastEpId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_ep_index",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lastEpIndex",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::lastEpIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_play_cid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastPlayCid",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::lastPlayCid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                        jsonName = "toast",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast_without_time",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pgc.gateway.player.v2.Toast.Companion),
                        jsonName = "toastWithoutTime",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::toastWithoutTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_play_aid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastPlayAid",
                        value = bilibili.pgc.gateway.player.v2.WatchProgress::lastPlayAid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAnimation")
public fun Animation?.orDefault(): bilibili.pgc.gateway.player.v2.Animation = this ?: Animation.defaultInstance

private fun Animation.protoMergeImpl(plus: pbandk.Message?): Animation = (plus as? Animation)?.let {
    it.copy(
        qnSvgaAnimationMap = qnSvgaAnimationMap + plus.qnSvgaAnimationMap,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Animation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Animation {
    var qnSvgaAnimationMap: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qnSvgaAnimationMap = (qnSvgaAnimationMap ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return Animation(pbandk.MessageMap.Builder.fixed(qnSvgaAnimationMap), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAnimationQnSvgaAnimationMapEntry")
public fun Animation.QnSvgaAnimationMapEntry?.orDefault(): bilibili.pgc.gateway.player.v2.Animation.QnSvgaAnimationMapEntry = this ?: Animation.QnSvgaAnimationMapEntry.defaultInstance

private fun Animation.QnSvgaAnimationMapEntry.protoMergeImpl(plus: pbandk.Message?): Animation.QnSvgaAnimationMapEntry = (plus as? Animation.QnSvgaAnimationMapEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Animation.QnSvgaAnimationMapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Animation.QnSvgaAnimationMapEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return Animation.QnSvgaAnimationMapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAudioMaterialProto")
public fun AudioMaterialProto?.orDefault(): bilibili.pgc.gateway.player.v2.AudioMaterialProto = this ?: AudioMaterialProto.defaultInstance

private fun AudioMaterialProto.protoMergeImpl(plus: pbandk.Message?): AudioMaterialProto = (plus as? AudioMaterialProto)?.let {
    it.copy(
        audio = audio + plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AudioMaterialProto.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AudioMaterialProto {
    var audioId = ""
    var title = ""
    var edition = ""
    var personId = 0L
    var personName = ""
    var personAvatar = ""
    var audio: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.DashItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> audioId = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> edition = _fieldValue as String
            4 -> personId = _fieldValue as Long
            5 -> personName = _fieldValue as String
            6 -> personAvatar = _fieldValue as String
            7 -> audio = (audio ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.DashItem> }
        }
    }

    return AudioMaterialProto(audioId, title, edition, personId,
        personName, personAvatar, pbandk.ListWithSize.Builder.fixed(audio), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBadgeInfo")
public fun BadgeInfo?.orDefault(): bilibili.pgc.gateway.player.v2.BadgeInfo = this ?: BadgeInfo.defaultInstance

private fun BadgeInfo.protoMergeImpl(plus: pbandk.Message?): BadgeInfo = (plus as? BadgeInfo)?.let {
    it.copy(
        bgGradientColor = bgGradientColor?.plus(plus.bgGradientColor) ?: plus.bgGradientColor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BadgeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BadgeInfo {
    var text = ""
    var bgColor = ""
    var bgColorNight = ""
    var textColor = ""
    var bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null
    var img = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> bgColor = _fieldValue as String
            3 -> bgColorNight = _fieldValue as String
            4 -> textColor = _fieldValue as String
            5 -> bgGradientColor = _fieldValue as bilibili.pgc.gateway.player.v2.GradientColor
            6 -> img = _fieldValue as String
        }
    }

    return BadgeInfo(text, bgColor, bgColorNight, textColor,
        bgGradientColor, img, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBottomDisplay")
public fun BottomDisplay?.orDefault(): bilibili.pgc.gateway.player.v2.BottomDisplay = this ?: BottomDisplay.defaultInstance

private fun BottomDisplay.protoMergeImpl(plus: pbandk.Message?): BottomDisplay = (plus as? BottomDisplay)?.let {
    it.copy(
        title = title?.plus(plus.title) ?: plus.title,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BottomDisplay.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BottomDisplay {
    var title: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            2 -> icon = _fieldValue as String
        }
    }

    return BottomDisplay(title, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButtonInfo")
public fun ButtonInfo?.orDefault(): bilibili.pgc.gateway.player.v2.ButtonInfo = this ?: ButtonInfo.defaultInstance

private fun ButtonInfo.protoMergeImpl(plus: pbandk.Message?): ButtonInfo = (plus as? ButtonInfo)?.let {
    it.copy(
        badgeInfo = badgeInfo?.plus(plus.badgeInfo) ?: plus.badgeInfo,
        report = report?.plus(plus.report) ?: plus.report,
        simpleTextInfo = simpleTextInfo?.plus(plus.simpleTextInfo) ?: plus.simpleTextInfo,
        bgGradientColor = bgGradientColor?.plus(plus.bgGradientColor) ?: plus.bgGradientColor,
        orderReportParams = orderReportParams + plus.orderReportParams,
        taskParam = taskParam?.plus(plus.taskParam) ?: plus.taskParam,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ButtonInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ButtonInfo {
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""
    var link = ""
    var actionType = ""
    var badgeInfo: bilibili.pgc.gateway.player.v2.BadgeInfo? = null
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var leftStrikethroughText = ""
    var simpleTextInfo: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var simpleBgColor = ""
    var simpleBgColorNight = ""
    var bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null
    var orderReportParams: pbandk.MessageMap.Builder<String, String>? = null
    var taskParam: bilibili.pgc.gateway.player.v2.TaskParam? = null
    var pcLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
            4 -> bgColor = _fieldValue as String
            5 -> bgColorNight = _fieldValue as String
            6 -> link = _fieldValue as String
            7 -> actionType = _fieldValue as String
            8 -> badgeInfo = _fieldValue as bilibili.pgc.gateway.player.v2.BadgeInfo
            9 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            10 -> leftStrikethroughText = _fieldValue as String
            11 -> simpleTextInfo = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            12 -> simpleBgColor = _fieldValue as String
            13 -> simpleBgColorNight = _fieldValue as String
            14 -> bgGradientColor = _fieldValue as bilibili.pgc.gateway.player.v2.GradientColor
            15 -> orderReportParams = (orderReportParams ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            16 -> taskParam = _fieldValue as bilibili.pgc.gateway.player.v2.TaskParam
            17 -> pcLink = _fieldValue as String
        }
    }

    return ButtonInfo(text, textColor, textColorNight, bgColor,
        bgColorNight, link, actionType, badgeInfo,
        report, leftStrikethroughText, simpleTextInfo, simpleBgColor,
        simpleBgColorNight, bgGradientColor, pbandk.MessageMap.Builder.fixed(orderReportParams), taskParam,
        pcLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButtonInfoOrderReportParamsEntry")
public fun ButtonInfo.OrderReportParamsEntry?.orDefault(): bilibili.pgc.gateway.player.v2.ButtonInfo.OrderReportParamsEntry = this ?: ButtonInfo.OrderReportParamsEntry.defaultInstance

private fun ButtonInfo.OrderReportParamsEntry.protoMergeImpl(plus: pbandk.Message?): ButtonInfo.OrderReportParamsEntry = (plus as? ButtonInfo.OrderReportParamsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ButtonInfo.OrderReportParamsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ButtonInfo.OrderReportParamsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return ButtonInfo.OrderReportParamsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCastTips")
public fun CastTips?.orDefault(): bilibili.pgc.gateway.player.v2.CastTips = this ?: CastTips.defaultInstance

private fun CastTips.protoMergeImpl(plus: pbandk.Message?): CastTips = (plus as? CastTips)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CastTips.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CastTips {
    var code = 0
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Int
            2 -> message = _fieldValue as String
        }
    }

    return CastTips(code, message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClipInfo")
public fun ClipInfo?.orDefault(): bilibili.pgc.gateway.player.v2.ClipInfo = this ?: ClipInfo.defaultInstance

private fun ClipInfo.protoMergeImpl(plus: pbandk.Message?): ClipInfo = (plus as? ClipInfo)?.let {
    it.copy(
        multiView = multiView?.plus(plus.multiView) ?: plus.multiView,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClipInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClipInfo {
    var materialNo = 0L
    var start = 0
    var end = 0
    var clipType: bilibili.pgc.gateway.player.v2.ClipType = bilibili.pgc.gateway.player.v2.ClipType.fromValue(0)
    var toastText = ""
    var multiView: bilibili.pgc.gateway.player.v2.MultiView? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> materialNo = _fieldValue as Long
            2 -> start = _fieldValue as Int
            3 -> end = _fieldValue as Int
            4 -> clipType = _fieldValue as bilibili.pgc.gateway.player.v2.ClipType
            5 -> toastText = _fieldValue as String
            6 -> multiView = _fieldValue as bilibili.pgc.gateway.player.v2.MultiView
        }
    }

    return ClipInfo(materialNo, start, end, clipType,
        toastText, multiView, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContinuePlayInfo")
public fun ContinuePlayInfo?.orDefault(): bilibili.pgc.gateway.player.v2.ContinuePlayInfo = this ?: ContinuePlayInfo.defaultInstance

private fun ContinuePlayInfo.protoMergeImpl(plus: pbandk.Message?): ContinuePlayInfo = (plus as? ContinuePlayInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ContinuePlayInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ContinuePlayInfo {
    var continuePlayEpId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> continuePlayEpId = _fieldValue as Long
        }
    }

    return ContinuePlayInfo(continuePlayEpId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCoupon")
public fun Coupon?.orDefault(): bilibili.pgc.gateway.player.v2.Coupon = this ?: Coupon.defaultInstance

private fun Coupon.protoMergeImpl(plus: pbandk.Message?): Coupon = (plus as? Coupon)?.let {
    it.copy(
        expireTime = expireTime?.plus(plus.expireTime) ?: plus.expireTime,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Coupon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Coupon {
    var couponToken = ""
    var type = 0L
    var value = ""
    var useDesc = ""
    var title = ""
    var desc = ""
    var payButtonText = ""
    var payButtonTextLineThrough = ""
    var realAmount = ""
    var expireTime: com.google.protobuf.Timestamp? = null
    var otype = 0L
    var amount = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> couponToken = _fieldValue as String
            2 -> type = _fieldValue as Long
            3 -> value = _fieldValue as String
            4 -> useDesc = _fieldValue as String
            5 -> title = _fieldValue as String
            6 -> desc = _fieldValue as String
            7 -> payButtonText = _fieldValue as String
            8 -> payButtonTextLineThrough = _fieldValue as String
            9 -> realAmount = _fieldValue as String
            10 -> expireTime = _fieldValue as com.google.protobuf.Timestamp
            11 -> otype = _fieldValue as Long
            12 -> amount = _fieldValue as String
        }
    }

    return Coupon(couponToken, type, value, useDesc,
        title, desc, payButtonText, payButtonTextLineThrough,
        realAmount, expireTime, otype, amount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCouponInfo")
public fun CouponInfo?.orDefault(): bilibili.pgc.gateway.player.v2.CouponInfo = this ?: CouponInfo.defaultInstance

private fun CouponInfo.protoMergeImpl(plus: pbandk.Message?): CouponInfo = (plus as? CouponInfo)?.let {
    it.copy(
        toast = toast?.plus(plus.toast) ?: plus.toast,
        popWin = popWin?.plus(plus.popWin) ?: plus.popWin,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CouponInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CouponInfo {
    var toast: bilibili.pgc.gateway.player.v2.CouponToast? = null
    var popWin: bilibili.pgc.gateway.player.v2.PopWin? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> toast = _fieldValue as bilibili.pgc.gateway.player.v2.CouponToast
            2 -> popWin = _fieldValue as bilibili.pgc.gateway.player.v2.PopWin
        }
    }

    return CouponInfo(toast, popWin, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCouponTextInfo")
public fun CouponTextInfo?.orDefault(): bilibili.pgc.gateway.player.v2.CouponTextInfo = this ?: CouponTextInfo.defaultInstance

private fun CouponTextInfo.protoMergeImpl(plus: pbandk.Message?): CouponTextInfo = (plus as? CouponTextInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CouponTextInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CouponTextInfo {
    var positivePreview = ""
    var section = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> positivePreview = _fieldValue as String
            2 -> section = _fieldValue as String
        }
    }

    return CouponTextInfo(positivePreview, section, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCouponToast")
public fun CouponToast?.orDefault(): bilibili.pgc.gateway.player.v2.CouponToast = this ?: CouponToast.defaultInstance

private fun CouponToast.protoMergeImpl(plus: pbandk.Message?): CouponToast = (plus as? CouponToast)?.let {
    it.copy(
        textInfo = textInfo?.plus(plus.textInfo) ?: plus.textInfo,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CouponToast.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CouponToast {
    var textInfo: bilibili.pgc.gateway.player.v2.CouponTextInfo? = null
    var button: bilibili.pgc.gateway.player.v2.ButtonInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> textInfo = _fieldValue as bilibili.pgc.gateway.player.v2.CouponTextInfo
            2 -> button = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
        }
    }

    return CouponToast(textInfo, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDashItem")
public fun DashItem?.orDefault(): bilibili.pgc.gateway.player.v2.DashItem = this ?: DashItem.defaultInstance

private fun DashItem.protoMergeImpl(plus: pbandk.Message?): DashItem = (plus as? DashItem)?.let {
    it.copy(
        backupUrl = backupUrl + plus.backupUrl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DashItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DashItem {
    var id = 0
    var baseUrl = ""
    var backupUrl: pbandk.ListWithSize.Builder<String>? = null
    var bandwidth = 0
    var codecid = 0
    var md5 = ""
    var size = 0L
    var frameRate = ""
    var widevinePssh = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> baseUrl = _fieldValue as String
            3 -> backupUrl = (backupUrl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            4 -> bandwidth = _fieldValue as Int
            5 -> codecid = _fieldValue as Int
            6 -> md5 = _fieldValue as String
            7 -> size = _fieldValue as Long
            8 -> frameRate = _fieldValue as String
            9 -> widevinePssh = _fieldValue as String
        }
    }

    return DashItem(id, baseUrl, pbandk.ListWithSize.Builder.fixed(backupUrl), bandwidth,
        codecid, md5, size, frameRate,
        widevinePssh, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDashVideo")
public fun DashVideo?.orDefault(): bilibili.pgc.gateway.player.v2.DashVideo = this ?: DashVideo.defaultInstance

private fun DashVideo.protoMergeImpl(plus: pbandk.Message?): DashVideo = (plus as? DashVideo)?.let {
    it.copy(
        backupUrl = backupUrl + plus.backupUrl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DashVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DashVideo {
    var baseUrl = ""
    var backupUrl: pbandk.ListWithSize.Builder<String>? = null
    var bandwidth = 0
    var codecid = 0
    var md5 = ""
    var size = 0L
    var audioId = 0
    var noRexcode = false
    var frameRate = ""
    var width = 0
    var height = 0
    var widevinePssh = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> baseUrl = _fieldValue as String
            2 -> backupUrl = (backupUrl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            3 -> bandwidth = _fieldValue as Int
            4 -> codecid = _fieldValue as Int
            5 -> md5 = _fieldValue as String
            6 -> size = _fieldValue as Long
            7 -> audioId = _fieldValue as Int
            8 -> noRexcode = _fieldValue as Boolean
            9 -> frameRate = _fieldValue as String
            10 -> width = _fieldValue as Int
            11 -> height = _fieldValue as Int
            12 -> widevinePssh = _fieldValue as String
        }
    }

    return DashVideo(baseUrl, pbandk.ListWithSize.Builder.fixed(backupUrl), bandwidth, codecid,
        md5, size, audioId, noRexcode,
        frameRate, width, height, widevinePssh, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDataControl")
public fun DataControl?.orDefault(): bilibili.pgc.gateway.player.v2.DataControl = this ?: DataControl.defaultInstance

private fun DataControl.protoMergeImpl(plus: pbandk.Message?): DataControl = (plus as? DataControl)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DataControl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DataControl {
    var needWatchProgress = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> needWatchProgress = _fieldValue as Boolean
        }
    }

    return DataControl(needWatchProgress, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDialog")
public fun Dialog?.orDefault(): bilibili.pgc.gateway.player.v2.Dialog = this ?: Dialog.defaultInstance

private fun Dialog.protoMergeImpl(plus: pbandk.Message?): Dialog = (plus as? Dialog)?.let {
    it.copy(
        config = config?.plus(plus.config) ?: plus.config,
        title = title?.plus(plus.title) ?: plus.title,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        image = image?.plus(plus.image) ?: plus.image,
        button = button + plus.button,
        bottomDesc = bottomDesc?.plus(plus.bottomDesc) ?: plus.bottomDesc,
        report = report?.plus(plus.report) ?: plus.report,
        rightBottomDesc = rightBottomDesc?.plus(plus.rightBottomDesc) ?: plus.rightBottomDesc,
        bottomDisplay = bottomDisplay + plus.bottomDisplay,
        playList = playList + plus.playList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dialog.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dialog {
    var code = 0L
    var msg = ""
    var type = ""
    var styleType = ""
    var config: bilibili.pgc.gateway.player.v2.DialogConfig? = null
    var title: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var subtitle: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var image: bilibili.pgc.gateway.player.v2.ImageInfo? = null
    var button: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ButtonInfo>? = null
    var bottomDesc: bilibili.pgc.gateway.player.v2.ButtonInfo? = null
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var countDownSec = 0
    var rightBottomDesc: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var bottomDisplay: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.BottomDisplay>? = null
    var playList: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.PlayList>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Long
            2 -> msg = _fieldValue as String
            3 -> type = _fieldValue as String
            4 -> styleType = _fieldValue as String
            5 -> config = _fieldValue as bilibili.pgc.gateway.player.v2.DialogConfig
            6 -> title = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            7 -> subtitle = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            8 -> image = _fieldValue as bilibili.pgc.gateway.player.v2.ImageInfo
            9 -> button = (button ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ButtonInfo> }
            10 -> bottomDesc = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
            11 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            12 -> countDownSec = _fieldValue as Int
            13 -> rightBottomDesc = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            14 -> bottomDisplay = (bottomDisplay ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.BottomDisplay> }
            15 -> playList = (playList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.PlayList> }
        }
    }

    return Dialog(code, msg, type, styleType,
        config, title, subtitle, image,
        pbandk.ListWithSize.Builder.fixed(button), bottomDesc, report, countDownSec,
        rightBottomDesc, pbandk.ListWithSize.Builder.fixed(bottomDisplay), pbandk.ListWithSize.Builder.fixed(playList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDialogConfig")
public fun DialogConfig?.orDefault(): bilibili.pgc.gateway.player.v2.DialogConfig = this ?: DialogConfig.defaultInstance

private fun DialogConfig.protoMergeImpl(plus: pbandk.Message?): DialogConfig = (plus as? DialogConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DialogConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DialogConfig {
    var isShowCover = false
    var isOrientationEnable = false
    var isNestedScrollEnable = false
    var isForceHalfscreenEnable = false
    var isBackgroundTranslucentEnable = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isShowCover = _fieldValue as Boolean
            2 -> isOrientationEnable = _fieldValue as Boolean
            3 -> isNestedScrollEnable = _fieldValue as Boolean
            4 -> isForceHalfscreenEnable = _fieldValue as Boolean
            5 -> isBackgroundTranslucentEnable = _fieldValue as Boolean
        }
    }

    return DialogConfig(isShowCover, isOrientationEnable, isNestedScrollEnable, isForceHalfscreenEnable,
        isBackgroundTranslucentEnable, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDimension")
public fun Dimension?.orDefault(): bilibili.pgc.gateway.player.v2.Dimension = this ?: Dimension.defaultInstance

private fun Dimension.protoMergeImpl(plus: pbandk.Message?): Dimension = (plus as? Dimension)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dimension.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dimension {
    var width = 0
    var height = 0
    var rotate = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> width = _fieldValue as Int
            2 -> height = _fieldValue as Int
            3 -> rotate = _fieldValue as Int
        }
    }

    return Dimension(width, height, rotate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDolbyItem")
public fun DolbyItem?.orDefault(): bilibili.pgc.gateway.player.v2.DolbyItem = this ?: DolbyItem.defaultInstance

private fun DolbyItem.protoMergeImpl(plus: pbandk.Message?): DolbyItem = (plus as? DolbyItem)?.let {
    it.copy(
        audio = audio?.plus(plus.audio) ?: plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DolbyItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DolbyItem {
    var type: bilibili.pgc.gateway.player.v2.DolbyItem.Type = bilibili.pgc.gateway.player.v2.DolbyItem.Type.fromValue(0)
    var audio: bilibili.pgc.gateway.player.v2.DashItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.pgc.gateway.player.v2.DolbyItem.Type
            2 -> audio = _fieldValue as bilibili.pgc.gateway.player.v2.DashItem
        }
    }

    return DolbyItem(type, audio, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEndPage")
public fun EndPage?.orDefault(): bilibili.pgc.gateway.player.v2.EndPage = this ?: EndPage.defaultInstance

private fun EndPage.protoMergeImpl(plus: pbandk.Message?): EndPage = (plus as? EndPage)?.let {
    it.copy(
        dialog = dialog?.plus(plus.dialog) ?: plus.dialog,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EndPage.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EndPage {
    var dialog: bilibili.pgc.gateway.player.v2.Dialog? = null
    var hide = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dialog = _fieldValue as bilibili.pgc.gateway.player.v2.Dialog
            2 -> hide = _fieldValue as Boolean
        }
    }

    return EndPage(dialog, hide, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpInlineVideo")
public fun EpInlineVideo?.orDefault(): bilibili.pgc.gateway.player.v2.EpInlineVideo = this ?: EpInlineVideo.defaultInstance

private fun EpInlineVideo.protoMergeImpl(plus: pbandk.Message?): EpInlineVideo = (plus as? EpInlineVideo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpInlineVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpInlineVideo {
    var materialNo = 0L
    var aid = 0L
    var cid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> materialNo = _fieldValue as Long
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
        }
    }

    return EpInlineVideo(materialNo, aid, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisodeAdvertisementInfo")
public fun EpisodeAdvertisementInfo?.orDefault(): bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo = this ?: EpisodeAdvertisementInfo.defaultInstance

private fun EpisodeAdvertisementInfo.protoMergeImpl(plus: pbandk.Message?): EpisodeAdvertisementInfo = (plus as? EpisodeAdvertisementInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpisodeAdvertisementInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpisodeAdvertisementInfo {
    var aid = 0L
    var title = ""
    var link = ""
    var followVideoBntFlag = 0
    var nextVideoTitle = ""
    var nextVideoLink = ""
    var cid = 0L
    var seasonId = 0
    var follow = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> link = _fieldValue as String
            4 -> followVideoBntFlag = _fieldValue as Int
            5 -> nextVideoTitle = _fieldValue as String
            6 -> nextVideoLink = _fieldValue as String
            7 -> cid = _fieldValue as Long
            8 -> seasonId = _fieldValue as Int
            9 -> follow = _fieldValue as Int
        }
    }

    return EpisodeAdvertisementInfo(aid, title, link, followVideoBntFlag,
        nextVideoTitle, nextVideoLink, cid, seasonId,
        follow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisodeInfo")
public fun EpisodeInfo?.orDefault(): bilibili.pgc.gateway.player.v2.EpisodeInfo = this ?: EpisodeInfo.defaultInstance

private fun EpisodeInfo.protoMergeImpl(plus: pbandk.Message?): EpisodeInfo = (plus as? EpisodeInfo)?.let {
    it.copy(
        seasonInfo = seasonInfo?.plus(plus.seasonInfo) ?: plus.seasonInfo,
        interaction = interaction?.plus(plus.interaction) ?: plus.interaction,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpisodeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpisodeInfo {
    var epId = 0
    var cid = 0L
    var aid = 0L
    var epStatus = 0L
    var seasonInfo: bilibili.pgc.gateway.player.v2.SeasonInfo? = null
    var cover = ""
    var title = ""
    var interaction: bilibili.pgc.gateway.player.v2.Interaction? = null
    var longTitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> epId = _fieldValue as Int
            2 -> cid = _fieldValue as Long
            3 -> aid = _fieldValue as Long
            4 -> epStatus = _fieldValue as Long
            5 -> seasonInfo = _fieldValue as bilibili.pgc.gateway.player.v2.SeasonInfo
            6 -> cover = _fieldValue as String
            7 -> title = _fieldValue as String
            8 -> interaction = _fieldValue as bilibili.pgc.gateway.player.v2.Interaction
            9 -> longTitle = _fieldValue as String
        }
    }

    return EpisodeInfo(epId, cid, aid, epStatus,
        seasonInfo, cover, title, interaction,
        longTitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpPreVideo")
public fun EpPreVideo?.orDefault(): bilibili.pgc.gateway.player.v2.EpPreVideo = this ?: EpPreVideo.defaultInstance

private fun EpPreVideo.protoMergeImpl(plus: pbandk.Message?): EpPreVideo = (plus as? EpPreVideo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpPreVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpPreVideo {
    var aid = 0L
    var cid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
        }
    }

    return EpPreVideo(aid, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpPublicityVideo")
public fun EpPublicityVideo?.orDefault(): bilibili.pgc.gateway.player.v2.EpPublicityVideo = this ?: EpPublicityVideo.defaultInstance

private fun EpPublicityVideo.protoMergeImpl(plus: pbandk.Message?): EpPublicityVideo = (plus as? EpPublicityVideo)?.let {
    it.copy(
        data = when {
            data is EpPublicityVideo.Data.EpPreVideo && plus.data is EpPublicityVideo.Data.EpPreVideo ->
                EpPublicityVideo.Data.EpPreVideo(data.value + plus.data.value)
            data is EpPublicityVideo.Data.EpInlineVideo && plus.data is EpPublicityVideo.Data.EpInlineVideo ->
                EpPublicityVideo.Data.EpInlineVideo(data.value + plus.data.value)
            else ->
                plus.data ?: data
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EpPublicityVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EpPublicityVideo {
    var type: bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type = bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type.fromValue(0)
    var data: EpPublicityVideo.Data<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.pgc.gateway.player.v2.EpPublicityVideo.Type
            2 -> data = EpPublicityVideo.Data.EpPreVideo(_fieldValue as bilibili.pgc.gateway.player.v2.EpPreVideo)
            3 -> data = EpPublicityVideo.Data.EpInlineVideo(_fieldValue as bilibili.pgc.gateway.player.v2.EpInlineVideo)
        }
    }

    return EpPublicityVideo(type, data, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEvent")
public fun Event?.orDefault(): bilibili.pgc.gateway.player.v2.Event = this ?: Event.defaultInstance

private fun Event.protoMergeImpl(plus: pbandk.Message?): Event = (plus as? Event)?.let {
    it.copy(
        shake = shake?.plus(plus.shake) ?: plus.shake,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Event.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Event {
    var shake: bilibili.pgc.gateway.player.v2.Shake? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> shake = _fieldValue as bilibili.pgc.gateway.player.v2.Shake
        }
    }

    return Event(shake, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFreyaConfig")
public fun FreyaConfig?.orDefault(): bilibili.pgc.gateway.player.v2.FreyaConfig = this ?: FreyaConfig.defaultInstance

private fun FreyaConfig.protoMergeImpl(plus: pbandk.Message?): FreyaConfig = (plus as? FreyaConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FreyaConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FreyaConfig {
    var desc = ""
    var type = 0
    var issuedCnt = 0
    var isAlwaysShow = false
    var screenNumber = 0
    var fullScreenNumber = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> desc = _fieldValue as String
            2 -> type = _fieldValue as Int
            3 -> issuedCnt = _fieldValue as Int
            4 -> isAlwaysShow = _fieldValue as Boolean
            5 -> screenNumber = _fieldValue as Int
            6 -> fullScreenNumber = _fieldValue as Int
        }
    }

    return FreyaConfig(desc, type, issuedCnt, isAlwaysShow,
        screenNumber, fullScreenNumber, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGradientColor")
public fun GradientColor?.orDefault(): bilibili.pgc.gateway.player.v2.GradientColor = this ?: GradientColor.defaultInstance

private fun GradientColor.protoMergeImpl(plus: pbandk.Message?): GradientColor = (plus as? GradientColor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GradientColor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GradientColor {
    var startColor = ""
    var endColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> startColor = _fieldValue as String
            2 -> endColor = _fieldValue as String
        }
    }

    return GradientColor(startColor, endColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHighDefinitionTrialInfo")
public fun HighDefinitionTrialInfo?.orDefault(): bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo = this ?: HighDefinitionTrialInfo.defaultInstance

private fun HighDefinitionTrialInfo.protoMergeImpl(plus: pbandk.Message?): HighDefinitionTrialInfo = (plus as? HighDefinitionTrialInfo)?.let {
    it.copy(
        startToast = startToast?.plus(plus.startToast) ?: plus.startToast,
        endToast = endToast?.plus(plus.endToast) ?: plus.endToast,
        report = report?.plus(plus.report) ?: plus.report,
        qualityOpenTipBtn = qualityOpenTipBtn?.plus(plus.qualityOpenTipBtn) ?: plus.qualityOpenTipBtn,
        noLongerTrialBtn = noLongerTrialBtn?.plus(plus.noLongerTrialBtn) ?: plus.noLongerTrialBtn,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HighDefinitionTrialInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HighDefinitionTrialInfo {
    var trialAble = false
    var remainingTimes = 0
    var start = 0
    var timeLength = 0
    var startToast: bilibili.pgc.gateway.player.v2.Toast? = null
    var endToast: bilibili.pgc.gateway.player.v2.Toast? = null
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var qualityOpenTipBtn: bilibili.pgc.gateway.player.v2.ButtonInfo? = null
    var noLongerTrialBtn: bilibili.pgc.gateway.player.v2.ButtonInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trialAble = _fieldValue as Boolean
            2 -> remainingTimes = _fieldValue as Int
            3 -> start = _fieldValue as Int
            4 -> timeLength = _fieldValue as Int
            5 -> startToast = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
            6 -> endToast = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
            7 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            8 -> qualityOpenTipBtn = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
            9 -> noLongerTrialBtn = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
        }
    }

    return HighDefinitionTrialInfo(trialAble, remainingTimes, start, timeLength,
        startToast, endToast, report, qualityOpenTipBtn,
        noLongerTrialBtn, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHistoryNode")
public fun HistoryNode?.orDefault(): bilibili.pgc.gateway.player.v2.HistoryNode = this ?: HistoryNode.defaultInstance

private fun HistoryNode.protoMergeImpl(plus: pbandk.Message?): HistoryNode = (plus as? HistoryNode)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HistoryNode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HistoryNode {
    var nodeId = 0L
    var title = ""
    var cid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nodeId = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cid = _fieldValue as Long
        }
    }

    return HistoryNode(nodeId, title, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForImageInfo")
public fun ImageInfo?.orDefault(): bilibili.pgc.gateway.player.v2.ImageInfo = this ?: ImageInfo.defaultInstance

private fun ImageInfo.protoMergeImpl(plus: pbandk.Message?): ImageInfo = (plus as? ImageInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ImageInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ImageInfo {
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
        }
    }

    return ImageInfo(url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInteraction")
public fun Interaction?.orDefault(): bilibili.pgc.gateway.player.v2.Interaction = this ?: Interaction.defaultInstance

private fun Interaction.protoMergeImpl(plus: pbandk.Message?): Interaction = (plus as? Interaction)?.let {
    it.copy(
        historyNode = historyNode?.plus(plus.historyNode) ?: plus.historyNode,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Interaction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Interaction {
    var historyNode: bilibili.pgc.gateway.player.v2.HistoryNode? = null
    var graphVersion = 0L
    var msg = ""
    var isInteraction = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> historyNode = _fieldValue as bilibili.pgc.gateway.player.v2.HistoryNode
            2 -> graphVersion = _fieldValue as Long
            3 -> msg = _fieldValue as String
            4 -> isInteraction = _fieldValue as Boolean
        }
    }

    return Interaction(historyNode, graphVersion, msg, isInteraction, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMultiView")
public fun MultiView?.orDefault(): bilibili.pgc.gateway.player.v2.MultiView = this ?: MultiView.defaultInstance

private fun MultiView.protoMergeImpl(plus: pbandk.Message?): MultiView = (plus as? MultiView)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MultiView.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MultiView {
    var buttonMaterial = ""
    var epId = 0L
    var cid = 0L
    var avid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> buttonMaterial = _fieldValue as String
            2 -> epId = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> avid = _fieldValue as Long
        }
    }

    return MultiView(buttonMaterial, epId, cid, avid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPayTip")
public fun PayTip?.orDefault(): bilibili.pgc.gateway.player.v2.PayTip = this ?: PayTip.defaultInstance

private fun PayTip.protoMergeImpl(plus: pbandk.Message?): PayTip = (plus as? PayTip)?.let {
    it.copy(
        button = button + plus.button,
        report = report?.plus(plus.report) ?: plus.report,
        orderReportParams = orderReportParams + plus.orderReportParams,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PayTip.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PayTip {
    var title = ""
    var url = ""
    var icon = ""
    var type = 0
    var showType = 0
    var img = ""
    var bgDayColor = ""
    var bgNightColor = ""
    var bgLineColor = ""
    var bgNightLineColor = ""
    var textColor = ""
    var textNightColor = ""
    var viewStartTime = 0L
    var button: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ButtonInfo>? = null
    var urlOpenType = 0
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var angleStyle = 0
    var reportType = 0
    var orderReportParams: pbandk.MessageMap.Builder<String, String>? = null
    var giantScreenImg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> type = _fieldValue as Int
            5 -> showType = _fieldValue as Int
            6 -> img = _fieldValue as String
            7 -> bgDayColor = _fieldValue as String
            8 -> bgNightColor = _fieldValue as String
            9 -> bgLineColor = _fieldValue as String
            10 -> bgNightLineColor = _fieldValue as String
            11 -> textColor = _fieldValue as String
            12 -> textNightColor = _fieldValue as String
            13 -> viewStartTime = _fieldValue as Long
            14 -> button = (button ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ButtonInfo> }
            15 -> urlOpenType = _fieldValue as Int
            16 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            17 -> angleStyle = _fieldValue as Int
            18 -> reportType = _fieldValue as Int
            19 -> orderReportParams = (orderReportParams ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            20 -> giantScreenImg = _fieldValue as String
        }
    }

    return PayTip(title, url, icon, type,
        showType, img, bgDayColor, bgNightColor,
        bgLineColor, bgNightLineColor, textColor, textNightColor,
        viewStartTime, pbandk.ListWithSize.Builder.fixed(button), urlOpenType, report,
        angleStyle, reportType, pbandk.MessageMap.Builder.fixed(orderReportParams), giantScreenImg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPayTipOrderReportParamsEntry")
public fun PayTip.OrderReportParamsEntry?.orDefault(): bilibili.pgc.gateway.player.v2.PayTip.OrderReportParamsEntry = this ?: PayTip.OrderReportParamsEntry.defaultInstance

private fun PayTip.OrderReportParamsEntry.protoMergeImpl(plus: pbandk.Message?): PayTip.OrderReportParamsEntry = (plus as? PayTip.OrderReportParamsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PayTip.OrderReportParamsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PayTip.OrderReportParamsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return PayTip.OrderReportParamsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayAbilityConf")
public fun PlayAbilityConf?.orDefault(): bilibili.pgc.gateway.player.v2.PlayAbilityConf = this ?: PlayAbilityConf.defaultInstance

private fun PlayAbilityConf.protoMergeImpl(plus: pbandk.Message?): PlayAbilityConf = (plus as? PlayAbilityConf)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayAbilityConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayAbilityConf {
    var backgroundPlayDisable = false
    var flipDisable = false
    var castDisable = false
    var feedbackDisable = false
    var subtitleDisable = false
    var playbackRateDisable = false
    var timeUpDisable = false
    var playbackModeDisable = false
    var scaleModeDisable = false
    var likeDisable = false
    var dislikeDisable = false
    var coinDisable = false
    var elecDisable = false
    var shareDisable = false
    var screenShotDisable = false
    var lockScreenDisable = false
    var recommendDisable = false
    var playbackSpeedDisable = false
    var definitionDisable = false
    var selectionsDisable = false
    var nextDisable = false
    var editDmDisable = false
    var smallWindowDisable = false
    var shakeDisable = false
    var outerDmDisable = false
    var innerDmDisable = false
    var freyaEnterDisable = false
    var dolbyDisable = false
    var freyaFullDisable = false
    var skipOpedSwitchDisable = false
    var recordScreenDisable = false
    var colorOptimizeDisable = false
    var dubbingDisable = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundPlayDisable = _fieldValue as Boolean
            2 -> flipDisable = _fieldValue as Boolean
            3 -> castDisable = _fieldValue as Boolean
            4 -> feedbackDisable = _fieldValue as Boolean
            5 -> subtitleDisable = _fieldValue as Boolean
            6 -> playbackRateDisable = _fieldValue as Boolean
            7 -> timeUpDisable = _fieldValue as Boolean
            8 -> playbackModeDisable = _fieldValue as Boolean
            9 -> scaleModeDisable = _fieldValue as Boolean
            10 -> likeDisable = _fieldValue as Boolean
            11 -> dislikeDisable = _fieldValue as Boolean
            12 -> coinDisable = _fieldValue as Boolean
            13 -> elecDisable = _fieldValue as Boolean
            14 -> shareDisable = _fieldValue as Boolean
            15 -> screenShotDisable = _fieldValue as Boolean
            16 -> lockScreenDisable = _fieldValue as Boolean
            17 -> recommendDisable = _fieldValue as Boolean
            18 -> playbackSpeedDisable = _fieldValue as Boolean
            19 -> definitionDisable = _fieldValue as Boolean
            20 -> selectionsDisable = _fieldValue as Boolean
            21 -> nextDisable = _fieldValue as Boolean
            22 -> editDmDisable = _fieldValue as Boolean
            23 -> smallWindowDisable = _fieldValue as Boolean
            24 -> shakeDisable = _fieldValue as Boolean
            25 -> outerDmDisable = _fieldValue as Boolean
            26 -> innerDmDisable = _fieldValue as Boolean
            27 -> freyaEnterDisable = _fieldValue as Boolean
            28 -> dolbyDisable = _fieldValue as Boolean
            29 -> freyaFullDisable = _fieldValue as Boolean
            30 -> skipOpedSwitchDisable = _fieldValue as Boolean
            31 -> recordScreenDisable = _fieldValue as Boolean
            32 -> colorOptimizeDisable = _fieldValue as Boolean
            33 -> dubbingDisable = _fieldValue as Boolean
        }
    }

    return PlayAbilityConf(backgroundPlayDisable, flipDisable, castDisable, feedbackDisable,
        subtitleDisable, playbackRateDisable, timeUpDisable, playbackModeDisable,
        scaleModeDisable, likeDisable, dislikeDisable, coinDisable,
        elecDisable, shareDisable, screenShotDisable, lockScreenDisable,
        recommendDisable, playbackSpeedDisable, definitionDisable, selectionsDisable,
        nextDisable, editDmDisable, smallWindowDisable, shakeDisable,
        outerDmDisable, innerDmDisable, freyaEnterDisable, dolbyDisable,
        freyaFullDisable, skipOpedSwitchDisable, recordScreenDisable, colorOptimizeDisable,
        dubbingDisable, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayAbilityExtConf")
public fun PlayAbilityExtConf?.orDefault(): bilibili.pgc.gateway.player.v2.PlayAbilityExtConf = this ?: PlayAbilityExtConf.defaultInstance

private fun PlayAbilityExtConf.protoMergeImpl(plus: pbandk.Message?): PlayAbilityExtConf = (plus as? PlayAbilityExtConf)?.let {
    it.copy(
        freyaConfig = freyaConfig?.plus(plus.freyaConfig) ?: plus.freyaConfig,
        castTips = castTips?.plus(plus.castTips) ?: plus.castTips,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayAbilityExtConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayAbilityExtConf {
    var allowCloseSubtitle = false
    var freyaConfig: bilibili.pgc.gateway.player.v2.FreyaConfig? = null
    var castTips: bilibili.pgc.gateway.player.v2.CastTips? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> allowCloseSubtitle = _fieldValue as Boolean
            2 -> freyaConfig = _fieldValue as bilibili.pgc.gateway.player.v2.FreyaConfig
            3 -> castTips = _fieldValue as bilibili.pgc.gateway.player.v2.CastTips
        }
    }

    return PlayAbilityExtConf(allowCloseSubtitle, freyaConfig, castTips, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayDubbingInfo")
public fun PlayDubbingInfo?.orDefault(): bilibili.pgc.gateway.player.v2.PlayDubbingInfo = this ?: PlayDubbingInfo.defaultInstance

private fun PlayDubbingInfo.protoMergeImpl(plus: pbandk.Message?): PlayDubbingInfo = (plus as? PlayDubbingInfo)?.let {
    it.copy(
        backgroundAudio = backgroundAudio?.plus(plus.backgroundAudio) ?: plus.backgroundAudio,
        roleAudioList = roleAudioList + plus.roleAudioList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayDubbingInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayDubbingInfo {
    var backgroundAudio: bilibili.pgc.gateway.player.v2.AudioMaterialProto? = null
    var roleAudioList: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.RoleAudioProto>? = null
    var guideText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundAudio = _fieldValue as bilibili.pgc.gateway.player.v2.AudioMaterialProto
            2 -> roleAudioList = (roleAudioList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.RoleAudioProto> }
            3 -> guideText = _fieldValue as String
        }
    }

    return PlayDubbingInfo(backgroundAudio, pbandk.ListWithSize.Builder.fixed(roleAudioList), guideText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayExtInfo")
public fun PlayExtInfo?.orDefault(): bilibili.pgc.gateway.player.v2.PlayExtInfo = this ?: PlayExtInfo.defaultInstance

private fun PlayExtInfo.protoMergeImpl(plus: pbandk.Message?): PlayExtInfo = (plus as? PlayExtInfo)?.let {
    it.copy(
        playDubbingInfo = playDubbingInfo?.plus(plus.playDubbingInfo) ?: plus.playDubbingInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayExtInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayExtInfo {
    var playDubbingInfo: bilibili.pgc.gateway.player.v2.PlayDubbingInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playDubbingInfo = _fieldValue as bilibili.pgc.gateway.player.v2.PlayDubbingInfo
        }
    }

    return PlayExtInfo(playDubbingInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayList")
public fun PlayList?.orDefault(): bilibili.pgc.gateway.player.v2.PlayList = this ?: PlayList.defaultInstance

private fun PlayList.protoMergeImpl(plus: pbandk.Message?): PlayList = (plus as? PlayList)?.let {
    it.copy(
        badgeInfo = badgeInfo?.plus(plus.badgeInfo) ?: plus.badgeInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayList {
    var seasonId = 0
    var title = ""
    var cover = ""
    var link = ""
    var badgeInfo: bilibili.pgc.gateway.player.v2.BadgeInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> link = _fieldValue as String
            5 -> badgeInfo = _fieldValue as bilibili.pgc.gateway.player.v2.BadgeInfo
        }
    }

    return PlayList(seasonId, title, cover, link,
        badgeInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewBusinessInfo")
public fun PlayViewBusinessInfo?.orDefault(): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo = this ?: PlayViewBusinessInfo.defaultInstance

private fun PlayViewBusinessInfo.protoMergeImpl(plus: pbandk.Message?): PlayViewBusinessInfo = (plus as? PlayViewBusinessInfo)?.let {
    it.copy(
        continuePlayInfo = continuePlayInfo?.plus(plus.continuePlayInfo) ?: plus.continuePlayInfo,
        clipInfo = clipInfo + plus.clipInfo,
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        qualityExtMap = qualityExtMap + plus.qualityExtMap,
        expMap = expMap + plus.expMap,
        recordInfo = recordInfo?.plus(plus.recordInfo) ?: plus.recordInfo,
        episodeInfo = episodeInfo?.plus(plus.episodeInfo) ?: plus.episodeInfo,
        episodeAdvertisementInfo = episodeAdvertisementInfo?.plus(plus.episodeAdvertisementInfo) ?: plus.episodeAdvertisementInfo,
        userStatus = userStatus?.plus(plus.userStatus) ?: plus.userStatus,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewBusinessInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewBusinessInfo {
    var isPreview = false
    var bp = false
    var marlinToken = ""
    var playbackSpeedColor = ""
    var continuePlayInfo: bilibili.pgc.gateway.player.v2.ContinuePlayInfo? = null
    var clipInfo: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ClipInfo>? = null
    var inlineType: bilibili.pgc.gateway.player.v2.InlineType = bilibili.pgc.gateway.player.v2.InlineType.fromValue(0)
    var epWholeDuration = 0
    var dimension: bilibili.pgc.gateway.player.v2.Dimension? = null
    var qualityExtMap: pbandk.MessageMap.Builder<Int, bilibili.pgc.gateway.player.v2.QualityExtInfo?>? = null
    var expMap: pbandk.MessageMap.Builder<String, Int>? = null
    var drmTechType: bilibili.pgc.gateway.player.v2.DrmTechType = bilibili.pgc.gateway.player.v2.DrmTechType.fromValue(0)
    var limitActionType = 0
    var isDrm = false
    var recordInfo: bilibili.pgc.gateway.player.v2.RecordInfo? = null
    var vipStatus = 0
    var isLivePre = false
    var episodeInfo: bilibili.pgc.gateway.player.v2.EpisodeInfo? = null
    var episodeAdvertisementInfo: bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo? = null
    var userStatus: bilibili.pgc.gateway.player.v2.UserStatus? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isPreview = _fieldValue as Boolean
            2 -> bp = _fieldValue as Boolean
            3 -> marlinToken = _fieldValue as String
            4 -> playbackSpeedColor = _fieldValue as String
            5 -> continuePlayInfo = _fieldValue as bilibili.pgc.gateway.player.v2.ContinuePlayInfo
            6 -> clipInfo = (clipInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ClipInfo> }
            7 -> inlineType = _fieldValue as bilibili.pgc.gateway.player.v2.InlineType
            8 -> epWholeDuration = _fieldValue as Int
            9 -> dimension = _fieldValue as bilibili.pgc.gateway.player.v2.Dimension
            10 -> qualityExtMap = (qualityExtMap ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, bilibili.pgc.gateway.player.v2.QualityExtInfo?>> }
            11 -> expMap = (expMap ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Int>> }
            12 -> drmTechType = _fieldValue as bilibili.pgc.gateway.player.v2.DrmTechType
            13 -> limitActionType = _fieldValue as Int
            14 -> isDrm = _fieldValue as Boolean
            15 -> recordInfo = _fieldValue as bilibili.pgc.gateway.player.v2.RecordInfo
            16 -> vipStatus = _fieldValue as Int
            17 -> isLivePre = _fieldValue as Boolean
            18 -> episodeInfo = _fieldValue as bilibili.pgc.gateway.player.v2.EpisodeInfo
            19 -> episodeAdvertisementInfo = _fieldValue as bilibili.pgc.gateway.player.v2.EpisodeAdvertisementInfo
            20 -> userStatus = _fieldValue as bilibili.pgc.gateway.player.v2.UserStatus
        }
    }

    return PlayViewBusinessInfo(isPreview, bp, marlinToken, playbackSpeedColor,
        continuePlayInfo, pbandk.ListWithSize.Builder.fixed(clipInfo), inlineType, epWholeDuration,
        dimension, pbandk.MessageMap.Builder.fixed(qualityExtMap), pbandk.MessageMap.Builder.fixed(expMap), drmTechType,
        limitActionType, isDrm, recordInfo, vipStatus,
        isLivePre, episodeInfo, episodeAdvertisementInfo, userStatus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewBusinessInfoQualityExtMapEntry")
public fun PlayViewBusinessInfo.QualityExtMapEntry?.orDefault(): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.QualityExtMapEntry = this ?: PlayViewBusinessInfo.QualityExtMapEntry.defaultInstance

private fun PlayViewBusinessInfo.QualityExtMapEntry.protoMergeImpl(plus: pbandk.Message?): PlayViewBusinessInfo.QualityExtMapEntry = (plus as? PlayViewBusinessInfo.QualityExtMapEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewBusinessInfo.QualityExtMapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewBusinessInfo.QualityExtMapEntry {
    var key = 0
    var value: bilibili.pgc.gateway.player.v2.QualityExtInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as bilibili.pgc.gateway.player.v2.QualityExtInfo
        }
    }

    return PlayViewBusinessInfo.QualityExtMapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewBusinessInfoExpMapEntry")
public fun PlayViewBusinessInfo.ExpMapEntry?.orDefault(): bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo.ExpMapEntry = this ?: PlayViewBusinessInfo.ExpMapEntry.defaultInstance

private fun PlayViewBusinessInfo.ExpMapEntry.protoMergeImpl(plus: pbandk.Message?): PlayViewBusinessInfo.ExpMapEntry = (plus as? PlayViewBusinessInfo.ExpMapEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewBusinessInfo.ExpMapEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewBusinessInfo.ExpMapEntry {
    var key = ""
    var value = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Int
        }
    }

    return PlayViewBusinessInfo.ExpMapEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewReply")
public fun PlayViewReply?.orDefault(): bilibili.pgc.gateway.player.v2.PlayViewReply = this ?: PlayViewReply.defaultInstance

private fun PlayViewReply.protoMergeImpl(plus: pbandk.Message?): PlayViewReply = (plus as? PlayViewReply)?.let {
    it.copy(
        videoInfo = videoInfo?.plus(plus.videoInfo) ?: plus.videoInfo,
        playConf = playConf?.plus(plus.playConf) ?: plus.playConf,
        business = business?.plus(plus.business) ?: plus.business,
        event = event?.plus(plus.event) ?: plus.event,
        viewInfo = viewInfo?.plus(plus.viewInfo) ?: plus.viewInfo,
        playExtConf = playExtConf?.plus(plus.playExtConf) ?: plus.playExtConf,
        playExtInfo = playExtInfo?.plus(plus.playExtInfo) ?: plus.playExtInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewReply {
    var videoInfo: bilibili.pgc.gateway.player.v2.VideoInfo? = null
    var playConf: bilibili.pgc.gateway.player.v2.PlayAbilityConf? = null
    var business: bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo? = null
    var event: bilibili.pgc.gateway.player.v2.Event? = null
    var viewInfo: bilibili.pgc.gateway.player.v2.ViewInfo? = null
    var playExtConf: bilibili.pgc.gateway.player.v2.PlayAbilityExtConf? = null
    var playExtInfo: bilibili.pgc.gateway.player.v2.PlayExtInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> videoInfo = _fieldValue as bilibili.pgc.gateway.player.v2.VideoInfo
            2 -> playConf = _fieldValue as bilibili.pgc.gateway.player.v2.PlayAbilityConf
            3 -> business = _fieldValue as bilibili.pgc.gateway.player.v2.PlayViewBusinessInfo
            4 -> event = _fieldValue as bilibili.pgc.gateway.player.v2.Event
            5 -> viewInfo = _fieldValue as bilibili.pgc.gateway.player.v2.ViewInfo
            6 -> playExtConf = _fieldValue as bilibili.pgc.gateway.player.v2.PlayAbilityExtConf
            7 -> playExtInfo = _fieldValue as bilibili.pgc.gateway.player.v2.PlayExtInfo
        }
    }

    return PlayViewReply(videoInfo, playConf, business, event,
        viewInfo, playExtConf, playExtInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewReq")
public fun PlayViewReq?.orDefault(): bilibili.pgc.gateway.player.v2.PlayViewReq = this ?: PlayViewReq.defaultInstance

private fun PlayViewReq.protoMergeImpl(plus: pbandk.Message?): PlayViewReq = (plus as? PlayViewReq)?.let {
    it.copy(
        sceneControl = sceneControl?.plus(plus.sceneControl) ?: plus.sceneControl,
        dataControl = dataControl?.plus(plus.dataControl) ?: plus.dataControl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewReq {
    var epid = 0L
    var cid = 0L
    var qn = 0L
    var fnver = 0
    var fnval = 0
    var download = 0
    var forceHost = 0
    var fourk = false
    var spmid = ""
    var fromSpmid = ""
    var teenagersMode = 0
    var preferCodecType: bilibili.pgc.gateway.player.v2.CodeType = bilibili.pgc.gateway.player.v2.CodeType.fromValue(0)
    var isPreview = false
    var roomId = 0L
    var isNeedViewInfo = false
    var sceneControl: bilibili.pgc.gateway.player.v2.SceneControl? = null
    var inlineScene: bilibili.pgc.gateway.player.v2.InlineScene = bilibili.pgc.gateway.player.v2.InlineScene.fromValue(0)
    var materialNo = 0L
    var securityLevel = 0
    var seasonId = 0L
    var dataControl: bilibili.pgc.gateway.player.v2.DataControl? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> epid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> qn = _fieldValue as Long
            4 -> fnver = _fieldValue as Int
            5 -> fnval = _fieldValue as Int
            6 -> download = _fieldValue as Int
            7 -> forceHost = _fieldValue as Int
            8 -> fourk = _fieldValue as Boolean
            9 -> spmid = _fieldValue as String
            10 -> fromSpmid = _fieldValue as String
            11 -> teenagersMode = _fieldValue as Int
            12 -> preferCodecType = _fieldValue as bilibili.pgc.gateway.player.v2.CodeType
            13 -> isPreview = _fieldValue as Boolean
            14 -> roomId = _fieldValue as Long
            15 -> isNeedViewInfo = _fieldValue as Boolean
            16 -> sceneControl = _fieldValue as bilibili.pgc.gateway.player.v2.SceneControl
            17 -> inlineScene = _fieldValue as bilibili.pgc.gateway.player.v2.InlineScene
            18 -> materialNo = _fieldValue as Long
            19 -> securityLevel = _fieldValue as Int
            20 -> seasonId = _fieldValue as Long
            21 -> dataControl = _fieldValue as bilibili.pgc.gateway.player.v2.DataControl
        }
    }

    return PlayViewReq(epid, cid, qn, fnver,
        fnval, download, forceHost, fourk,
        spmid, fromSpmid, teenagersMode, preferCodecType,
        isPreview, roomId, isNeedViewInfo, sceneControl,
        inlineScene, materialNo, securityLevel, seasonId,
        dataControl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPopWin")
public fun PopWin?.orDefault(): bilibili.pgc.gateway.player.v2.PopWin = this ?: PopWin.defaultInstance

private fun PopWin.protoMergeImpl(plus: pbandk.Message?): PopWin = (plus as? PopWin)?.let {
    it.copy(
        coupon = coupon + plus.coupon,
        button = button + plus.button,
        popTitle = popTitle?.plus(plus.popTitle) ?: plus.popTitle,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        bottomDesc = bottomDesc?.plus(plus.bottomDesc) ?: plus.bottomDesc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PopWin.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PopWin {
    var title = ""
    var coupon: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.Coupon>? = null
    var button: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ButtonInfo>? = null
    var bottomText = ""
    var popTitle: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var subtitle: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var bottomDesc: bilibili.pgc.gateway.player.v2.ButtonInfo? = null
    var cover = ""
    var popType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> coupon = (coupon ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.Coupon> }
            3 -> button = (button ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ButtonInfo> }
            4 -> bottomText = _fieldValue as String
            5 -> popTitle = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            6 -> subtitle = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            7 -> bottomDesc = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
            8 -> cover = _fieldValue as String
            9 -> popType = _fieldValue as String
        }
    }

    return PopWin(title, pbandk.ListWithSize.Builder.fixed(coupon), pbandk.ListWithSize.Builder.fixed(button), bottomText,
        popTitle, subtitle, bottomDesc, cover,
        popType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPromptBar")
public fun PromptBar?.orDefault(): bilibili.pgc.gateway.player.v2.PromptBar = this ?: PromptBar.defaultInstance

private fun PromptBar.protoMergeImpl(plus: pbandk.Message?): PromptBar = (plus as? PromptBar)?.let {
    it.copy(
        title = title?.plus(plus.title) ?: plus.title,
        subTitle = subTitle?.plus(plus.subTitle) ?: plus.subTitle,
        bgGradientColor = bgGradientColor?.plus(plus.bgGradientColor) ?: plus.bgGradientColor,
        button = button + plus.button,
        report = report?.plus(plus.report) ?: plus.report,
        fullScreenBgGradientColor = fullScreenBgGradientColor?.plus(plus.fullScreenBgGradientColor) ?: plus.fullScreenBgGradientColor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PromptBar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PromptBar {
    var title: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var subTitle: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var subTitleIcon = ""
    var bgImage = ""
    var bgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null
    var button: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ButtonInfo>? = null
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var fullScreenIpIcon = ""
    var fullScreenBgGradientColor: bilibili.pgc.gateway.player.v2.GradientColor? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            2 -> subTitle = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            3 -> subTitleIcon = _fieldValue as String
            4 -> bgImage = _fieldValue as String
            5 -> bgGradientColor = _fieldValue as bilibili.pgc.gateway.player.v2.GradientColor
            6 -> button = (button ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ButtonInfo> }
            7 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            8 -> fullScreenIpIcon = _fieldValue as String
            9 -> fullScreenBgGradientColor = _fieldValue as bilibili.pgc.gateway.player.v2.GradientColor
        }
    }

    return PromptBar(title, subTitle, subTitleIcon, bgImage,
        bgGradientColor, pbandk.ListWithSize.Builder.fixed(button), report, fullScreenIpIcon,
        fullScreenBgGradientColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForQualityExtInfo")
public fun QualityExtInfo?.orDefault(): bilibili.pgc.gateway.player.v2.QualityExtInfo = this ?: QualityExtInfo.defaultInstance

private fun QualityExtInfo.protoMergeImpl(plus: pbandk.Message?): QualityExtInfo = (plus as? QualityExtInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun QualityExtInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): QualityExtInfo {
    var trialSupport = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trialSupport = _fieldValue as Boolean
        }
    }

    return QualityExtInfo(trialSupport, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRecordInfo")
public fun RecordInfo?.orDefault(): bilibili.pgc.gateway.player.v2.RecordInfo = this ?: RecordInfo.defaultInstance

private fun RecordInfo.protoMergeImpl(plus: pbandk.Message?): RecordInfo = (plus as? RecordInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RecordInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RecordInfo {
    var record = ""
    var recordIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> record = _fieldValue as String
            2 -> recordIcon = _fieldValue as String
        }
    }

    return RecordInfo(record, recordIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReport")
public fun Report?.orDefault(): bilibili.pgc.gateway.player.v2.Report = this ?: Report.defaultInstance

private fun Report.protoMergeImpl(plus: pbandk.Message?): Report = (plus as? Report)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Report.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Report {
    var showEventId = ""
    var clickEventId = ""
    var extends = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> showEventId = _fieldValue as String
            2 -> clickEventId = _fieldValue as String
            3 -> extends = _fieldValue as String
        }
    }

    return Report(showEventId, clickEventId, extends, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResponseUrl")
public fun ResponseUrl?.orDefault(): bilibili.pgc.gateway.player.v2.ResponseUrl = this ?: ResponseUrl.defaultInstance

private fun ResponseUrl.protoMergeImpl(plus: pbandk.Message?): ResponseUrl = (plus as? ResponseUrl)?.let {
    it.copy(
        backupUrl = backupUrl + plus.backupUrl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResponseUrl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResponseUrl {
    var order = 0
    var length = 0L
    var size = 0L
    var url = ""
    var backupUrl: pbandk.ListWithSize.Builder<String>? = null
    var md5 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> order = _fieldValue as Int
            2 -> length = _fieldValue as Long
            3 -> size = _fieldValue as Long
            4 -> url = _fieldValue as String
            5 -> backupUrl = (backupUrl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            6 -> md5 = _fieldValue as String
        }
    }

    return ResponseUrl(order, length, size, url,
        pbandk.ListWithSize.Builder.fixed(backupUrl), md5, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRights")
public fun Rights?.orDefault(): bilibili.pgc.gateway.player.v2.Rights = this ?: Rights.defaultInstance

private fun Rights.protoMergeImpl(plus: pbandk.Message?): Rights = (plus as? Rights)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Rights.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Rights {
    var canWatch = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> canWatch = _fieldValue as Int
        }
    }

    return Rights(canWatch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRoleAudioProto")
public fun RoleAudioProto?.orDefault(): bilibili.pgc.gateway.player.v2.RoleAudioProto = this ?: RoleAudioProto.defaultInstance

private fun RoleAudioProto.protoMergeImpl(plus: pbandk.Message?): RoleAudioProto = (plus as? RoleAudioProto)?.let {
    it.copy(
        audioMaterialList = audioMaterialList + plus.audioMaterialList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RoleAudioProto.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RoleAudioProto {
    var roleId = 0L
    var roleName = ""
    var roleAvatar = ""
    var audioMaterialList: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.AudioMaterialProto>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> roleId = _fieldValue as Long
            2 -> roleName = _fieldValue as String
            3 -> roleAvatar = _fieldValue as String
            4 -> audioMaterialList = (audioMaterialList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.AudioMaterialProto> }
        }
    }

    return RoleAudioProto(roleId, roleName, roleAvatar, pbandk.ListWithSize.Builder.fixed(audioMaterialList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSceneControl")
public fun SceneControl?.orDefault(): bilibili.pgc.gateway.player.v2.SceneControl = this ?: SceneControl.defaultInstance

private fun SceneControl.protoMergeImpl(plus: pbandk.Message?): SceneControl = (plus as? SceneControl)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SceneControl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SceneControl {
    var favPlaylist = false
    var smallWindow = false
    var pip = false
    var wasHeInline = false
    var isNeedTrial = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> favPlaylist = _fieldValue as Boolean
            2 -> smallWindow = _fieldValue as Boolean
            3 -> pip = _fieldValue as Boolean
            4 -> wasHeInline = _fieldValue as Boolean
            5 -> isNeedTrial = _fieldValue as Boolean
        }
    }

    return SceneControl(favPlaylist, smallWindow, pip, wasHeInline,
        isNeedTrial, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForScheme")
public fun Scheme?.orDefault(): bilibili.pgc.gateway.player.v2.Scheme = this ?: Scheme.defaultInstance

private fun Scheme.protoMergeImpl(plus: pbandk.Message?): Scheme = (plus as? Scheme)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Scheme.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Scheme {
    var actionType: bilibili.pgc.gateway.player.v2.Scheme.ActionType = bilibili.pgc.gateway.player.v2.Scheme.ActionType.fromValue(0)
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> actionType = _fieldValue as bilibili.pgc.gateway.player.v2.Scheme.ActionType
            2 -> toast = _fieldValue as String
        }
    }

    return Scheme(actionType, toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonInfo")
public fun SeasonInfo?.orDefault(): bilibili.pgc.gateway.player.v2.SeasonInfo = this ?: SeasonInfo.defaultInstance

private fun SeasonInfo.protoMergeImpl(plus: pbandk.Message?): SeasonInfo = (plus as? SeasonInfo)?.let {
    it.copy(
        rights = rights?.plus(plus.rights) ?: plus.rights,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonInfo {
    var seasonId = 0
    var seasonType = 0
    var seasonStatus = 0
    var cover = ""
    var title = ""
    var rights: bilibili.pgc.gateway.player.v2.Rights? = null
    var mode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Int
            2 -> seasonType = _fieldValue as Int
            3 -> seasonStatus = _fieldValue as Int
            4 -> cover = _fieldValue as String
            5 -> title = _fieldValue as String
            6 -> rights = _fieldValue as bilibili.pgc.gateway.player.v2.Rights
            7 -> mode = _fieldValue as Int
        }
    }

    return SeasonInfo(seasonId, seasonType, seasonStatus, cover,
        title, rights, mode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSegmentVideo")
public fun SegmentVideo?.orDefault(): bilibili.pgc.gateway.player.v2.SegmentVideo = this ?: SegmentVideo.defaultInstance

private fun SegmentVideo.protoMergeImpl(plus: pbandk.Message?): SegmentVideo = (plus as? SegmentVideo)?.let {
    it.copy(
        segment = segment + plus.segment,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SegmentVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SegmentVideo {
    var segment: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.ResponseUrl>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> segment = (segment ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.ResponseUrl> }
        }
    }

    return SegmentVideo(pbandk.ListWithSize.Builder.fixed(segment), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShake")
public fun Shake?.orDefault(): bilibili.pgc.gateway.player.v2.Shake = this ?: Shake.defaultInstance

private fun Shake.protoMergeImpl(plus: pbandk.Message?): Shake = (plus as? Shake)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Shake.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Shake {
    var file = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> file = _fieldValue as String
        }
    }

    return Shake(file, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStream")
public fun Stream?.orDefault(): bilibili.pgc.gateway.player.v2.Stream = this ?: Stream.defaultInstance

private fun Stream.protoMergeImpl(plus: pbandk.Message?): Stream = (plus as? Stream)?.let {
    it.copy(
        info = info?.plus(plus.info) ?: plus.info,
        content = when {
            content is Stream.Content.DashVideo && plus.content is Stream.Content.DashVideo ->
                Stream.Content.DashVideo(content.value + plus.content.value)
            content is Stream.Content.SegmentVideo && plus.content is Stream.Content.SegmentVideo ->
                Stream.Content.SegmentVideo(content.value + plus.content.value)
            else ->
                plus.content ?: content
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Stream.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Stream {
    var info: bilibili.pgc.gateway.player.v2.StreamInfo? = null
    var content: Stream.Content<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> info = _fieldValue as bilibili.pgc.gateway.player.v2.StreamInfo
            2 -> content = Stream.Content.DashVideo(_fieldValue as bilibili.pgc.gateway.player.v2.DashVideo)
            3 -> content = Stream.Content.SegmentVideo(_fieldValue as bilibili.pgc.gateway.player.v2.SegmentVideo)
        }
    }

    return Stream(info, content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStreamInfo")
public fun StreamInfo?.orDefault(): bilibili.pgc.gateway.player.v2.StreamInfo = this ?: StreamInfo.defaultInstance

private fun StreamInfo.protoMergeImpl(plus: pbandk.Message?): StreamInfo = (plus as? StreamInfo)?.let {
    it.copy(
        limit = limit?.plus(plus.limit) ?: plus.limit,
        scheme = scheme?.plus(plus.scheme) ?: plus.scheme,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StreamInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StreamInfo {
    var quality = 0
    var format = ""
    var description = ""
    var errCode = 0
    var limit: bilibili.pgc.gateway.player.v2.StreamLimit? = null
    var needVip = false
    var needLogin = false
    var intact = false
    var attribute = 0L
    var newDescription = ""
    var displayDesc = ""
    var superscript = ""
    var scheme: bilibili.pgc.gateway.player.v2.Scheme? = null
    var supportDrm = false
    var subtitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> description = _fieldValue as String
            4 -> errCode = _fieldValue as Int
            5 -> limit = _fieldValue as bilibili.pgc.gateway.player.v2.StreamLimit
            6 -> needVip = _fieldValue as Boolean
            7 -> needLogin = _fieldValue as Boolean
            8 -> intact = _fieldValue as Boolean
            10 -> attribute = _fieldValue as Long
            11 -> newDescription = _fieldValue as String
            12 -> displayDesc = _fieldValue as String
            13 -> superscript = _fieldValue as String
            14 -> scheme = _fieldValue as bilibili.pgc.gateway.player.v2.Scheme
            15 -> supportDrm = _fieldValue as Boolean
            16 -> subtitle = _fieldValue as String
        }
    }

    return StreamInfo(quality, format, description, errCode,
        limit, needVip, needLogin, intact,
        attribute, newDescription, displayDesc, superscript,
        scheme, supportDrm, subtitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStreamLimit")
public fun StreamLimit?.orDefault(): bilibili.pgc.gateway.player.v2.StreamLimit = this ?: StreamLimit.defaultInstance

private fun StreamLimit.protoMergeImpl(plus: pbandk.Message?): StreamLimit = (plus as? StreamLimit)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StreamLimit.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StreamLimit {
    var title = ""
    var uri = ""
    var msg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> msg = _fieldValue as String
        }
    }

    return StreamLimit(title, uri, msg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTaskParam")
public fun TaskParam?.orDefault(): bilibili.pgc.gateway.player.v2.TaskParam = this ?: TaskParam.defaultInstance

private fun TaskParam.protoMergeImpl(plus: pbandk.Message?): TaskParam = (plus as? TaskParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TaskParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TaskParam {
    var taskType = ""
    var activityId = 0L
    var tipsId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> taskType = _fieldValue as String
            2 -> activityId = _fieldValue as Long
            3 -> tipsId = _fieldValue as Long
        }
    }

    return TaskParam(taskType, activityId, tipsId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTextInfo")
public fun TextInfo?.orDefault(): bilibili.pgc.gateway.player.v2.TextInfo = this ?: TextInfo.defaultInstance

private fun TextInfo.protoMergeImpl(plus: pbandk.Message?): TextInfo = (plus as? TextInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TextInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TextInfo {
    var text = ""
    var textColor = ""
    var textColorNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
        }
    }

    return TextInfo(text, textColor, textColorNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForToast")
public fun Toast?.orDefault(): bilibili.pgc.gateway.player.v2.Toast = this ?: Toast.defaultInstance

private fun Toast.protoMergeImpl(plus: pbandk.Message?): Toast = (plus as? Toast)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        toastText = toastText?.plus(plus.toastText) ?: plus.toastText,
        report = report?.plus(plus.report) ?: plus.report,
        orderReportParams = orderReportParams + plus.orderReportParams,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Toast.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Toast {
    var text = ""
    var button: bilibili.pgc.gateway.player.v2.ButtonInfo? = null
    var showStyleType = 0
    var icon = ""
    var toastText: bilibili.pgc.gateway.player.v2.TextInfo? = null
    var report: bilibili.pgc.gateway.player.v2.Report? = null
    var orderReportParams: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> button = _fieldValue as bilibili.pgc.gateway.player.v2.ButtonInfo
            3 -> showStyleType = _fieldValue as Int
            4 -> icon = _fieldValue as String
            5 -> toastText = _fieldValue as bilibili.pgc.gateway.player.v2.TextInfo
            6 -> report = _fieldValue as bilibili.pgc.gateway.player.v2.Report
            7 -> orderReportParams = (orderReportParams ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return Toast(text, button, showStyleType, icon,
        toastText, report, pbandk.MessageMap.Builder.fixed(orderReportParams), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForToastOrderReportParamsEntry")
public fun Toast.OrderReportParamsEntry?.orDefault(): bilibili.pgc.gateway.player.v2.Toast.OrderReportParamsEntry = this ?: Toast.OrderReportParamsEntry.defaultInstance

private fun Toast.OrderReportParamsEntry.protoMergeImpl(plus: pbandk.Message?): Toast.OrderReportParamsEntry = (plus as? Toast.OrderReportParamsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Toast.OrderReportParamsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Toast.OrderReportParamsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return Toast.OrderReportParamsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserStatus")
public fun UserStatus?.orDefault(): bilibili.pgc.gateway.player.v2.UserStatus = this ?: UserStatus.defaultInstance

private fun UserStatus.protoMergeImpl(plus: pbandk.Message?): UserStatus = (plus as? UserStatus)?.let {
    it.copy(
        watchProgress = watchProgress?.plus(plus.watchProgress) ?: plus.watchProgress,
        aidWatchProgress = aidWatchProgress?.plus(plus.aidWatchProgress) ?: plus.aidWatchProgress,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserStatus.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserStatus {
    var payCheck = false
    var sponsor = false
    var watchProgress: bilibili.pgc.gateway.player.v2.WatchProgress? = null
    var aidWatchProgress: bilibili.pgc.gateway.player.v2.WatchProgress? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> payCheck = _fieldValue as Boolean
            2 -> sponsor = _fieldValue as Boolean
            3 -> watchProgress = _fieldValue as bilibili.pgc.gateway.player.v2.WatchProgress
            4 -> aidWatchProgress = _fieldValue as bilibili.pgc.gateway.player.v2.WatchProgress
        }
    }

    return UserStatus(payCheck, sponsor, watchProgress, aidWatchProgress, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoInfo")
public fun VideoInfo?.orDefault(): bilibili.pgc.gateway.player.v2.VideoInfo = this ?: VideoInfo.defaultInstance

private fun VideoInfo.protoMergeImpl(plus: pbandk.Message?): VideoInfo = (plus as? VideoInfo)?.let {
    it.copy(
        streamList = streamList + plus.streamList,
        dashAudio = dashAudio + plus.dashAudio,
        dolby = dolby?.plus(plus.dolby) ?: plus.dolby,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoInfo {
    var quality = 0
    var format = ""
    var timelength = 0L
    var videoCodecid = 0
    var streamList: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.Stream>? = null
    var dashAudio: pbandk.ListWithSize.Builder<bilibili.pgc.gateway.player.v2.DashItem>? = null
    var dolby: bilibili.pgc.gateway.player.v2.DolbyItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> timelength = _fieldValue as Long
            4 -> videoCodecid = _fieldValue as Int
            5 -> streamList = (streamList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.Stream> }
            6 -> dashAudio = (dashAudio ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.pgc.gateway.player.v2.DashItem> }
            7 -> dolby = _fieldValue as bilibili.pgc.gateway.player.v2.DolbyItem
        }
    }

    return VideoInfo(quality, format, timelength, videoCodecid,
        pbandk.ListWithSize.Builder.fixed(streamList), pbandk.ListWithSize.Builder.fixed(dashAudio), dolby, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewInfo")
public fun ViewInfo?.orDefault(): bilibili.pgc.gateway.player.v2.ViewInfo = this ?: ViewInfo.defaultInstance

private fun ViewInfo.protoMergeImpl(plus: pbandk.Message?): ViewInfo = (plus as? ViewInfo)?.let {
    it.copy(
        dialog = dialog?.plus(plus.dialog) ?: plus.dialog,
        toast = toast?.plus(plus.toast) ?: plus.toast,
        couponInfo = couponInfo?.plus(plus.couponInfo) ?: plus.couponInfo,
        demandNoPayEpids = demandNoPayEpids + plus.demandNoPayEpids,
        endPage = endPage?.plus(plus.endPage) ?: plus.endPage,
        expConfig = expConfig + plus.expConfig,
        popWin = popWin?.plus(plus.popWin) ?: plus.popWin,
        tryWatchPromptBar = tryWatchPromptBar?.plus(plus.tryWatchPromptBar) ?: plus.tryWatchPromptBar,
        payTip = payTip?.plus(plus.payTip) ?: plus.payTip,
        highDefinitionTrialInfo = highDefinitionTrialInfo?.plus(plus.highDefinitionTrialInfo) ?: plus.highDefinitionTrialInfo,
        extDialog = extDialog + plus.extDialog,
        animation = animation?.plus(plus.animation) ?: plus.animation,
        extToast = extToast + plus.extToast,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewInfo {
    var dialog: bilibili.pgc.gateway.player.v2.Dialog? = null
    var toast: bilibili.pgc.gateway.player.v2.Toast? = null
    var couponInfo: bilibili.pgc.gateway.player.v2.CouponInfo? = null
    var demandNoPayEpids: pbandk.ListWithSize.Builder<Long>? = null
    var endPage: bilibili.pgc.gateway.player.v2.EndPage? = null
    var expConfig: pbandk.MessageMap.Builder<String, Boolean>? = null
    var popWin: bilibili.pgc.gateway.player.v2.PopWin? = null
    var tryWatchPromptBar: bilibili.pgc.gateway.player.v2.PromptBar? = null
    var payTip: bilibili.pgc.gateway.player.v2.PayTip? = null
    var highDefinitionTrialInfo: bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo? = null
    var extDialog: pbandk.MessageMap.Builder<String, bilibili.pgc.gateway.player.v2.Dialog?>? = null
    var animation: bilibili.pgc.gateway.player.v2.Animation? = null
    var extToast: pbandk.MessageMap.Builder<String, bilibili.pgc.gateway.player.v2.Toast?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dialog = _fieldValue as bilibili.pgc.gateway.player.v2.Dialog
            2 -> toast = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
            3 -> couponInfo = _fieldValue as bilibili.pgc.gateway.player.v2.CouponInfo
            4 -> demandNoPayEpids = (demandNoPayEpids ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            5 -> endPage = _fieldValue as bilibili.pgc.gateway.player.v2.EndPage
            6 -> expConfig = (expConfig ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Boolean>> }
            7 -> popWin = _fieldValue as bilibili.pgc.gateway.player.v2.PopWin
            8 -> tryWatchPromptBar = _fieldValue as bilibili.pgc.gateway.player.v2.PromptBar
            9 -> payTip = _fieldValue as bilibili.pgc.gateway.player.v2.PayTip
            10 -> highDefinitionTrialInfo = _fieldValue as bilibili.pgc.gateway.player.v2.HighDefinitionTrialInfo
            11 -> extDialog = (extDialog ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.pgc.gateway.player.v2.Dialog?>> }
            12 -> animation = _fieldValue as bilibili.pgc.gateway.player.v2.Animation
            13 -> extToast = (extToast ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.pgc.gateway.player.v2.Toast?>> }
        }
    }

    return ViewInfo(dialog, toast, couponInfo, pbandk.ListWithSize.Builder.fixed(demandNoPayEpids),
        endPage, pbandk.MessageMap.Builder.fixed(expConfig), popWin, tryWatchPromptBar,
        payTip, highDefinitionTrialInfo, pbandk.MessageMap.Builder.fixed(extDialog), animation,
        pbandk.MessageMap.Builder.fixed(extToast), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewInfoExpConfigEntry")
public fun ViewInfo.ExpConfigEntry?.orDefault(): bilibili.pgc.gateway.player.v2.ViewInfo.ExpConfigEntry = this ?: ViewInfo.ExpConfigEntry.defaultInstance

private fun ViewInfo.ExpConfigEntry.protoMergeImpl(plus: pbandk.Message?): ViewInfo.ExpConfigEntry = (plus as? ViewInfo.ExpConfigEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewInfo.ExpConfigEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewInfo.ExpConfigEntry {
    var key = ""
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Boolean
        }
    }

    return ViewInfo.ExpConfigEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewInfoExtDialogEntry")
public fun ViewInfo.ExtDialogEntry?.orDefault(): bilibili.pgc.gateway.player.v2.ViewInfo.ExtDialogEntry = this ?: ViewInfo.ExtDialogEntry.defaultInstance

private fun ViewInfo.ExtDialogEntry.protoMergeImpl(plus: pbandk.Message?): ViewInfo.ExtDialogEntry = (plus as? ViewInfo.ExtDialogEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewInfo.ExtDialogEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewInfo.ExtDialogEntry {
    var key = ""
    var value: bilibili.pgc.gateway.player.v2.Dialog? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.pgc.gateway.player.v2.Dialog
        }
    }

    return ViewInfo.ExtDialogEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewInfoExtToastEntry")
public fun ViewInfo.ExtToastEntry?.orDefault(): bilibili.pgc.gateway.player.v2.ViewInfo.ExtToastEntry = this ?: ViewInfo.ExtToastEntry.defaultInstance

private fun ViewInfo.ExtToastEntry.protoMergeImpl(plus: pbandk.Message?): ViewInfo.ExtToastEntry = (plus as? ViewInfo.ExtToastEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewInfo.ExtToastEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewInfo.ExtToastEntry {
    var key = ""
    var value: bilibili.pgc.gateway.player.v2.Toast? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
        }
    }

    return ViewInfo.ExtToastEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWatchProgress")
public fun WatchProgress?.orDefault(): bilibili.pgc.gateway.player.v2.WatchProgress = this ?: WatchProgress.defaultInstance

private fun WatchProgress.protoMergeImpl(plus: pbandk.Message?): WatchProgress = (plus as? WatchProgress)?.let {
    it.copy(
        toast = toast?.plus(plus.toast) ?: plus.toast,
        toastWithoutTime = toastWithoutTime?.plus(plus.toastWithoutTime) ?: plus.toastWithoutTime,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WatchProgress.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WatchProgress {
    var lastEpId = 0
    var lastEpIndex = ""
    var progress = 0L
    var lastPlayCid = 0L
    var toast: bilibili.pgc.gateway.player.v2.Toast? = null
    var toastWithoutTime: bilibili.pgc.gateway.player.v2.Toast? = null
    var lastPlayAid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lastEpId = _fieldValue as Int
            2 -> lastEpIndex = _fieldValue as String
            3 -> progress = _fieldValue as Long
            4 -> lastPlayCid = _fieldValue as Long
            5 -> toast = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
            6 -> toastWithoutTime = _fieldValue as bilibili.pgc.gateway.player.v2.Toast
            7 -> lastPlayAid = _fieldValue as Long
        }
    }

    return WatchProgress(lastEpId, lastEpIndex, progress, lastPlayCid,
        toast, toastWithoutTime, lastPlayAid, unknownFields)
}
