@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.playurl.v1

@pbandk.Export
public sealed class Business(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.Business && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Business.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : Business(0, "UNKNOWN")
    public object STORY : Business(1, "STORY")
    public class UNRECOGNIZED(value: Int) : Business(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.Business> {
        public val values: List<bilibili.app.playurl.v1.Business> by lazy { listOf(UNKNOWN, STORY) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.Business = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.Business = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Business with name: $name")
    }
}

@pbandk.Export
public sealed class CodeType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.CodeType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CodeType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NOCODE : CodeType(0, "NOCODE")
    public object CODE264 : CodeType(1, "CODE264")
    public object CODE265 : CodeType(2, "CODE265")
    public object CODEAV1 : CodeType(3, "CODEAV1")
    public class UNRECOGNIZED(value: Int) : CodeType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.CodeType> {
        public val values: List<bilibili.app.playurl.v1.CodeType> by lazy { listOf(NOCODE, CODE264, CODE265, CODEAV1) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.CodeType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.CodeType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CodeType with name: $name")
    }
}

@pbandk.Export
public sealed class ConfType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.ConfType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ConfType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NO_TYPE : ConfType(0, "NoType")
    public object FLIPCONF : ConfType(1, "FLIPCONF")
    public object CASTCONF : ConfType(2, "CASTCONF")
    public object FEEDBACK : ConfType(3, "FEEDBACK")
    public object SUBTITLE : ConfType(4, "SUBTITLE")
    public object PLAYBACKRATE : ConfType(5, "PLAYBACKRATE")
    public object TIMEUP : ConfType(6, "TIMEUP")
    public object PLAYBACKMODE : ConfType(7, "PLAYBACKMODE")
    public object SCALEMODE : ConfType(8, "SCALEMODE")
    public object BACKGROUNDPLAY : ConfType(9, "BACKGROUNDPLAY")
    public object LIKE : ConfType(10, "LIKE")
    public object DISLIKE : ConfType(11, "DISLIKE")
    public object COIN : ConfType(12, "COIN")
    public object ELEC : ConfType(13, "ELEC")
    public object SHARE : ConfType(14, "SHARE")
    public object SCREENSHOT : ConfType(15, "SCREENSHOT")
    public object LOCKSCREEN : ConfType(16, "LOCKSCREEN")
    public object RECOMMEND : ConfType(17, "RECOMMEND")
    public object PLAYBACKSPEED : ConfType(18, "PLAYBACKSPEED")
    public object DEFINITION : ConfType(19, "DEFINITION")
    public object SELECTIONS : ConfType(20, "SELECTIONS")
    public object NEXT : ConfType(21, "NEXT")
    public object EDITDM : ConfType(22, "EDITDM")
    public object SMALLWINDOW : ConfType(23, "SMALLWINDOW")
    public object SHAKE : ConfType(24, "SHAKE")
    public object OUTERDM : ConfType(25, "OUTERDM")
    public object INNERDM : ConfType(26, "INNERDM")
    public object PANORAMA : ConfType(27, "PANORAMA")
    public object DOLBY : ConfType(28, "DOLBY")
    public object COLORFILTER : ConfType(29, "COLORFILTER")
    public object LOSSLESS : ConfType(30, "LOSSLESS")
    public class UNRECOGNIZED(value: Int) : ConfType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.ConfType> {
        public val values: List<bilibili.app.playurl.v1.ConfType> by lazy { listOf(NO_TYPE, FLIPCONF, CASTCONF, FEEDBACK, SUBTITLE, PLAYBACKRATE, TIMEUP, PLAYBACKMODE, SCALEMODE, BACKGROUNDPLAY, LIKE, DISLIKE, COIN, ELEC, SHARE, SCREENSHOT, LOCKSCREEN, RECOMMEND, PLAYBACKSPEED, DEFINITION, SELECTIONS, NEXT, EDITDM, SMALLWINDOW, SHAKE, OUTERDM, INNERDM, PANORAMA, DOLBY, COLORFILTER, LOSSLESS) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.ConfType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.ConfType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ConfType with name: $name")
    }
}

@pbandk.Export
public sealed class Group(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.Group && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Group.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN_GROUP : Group(0, "UnknownGroup")
    public object A : Group(1, "A")
    public object B : Group(2, "B")
    public object C : Group(3, "C")
    public class UNRECOGNIZED(value: Int) : Group(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.Group> {
        public val values: List<bilibili.app.playurl.v1.Group> by lazy { listOf(UNKNOWN_GROUP, A, B, C) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.Group = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.Group = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Group with name: $name")
    }
}

@pbandk.Export
public sealed class PlayErr(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.PlayErr && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PlayErr.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NO_ERR : PlayErr(0, "NoErr")
    public object WITH_MULTI_DEVICE_LOGIN_ERR : PlayErr(1, "WithMultiDeviceLoginErr")
    public class UNRECOGNIZED(value: Int) : PlayErr(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.PlayErr> {
        public val values: List<bilibili.app.playurl.v1.PlayErr> by lazy { listOf(NO_ERR, WITH_MULTI_DEVICE_LOGIN_ERR) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.PlayErr = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.PlayErr = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PlayErr with name: $name")
    }
}

@pbandk.Export
public sealed class PlayLimitCode(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.PlayLimitCode && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PlayLimitCode.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object PLCUNKOWN : PlayLimitCode(0, "PLCUnkown")
    public object PLCUGC_NOT_PAYED : PlayLimitCode(1, "PLCUgcNotPayed")
    public object PLCCHARGING_PLUS_NOT_PASS : PlayLimitCode(2, "PLCChargingPlusNotPass")
    public object PLCCHARGING_PLUS_UPGRADE : PlayLimitCode(3, "PLCChargingPlusUpgrade")
    public class UNRECOGNIZED(value: Int) : PlayLimitCode(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.PlayLimitCode> {
        public val values: List<bilibili.app.playurl.v1.PlayLimitCode> by lazy { listOf(PLCUNKOWN, PLCUGC_NOT_PAYED, PLCCHARGING_PLUS_NOT_PASS, PLCCHARGING_PLUS_UPGRADE) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.PlayLimitCode = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.PlayLimitCode = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PlayLimitCode with name: $name")
    }
}

@pbandk.Export
public sealed class VideoType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.VideoType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "VideoType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : VideoType(0, "Unknown")
    public object FLV : VideoType(1, "FLV")
    public object DASH : VideoType(2, "DASH")
    public object MP4 : VideoType(3, "MP4")
    public class UNRECOGNIZED(value: Int) : VideoType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.VideoType> {
        public val values: List<bilibili.app.playurl.v1.VideoType> by lazy { listOf(UNKNOWN, FLV, DASH, MP4) }
        override fun fromValue(value: Int): bilibili.app.playurl.v1.VideoType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.playurl.v1.VideoType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No VideoType with name: $name")
    }
}

@pbandk.Export
public data class AB(
    val glance: bilibili.app.playurl.v1.Glance? = null,
    val group: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.AB = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.AB> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.AB> {
        public val defaultInstance: bilibili.app.playurl.v1.AB by lazy { bilibili.app.playurl.v1.AB() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.AB = bilibili.app.playurl.v1.AB.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.AB> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.AB",
            messageClass = bilibili.app.playurl.v1.AB::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "glance",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.Glance.Companion),
                        jsonName = "glance",
                        value = bilibili.app.playurl.v1.AB::glance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "group",
                        value = bilibili.app.playurl.v1.AB::group
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ArcConf(
    val isSupport: Boolean = false,
    val disabled: Boolean = false,
    val extraContent: bilibili.app.playurl.v1.ExtraContent? = null,
    val unsupportScene: List<Long> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ArcConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ArcConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ArcConf> {
        public val defaultInstance: bilibili.app.playurl.v1.ArcConf by lazy { bilibili.app.playurl.v1.ArcConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ArcConf = bilibili.app.playurl.v1.ArcConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ArcConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ArcConf",
            messageClass = bilibili.app.playurl.v1.ArcConf::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_support",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isSupport",
                        value = bilibili.app.playurl.v1.ArcConf::isSupport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disabled",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "disabled",
                        value = bilibili.app.playurl.v1.ArcConf::disabled
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ExtraContent.Companion),
                        jsonName = "extraContent",
                        value = bilibili.app.playurl.v1.ArcConf::extraContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unsupport_scene",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "unsupportScene",
                        value = bilibili.app.playurl.v1.ArcConf::unsupportScene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Chronos(
    val md5: String = "",
    val file: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.Chronos = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Chronos> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.Chronos> {
        public val defaultInstance: bilibili.app.playurl.v1.Chronos by lazy { bilibili.app.playurl.v1.Chronos() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.Chronos = bilibili.app.playurl.v1.Chronos.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Chronos> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.Chronos",
            messageClass = bilibili.app.playurl.v1.Chronos::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.playurl.v1.Chronos::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "file",
                        value = bilibili.app.playurl.v1.Chronos::file
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ButtonStyle(
    val text: String = "",
    val textColor: String = "",
    val bgColor: String = "",
    val jumpLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ButtonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ButtonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ButtonStyle> {
        public val defaultInstance: bilibili.app.playurl.v1.ButtonStyle by lazy { bilibili.app.playurl.v1.ButtonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ButtonStyle = bilibili.app.playurl.v1.ButtonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ButtonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ButtonStyle",
            messageClass = bilibili.app.playurl.v1.ButtonStyle::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.playurl.v1.ButtonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.playurl.v1.ButtonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.playurl.v1.ButtonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpLink",
                        value = bilibili.app.playurl.v1.ButtonStyle::jumpLink
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CloudConf(
    val show: Boolean = false,
    val confType: bilibili.app.playurl.v1.ConfType = bilibili.app.playurl.v1.ConfType.fromValue(0),
    val fieldValue: bilibili.app.playurl.v1.FieldValue? = null,
    val confValue: bilibili.app.playurl.v1.ConfValue? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.CloudConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.CloudConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.CloudConf> {
        public val defaultInstance: bilibili.app.playurl.v1.CloudConf by lazy { bilibili.app.playurl.v1.CloudConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.CloudConf = bilibili.app.playurl.v1.CloudConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.CloudConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.CloudConf",
            messageClass = bilibili.app.playurl.v1.CloudConf::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.app.playurl.v1.CloudConf::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "conf_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.ConfType.Companion),
                        jsonName = "confType",
                        value = bilibili.app.playurl.v1.CloudConf::confType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "field_value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.FieldValue.Companion),
                        jsonName = "fieldValue",
                        value = bilibili.app.playurl.v1.CloudConf::fieldValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "conf_value",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ConfValue.Companion),
                        jsonName = "confValue",
                        value = bilibili.app.playurl.v1.CloudConf::confValue
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ConfValue(
    val value: Value<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Value<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class SwitchVal(switchVal: Boolean = false) : Value<Boolean>(switchVal)
        public class SelectedVal(selectedVal: Long = 0L) : Value<Long>(selectedVal)
    }

    val switchVal: Boolean?
        get() = (value as? Value.SwitchVal)?.value
    val selectedVal: Long?
        get() = (value as? Value.SelectedVal)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ConfValue = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ConfValue> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ConfValue> {
        public val defaultInstance: bilibili.app.playurl.v1.ConfValue by lazy { bilibili.app.playurl.v1.ConfValue() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ConfValue = bilibili.app.playurl.v1.ConfValue.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ConfValue> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ConfValue",
            messageClass = bilibili.app.playurl.v1.ConfValue::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switch_val",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(hasPresence = true),
                        oneofMember = true,
                        jsonName = "switchVal",
                        value = bilibili.app.playurl.v1.ConfValue::switchVal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_val",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(hasPresence = true),
                        oneofMember = true,
                        jsonName = "selectedVal",
                        value = bilibili.app.playurl.v1.ConfValue::selectedVal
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.DashItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DashItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.DashItem> {
        public val defaultInstance: bilibili.app.playurl.v1.DashItem by lazy { bilibili.app.playurl.v1.DashItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.DashItem = bilibili.app.playurl.v1.DashItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DashItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.DashItem",
            messageClass = bilibili.app.playurl.v1.DashItem::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "id",
                        value = bilibili.app.playurl.v1.DashItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "baseUrl",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseUrl",
                        value = bilibili.app.playurl.v1.DashItem::baseUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.app.playurl.v1.DashItem::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bandwidth",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "bandwidth",
                        value = bilibili.app.playurl.v1.DashItem::bandwidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "codecid",
                        value = bilibili.app.playurl.v1.DashItem::codecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.playurl.v1.DashItem::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.app.playurl.v1.DashItem::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "frame_rate",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "frameRate",
                        value = bilibili.app.playurl.v1.DashItem::frameRate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "widevine_pssh",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "widevinePssh",
                        value = bilibili.app.playurl.v1.DashItem::widevinePssh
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.DashVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DashVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.DashVideo> {
        public val defaultInstance: bilibili.app.playurl.v1.DashVideo by lazy { bilibili.app.playurl.v1.DashVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.DashVideo = bilibili.app.playurl.v1.DashVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DashVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.DashVideo",
            messageClass = bilibili.app.playurl.v1.DashVideo::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseUrl",
                        value = bilibili.app.playurl.v1.DashVideo::baseUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.app.playurl.v1.DashVideo::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bandwidth",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "bandwidth",
                        value = bilibili.app.playurl.v1.DashVideo::bandwidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "codecid",
                        value = bilibili.app.playurl.v1.DashVideo::codecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.playurl.v1.DashVideo::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.app.playurl.v1.DashVideo::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audioId",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "audioId",
                        value = bilibili.app.playurl.v1.DashVideo::audioId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_rexcode",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noRexcode",
                        value = bilibili.app.playurl.v1.DashVideo::noRexcode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "frame_rate",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "frameRate",
                        value = bilibili.app.playurl.v1.DashVideo::frameRate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.app.playurl.v1.DashVideo::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.app.playurl.v1.DashVideo::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "widevine_pssh",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "widevinePssh",
                        value = bilibili.app.playurl.v1.DashVideo::widevinePssh
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DolbyItem(
    val type: bilibili.app.playurl.v1.DolbyItem.Type = bilibili.app.playurl.v1.DolbyItem.Type.fromValue(0),
    val audio: bilibili.app.playurl.v1.DashItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.DolbyItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DolbyItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.DolbyItem> {
        public val defaultInstance: bilibili.app.playurl.v1.DolbyItem by lazy { bilibili.app.playurl.v1.DolbyItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.DolbyItem = bilibili.app.playurl.v1.DolbyItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.DolbyItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.DolbyItem",
            messageClass = bilibili.app.playurl.v1.DolbyItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.DolbyItem.Type.Companion),
                        jsonName = "type",
                        value = bilibili.app.playurl.v1.DolbyItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashItem.Companion),
                        jsonName = "audio",
                        value = bilibili.app.playurl.v1.DolbyItem::audio
                    )
                )
            }
        )
    }

    public sealed class Type(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.playurl.v1.DolbyItem.Type && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "DolbyItem.Type.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object NONE : Type(0, "NONE")
        public object COMMON : Type(1, "COMMON")
        public object ATMOS : Type(2, "ATMOS")
        public class UNRECOGNIZED(value: Int) : Type(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.app.playurl.v1.DolbyItem.Type> {
            public val values: List<bilibili.app.playurl.v1.DolbyItem.Type> by lazy { listOf(NONE, COMMON, ATMOS) }
            override fun fromValue(value: Int): bilibili.app.playurl.v1.DolbyItem.Type = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.app.playurl.v1.DolbyItem.Type = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Type with name: $name")
        }
    }
}

@pbandk.Export
public data class Event(
    val shake: bilibili.app.playurl.v1.Shake? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.Event = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Event> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.Event> {
        public val defaultInstance: bilibili.app.playurl.v1.Event by lazy { bilibili.app.playurl.v1.Event() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.Event = bilibili.app.playurl.v1.Event.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Event> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.Event",
            messageClass = bilibili.app.playurl.v1.Event::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shake",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.Shake.Companion),
                        jsonName = "shake",
                        value = bilibili.app.playurl.v1.Event::shake
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtraContent(
    val disabledReason: String = "",
    val disabledCode: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ExtraContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ExtraContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ExtraContent> {
        public val defaultInstance: bilibili.app.playurl.v1.ExtraContent by lazy { bilibili.app.playurl.v1.ExtraContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ExtraContent = bilibili.app.playurl.v1.ExtraContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ExtraContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ExtraContent",
            messageClass = bilibili.app.playurl.v1.ExtraContent::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disabled_reason",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "disabledReason",
                        value = bilibili.app.playurl.v1.ExtraContent::disabledReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disabled_code",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "disabledCode",
                        value = bilibili.app.playurl.v1.ExtraContent::disabledCode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FieldValue(
    val value: Value<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Value<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Switch(switch: Boolean = false) : Value<Boolean>(switch)
    }

    val switch: Boolean?
        get() = (value as? Value.Switch)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.FieldValue = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.FieldValue> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.FieldValue> {
        public val defaultInstance: bilibili.app.playurl.v1.FieldValue by lazy { bilibili.app.playurl.v1.FieldValue() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.FieldValue = bilibili.app.playurl.v1.FieldValue.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.FieldValue> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.FieldValue",
            messageClass = bilibili.app.playurl.v1.FieldValue::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(hasPresence = true),
                        oneofMember = true,
                        jsonName = "switch",
                        value = bilibili.app.playurl.v1.FieldValue::switch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FormatDescription(
    val quality: Int = 0,
    val format: String = "",
    val description: String = "",
    val newDescription: String = "",
    val displayDesc: String = "",
    val superscript: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.FormatDescription = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.FormatDescription> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.FormatDescription> {
        public val defaultInstance: bilibili.app.playurl.v1.FormatDescription by lazy { bilibili.app.playurl.v1.FormatDescription() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.FormatDescription = bilibili.app.playurl.v1.FormatDescription.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.FormatDescription> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.FormatDescription",
            messageClass = bilibili.app.playurl.v1.FormatDescription::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "quality",
                        value = bilibili.app.playurl.v1.FormatDescription::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.playurl.v1.FormatDescription::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.app.playurl.v1.FormatDescription::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_description",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "newDescription",
                        value = bilibili.app.playurl.v1.FormatDescription::newDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayDesc",
                        value = bilibili.app.playurl.v1.FormatDescription::displayDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "superscript",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "superscript",
                        value = bilibili.app.playurl.v1.FormatDescription::superscript
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Glance(
    val canWatch: Boolean = false,
    val times: Long = 0L,
    val duration: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.Glance = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Glance> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.Glance> {
        public val defaultInstance: bilibili.app.playurl.v1.Glance by lazy { bilibili.app.playurl.v1.Glance() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.Glance = bilibili.app.playurl.v1.Glance.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Glance> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.Glance",
            messageClass = bilibili.app.playurl.v1.Glance::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_watch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "canWatch",
                        value = bilibili.app.playurl.v1.Glance::canWatch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "times",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "times",
                        value = bilibili.app.playurl.v1.Glance::times
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.playurl.v1.Glance::duration
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LossLessItem(
    val isLosslessAudio: Boolean = false,
    val audio: bilibili.app.playurl.v1.DashItem? = null,
    val needVip: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.LossLessItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.LossLessItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.LossLessItem> {
        public val defaultInstance: bilibili.app.playurl.v1.LossLessItem by lazy { bilibili.app.playurl.v1.LossLessItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.LossLessItem = bilibili.app.playurl.v1.LossLessItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.LossLessItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.LossLessItem",
            messageClass = bilibili.app.playurl.v1.LossLessItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_lossless_audio",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLosslessAudio",
                        value = bilibili.app.playurl.v1.LossLessItem::isLosslessAudio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashItem.Companion),
                        jsonName = "audio",
                        value = bilibili.app.playurl.v1.LossLessItem::audio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_vip",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needVip",
                        value = bilibili.app.playurl.v1.LossLessItem::needVip
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayAbilityConf(
    val backgroundPlayConf: bilibili.app.playurl.v1.CloudConf? = null,
    val flipConf: bilibili.app.playurl.v1.CloudConf? = null,
    val castConf: bilibili.app.playurl.v1.CloudConf? = null,
    val feedbackConf: bilibili.app.playurl.v1.CloudConf? = null,
    val subtitleConf: bilibili.app.playurl.v1.CloudConf? = null,
    val playbackRateConf: bilibili.app.playurl.v1.CloudConf? = null,
    val timeUpConf: bilibili.app.playurl.v1.CloudConf? = null,
    val playbackModeConf: bilibili.app.playurl.v1.CloudConf? = null,
    val scaleModeConf: bilibili.app.playurl.v1.CloudConf? = null,
    val likeConf: bilibili.app.playurl.v1.CloudConf? = null,
    val dislikeConf: bilibili.app.playurl.v1.CloudConf? = null,
    val coinConf: bilibili.app.playurl.v1.CloudConf? = null,
    val elecConf: bilibili.app.playurl.v1.CloudConf? = null,
    val shareConf: bilibili.app.playurl.v1.CloudConf? = null,
    val screenShotConf: bilibili.app.playurl.v1.CloudConf? = null,
    val lockScreenConf: bilibili.app.playurl.v1.CloudConf? = null,
    val recommendConf: bilibili.app.playurl.v1.CloudConf? = null,
    val playbackSpeedConf: bilibili.app.playurl.v1.CloudConf? = null,
    val definitionConf: bilibili.app.playurl.v1.CloudConf? = null,
    val selectionsConf: bilibili.app.playurl.v1.CloudConf? = null,
    val nextConf: bilibili.app.playurl.v1.CloudConf? = null,
    val editDmConf: bilibili.app.playurl.v1.CloudConf? = null,
    val smallWindowConf: bilibili.app.playurl.v1.CloudConf? = null,
    val shakeConf: bilibili.app.playurl.v1.CloudConf? = null,
    val outerDmConf: bilibili.app.playurl.v1.CloudConf? = null,
    val innerDmDisable: bilibili.app.playurl.v1.CloudConf? = null,
    val innerDmConf: bilibili.app.playurl.v1.CloudConf? = null,
    val dolbyConf: bilibili.app.playurl.v1.CloudConf? = null,
    val colorFilterConf: bilibili.app.playurl.v1.CloudConf? = null,
    val lossLessConf: bilibili.app.playurl.v1.CloudConf? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayAbilityConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayAbilityConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayAbilityConf> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayAbilityConf by lazy { bilibili.app.playurl.v1.PlayAbilityConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayAbilityConf = bilibili.app.playurl.v1.PlayAbilityConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayAbilityConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayAbilityConf",
            messageClass = bilibili.app.playurl.v1.PlayAbilityConf::class,
            messageCompanion = this,
            fields = buildList(30) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_play_conf",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "backgroundPlayConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::backgroundPlayConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flip_conf",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "flipConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::flipConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cast_conf",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "castConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::castConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedback_conf",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "feedbackConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::feedbackConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_conf",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "subtitleConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::subtitleConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_rate_conf",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "playbackRateConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::playbackRateConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_up_conf",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "timeUpConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::timeUpConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_mode_conf",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "playbackModeConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::playbackModeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scale_mode_conf",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "scaleModeConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::scaleModeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_conf",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "likeConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::likeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_conf",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "dislikeConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::dislikeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin_conf",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "coinConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::coinConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_conf",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "elecConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::elecConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_conf",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "shareConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::shareConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_shot_conf",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "screenShotConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::screenShotConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lock_screen_conf",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "lockScreenConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::lockScreenConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recommend_conf",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "recommendConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::recommendConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_speed_conf",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "playbackSpeedConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::playbackSpeedConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "definition_conf",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "definitionConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::definitionConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selections_conf",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "selectionsConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::selectionsConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_conf",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "nextConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::nextConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edit_dm_conf",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "editDmConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::editDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_window_conf",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "smallWindowConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::smallWindowConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shake_conf",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "shakeConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::shakeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "outer_dm_conf",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "outerDmConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::outerDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "innerDmDisable",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "innerDmDisable",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::innerDmDisable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inner_dm_conf",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "innerDmConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::innerDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dolby_conf",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "dolbyConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::dolbyConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_filter_conf",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "colorFilterConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::colorFilterConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "loss_less_conf",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.CloudConf.Companion),
                        jsonName = "lossLessConf",
                        value = bilibili.app.playurl.v1.PlayAbilityConf::lossLessConf
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayArcConf(
    val backgroundPlayConf: bilibili.app.playurl.v1.ArcConf? = null,
    val flipConf: bilibili.app.playurl.v1.ArcConf? = null,
    val castConf: bilibili.app.playurl.v1.ArcConf? = null,
    val feedbackConf: bilibili.app.playurl.v1.ArcConf? = null,
    val subtitleConf: bilibili.app.playurl.v1.ArcConf? = null,
    val playbackRateConf: bilibili.app.playurl.v1.ArcConf? = null,
    val timeUpConf: bilibili.app.playurl.v1.ArcConf? = null,
    val playbackModeConf: bilibili.app.playurl.v1.ArcConf? = null,
    val scaleModeConf: bilibili.app.playurl.v1.ArcConf? = null,
    val likeConf: bilibili.app.playurl.v1.ArcConf? = null,
    val dislikeConf: bilibili.app.playurl.v1.ArcConf? = null,
    val coinConf: bilibili.app.playurl.v1.ArcConf? = null,
    val elecConf: bilibili.app.playurl.v1.ArcConf? = null,
    val shareConf: bilibili.app.playurl.v1.ArcConf? = null,
    val screenShotConf: bilibili.app.playurl.v1.ArcConf? = null,
    val lockScreenConf: bilibili.app.playurl.v1.ArcConf? = null,
    val recommendConf: bilibili.app.playurl.v1.ArcConf? = null,
    val playbackSpeedConf: bilibili.app.playurl.v1.ArcConf? = null,
    val definitionConf: bilibili.app.playurl.v1.ArcConf? = null,
    val selectionsConf: bilibili.app.playurl.v1.ArcConf? = null,
    val nextConf: bilibili.app.playurl.v1.ArcConf? = null,
    val editDmConf: bilibili.app.playurl.v1.ArcConf? = null,
    val smallWindowConf: bilibili.app.playurl.v1.ArcConf? = null,
    val shakeConf: bilibili.app.playurl.v1.ArcConf? = null,
    val outerDmConf: bilibili.app.playurl.v1.ArcConf? = null,
    val innerDmConf: bilibili.app.playurl.v1.ArcConf? = null,
    val panoramaConf: bilibili.app.playurl.v1.ArcConf? = null,
    val dolbyConf: bilibili.app.playurl.v1.ArcConf? = null,
    val screenRecordingConf: bilibili.app.playurl.v1.ArcConf? = null,
    val colorFilterConf: bilibili.app.playurl.v1.ArcConf? = null,
    val lossLessConf: bilibili.app.playurl.v1.ArcConf? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayArcConf = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayArcConf> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayArcConf> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayArcConf by lazy { bilibili.app.playurl.v1.PlayArcConf() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayArcConf = bilibili.app.playurl.v1.PlayArcConf.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayArcConf> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayArcConf",
            messageClass = bilibili.app.playurl.v1.PlayArcConf::class,
            messageCompanion = this,
            fields = buildList(31) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_play_conf",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "backgroundPlayConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::backgroundPlayConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flip_conf",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "flipConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::flipConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cast_conf",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "castConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::castConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedback_conf",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "feedbackConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::feedbackConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_conf",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "subtitleConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::subtitleConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_rate_conf",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "playbackRateConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::playbackRateConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_up_conf",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "timeUpConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::timeUpConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_mode_conf",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "playbackModeConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::playbackModeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scale_mode_conf",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "scaleModeConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::scaleModeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_conf",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "likeConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::likeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_conf",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "dislikeConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::dislikeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin_conf",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "coinConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::coinConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_conf",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "elecConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::elecConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_conf",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "shareConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::shareConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_shot_conf",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "screenShotConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::screenShotConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lock_screen_conf",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "lockScreenConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::lockScreenConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recommend_conf",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "recommendConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::recommendConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playback_speed_conf",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "playbackSpeedConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::playbackSpeedConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "definition_conf",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "definitionConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::definitionConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selections_conf",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "selectionsConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::selectionsConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_conf",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "nextConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::nextConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edit_dm_conf",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "editDmConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::editDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_window_conf",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "smallWindowConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::smallWindowConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "shake_conf",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "shakeConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::shakeConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "outer_dm_conf",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "outerDmConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::outerDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inner_dm_conf",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "innerDmConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::innerDmConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "panorama_conf",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "panoramaConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::panoramaConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dolby_conf",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "dolbyConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::dolbyConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "screen_recording_conf",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "screenRecordingConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::screenRecordingConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_filter_conf",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "colorFilterConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::colorFilterConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "loss_less_conf",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ArcConf.Companion),
                        jsonName = "lossLessConf",
                        value = bilibili.app.playurl.v1.PlayArcConf::lossLessConf
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayConfEditReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayConfEditReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfEditReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayConfEditReply> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayConfEditReply by lazy { bilibili.app.playurl.v1.PlayConfEditReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayConfEditReply = bilibili.app.playurl.v1.PlayConfEditReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfEditReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayConfEditReply",
            messageClass = bilibili.app.playurl.v1.PlayConfEditReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class PlayConfEditReq(
    val playConf: List<bilibili.app.playurl.v1.PlayConfState> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayConfEditReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfEditReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayConfEditReq> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayConfEditReq by lazy { bilibili.app.playurl.v1.PlayConfEditReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayConfEditReq = bilibili.app.playurl.v1.PlayConfEditReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfEditReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayConfEditReq",
            messageClass = bilibili.app.playurl.v1.PlayConfEditReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_conf",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.PlayConfState>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayConfState.Companion)),
                        jsonName = "playConf",
                        value = bilibili.app.playurl.v1.PlayConfEditReq::playConf
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayConfReply(
    val playConf: bilibili.app.playurl.v1.PlayAbilityConf? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayConfReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayConfReply> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayConfReply by lazy { bilibili.app.playurl.v1.PlayConfReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayConfReply = bilibili.app.playurl.v1.PlayConfReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayConfReply",
            messageClass = bilibili.app.playurl.v1.PlayConfReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_conf",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayAbilityConf.Companion),
                        jsonName = "playConf",
                        value = bilibili.app.playurl.v1.PlayConfReply::playConf
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayConfReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayConfReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayConfReq> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayConfReq by lazy { bilibili.app.playurl.v1.PlayConfReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayConfReq = bilibili.app.playurl.v1.PlayConfReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayConfReq",
            messageClass = bilibili.app.playurl.v1.PlayConfReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class PlayConfState(
    val confType: bilibili.app.playurl.v1.ConfType = bilibili.app.playurl.v1.ConfType.fromValue(0),
    val show: Boolean = false,
    val fieldValue: bilibili.app.playurl.v1.FieldValue? = null,
    val confValue: bilibili.app.playurl.v1.ConfValue? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayConfState = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfState> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayConfState> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayConfState by lazy { bilibili.app.playurl.v1.PlayConfState() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayConfState = bilibili.app.playurl.v1.PlayConfState.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayConfState> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayConfState",
            messageClass = bilibili.app.playurl.v1.PlayConfState::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "conf_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.ConfType.Companion),
                        jsonName = "confType",
                        value = bilibili.app.playurl.v1.PlayConfState::confType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.app.playurl.v1.PlayConfState::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "field_value",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.FieldValue.Companion),
                        jsonName = "fieldValue",
                        value = bilibili.app.playurl.v1.PlayConfState::fieldValue
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "conf_value",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ConfValue.Companion),
                        jsonName = "confValue",
                        value = bilibili.app.playurl.v1.PlayConfState::confValue
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayLimit(
    val code: bilibili.app.playurl.v1.PlayLimitCode = bilibili.app.playurl.v1.PlayLimitCode.fromValue(0),
    val message: String = "",
    val subMessage: String = "",
    val button: bilibili.app.playurl.v1.ButtonStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayLimit = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayLimit> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayLimit> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayLimit by lazy { bilibili.app.playurl.v1.PlayLimit() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayLimit = bilibili.app.playurl.v1.PlayLimit.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayLimit> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayLimit",
            messageClass = bilibili.app.playurl.v1.PlayLimit::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.PlayLimitCode.Companion),
                        jsonName = "code",
                        value = bilibili.app.playurl.v1.PlayLimit::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.playurl.v1.PlayLimit::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_message",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subMessage",
                        value = bilibili.app.playurl.v1.PlayLimit::subMessage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ButtonStyle.Companion),
                        jsonName = "button",
                        value = bilibili.app.playurl.v1.PlayLimit::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayURLReply(
    val quality: Int = 0,
    val format: String = "",
    val timelength: Long = 0L,
    val videoCodecid: Int = 0,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val videoProject: Boolean = false,
    val durl: List<bilibili.app.playurl.v1.ResponseUrl> = emptyList(),
    val dash: bilibili.app.playurl.v1.ResponseDash? = null,
    val noRexcode: Int = 0,
    val upgradeLimit: bilibili.app.playurl.v1.UpgradeLimit? = null,
    val supportFormats: List<bilibili.app.playurl.v1.FormatDescription> = emptyList(),
    val type: bilibili.app.playurl.v1.VideoType = bilibili.app.playurl.v1.VideoType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayURLReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayURLReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayURLReply> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayURLReply by lazy { bilibili.app.playurl.v1.PlayURLReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayURLReply = bilibili.app.playurl.v1.PlayURLReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayURLReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayURLReply",
            messageClass = bilibili.app.playurl.v1.PlayURLReply::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "quality",
                        value = bilibili.app.playurl.v1.PlayURLReply::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.playurl.v1.PlayURLReply::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timelength",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "timelength",
                        value = bilibili.app.playurl.v1.PlayURLReply::timelength
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_codecid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "videoCodecid",
                        value = bilibili.app.playurl.v1.PlayURLReply::videoCodecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "fnver",
                        value = bilibili.app.playurl.v1.PlayURLReply::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "fnval",
                        value = bilibili.app.playurl.v1.PlayURLReply::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_project",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "videoProject",
                        value = bilibili.app.playurl.v1.PlayURLReply::videoProject
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "durl",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.ResponseUrl>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ResponseUrl.Companion)),
                        jsonName = "durl",
                        value = bilibili.app.playurl.v1.PlayURLReply::durl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dash",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ResponseDash.Companion),
                        jsonName = "dash",
                        value = bilibili.app.playurl.v1.PlayURLReply::dash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_rexcode",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noRexcode",
                        value = bilibili.app.playurl.v1.PlayURLReply::noRexcode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upgrade_limit",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.UpgradeLimit.Companion),
                        jsonName = "upgradeLimit",
                        value = bilibili.app.playurl.v1.PlayURLReply::upgradeLimit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "support_formats",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.FormatDescription>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.FormatDescription.Companion)),
                        jsonName = "supportFormats",
                        value = bilibili.app.playurl.v1.PlayURLReply::supportFormats
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.VideoType.Companion),
                        jsonName = "type",
                        value = bilibili.app.playurl.v1.PlayURLReply::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayURLReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val qn: Long = 0L,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val download: Int = 0,
    val forceHost: Int = 0,
    val fourk: Boolean = false,
    val spmid: String = "",
    val fromSpmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayURLReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayURLReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayURLReq> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayURLReq by lazy { bilibili.app.playurl.v1.PlayURLReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayURLReq = bilibili.app.playurl.v1.PlayURLReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayURLReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayURLReq",
            messageClass = bilibili.app.playurl.v1.PlayURLReq::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playurl.v1.PlayURLReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.playurl.v1.PlayURLReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.app.playurl.v1.PlayURLReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.playurl.v1.PlayURLReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.playurl.v1.PlayURLReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "download",
                        value = bilibili.app.playurl.v1.PlayURLReq::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.app.playurl.v1.PlayURLReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "fourk",
                        value = bilibili.app.playurl.v1.PlayURLReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.playurl.v1.PlayURLReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.playurl.v1.PlayURLReq::fromSpmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayViewReply(
    val videoInfo: bilibili.app.playurl.v1.VideoInfo? = null,
    val playConf: bilibili.app.playurl.v1.PlayAbilityConf? = null,
    val upgradeLimit: bilibili.app.playurl.v1.UpgradeLimit? = null,
    val chronos: bilibili.app.playurl.v1.Chronos? = null,
    val playArc: bilibili.app.playurl.v1.PlayArcConf? = null,
    val event: bilibili.app.playurl.v1.Event? = null,
    val ab: bilibili.app.playurl.v1.AB? = null,
    val playLimit: bilibili.app.playurl.v1.PlayLimit? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayViewReply> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayViewReply by lazy { bilibili.app.playurl.v1.PlayViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayViewReply = bilibili.app.playurl.v1.PlayViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayViewReply",
            messageClass = bilibili.app.playurl.v1.PlayViewReply::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.VideoInfo.Companion),
                        jsonName = "videoInfo",
                        value = bilibili.app.playurl.v1.PlayViewReply::videoInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_conf",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayAbilityConf.Companion),
                        jsonName = "playConf",
                        value = bilibili.app.playurl.v1.PlayViewReply::playConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upgrade_limit",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.UpgradeLimit.Companion),
                        jsonName = "upgradeLimit",
                        value = bilibili.app.playurl.v1.PlayViewReply::upgradeLimit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "chronos",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.Chronos.Companion),
                        jsonName = "chronos",
                        value = bilibili.app.playurl.v1.PlayViewReply::chronos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_arc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayArcConf.Companion),
                        jsonName = "playArc",
                        value = bilibili.app.playurl.v1.PlayViewReply::playArc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.Event.Companion),
                        jsonName = "event",
                        value = bilibili.app.playurl.v1.PlayViewReply::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ab",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.AB.Companion),
                        jsonName = "ab",
                        value = bilibili.app.playurl.v1.PlayViewReply::ab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_limit",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayLimit.Companion),
                        jsonName = "playLimit",
                        value = bilibili.app.playurl.v1.PlayViewReply::playLimit
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayViewReq(
    val aid: Long = 0L,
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
    val preferCodecType: bilibili.app.playurl.v1.CodeType = bilibili.app.playurl.v1.CodeType.fromValue(0),
    val business: bilibili.app.playurl.v1.Business = bilibili.app.playurl.v1.Business.fromValue(0),
    val voiceBalance: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.PlayViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.PlayViewReq> {
        public val defaultInstance: bilibili.app.playurl.v1.PlayViewReq by lazy { bilibili.app.playurl.v1.PlayViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.PlayViewReq = bilibili.app.playurl.v1.PlayViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.PlayViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.PlayViewReq",
            messageClass = bilibili.app.playurl.v1.PlayViewReq::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playurl.v1.PlayViewReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.playurl.v1.PlayViewReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.app.playurl.v1.PlayViewReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.playurl.v1.PlayViewReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.playurl.v1.PlayViewReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "download",
                        value = bilibili.app.playurl.v1.PlayViewReq::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.app.playurl.v1.PlayViewReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "fourk",
                        value = bilibili.app.playurl.v1.PlayViewReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.playurl.v1.PlayViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.playurl.v1.PlayViewReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.app.playurl.v1.PlayViewReq::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prefer_codec_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.CodeType.Companion),
                        jsonName = "preferCodecType",
                        value = bilibili.app.playurl.v1.PlayViewReq::preferCodecType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.Business.Companion),
                        jsonName = "business",
                        value = bilibili.app.playurl.v1.PlayViewReq::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "voice_balance",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "voiceBalance",
                        value = bilibili.app.playurl.v1.PlayViewReq::voiceBalance
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ProjectReply(
    val project: bilibili.app.playurl.v1.PlayURLReply? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ProjectReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ProjectReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ProjectReply> {
        public val defaultInstance: bilibili.app.playurl.v1.ProjectReply by lazy { bilibili.app.playurl.v1.ProjectReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ProjectReply = bilibili.app.playurl.v1.ProjectReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ProjectReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ProjectReply",
            messageClass = bilibili.app.playurl.v1.ProjectReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "project",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.PlayURLReply.Companion),
                        jsonName = "project",
                        value = bilibili.app.playurl.v1.ProjectReply::project
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ProjectReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val qn: Long = 0L,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val download: Int = 0,
    val forceHost: Int = 0,
    val fourk: Boolean = false,
    val spmid: String = "",
    val fromSpmid: String = "",
    val protocol: Int = 0,
    val deviceType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ProjectReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ProjectReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ProjectReq> {
        public val defaultInstance: bilibili.app.playurl.v1.ProjectReq by lazy { bilibili.app.playurl.v1.ProjectReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ProjectReq = bilibili.app.playurl.v1.ProjectReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ProjectReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ProjectReq",
            messageClass = bilibili.app.playurl.v1.ProjectReq::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playurl.v1.ProjectReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.playurl.v1.ProjectReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.app.playurl.v1.ProjectReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.playurl.v1.ProjectReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.playurl.v1.ProjectReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "download",
                        value = bilibili.app.playurl.v1.ProjectReq::download
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.app.playurl.v1.ProjectReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "fourk",
                        value = bilibili.app.playurl.v1.ProjectReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.playurl.v1.ProjectReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.playurl.v1.ProjectReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "protocol",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "protocol",
                        value = bilibili.app.playurl.v1.ProjectReq::protocol
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "deviceType",
                        value = bilibili.app.playurl.v1.ProjectReq::deviceType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResponseDash(
    val video: List<bilibili.app.playurl.v1.DashItem> = emptyList(),
    val audio: List<bilibili.app.playurl.v1.DashItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ResponseDash = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ResponseDash> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ResponseDash> {
        public val defaultInstance: bilibili.app.playurl.v1.ResponseDash by lazy { bilibili.app.playurl.v1.ResponseDash() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ResponseDash = bilibili.app.playurl.v1.ResponseDash.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ResponseDash> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ResponseDash",
            messageClass = bilibili.app.playurl.v1.ResponseDash::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashItem.Companion)),
                        jsonName = "video",
                        value = bilibili.app.playurl.v1.ResponseDash::video
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashItem.Companion)),
                        jsonName = "audio",
                        value = bilibili.app.playurl.v1.ResponseDash::audio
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.ResponseUrl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ResponseUrl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.ResponseUrl> {
        public val defaultInstance: bilibili.app.playurl.v1.ResponseUrl by lazy { bilibili.app.playurl.v1.ResponseUrl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.ResponseUrl = bilibili.app.playurl.v1.ResponseUrl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.ResponseUrl> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.ResponseUrl",
            messageClass = bilibili.app.playurl.v1.ResponseUrl::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "order",
                        value = bilibili.app.playurl.v1.ResponseUrl::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "length",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "length",
                        value = bilibili.app.playurl.v1.ResponseUrl::length
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "size",
                        value = bilibili.app.playurl.v1.ResponseUrl::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.playurl.v1.ResponseUrl::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.app.playurl.v1.ResponseUrl::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.playurl.v1.ResponseUrl::md5
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SegmentVideo(
    val segment: List<bilibili.app.playurl.v1.ResponseUrl> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.SegmentVideo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.SegmentVideo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.SegmentVideo> {
        public val defaultInstance: bilibili.app.playurl.v1.SegmentVideo by lazy { bilibili.app.playurl.v1.SegmentVideo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.SegmentVideo = bilibili.app.playurl.v1.SegmentVideo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.SegmentVideo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.SegmentVideo",
            messageClass = bilibili.app.playurl.v1.SegmentVideo::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.ResponseUrl>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.ResponseUrl.Companion)),
                        jsonName = "segment",
                        value = bilibili.app.playurl.v1.SegmentVideo::segment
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.Shake = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Shake> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.Shake> {
        public val defaultInstance: bilibili.app.playurl.v1.Shake by lazy { bilibili.app.playurl.v1.Shake() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.Shake = bilibili.app.playurl.v1.Shake.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Shake> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.Shake",
            messageClass = bilibili.app.playurl.v1.Shake::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "file",
                        value = bilibili.app.playurl.v1.Shake::file
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Stream(
    val streamInfo: bilibili.app.playurl.v1.StreamInfo? = null,
    val content: Content<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Content<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class DashVideo(dashVideo: bilibili.app.playurl.v1.DashVideo) : Content<bilibili.app.playurl.v1.DashVideo>(dashVideo)
        public class SegmentVideo(segmentVideo: bilibili.app.playurl.v1.SegmentVideo) : Content<bilibili.app.playurl.v1.SegmentVideo>(segmentVideo)
    }

    val dashVideo: bilibili.app.playurl.v1.DashVideo?
        get() = (content as? Content.DashVideo)?.value
    val segmentVideo: bilibili.app.playurl.v1.SegmentVideo?
        get() = (content as? Content.SegmentVideo)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.Stream = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Stream> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.Stream> {
        public val defaultInstance: bilibili.app.playurl.v1.Stream by lazy { bilibili.app.playurl.v1.Stream() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.Stream = bilibili.app.playurl.v1.Stream.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.Stream> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.Stream",
            messageClass = bilibili.app.playurl.v1.Stream::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stream_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.StreamInfo.Companion),
                        jsonName = "streamInfo",
                        value = bilibili.app.playurl.v1.Stream::streamInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dash_video",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashVideo.Companion),
                        oneofMember = true,
                        jsonName = "dashVideo",
                        value = bilibili.app.playurl.v1.Stream::dashVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_video",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.SegmentVideo.Companion),
                        oneofMember = true,
                        jsonName = "segmentVideo",
                        value = bilibili.app.playurl.v1.Stream::segmentVideo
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
    val errCode: bilibili.app.playurl.v1.PlayErr = bilibili.app.playurl.v1.PlayErr.fromValue(0),
    val limit: bilibili.app.playurl.v1.StreamLimit? = null,
    val needVip: Boolean = false,
    val needLogin: Boolean = false,
    val intact: Boolean = false,
    val noRexcode: Boolean = false,
    val attribute: Long = 0L,
    val newDescription: String = "",
    val displayDesc: String = "",
    val superscript: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.StreamInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.StreamInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.StreamInfo> {
        public val defaultInstance: bilibili.app.playurl.v1.StreamInfo by lazy { bilibili.app.playurl.v1.StreamInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.StreamInfo = bilibili.app.playurl.v1.StreamInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.StreamInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.StreamInfo",
            messageClass = bilibili.app.playurl.v1.StreamInfo::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "quality",
                        value = bilibili.app.playurl.v1.StreamInfo::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.playurl.v1.StreamInfo::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.app.playurl.v1.StreamInfo::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "err_code",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.playurl.v1.PlayErr.Companion),
                        jsonName = "errCode",
                        value = bilibili.app.playurl.v1.StreamInfo::errCode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.StreamLimit.Companion),
                        jsonName = "limit",
                        value = bilibili.app.playurl.v1.StreamInfo::limit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_vip",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needVip",
                        value = bilibili.app.playurl.v1.StreamInfo::needVip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_login",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needLogin",
                        value = bilibili.app.playurl.v1.StreamInfo::needLogin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intact",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "intact",
                        value = bilibili.app.playurl.v1.StreamInfo::intact
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_rexcode",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noRexcode",
                        value = bilibili.app.playurl.v1.StreamInfo::noRexcode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attribute",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attribute",
                        value = bilibili.app.playurl.v1.StreamInfo::attribute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_description",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "newDescription",
                        value = bilibili.app.playurl.v1.StreamInfo::newDescription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_desc",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayDesc",
                        value = bilibili.app.playurl.v1.StreamInfo::displayDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "superscript",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "superscript",
                        value = bilibili.app.playurl.v1.StreamInfo::superscript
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.StreamLimit = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.StreamLimit> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.StreamLimit> {
        public val defaultInstance: bilibili.app.playurl.v1.StreamLimit by lazy { bilibili.app.playurl.v1.StreamLimit() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.StreamLimit = bilibili.app.playurl.v1.StreamLimit.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.StreamLimit> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.StreamLimit",
            messageClass = bilibili.app.playurl.v1.StreamLimit::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.playurl.v1.StreamLimit::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.playurl.v1.StreamLimit::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msg",
                        value = bilibili.app.playurl.v1.StreamLimit::msg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpgradeButton(
    val title: String = "",
    val link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.UpgradeButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.UpgradeButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.UpgradeButton> {
        public val defaultInstance: bilibili.app.playurl.v1.UpgradeButton by lazy { bilibili.app.playurl.v1.UpgradeButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.UpgradeButton = bilibili.app.playurl.v1.UpgradeButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.UpgradeButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.UpgradeButton",
            messageClass = bilibili.app.playurl.v1.UpgradeButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.playurl.v1.UpgradeButton::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "link",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "link",
                        value = bilibili.app.playurl.v1.UpgradeButton::link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpgradeLimit(
    val code: Int = 0,
    val message: String = "",
    val image: String = "",
    val button: bilibili.app.playurl.v1.UpgradeButton? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.UpgradeLimit = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.UpgradeLimit> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.UpgradeLimit> {
        public val defaultInstance: bilibili.app.playurl.v1.UpgradeLimit by lazy { bilibili.app.playurl.v1.UpgradeLimit() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.UpgradeLimit = bilibili.app.playurl.v1.UpgradeLimit.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.UpgradeLimit> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.UpgradeLimit",
            messageClass = bilibili.app.playurl.v1.UpgradeLimit::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "code",
                        value = bilibili.app.playurl.v1.UpgradeLimit::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.playurl.v1.UpgradeLimit::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.app.playurl.v1.UpgradeLimit::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.UpgradeButton.Companion),
                        jsonName = "button",
                        value = bilibili.app.playurl.v1.UpgradeLimit::button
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
    val streamList: List<bilibili.app.playurl.v1.Stream> = emptyList(),
    val dashAudio: List<bilibili.app.playurl.v1.DashItem> = emptyList(),
    val dolby: bilibili.app.playurl.v1.DolbyItem? = null,
    val volume: bilibili.app.playurl.v1.VolumeInfo? = null,
    val lossLessItem: bilibili.app.playurl.v1.LossLessItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.VideoInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.VideoInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.VideoInfo> {
        public val defaultInstance: bilibili.app.playurl.v1.VideoInfo by lazy { bilibili.app.playurl.v1.VideoInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.VideoInfo = bilibili.app.playurl.v1.VideoInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.VideoInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.VideoInfo",
            messageClass = bilibili.app.playurl.v1.VideoInfo::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "quality",
                        value = bilibili.app.playurl.v1.VideoInfo::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.playurl.v1.VideoInfo::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timelength",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "timelength",
                        value = bilibili.app.playurl.v1.VideoInfo::timelength
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_codecid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "videoCodecid",
                        value = bilibili.app.playurl.v1.VideoInfo::videoCodecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stream_list",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.Stream>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.Stream.Companion)),
                        jsonName = "streamList",
                        value = bilibili.app.playurl.v1.VideoInfo::streamList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dash_audio",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.playurl.v1.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DashItem.Companion)),
                        jsonName = "dashAudio",
                        value = bilibili.app.playurl.v1.VideoInfo::dashAudio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dolby",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.DolbyItem.Companion),
                        jsonName = "dolby",
                        value = bilibili.app.playurl.v1.VideoInfo::dolby
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "volume",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.VolumeInfo.Companion),
                        jsonName = "volume",
                        value = bilibili.app.playurl.v1.VideoInfo::volume
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "loss_less_item",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.LossLessItem.Companion),
                        jsonName = "lossLessItem",
                        value = bilibili.app.playurl.v1.VideoInfo::lossLessItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VolumeInfo(
    val measuredI: Double = 0.0,
    val measuredLra: Double = 0.0,
    val measuredTp: Double = 0.0,
    val measuredThreshold: Double = 0.0,
    val targetOffset: Double = 0.0,
    val targetI: Double = 0.0,
    val targetTp: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playurl.v1.VolumeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.VolumeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playurl.v1.VolumeInfo> {
        public val defaultInstance: bilibili.app.playurl.v1.VolumeInfo by lazy { bilibili.app.playurl.v1.VolumeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playurl.v1.VolumeInfo = bilibili.app.playurl.v1.VolumeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playurl.v1.VolumeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playurl.v1.VolumeInfo",
            messageClass = bilibili.app.playurl.v1.VolumeInfo::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "measured_i",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "measuredI",
                        value = bilibili.app.playurl.v1.VolumeInfo::measuredI
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "measured_lra",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "measuredLra",
                        value = bilibili.app.playurl.v1.VolumeInfo::measuredLra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "measured_tp",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "measuredTp",
                        value = bilibili.app.playurl.v1.VolumeInfo::measuredTp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "measured_threshold",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "measuredThreshold",
                        value = bilibili.app.playurl.v1.VolumeInfo::measuredThreshold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_offset",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "targetOffset",
                        value = bilibili.app.playurl.v1.VolumeInfo::targetOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_i",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "targetI",
                        value = bilibili.app.playurl.v1.VolumeInfo::targetI
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_tp",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "targetTp",
                        value = bilibili.app.playurl.v1.VolumeInfo::targetTp
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAB")
public fun AB?.orDefault(): bilibili.app.playurl.v1.AB = this ?: AB.defaultInstance

private fun AB.protoMergeImpl(plus: pbandk.Message?): AB = (plus as? AB)?.let {
    it.copy(
        glance = glance?.plus(plus.glance) ?: plus.glance,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AB.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AB {
    var glance: bilibili.app.playurl.v1.Glance? = null
    var group = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> glance = _fieldValue as bilibili.app.playurl.v1.Glance
            2 -> group = _fieldValue as Int
        }
    }

    return AB(glance, group, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArcConf")
public fun ArcConf?.orDefault(): bilibili.app.playurl.v1.ArcConf = this ?: ArcConf.defaultInstance

private fun ArcConf.protoMergeImpl(plus: pbandk.Message?): ArcConf = (plus as? ArcConf)?.let {
    it.copy(
        extraContent = extraContent?.plus(plus.extraContent) ?: plus.extraContent,
        unsupportScene = unsupportScene + plus.unsupportScene,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArcConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArcConf {
    var isSupport = false
    var disabled = false
    var extraContent: bilibili.app.playurl.v1.ExtraContent? = null
    var unsupportScene: pbandk.ListWithSize.Builder<Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isSupport = _fieldValue as Boolean
            2 -> disabled = _fieldValue as Boolean
            3 -> extraContent = _fieldValue as bilibili.app.playurl.v1.ExtraContent
            4 -> unsupportScene = (unsupportScene ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
        }
    }

    return ArcConf(isSupport, disabled, extraContent, pbandk.ListWithSize.Builder.fixed(unsupportScene), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChronos")
public fun Chronos?.orDefault(): bilibili.app.playurl.v1.Chronos = this ?: Chronos.defaultInstance

private fun Chronos.protoMergeImpl(plus: pbandk.Message?): Chronos = (plus as? Chronos)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Chronos.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Chronos {
    var md5 = ""
    var file = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> md5 = _fieldValue as String
            2 -> file = _fieldValue as String
        }
    }

    return Chronos(md5, file, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButtonStyle")
public fun ButtonStyle?.orDefault(): bilibili.app.playurl.v1.ButtonStyle = this ?: ButtonStyle.defaultInstance

private fun ButtonStyle.protoMergeImpl(plus: pbandk.Message?): ButtonStyle = (plus as? ButtonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ButtonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ButtonStyle {
    var text = ""
    var textColor = ""
    var bgColor = ""
    var jumpLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> bgColor = _fieldValue as String
            4 -> jumpLink = _fieldValue as String
        }
    }

    return ButtonStyle(text, textColor, bgColor, jumpLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCloudConf")
public fun CloudConf?.orDefault(): bilibili.app.playurl.v1.CloudConf = this ?: CloudConf.defaultInstance

private fun CloudConf.protoMergeImpl(plus: pbandk.Message?): CloudConf = (plus as? CloudConf)?.let {
    it.copy(
        fieldValue = fieldValue?.plus(plus.fieldValue) ?: plus.fieldValue,
        confValue = confValue?.plus(plus.confValue) ?: plus.confValue,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CloudConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CloudConf {
    var show = false
    var confType: bilibili.app.playurl.v1.ConfType = bilibili.app.playurl.v1.ConfType.fromValue(0)
    var fieldValue: bilibili.app.playurl.v1.FieldValue? = null
    var confValue: bilibili.app.playurl.v1.ConfValue? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> show = _fieldValue as Boolean
            2 -> confType = _fieldValue as bilibili.app.playurl.v1.ConfType
            3 -> fieldValue = _fieldValue as bilibili.app.playurl.v1.FieldValue
            4 -> confValue = _fieldValue as bilibili.app.playurl.v1.ConfValue
        }
    }

    return CloudConf(show, confType, fieldValue, confValue, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForConfValue")
public fun ConfValue?.orDefault(): bilibili.app.playurl.v1.ConfValue = this ?: ConfValue.defaultInstance

private fun ConfValue.protoMergeImpl(plus: pbandk.Message?): ConfValue = (plus as? ConfValue)?.let {
    it.copy(
        value = plus.value ?: value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ConfValue.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ConfValue {
    var value: ConfValue.Value<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = ConfValue.Value.SwitchVal(_fieldValue as Boolean)
            2 -> value = ConfValue.Value.SelectedVal(_fieldValue as Long)
        }
    }

    return ConfValue(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDashItem")
public fun DashItem?.orDefault(): bilibili.app.playurl.v1.DashItem = this ?: DashItem.defaultInstance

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
public fun DashVideo?.orDefault(): bilibili.app.playurl.v1.DashVideo = this ?: DashVideo.defaultInstance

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
@pbandk.JsName("orDefaultForDolbyItem")
public fun DolbyItem?.orDefault(): bilibili.app.playurl.v1.DolbyItem = this ?: DolbyItem.defaultInstance

private fun DolbyItem.protoMergeImpl(plus: pbandk.Message?): DolbyItem = (plus as? DolbyItem)?.let {
    it.copy(
        audio = audio?.plus(plus.audio) ?: plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DolbyItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DolbyItem {
    var type: bilibili.app.playurl.v1.DolbyItem.Type = bilibili.app.playurl.v1.DolbyItem.Type.fromValue(0)
    var audio: bilibili.app.playurl.v1.DashItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.app.playurl.v1.DolbyItem.Type
            2 -> audio = _fieldValue as bilibili.app.playurl.v1.DashItem
        }
    }

    return DolbyItem(type, audio, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEvent")
public fun Event?.orDefault(): bilibili.app.playurl.v1.Event = this ?: Event.defaultInstance

private fun Event.protoMergeImpl(plus: pbandk.Message?): Event = (plus as? Event)?.let {
    it.copy(
        shake = shake?.plus(plus.shake) ?: plus.shake,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Event.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Event {
    var shake: bilibili.app.playurl.v1.Shake? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> shake = _fieldValue as bilibili.app.playurl.v1.Shake
        }
    }

    return Event(shake, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtraContent")
public fun ExtraContent?.orDefault(): bilibili.app.playurl.v1.ExtraContent = this ?: ExtraContent.defaultInstance

private fun ExtraContent.protoMergeImpl(plus: pbandk.Message?): ExtraContent = (plus as? ExtraContent)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtraContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtraContent {
    var disabledReason = ""
    var disabledCode = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> disabledReason = _fieldValue as String
            2 -> disabledCode = _fieldValue as Long
        }
    }

    return ExtraContent(disabledReason, disabledCode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFieldValue")
public fun FieldValue?.orDefault(): bilibili.app.playurl.v1.FieldValue = this ?: FieldValue.defaultInstance

private fun FieldValue.protoMergeImpl(plus: pbandk.Message?): FieldValue = (plus as? FieldValue)?.let {
    it.copy(
        value = plus.value ?: value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FieldValue.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FieldValue {
    var value: FieldValue.Value<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> value = FieldValue.Value.Switch(_fieldValue as Boolean)
        }
    }

    return FieldValue(value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFormatDescription")
public fun FormatDescription?.orDefault(): bilibili.app.playurl.v1.FormatDescription = this ?: FormatDescription.defaultInstance

private fun FormatDescription.protoMergeImpl(plus: pbandk.Message?): FormatDescription = (plus as? FormatDescription)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FormatDescription.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FormatDescription {
    var quality = 0
    var format = ""
    var description = ""
    var newDescription = ""
    var displayDesc = ""
    var superscript = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> description = _fieldValue as String
            4 -> newDescription = _fieldValue as String
            5 -> displayDesc = _fieldValue as String
            6 -> superscript = _fieldValue as String
        }
    }

    return FormatDescription(quality, format, description, newDescription,
        displayDesc, superscript, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGlance")
public fun Glance?.orDefault(): bilibili.app.playurl.v1.Glance = this ?: Glance.defaultInstance

private fun Glance.protoMergeImpl(plus: pbandk.Message?): Glance = (plus as? Glance)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Glance.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Glance {
    var canWatch = false
    var times = 0L
    var duration = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> canWatch = _fieldValue as Boolean
            2 -> times = _fieldValue as Long
            3 -> duration = _fieldValue as Long
        }
    }

    return Glance(canWatch, times, duration, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLossLessItem")
public fun LossLessItem?.orDefault(): bilibili.app.playurl.v1.LossLessItem = this ?: LossLessItem.defaultInstance

private fun LossLessItem.protoMergeImpl(plus: pbandk.Message?): LossLessItem = (plus as? LossLessItem)?.let {
    it.copy(
        audio = audio?.plus(plus.audio) ?: plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LossLessItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LossLessItem {
    var isLosslessAudio = false
    var audio: bilibili.app.playurl.v1.DashItem? = null
    var needVip = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isLosslessAudio = _fieldValue as Boolean
            2 -> audio = _fieldValue as bilibili.app.playurl.v1.DashItem
            3 -> needVip = _fieldValue as Boolean
        }
    }

    return LossLessItem(isLosslessAudio, audio, needVip, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayAbilityConf")
public fun PlayAbilityConf?.orDefault(): bilibili.app.playurl.v1.PlayAbilityConf = this ?: PlayAbilityConf.defaultInstance

private fun PlayAbilityConf.protoMergeImpl(plus: pbandk.Message?): PlayAbilityConf = (plus as? PlayAbilityConf)?.let {
    it.copy(
        backgroundPlayConf = backgroundPlayConf?.plus(plus.backgroundPlayConf) ?: plus.backgroundPlayConf,
        flipConf = flipConf?.plus(plus.flipConf) ?: plus.flipConf,
        castConf = castConf?.plus(plus.castConf) ?: plus.castConf,
        feedbackConf = feedbackConf?.plus(plus.feedbackConf) ?: plus.feedbackConf,
        subtitleConf = subtitleConf?.plus(plus.subtitleConf) ?: plus.subtitleConf,
        playbackRateConf = playbackRateConf?.plus(plus.playbackRateConf) ?: plus.playbackRateConf,
        timeUpConf = timeUpConf?.plus(plus.timeUpConf) ?: plus.timeUpConf,
        playbackModeConf = playbackModeConf?.plus(plus.playbackModeConf) ?: plus.playbackModeConf,
        scaleModeConf = scaleModeConf?.plus(plus.scaleModeConf) ?: plus.scaleModeConf,
        likeConf = likeConf?.plus(plus.likeConf) ?: plus.likeConf,
        dislikeConf = dislikeConf?.plus(plus.dislikeConf) ?: plus.dislikeConf,
        coinConf = coinConf?.plus(plus.coinConf) ?: plus.coinConf,
        elecConf = elecConf?.plus(plus.elecConf) ?: plus.elecConf,
        shareConf = shareConf?.plus(plus.shareConf) ?: plus.shareConf,
        screenShotConf = screenShotConf?.plus(plus.screenShotConf) ?: plus.screenShotConf,
        lockScreenConf = lockScreenConf?.plus(plus.lockScreenConf) ?: plus.lockScreenConf,
        recommendConf = recommendConf?.plus(plus.recommendConf) ?: plus.recommendConf,
        playbackSpeedConf = playbackSpeedConf?.plus(plus.playbackSpeedConf) ?: plus.playbackSpeedConf,
        definitionConf = definitionConf?.plus(plus.definitionConf) ?: plus.definitionConf,
        selectionsConf = selectionsConf?.plus(plus.selectionsConf) ?: plus.selectionsConf,
        nextConf = nextConf?.plus(plus.nextConf) ?: plus.nextConf,
        editDmConf = editDmConf?.plus(plus.editDmConf) ?: plus.editDmConf,
        smallWindowConf = smallWindowConf?.plus(plus.smallWindowConf) ?: plus.smallWindowConf,
        shakeConf = shakeConf?.plus(plus.shakeConf) ?: plus.shakeConf,
        outerDmConf = outerDmConf?.plus(plus.outerDmConf) ?: plus.outerDmConf,
        innerDmDisable = innerDmDisable?.plus(plus.innerDmDisable) ?: plus.innerDmDisable,
        innerDmConf = innerDmConf?.plus(plus.innerDmConf) ?: plus.innerDmConf,
        dolbyConf = dolbyConf?.plus(plus.dolbyConf) ?: plus.dolbyConf,
        colorFilterConf = colorFilterConf?.plus(plus.colorFilterConf) ?: plus.colorFilterConf,
        lossLessConf = lossLessConf?.plus(plus.lossLessConf) ?: plus.lossLessConf,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayAbilityConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayAbilityConf {
    var backgroundPlayConf: bilibili.app.playurl.v1.CloudConf? = null
    var flipConf: bilibili.app.playurl.v1.CloudConf? = null
    var castConf: bilibili.app.playurl.v1.CloudConf? = null
    var feedbackConf: bilibili.app.playurl.v1.CloudConf? = null
    var subtitleConf: bilibili.app.playurl.v1.CloudConf? = null
    var playbackRateConf: bilibili.app.playurl.v1.CloudConf? = null
    var timeUpConf: bilibili.app.playurl.v1.CloudConf? = null
    var playbackModeConf: bilibili.app.playurl.v1.CloudConf? = null
    var scaleModeConf: bilibili.app.playurl.v1.CloudConf? = null
    var likeConf: bilibili.app.playurl.v1.CloudConf? = null
    var dislikeConf: bilibili.app.playurl.v1.CloudConf? = null
    var coinConf: bilibili.app.playurl.v1.CloudConf? = null
    var elecConf: bilibili.app.playurl.v1.CloudConf? = null
    var shareConf: bilibili.app.playurl.v1.CloudConf? = null
    var screenShotConf: bilibili.app.playurl.v1.CloudConf? = null
    var lockScreenConf: bilibili.app.playurl.v1.CloudConf? = null
    var recommendConf: bilibili.app.playurl.v1.CloudConf? = null
    var playbackSpeedConf: bilibili.app.playurl.v1.CloudConf? = null
    var definitionConf: bilibili.app.playurl.v1.CloudConf? = null
    var selectionsConf: bilibili.app.playurl.v1.CloudConf? = null
    var nextConf: bilibili.app.playurl.v1.CloudConf? = null
    var editDmConf: bilibili.app.playurl.v1.CloudConf? = null
    var smallWindowConf: bilibili.app.playurl.v1.CloudConf? = null
    var shakeConf: bilibili.app.playurl.v1.CloudConf? = null
    var outerDmConf: bilibili.app.playurl.v1.CloudConf? = null
    var innerDmDisable: bilibili.app.playurl.v1.CloudConf? = null
    var innerDmConf: bilibili.app.playurl.v1.CloudConf? = null
    var dolbyConf: bilibili.app.playurl.v1.CloudConf? = null
    var colorFilterConf: bilibili.app.playurl.v1.CloudConf? = null
    var lossLessConf: bilibili.app.playurl.v1.CloudConf? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundPlayConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            2 -> flipConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            3 -> castConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            4 -> feedbackConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            5 -> subtitleConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            6 -> playbackRateConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            7 -> timeUpConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            8 -> playbackModeConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            9 -> scaleModeConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            10 -> likeConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            11 -> dislikeConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            12 -> coinConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            13 -> elecConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            14 -> shareConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            15 -> screenShotConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            16 -> lockScreenConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            17 -> recommendConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            18 -> playbackSpeedConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            19 -> definitionConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            20 -> selectionsConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            21 -> nextConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            22 -> editDmConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            23 -> smallWindowConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            24 -> shakeConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            25 -> outerDmConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            26 -> innerDmDisable = _fieldValue as bilibili.app.playurl.v1.CloudConf
            27 -> innerDmConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            28 -> dolbyConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            29 -> colorFilterConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
            30 -> lossLessConf = _fieldValue as bilibili.app.playurl.v1.CloudConf
        }
    }

    return PlayAbilityConf(backgroundPlayConf, flipConf, castConf, feedbackConf,
        subtitleConf, playbackRateConf, timeUpConf, playbackModeConf,
        scaleModeConf, likeConf, dislikeConf, coinConf,
        elecConf, shareConf, screenShotConf, lockScreenConf,
        recommendConf, playbackSpeedConf, definitionConf, selectionsConf,
        nextConf, editDmConf, smallWindowConf, shakeConf,
        outerDmConf, innerDmDisable, innerDmConf, dolbyConf,
        colorFilterConf, lossLessConf, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayArcConf")
public fun PlayArcConf?.orDefault(): bilibili.app.playurl.v1.PlayArcConf = this ?: PlayArcConf.defaultInstance

private fun PlayArcConf.protoMergeImpl(plus: pbandk.Message?): PlayArcConf = (plus as? PlayArcConf)?.let {
    it.copy(
        backgroundPlayConf = backgroundPlayConf?.plus(plus.backgroundPlayConf) ?: plus.backgroundPlayConf,
        flipConf = flipConf?.plus(plus.flipConf) ?: plus.flipConf,
        castConf = castConf?.plus(plus.castConf) ?: plus.castConf,
        feedbackConf = feedbackConf?.plus(plus.feedbackConf) ?: plus.feedbackConf,
        subtitleConf = subtitleConf?.plus(plus.subtitleConf) ?: plus.subtitleConf,
        playbackRateConf = playbackRateConf?.plus(plus.playbackRateConf) ?: plus.playbackRateConf,
        timeUpConf = timeUpConf?.plus(plus.timeUpConf) ?: plus.timeUpConf,
        playbackModeConf = playbackModeConf?.plus(plus.playbackModeConf) ?: plus.playbackModeConf,
        scaleModeConf = scaleModeConf?.plus(plus.scaleModeConf) ?: plus.scaleModeConf,
        likeConf = likeConf?.plus(plus.likeConf) ?: plus.likeConf,
        dislikeConf = dislikeConf?.plus(plus.dislikeConf) ?: plus.dislikeConf,
        coinConf = coinConf?.plus(plus.coinConf) ?: plus.coinConf,
        elecConf = elecConf?.plus(plus.elecConf) ?: plus.elecConf,
        shareConf = shareConf?.plus(plus.shareConf) ?: plus.shareConf,
        screenShotConf = screenShotConf?.plus(plus.screenShotConf) ?: plus.screenShotConf,
        lockScreenConf = lockScreenConf?.plus(plus.lockScreenConf) ?: plus.lockScreenConf,
        recommendConf = recommendConf?.plus(plus.recommendConf) ?: plus.recommendConf,
        playbackSpeedConf = playbackSpeedConf?.plus(plus.playbackSpeedConf) ?: plus.playbackSpeedConf,
        definitionConf = definitionConf?.plus(plus.definitionConf) ?: plus.definitionConf,
        selectionsConf = selectionsConf?.plus(plus.selectionsConf) ?: plus.selectionsConf,
        nextConf = nextConf?.plus(plus.nextConf) ?: plus.nextConf,
        editDmConf = editDmConf?.plus(plus.editDmConf) ?: plus.editDmConf,
        smallWindowConf = smallWindowConf?.plus(plus.smallWindowConf) ?: plus.smallWindowConf,
        shakeConf = shakeConf?.plus(plus.shakeConf) ?: plus.shakeConf,
        outerDmConf = outerDmConf?.plus(plus.outerDmConf) ?: plus.outerDmConf,
        innerDmConf = innerDmConf?.plus(plus.innerDmConf) ?: plus.innerDmConf,
        panoramaConf = panoramaConf?.plus(plus.panoramaConf) ?: plus.panoramaConf,
        dolbyConf = dolbyConf?.plus(plus.dolbyConf) ?: plus.dolbyConf,
        screenRecordingConf = screenRecordingConf?.plus(plus.screenRecordingConf) ?: plus.screenRecordingConf,
        colorFilterConf = colorFilterConf?.plus(plus.colorFilterConf) ?: plus.colorFilterConf,
        lossLessConf = lossLessConf?.plus(plus.lossLessConf) ?: plus.lossLessConf,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayArcConf.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayArcConf {
    var backgroundPlayConf: bilibili.app.playurl.v1.ArcConf? = null
    var flipConf: bilibili.app.playurl.v1.ArcConf? = null
    var castConf: bilibili.app.playurl.v1.ArcConf? = null
    var feedbackConf: bilibili.app.playurl.v1.ArcConf? = null
    var subtitleConf: bilibili.app.playurl.v1.ArcConf? = null
    var playbackRateConf: bilibili.app.playurl.v1.ArcConf? = null
    var timeUpConf: bilibili.app.playurl.v1.ArcConf? = null
    var playbackModeConf: bilibili.app.playurl.v1.ArcConf? = null
    var scaleModeConf: bilibili.app.playurl.v1.ArcConf? = null
    var likeConf: bilibili.app.playurl.v1.ArcConf? = null
    var dislikeConf: bilibili.app.playurl.v1.ArcConf? = null
    var coinConf: bilibili.app.playurl.v1.ArcConf? = null
    var elecConf: bilibili.app.playurl.v1.ArcConf? = null
    var shareConf: bilibili.app.playurl.v1.ArcConf? = null
    var screenShotConf: bilibili.app.playurl.v1.ArcConf? = null
    var lockScreenConf: bilibili.app.playurl.v1.ArcConf? = null
    var recommendConf: bilibili.app.playurl.v1.ArcConf? = null
    var playbackSpeedConf: bilibili.app.playurl.v1.ArcConf? = null
    var definitionConf: bilibili.app.playurl.v1.ArcConf? = null
    var selectionsConf: bilibili.app.playurl.v1.ArcConf? = null
    var nextConf: bilibili.app.playurl.v1.ArcConf? = null
    var editDmConf: bilibili.app.playurl.v1.ArcConf? = null
    var smallWindowConf: bilibili.app.playurl.v1.ArcConf? = null
    var shakeConf: bilibili.app.playurl.v1.ArcConf? = null
    var outerDmConf: bilibili.app.playurl.v1.ArcConf? = null
    var innerDmConf: bilibili.app.playurl.v1.ArcConf? = null
    var panoramaConf: bilibili.app.playurl.v1.ArcConf? = null
    var dolbyConf: bilibili.app.playurl.v1.ArcConf? = null
    var screenRecordingConf: bilibili.app.playurl.v1.ArcConf? = null
    var colorFilterConf: bilibili.app.playurl.v1.ArcConf? = null
    var lossLessConf: bilibili.app.playurl.v1.ArcConf? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> backgroundPlayConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            2 -> flipConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            3 -> castConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            4 -> feedbackConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            5 -> subtitleConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            6 -> playbackRateConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            7 -> timeUpConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            8 -> playbackModeConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            9 -> scaleModeConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            10 -> likeConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            11 -> dislikeConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            12 -> coinConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            13 -> elecConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            14 -> shareConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            15 -> screenShotConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            16 -> lockScreenConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            17 -> recommendConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            18 -> playbackSpeedConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            19 -> definitionConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            20 -> selectionsConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            21 -> nextConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            22 -> editDmConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            23 -> smallWindowConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            24 -> shakeConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            25 -> outerDmConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            26 -> innerDmConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            27 -> panoramaConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            28 -> dolbyConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            29 -> screenRecordingConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            30 -> colorFilterConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
            31 -> lossLessConf = _fieldValue as bilibili.app.playurl.v1.ArcConf
        }
    }

    return PlayArcConf(backgroundPlayConf, flipConf, castConf, feedbackConf,
        subtitleConf, playbackRateConf, timeUpConf, playbackModeConf,
        scaleModeConf, likeConf, dislikeConf, coinConf,
        elecConf, shareConf, screenShotConf, lockScreenConf,
        recommendConf, playbackSpeedConf, definitionConf, selectionsConf,
        nextConf, editDmConf, smallWindowConf, shakeConf,
        outerDmConf, innerDmConf, panoramaConf, dolbyConf,
        screenRecordingConf, colorFilterConf, lossLessConf, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayConfEditReply")
public fun PlayConfEditReply?.orDefault(): bilibili.app.playurl.v1.PlayConfEditReply = this ?: PlayConfEditReply.defaultInstance

private fun PlayConfEditReply.protoMergeImpl(plus: pbandk.Message?): PlayConfEditReply = (plus as? PlayConfEditReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayConfEditReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayConfEditReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return PlayConfEditReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayConfEditReq")
public fun PlayConfEditReq?.orDefault(): bilibili.app.playurl.v1.PlayConfEditReq = this ?: PlayConfEditReq.defaultInstance

private fun PlayConfEditReq.protoMergeImpl(plus: pbandk.Message?): PlayConfEditReq = (plus as? PlayConfEditReq)?.let {
    it.copy(
        playConf = playConf + plus.playConf,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayConfEditReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayConfEditReq {
    var playConf: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.PlayConfState>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playConf = (playConf ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.PlayConfState> }
        }
    }

    return PlayConfEditReq(pbandk.ListWithSize.Builder.fixed(playConf), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayConfReply")
public fun PlayConfReply?.orDefault(): bilibili.app.playurl.v1.PlayConfReply = this ?: PlayConfReply.defaultInstance

private fun PlayConfReply.protoMergeImpl(plus: pbandk.Message?): PlayConfReply = (plus as? PlayConfReply)?.let {
    it.copy(
        playConf = playConf?.plus(plus.playConf) ?: plus.playConf,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayConfReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayConfReply {
    var playConf: bilibili.app.playurl.v1.PlayAbilityConf? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playConf = _fieldValue as bilibili.app.playurl.v1.PlayAbilityConf
        }
    }

    return PlayConfReply(playConf, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayConfReq")
public fun PlayConfReq?.orDefault(): bilibili.app.playurl.v1.PlayConfReq = this ?: PlayConfReq.defaultInstance

private fun PlayConfReq.protoMergeImpl(plus: pbandk.Message?): PlayConfReq = (plus as? PlayConfReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayConfReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayConfReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return PlayConfReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayConfState")
public fun PlayConfState?.orDefault(): bilibili.app.playurl.v1.PlayConfState = this ?: PlayConfState.defaultInstance

private fun PlayConfState.protoMergeImpl(plus: pbandk.Message?): PlayConfState = (plus as? PlayConfState)?.let {
    it.copy(
        fieldValue = fieldValue?.plus(plus.fieldValue) ?: plus.fieldValue,
        confValue = confValue?.plus(plus.confValue) ?: plus.confValue,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayConfState.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayConfState {
    var confType: bilibili.app.playurl.v1.ConfType = bilibili.app.playurl.v1.ConfType.fromValue(0)
    var show = false
    var fieldValue: bilibili.app.playurl.v1.FieldValue? = null
    var confValue: bilibili.app.playurl.v1.ConfValue? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> confType = _fieldValue as bilibili.app.playurl.v1.ConfType
            2 -> show = _fieldValue as Boolean
            3 -> fieldValue = _fieldValue as bilibili.app.playurl.v1.FieldValue
            4 -> confValue = _fieldValue as bilibili.app.playurl.v1.ConfValue
        }
    }

    return PlayConfState(confType, show, fieldValue, confValue, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayLimit")
public fun PlayLimit?.orDefault(): bilibili.app.playurl.v1.PlayLimit = this ?: PlayLimit.defaultInstance

private fun PlayLimit.protoMergeImpl(plus: pbandk.Message?): PlayLimit = (plus as? PlayLimit)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayLimit.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayLimit {
    var code: bilibili.app.playurl.v1.PlayLimitCode = bilibili.app.playurl.v1.PlayLimitCode.fromValue(0)
    var message = ""
    var subMessage = ""
    var button: bilibili.app.playurl.v1.ButtonStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as bilibili.app.playurl.v1.PlayLimitCode
            2 -> message = _fieldValue as String
            3 -> subMessage = _fieldValue as String
            4 -> button = _fieldValue as bilibili.app.playurl.v1.ButtonStyle
        }
    }

    return PlayLimit(code, message, subMessage, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURLReply")
public fun PlayURLReply?.orDefault(): bilibili.app.playurl.v1.PlayURLReply = this ?: PlayURLReply.defaultInstance

private fun PlayURLReply.protoMergeImpl(plus: pbandk.Message?): PlayURLReply = (plus as? PlayURLReply)?.let {
    it.copy(
        durl = durl + plus.durl,
        dash = dash?.plus(plus.dash) ?: plus.dash,
        upgradeLimit = upgradeLimit?.plus(plus.upgradeLimit) ?: plus.upgradeLimit,
        supportFormats = supportFormats + plus.supportFormats,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURLReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURLReply {
    var quality = 0
    var format = ""
    var timelength = 0L
    var videoCodecid = 0
    var fnver = 0
    var fnval = 0
    var videoProject = false
    var durl: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.ResponseUrl>? = null
    var dash: bilibili.app.playurl.v1.ResponseDash? = null
    var noRexcode = 0
    var upgradeLimit: bilibili.app.playurl.v1.UpgradeLimit? = null
    var supportFormats: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.FormatDescription>? = null
    var type: bilibili.app.playurl.v1.VideoType = bilibili.app.playurl.v1.VideoType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> timelength = _fieldValue as Long
            4 -> videoCodecid = _fieldValue as Int
            5 -> fnver = _fieldValue as Int
            6 -> fnval = _fieldValue as Int
            7 -> videoProject = _fieldValue as Boolean
            8 -> durl = (durl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.ResponseUrl> }
            9 -> dash = _fieldValue as bilibili.app.playurl.v1.ResponseDash
            10 -> noRexcode = _fieldValue as Int
            11 -> upgradeLimit = _fieldValue as bilibili.app.playurl.v1.UpgradeLimit
            12 -> supportFormats = (supportFormats ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.FormatDescription> }
            13 -> type = _fieldValue as bilibili.app.playurl.v1.VideoType
        }
    }

    return PlayURLReply(quality, format, timelength, videoCodecid,
        fnver, fnval, videoProject, pbandk.ListWithSize.Builder.fixed(durl),
        dash, noRexcode, upgradeLimit, pbandk.ListWithSize.Builder.fixed(supportFormats),
        type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURLReq")
public fun PlayURLReq?.orDefault(): bilibili.app.playurl.v1.PlayURLReq = this ?: PlayURLReq.defaultInstance

private fun PlayURLReq.protoMergeImpl(plus: pbandk.Message?): PlayURLReq = (plus as? PlayURLReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURLReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURLReq {
    var aid = 0L
    var cid = 0L
    var qn = 0L
    var fnver = 0
    var fnval = 0
    var download = 0
    var forceHost = 0
    var fourk = false
    var spmid = ""
    var fromSpmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> qn = _fieldValue as Long
            4 -> fnver = _fieldValue as Int
            5 -> fnval = _fieldValue as Int
            6 -> download = _fieldValue as Int
            7 -> forceHost = _fieldValue as Int
            8 -> fourk = _fieldValue as Boolean
            9 -> spmid = _fieldValue as String
            10 -> fromSpmid = _fieldValue as String
        }
    }

    return PlayURLReq(aid, cid, qn, fnver,
        fnval, download, forceHost, fourk,
        spmid, fromSpmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewReply")
public fun PlayViewReply?.orDefault(): bilibili.app.playurl.v1.PlayViewReply = this ?: PlayViewReply.defaultInstance

private fun PlayViewReply.protoMergeImpl(plus: pbandk.Message?): PlayViewReply = (plus as? PlayViewReply)?.let {
    it.copy(
        videoInfo = videoInfo?.plus(plus.videoInfo) ?: plus.videoInfo,
        playConf = playConf?.plus(plus.playConf) ?: plus.playConf,
        upgradeLimit = upgradeLimit?.plus(plus.upgradeLimit) ?: plus.upgradeLimit,
        chronos = chronos?.plus(plus.chronos) ?: plus.chronos,
        playArc = playArc?.plus(plus.playArc) ?: plus.playArc,
        event = event?.plus(plus.event) ?: plus.event,
        ab = ab?.plus(plus.ab) ?: plus.ab,
        playLimit = playLimit?.plus(plus.playLimit) ?: plus.playLimit,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewReply {
    var videoInfo: bilibili.app.playurl.v1.VideoInfo? = null
    var playConf: bilibili.app.playurl.v1.PlayAbilityConf? = null
    var upgradeLimit: bilibili.app.playurl.v1.UpgradeLimit? = null
    var chronos: bilibili.app.playurl.v1.Chronos? = null
    var playArc: bilibili.app.playurl.v1.PlayArcConf? = null
    var event: bilibili.app.playurl.v1.Event? = null
    var ab: bilibili.app.playurl.v1.AB? = null
    var playLimit: bilibili.app.playurl.v1.PlayLimit? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> videoInfo = _fieldValue as bilibili.app.playurl.v1.VideoInfo
            2 -> playConf = _fieldValue as bilibili.app.playurl.v1.PlayAbilityConf
            3 -> upgradeLimit = _fieldValue as bilibili.app.playurl.v1.UpgradeLimit
            4 -> chronos = _fieldValue as bilibili.app.playurl.v1.Chronos
            5 -> playArc = _fieldValue as bilibili.app.playurl.v1.PlayArcConf
            6 -> event = _fieldValue as bilibili.app.playurl.v1.Event
            7 -> ab = _fieldValue as bilibili.app.playurl.v1.AB
            8 -> playLimit = _fieldValue as bilibili.app.playurl.v1.PlayLimit
        }
    }

    return PlayViewReply(videoInfo, playConf, upgradeLimit, chronos,
        playArc, event, ab, playLimit, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayViewReq")
public fun PlayViewReq?.orDefault(): bilibili.app.playurl.v1.PlayViewReq = this ?: PlayViewReq.defaultInstance

private fun PlayViewReq.protoMergeImpl(plus: pbandk.Message?): PlayViewReq = (plus as? PlayViewReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayViewReq {
    var aid = 0L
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
    var preferCodecType: bilibili.app.playurl.v1.CodeType = bilibili.app.playurl.v1.CodeType.fromValue(0)
    var business: bilibili.app.playurl.v1.Business = bilibili.app.playurl.v1.Business.fromValue(0)
    var voiceBalance = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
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
            12 -> preferCodecType = _fieldValue as bilibili.app.playurl.v1.CodeType
            13 -> business = _fieldValue as bilibili.app.playurl.v1.Business
            14 -> voiceBalance = _fieldValue as Long
        }
    }

    return PlayViewReq(aid, cid, qn, fnver,
        fnval, download, forceHost, fourk,
        spmid, fromSpmid, teenagersMode, preferCodecType,
        business, voiceBalance, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForProjectReply")
public fun ProjectReply?.orDefault(): bilibili.app.playurl.v1.ProjectReply = this ?: ProjectReply.defaultInstance

private fun ProjectReply.protoMergeImpl(plus: pbandk.Message?): ProjectReply = (plus as? ProjectReply)?.let {
    it.copy(
        project = project?.plus(plus.project) ?: plus.project,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ProjectReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ProjectReply {
    var project: bilibili.app.playurl.v1.PlayURLReply? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> project = _fieldValue as bilibili.app.playurl.v1.PlayURLReply
        }
    }

    return ProjectReply(project, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForProjectReq")
public fun ProjectReq?.orDefault(): bilibili.app.playurl.v1.ProjectReq = this ?: ProjectReq.defaultInstance

private fun ProjectReq.protoMergeImpl(plus: pbandk.Message?): ProjectReq = (plus as? ProjectReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ProjectReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ProjectReq {
    var aid = 0L
    var cid = 0L
    var qn = 0L
    var fnver = 0
    var fnval = 0
    var download = 0
    var forceHost = 0
    var fourk = false
    var spmid = ""
    var fromSpmid = ""
    var protocol = 0
    var deviceType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> qn = _fieldValue as Long
            4 -> fnver = _fieldValue as Int
            5 -> fnval = _fieldValue as Int
            6 -> download = _fieldValue as Int
            7 -> forceHost = _fieldValue as Int
            8 -> fourk = _fieldValue as Boolean
            9 -> spmid = _fieldValue as String
            10 -> fromSpmid = _fieldValue as String
            11 -> protocol = _fieldValue as Int
            12 -> deviceType = _fieldValue as Int
        }
    }

    return ProjectReq(aid, cid, qn, fnver,
        fnval, download, forceHost, fourk,
        spmid, fromSpmid, protocol, deviceType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResponseDash")
public fun ResponseDash?.orDefault(): bilibili.app.playurl.v1.ResponseDash = this ?: ResponseDash.defaultInstance

private fun ResponseDash.protoMergeImpl(plus: pbandk.Message?): ResponseDash = (plus as? ResponseDash)?.let {
    it.copy(
        video = video + plus.video,
        audio = audio + plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResponseDash.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResponseDash {
    var video: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.DashItem>? = null
    var audio: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.DashItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> video = (video ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.DashItem> }
            2 -> audio = (audio ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.DashItem> }
        }
    }

    return ResponseDash(pbandk.ListWithSize.Builder.fixed(video), pbandk.ListWithSize.Builder.fixed(audio), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResponseUrl")
public fun ResponseUrl?.orDefault(): bilibili.app.playurl.v1.ResponseUrl = this ?: ResponseUrl.defaultInstance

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
@pbandk.JsName("orDefaultForSegmentVideo")
public fun SegmentVideo?.orDefault(): bilibili.app.playurl.v1.SegmentVideo = this ?: SegmentVideo.defaultInstance

private fun SegmentVideo.protoMergeImpl(plus: pbandk.Message?): SegmentVideo = (plus as? SegmentVideo)?.let {
    it.copy(
        segment = segment + plus.segment,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SegmentVideo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SegmentVideo {
    var segment: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.ResponseUrl>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> segment = (segment ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.ResponseUrl> }
        }
    }

    return SegmentVideo(pbandk.ListWithSize.Builder.fixed(segment), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShake")
public fun Shake?.orDefault(): bilibili.app.playurl.v1.Shake = this ?: Shake.defaultInstance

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
public fun Stream?.orDefault(): bilibili.app.playurl.v1.Stream = this ?: Stream.defaultInstance

private fun Stream.protoMergeImpl(plus: pbandk.Message?): Stream = (plus as? Stream)?.let {
    it.copy(
        streamInfo = streamInfo?.plus(plus.streamInfo) ?: plus.streamInfo,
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
    var streamInfo: bilibili.app.playurl.v1.StreamInfo? = null
    var content: Stream.Content<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> streamInfo = _fieldValue as bilibili.app.playurl.v1.StreamInfo
            2 -> content = Stream.Content.DashVideo(_fieldValue as bilibili.app.playurl.v1.DashVideo)
            3 -> content = Stream.Content.SegmentVideo(_fieldValue as bilibili.app.playurl.v1.SegmentVideo)
        }
    }

    return Stream(streamInfo, content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStreamInfo")
public fun StreamInfo?.orDefault(): bilibili.app.playurl.v1.StreamInfo = this ?: StreamInfo.defaultInstance

private fun StreamInfo.protoMergeImpl(plus: pbandk.Message?): StreamInfo = (plus as? StreamInfo)?.let {
    it.copy(
        limit = limit?.plus(plus.limit) ?: plus.limit,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StreamInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StreamInfo {
    var quality = 0
    var format = ""
    var description = ""
    var errCode: bilibili.app.playurl.v1.PlayErr = bilibili.app.playurl.v1.PlayErr.fromValue(0)
    var limit: bilibili.app.playurl.v1.StreamLimit? = null
    var needVip = false
    var needLogin = false
    var intact = false
    var noRexcode = false
    var attribute = 0L
    var newDescription = ""
    var displayDesc = ""
    var superscript = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> description = _fieldValue as String
            4 -> errCode = _fieldValue as bilibili.app.playurl.v1.PlayErr
            5 -> limit = _fieldValue as bilibili.app.playurl.v1.StreamLimit
            6 -> needVip = _fieldValue as Boolean
            7 -> needLogin = _fieldValue as Boolean
            8 -> intact = _fieldValue as Boolean
            9 -> noRexcode = _fieldValue as Boolean
            10 -> attribute = _fieldValue as Long
            11 -> newDescription = _fieldValue as String
            12 -> displayDesc = _fieldValue as String
            13 -> superscript = _fieldValue as String
        }
    }

    return StreamInfo(quality, format, description, errCode,
        limit, needVip, needLogin, intact,
        noRexcode, attribute, newDescription, displayDesc,
        superscript, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStreamLimit")
public fun StreamLimit?.orDefault(): bilibili.app.playurl.v1.StreamLimit = this ?: StreamLimit.defaultInstance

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
@pbandk.JsName("orDefaultForUpgradeButton")
public fun UpgradeButton?.orDefault(): bilibili.app.playurl.v1.UpgradeButton = this ?: UpgradeButton.defaultInstance

private fun UpgradeButton.protoMergeImpl(plus: pbandk.Message?): UpgradeButton = (plus as? UpgradeButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpgradeButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpgradeButton {
    var title = ""
    var link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> link = _fieldValue as String
        }
    }

    return UpgradeButton(title, link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpgradeLimit")
public fun UpgradeLimit?.orDefault(): bilibili.app.playurl.v1.UpgradeLimit = this ?: UpgradeLimit.defaultInstance

private fun UpgradeLimit.protoMergeImpl(plus: pbandk.Message?): UpgradeLimit = (plus as? UpgradeLimit)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpgradeLimit.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpgradeLimit {
    var code = 0
    var message = ""
    var image = ""
    var button: bilibili.app.playurl.v1.UpgradeButton? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> code = _fieldValue as Int
            2 -> message = _fieldValue as String
            3 -> image = _fieldValue as String
            4 -> button = _fieldValue as bilibili.app.playurl.v1.UpgradeButton
        }
    }

    return UpgradeLimit(code, message, image, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoInfo")
public fun VideoInfo?.orDefault(): bilibili.app.playurl.v1.VideoInfo = this ?: VideoInfo.defaultInstance

private fun VideoInfo.protoMergeImpl(plus: pbandk.Message?): VideoInfo = (plus as? VideoInfo)?.let {
    it.copy(
        streamList = streamList + plus.streamList,
        dashAudio = dashAudio + plus.dashAudio,
        dolby = dolby?.plus(plus.dolby) ?: plus.dolby,
        volume = volume?.plus(plus.volume) ?: plus.volume,
        lossLessItem = lossLessItem?.plus(plus.lossLessItem) ?: plus.lossLessItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoInfo {
    var quality = 0
    var format = ""
    var timelength = 0L
    var videoCodecid = 0
    var streamList: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.Stream>? = null
    var dashAudio: pbandk.ListWithSize.Builder<bilibili.app.playurl.v1.DashItem>? = null
    var dolby: bilibili.app.playurl.v1.DolbyItem? = null
    var volume: bilibili.app.playurl.v1.VolumeInfo? = null
    var lossLessItem: bilibili.app.playurl.v1.LossLessItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> timelength = _fieldValue as Long
            4 -> videoCodecid = _fieldValue as Int
            5 -> streamList = (streamList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.Stream> }
            6 -> dashAudio = (dashAudio ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.playurl.v1.DashItem> }
            7 -> dolby = _fieldValue as bilibili.app.playurl.v1.DolbyItem
            8 -> volume = _fieldValue as bilibili.app.playurl.v1.VolumeInfo
            9 -> lossLessItem = _fieldValue as bilibili.app.playurl.v1.LossLessItem
        }
    }

    return VideoInfo(quality, format, timelength, videoCodecid,
        pbandk.ListWithSize.Builder.fixed(streamList), pbandk.ListWithSize.Builder.fixed(dashAudio), dolby, volume,
        lossLessItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVolumeInfo")
public fun VolumeInfo?.orDefault(): bilibili.app.playurl.v1.VolumeInfo = this ?: VolumeInfo.defaultInstance

private fun VolumeInfo.protoMergeImpl(plus: pbandk.Message?): VolumeInfo = (plus as? VolumeInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VolumeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VolumeInfo {
    var measuredI = 0.0
    var measuredLra = 0.0
    var measuredTp = 0.0
    var measuredThreshold = 0.0
    var targetOffset = 0.0
    var targetI = 0.0
    var targetTp = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> measuredI = _fieldValue as Double
            2 -> measuredLra = _fieldValue as Double
            3 -> measuredTp = _fieldValue as Double
            4 -> measuredThreshold = _fieldValue as Double
            5 -> targetOffset = _fieldValue as Double
            6 -> targetI = _fieldValue as Double
            7 -> targetTp = _fieldValue as Double
        }
    }

    return VolumeInfo(measuredI, measuredLra, measuredTp, measuredThreshold,
        targetOffset, targetI, targetTp, unknownFields)
}
