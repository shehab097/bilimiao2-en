@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.view.v1

@pbandk.Export
public sealed class BizType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.BizType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "BizType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : BizType(0, "BizTypeNone")
    public object FOLLOW_VIDEO : BizType(1, "BizTypeFollowVideo")
    public object RESERVE_ACTIVITY : BizType(2, "BizTypeReserveActivity")
    public object JUMP_LINK : BizType(3, "BizTypeJumpLink")
    public object FAV_SEASON : BizType(4, "BizTypeFavSeason")
    public object RESERVE_GAME : BizType(5, "BizTypeReserveGame")
    public class UNRECOGNIZED(value: Int) : BizType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.BizType> {
        public val values: List<bilibili.app.view.v1.BizType> by lazy { listOf(NONE, FOLLOW_VIDEO, RESERVE_ACTIVITY, JUMP_LINK, FAV_SEASON, RESERVE_GAME) }
        override fun fromValue(value: Int): bilibili.app.view.v1.BizType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.BizType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No BizType with name: $name")
    }
}

@pbandk.Export
public sealed class Category(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.Category && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Category.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : Category(0, "CategoryUnknown")
    public object SEASON : Category(1, "CategorySeason")
    public class UNRECOGNIZED(value: Int) : Category(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.Category> {
        public val values: List<bilibili.app.view.v1.Category> by lazy { listOf(UNKNOWN, SEASON) }
        override fun fromValue(value: Int): bilibili.app.view.v1.Category = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.Category = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Category with name: $name")
    }
}

@pbandk.Export
public sealed class DescType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.DescType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DescType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : DescType(0, "DescTypeUnknown")
    public object TEXT : DescType(1, "DescTypeText")
    public object AT : DescType(2, "DescTypeAt")
    public class UNRECOGNIZED(value: Int) : DescType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.DescType> {
        public val values: List<bilibili.app.view.v1.DescType> by lazy { listOf(UNKNOWN, TEXT, AT) }
        override fun fromValue(value: Int): bilibili.app.view.v1.DescType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.DescType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DescType with name: $name")
    }
}

@pbandk.Export
public sealed class ECode(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.ECode && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ECode.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : ECode(0, "DEFAULT")
    public object CODE404 : ECode(1, "CODE404")
    public class UNRECOGNIZED(value: Int) : ECode(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.ECode> {
        public val values: List<bilibili.app.view.v1.ECode> by lazy { listOf(DEFAULT, CODE404) }
        override fun fromValue(value: Int): bilibili.app.view.v1.ECode = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.ECode = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ECode with name: $name")
    }
}

@pbandk.Export
public sealed class MaterialSource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.MaterialSource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MaterialSource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : MaterialSource(0, "Default")
    public object BI_JIAN : MaterialSource(1, "BiJian")
    public class UNRECOGNIZED(value: Int) : MaterialSource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.MaterialSource> {
        public val values: List<bilibili.app.view.v1.MaterialSource> by lazy { listOf(DEFAULT, BI_JIAN) }
        override fun fromValue(value: Int): bilibili.app.view.v1.MaterialSource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.MaterialSource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MaterialSource with name: $name")
    }
}

@pbandk.Export
public sealed class OperationCardType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.OperationCardType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OperationCardType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CARD_TYPE_NONE : OperationCardType(0, "CardTypeNone")
    public object CARD_TYPE_STANDARD : OperationCardType(1, "CardTypeStandard")
    public object CARD_TYPE_SKIP : OperationCardType(2, "CardTypeSkip")
    public class UNRECOGNIZED(value: Int) : OperationCardType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.OperationCardType> {
        public val values: List<bilibili.app.view.v1.OperationCardType> by lazy { listOf(CARD_TYPE_NONE, CARD_TYPE_STANDARD, CARD_TYPE_SKIP) }
        override fun fromValue(value: Int): bilibili.app.view.v1.OperationCardType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.OperationCardType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OperationCardType with name: $name")
    }
}

@pbandk.Export
public sealed class PayState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.PayState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PayState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : PayState(0, "PayStateUnknown")
    public object ACTIVE : PayState(1, "PayStateActive")
    public class UNRECOGNIZED(value: Int) : PayState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.PayState> {
        public val values: List<bilibili.app.view.v1.PayState> by lazy { listOf(UNKNOWN, ACTIVE) }
        override fun fromValue(value: Int): bilibili.app.view.v1.PayState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.PayState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PayState with name: $name")
    }
}

@pbandk.Export
public sealed class PlayerCardType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.PlayerCardType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PlayerCardType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE_VALUE : PlayerCardType(0, "PlayerCardTypeNone_VALUE")
    public object ATTENTION_VALUE : PlayerCardType(1, "PlayerCardTypeAttention_VALUE")
    public object OPERATION_VALUE : PlayerCardType(2, "PlayerCardTypeOperation_VALUE")
    public object CONTRACT_VALUE : PlayerCardType(3, "PlayerCardTypeContract_VALUE")
    public class UNRECOGNIZED(value: Int) : PlayerCardType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.PlayerCardType> {
        public val values: List<bilibili.app.view.v1.PlayerCardType> by lazy { listOf(NONE_VALUE, ATTENTION_VALUE, OPERATION_VALUE, CONTRACT_VALUE) }
        override fun fromValue(value: Int): bilibili.app.view.v1.PlayerCardType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.PlayerCardType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PlayerCardType with name: $name")
    }
}

@pbandk.Export
public sealed class PremiereState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.PremiereState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PremiereState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object PREMIERE_NONE : PremiereState(0, "premiere_none")
    public object PREMIERE_BEFORE : PremiereState(1, "premiere_before")
    public object PREMIERE_IN : PremiereState(2, "premiere_in")
    public object PREMIERE_AFTER : PremiereState(3, "premiere_after")
    public class UNRECOGNIZED(value: Int) : PremiereState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.PremiereState> {
        public val values: List<bilibili.app.view.v1.PremiereState> by lazy { listOf(PREMIERE_NONE, PREMIERE_BEFORE, PREMIERE_IN, PREMIERE_AFTER) }
        override fun fromValue(value: Int): bilibili.app.view.v1.PremiereState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.PremiereState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PremiereState with name: $name")
    }
}

@pbandk.Export
public sealed class SeasonType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.SeasonType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SeasonType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : SeasonType(0, "Unknown")
    public object BASE : SeasonType(1, "Base")
    public object GOOD : SeasonType(2, "Good")
    public class UNRECOGNIZED(value: Int) : SeasonType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.SeasonType> {
        public val values: List<bilibili.app.view.v1.SeasonType> by lazy { listOf(UNKNOWN, BASE, GOOD) }
        override fun fromValue(value: Int): bilibili.app.view.v1.SeasonType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.SeasonType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SeasonType with name: $name")
    }
}

@pbandk.Export
public sealed class TabOtype(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.TabOtype && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TabOtype.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN_OTYPE : TabOtype(0, "UnknownOtype")
    public object URL : TabOtype(1, "URL")
    public object TOPIC_NA : TabOtype(2, "TopicNA")
    public object CM_URI : TabOtype(3, "CmURI")
    public class UNRECOGNIZED(value: Int) : TabOtype(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.TabOtype> {
        public val values: List<bilibili.app.view.v1.TabOtype> by lazy { listOf(UNKNOWN_OTYPE, URL, TOPIC_NA, CM_URI) }
        override fun fromValue(value: Int): bilibili.app.view.v1.TabOtype = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.TabOtype = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TabOtype with name: $name")
    }
}

@pbandk.Export
public sealed class TabStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.view.v1.TabStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TabStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN_STYLE : TabStyle(0, "UnknownStyle")
    public object TEXT : TabStyle(1, "Text")
    public object PIC : TabStyle(2, "Pic")
    public class UNRECOGNIZED(value: Int) : TabStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.view.v1.TabStyle> {
        public val values: List<bilibili.app.view.v1.TabStyle> by lazy { listOf(UNKNOWN_STYLE, TEXT, PIC) }
        override fun fromValue(value: Int): bilibili.app.view.v1.TabStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.view.v1.TabStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TabStyle with name: $name")
    }
}

@pbandk.Export
public data class ActivityResource(
    val modPoolName: String = "",
    val modResourceName: String = "",
    val bgColor: String = "",
    val selectedBgColor: String = "",
    val textColor: String = "",
    val lightTextColor: String = "",
    val darkTextColor: String = "",
    val dividerColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ActivityResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ActivityResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ActivityResource> {
        public val defaultInstance: bilibili.app.view.v1.ActivityResource by lazy { bilibili.app.view.v1.ActivityResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ActivityResource = bilibili.app.view.v1.ActivityResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ActivityResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ActivityResource",
            messageClass = bilibili.app.view.v1.ActivityResource::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mod_pool_name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "modPoolName",
                        value = bilibili.app.view.v1.ActivityResource::modPoolName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mod_resource_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "modResourceName",
                        value = bilibili.app.view.v1.ActivityResource::modResourceName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.ActivityResource::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedBgColor",
                        value = bilibili.app.view.v1.ActivityResource::selectedBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.ActivityResource::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "light_text_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lightTextColor",
                        value = bilibili.app.view.v1.ActivityResource::lightTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dark_text_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "darkTextColor",
                        value = bilibili.app.view.v1.ActivityResource::darkTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "divider_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dividerColor",
                        value = bilibili.app.view.v1.ActivityResource::dividerColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ActivitySeason(
    val arc: bilibili.app.archive.v1.Arc? = null,
    val pages: List<bilibili.app.view.v1.ViewPage> = emptyList(),
    val ownerExt: bilibili.app.view.v1.OnwerExt? = null,
    val reqUser: bilibili.app.view.v1.ReqUser? = null,
    val elecRank: bilibili.app.view.v1.ElecRank? = null,
    val history: bilibili.app.view.v1.History? = null,
    val bvid: String = "",
    val honor: bilibili.app.view.v1.Honor? = null,
    val staff: List<bilibili.app.view.v1.Staff> = emptyList(),
    val ugcSeason: bilibili.app.view.v1.UgcSeason? = null,
    val tab: bilibili.app.view.v1.Tab? = null,
    val rank: bilibili.app.view.v1.Rank? = null,
    val order: bilibili.app.view.v1.Order? = null,
    val supportDislike: Boolean = false,
    val operationRelate: bilibili.app.view.v1.OperationRelate? = null,
    val activityResource: bilibili.app.view.v1.ActivityResource? = null,
    val shortLink: String = "",
    val label: bilibili.app.view.v1.Label? = null,
    val dislike: bilibili.app.view.v1.Dislike? = null,
    val playerIcon: bilibili.app.view.v1.PlayerIcon? = null,
    val shareSubtitle: String = "",
    val cmConfig: bilibili.app.view.v1.CMConfig? = null,
    val tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null,
    val argueMsg: String = "",
    val ecode: bilibili.app.view.v1.ECode = bilibili.app.view.v1.ECode.fromValue(0),
    val customConfig: bilibili.app.view.v1.CustomConfig? = null,
    val badgeUrl: String = "",
    val descV2: List<bilibili.app.view.v1.DescV2> = emptyList(),
    val config: bilibili.app.view.v1.Config? = null,
    val online: bilibili.app.view.v1.Online? = null,
    val arcExtra: bilibili.app.view.v1.ArcExtra? = null,
    val replyPreface: bilibili.app.view.v1.ReplyStyle? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ActivitySeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ActivitySeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ActivitySeason> {
        public val defaultInstance: bilibili.app.view.v1.ActivitySeason by lazy { bilibili.app.view.v1.ActivitySeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ActivitySeason = bilibili.app.view.v1.ActivitySeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ActivitySeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ActivitySeason",
            messageClass = bilibili.app.view.v1.ActivitySeason::class,
            messageCompanion = this,
            fields = buildList(32) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.app.view.v1.ActivitySeason::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ViewPage>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewPage.Companion)),
                        jsonName = "pages",
                        value = bilibili.app.view.v1.ActivitySeason::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner_ext",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OnwerExt.Companion),
                        jsonName = "ownerExt",
                        value = bilibili.app.view.v1.ActivitySeason::ownerExt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_user",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReqUser.Companion),
                        jsonName = "reqUser",
                        value = bilibili.app.view.v1.ActivitySeason::reqUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_rank",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ElecRank.Companion),
                        jsonName = "elecRank",
                        value = bilibili.app.view.v1.ActivitySeason::elecRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.History.Companion),
                        jsonName = "history",
                        value = bilibili.app.view.v1.ActivitySeason::history
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.ActivitySeason::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "honor",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Honor.Companion),
                        jsonName = "honor",
                        value = bilibili.app.view.v1.ActivitySeason::honor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Staff>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Staff.Companion)),
                        jsonName = "staff",
                        value = bilibili.app.view.v1.ActivitySeason::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_season",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeason.Companion),
                        jsonName = "ugcSeason",
                        value = bilibili.app.view.v1.ActivitySeason::ugcSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Tab.Companion),
                        jsonName = "tab",
                        value = bilibili.app.view.v1.ActivitySeason::tab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Rank.Companion),
                        jsonName = "rank",
                        value = bilibili.app.view.v1.ActivitySeason::rank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Order.Companion),
                        jsonName = "order",
                        value = bilibili.app.view.v1.ActivitySeason::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "support_dislike",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "supportDislike",
                        value = bilibili.app.view.v1.ActivitySeason::supportDislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operation_relate",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationRelate.Companion),
                        jsonName = "operationRelate",
                        value = bilibili.app.view.v1.ActivitySeason::operationRelate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_resource",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ActivityResource.Companion),
                        jsonName = "activityResource",
                        value = bilibili.app.view.v1.ActivitySeason::activityResource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.view.v1.ActivitySeason::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Label.Companion),
                        jsonName = "label",
                        value = bilibili.app.view.v1.ActivitySeason::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Dislike.Companion),
                        jsonName = "dislike",
                        value = bilibili.app.view.v1.ActivitySeason::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_icon",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PlayerIcon.Companion),
                        jsonName = "playerIcon",
                        value = bilibili.app.view.v1.ActivitySeason::playerIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.view.v1.ActivitySeason::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm_config",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CMConfig.Companion),
                        jsonName = "cmConfig",
                        value = bilibili.app.view.v1.ActivitySeason::cmConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tf_panel_customized",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.TFPanelCustomized.Companion),
                        jsonName = "tfPanelCustomized",
                        value = bilibili.app.view.v1.ActivitySeason::tfPanelCustomized
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "argue_msg",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "argueMsg",
                        value = bilibili.app.view.v1.ActivitySeason::argueMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ecode",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.ECode.Companion),
                        jsonName = "ecode",
                        value = bilibili.app.view.v1.ActivitySeason::ecode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "custom_config",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CustomConfig.Companion),
                        jsonName = "customConfig",
                        value = bilibili.app.view.v1.ActivitySeason::customConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_url",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badgeUrl",
                        value = bilibili.app.view.v1.ActivitySeason::badgeUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_v2",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.DescV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.DescV2.Companion)),
                        jsonName = "descV2",
                        value = bilibili.app.view.v1.ActivitySeason::descV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Config.Companion),
                        jsonName = "config",
                        value = bilibili.app.view.v1.ActivitySeason::config
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Online.Companion),
                        jsonName = "online",
                        value = bilibili.app.view.v1.ActivitySeason::online
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_extra",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ArcExtra.Companion),
                        jsonName = "arcExtra",
                        value = bilibili.app.view.v1.ActivitySeason::arcExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_preface",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReplyStyle.Companion),
                        jsonName = "replyPreface",
                        value = bilibili.app.view.v1.ActivitySeason::replyPreface
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AddContractReq(
    val aid: Long = 0L,
    val upMid: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.AddContractReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AddContractReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.AddContractReq> {
        public val defaultInstance: bilibili.app.view.v1.AddContractReq by lazy { bilibili.app.view.v1.AddContractReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.AddContractReq = bilibili.app.view.v1.AddContractReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AddContractReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.AddContractReq",
            messageClass = bilibili.app.view.v1.AddContractReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.AddContractReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.app.view.v1.AddContractReq::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.AddContractReq::spmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdInfo(
    val creativeId: Long = 0L,
    val creativeType: Long = 0L,
    val creativeContent: bilibili.app.view.v1.CreativeContent? = null,
    val adCb: String = "",
    val cardType: Int = 0,
    val extra: pbandk.ByteArr = pbandk.ByteArr.empty,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.AdInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AdInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.AdInfo> {
        public val defaultInstance: bilibili.app.view.v1.AdInfo by lazy { bilibili.app.view.v1.AdInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.AdInfo = bilibili.app.view.v1.AdInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AdInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.AdInfo",
            messageClass = bilibili.app.view.v1.AdInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "creative_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "creativeId",
                        value = bilibili.app.view.v1.AdInfo::creativeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "creative_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "creativeType",
                        value = bilibili.app.view.v1.AdInfo::creativeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "creative_content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CreativeContent.Companion),
                        jsonName = "creativeContent",
                        value = bilibili.app.view.v1.AdInfo::creativeContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_cb",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adCb",
                        value = bilibili.app.view.v1.AdInfo::adCb
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cardType",
                        value = bilibili.app.view.v1.AdInfo::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bytes(),
                        jsonName = "extra",
                        value = bilibili.app.view.v1.AdInfo::extra
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ArcExtra(
    val arcPubLocation: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ArcExtra = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcExtra> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ArcExtra> {
        public val defaultInstance: bilibili.app.view.v1.ArcExtra by lazy { bilibili.app.view.v1.ArcExtra() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ArcExtra = bilibili.app.view.v1.ArcExtra.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcExtra> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ArcExtra",
            messageClass = bilibili.app.view.v1.ArcExtra::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_pub_location",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "arcPubLocation",
                        value = bilibili.app.view.v1.ArcExtra::arcPubLocation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ArcsPlayer(
    val aid: Long = 0L,
    val playerInfo: Map<Long, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ArcsPlayer = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcsPlayer> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ArcsPlayer> {
        public val defaultInstance: bilibili.app.view.v1.ArcsPlayer by lazy { bilibili.app.view.v1.ArcsPlayer() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ArcsPlayer = bilibili.app.view.v1.ArcsPlayer.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcsPlayer> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ArcsPlayer",
            messageClass = bilibili.app.view.v1.ArcsPlayer::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ArcsPlayer::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_info",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Map<Long, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int64(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "playerInfo",
                        value = bilibili.app.view.v1.ArcsPlayer::playerInfo
                    )
                )
            }
        )
    }

    public data class PlayerInfoEntry(
        override val key: Long = 0L,
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Long, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry> {
            public val defaultInstance: bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry by lazy { bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry = bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry",
                messageClass = bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "key",
                            value = bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Asset(
    val paid: Int = 0,
    val price: Long = 0L,
    val msg: bilibili.app.view.v1.AssetMsg? = null,
    val previewMsg: bilibili.app.view.v1.AssetMsg? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Asset = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Asset> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Asset> {
        public val defaultInstance: bilibili.app.view.v1.Asset by lazy { bilibili.app.view.v1.Asset() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Asset = bilibili.app.view.v1.Asset.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Asset> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Asset",
            messageClass = bilibili.app.view.v1.Asset::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "paid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "paid",
                        value = bilibili.app.view.v1.Asset::paid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "price",
                        value = bilibili.app.view.v1.Asset::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.AssetMsg.Companion),
                        jsonName = "msg",
                        value = bilibili.app.view.v1.Asset::msg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "preview_msg",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.AssetMsg.Companion),
                        jsonName = "previewMsg",
                        value = bilibili.app.view.v1.Asset::previewMsg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AssetMsg(
    val desc1: String = "",
    val desc2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.AssetMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AssetMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.AssetMsg> {
        public val defaultInstance: bilibili.app.view.v1.AssetMsg by lazy { bilibili.app.view.v1.AssetMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.AssetMsg = bilibili.app.view.v1.AssetMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.AssetMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.AssetMsg",
            messageClass = bilibili.app.view.v1.AssetMsg::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc1",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc1",
                        value = bilibili.app.view.v1.AssetMsg::desc1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc2",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc2",
                        value = bilibili.app.view.v1.AssetMsg::desc2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Attention(
    val startTime: Int = 0,
    val endTime: Int = 0,
    val posX: Double = 0.0,
    val posY: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Attention = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Attention> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Attention> {
        public val defaultInstance: bilibili.app.view.v1.Attention by lazy { bilibili.app.view.v1.Attention() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Attention = bilibili.app.view.v1.Attention.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Attention> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Attention",
            messageClass = bilibili.app.view.v1.Attention::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "startTime",
                        value = bilibili.app.view.v1.Attention::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "endTime",
                        value = bilibili.app.view.v1.Attention::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos_x",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "posX",
                        value = bilibili.app.view.v1.Attention::posX
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos_y",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "posY",
                        value = bilibili.app.view.v1.Attention::posY
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Audio(
    val title: String = "",
    val coverUrl: String = "",
    val songId: Long = 0L,
    val playCount: Long = 0L,
    val replyCount: Long = 0L,
    val upperId: Long = 0L,
    val entrance: String = "",
    val songAttr: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Audio = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Audio> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Audio> {
        public val defaultInstance: bilibili.app.view.v1.Audio by lazy { bilibili.app.view.v1.Audio() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Audio = bilibili.app.view.v1.Audio.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Audio> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Audio",
            messageClass = bilibili.app.view.v1.Audio::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Audio::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverUrl",
                        value = bilibili.app.view.v1.Audio::coverUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "song_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "songId",
                        value = bilibili.app.view.v1.Audio::songId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playCount",
                        value = bilibili.app.view.v1.Audio::playCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_count",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "replyCount",
                        value = bilibili.app.view.v1.Audio::replyCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upper_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upperId",
                        value = bilibili.app.view.v1.Audio::upperId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entrance",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "entrance",
                        value = bilibili.app.view.v1.Audio::entrance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "song_attr",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "songAttr",
                        value = bilibili.app.view.v1.Audio::songAttr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BadgeStyle(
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BadgeStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BadgeStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BadgeStyle> {
        public val defaultInstance: bilibili.app.view.v1.BadgeStyle by lazy { bilibili.app.view.v1.BadgeStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BadgeStyle = bilibili.app.view.v1.BadgeStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BadgeStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BadgeStyle",
            messageClass = bilibili.app.view.v1.BadgeStyle::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.BadgeStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.BadgeStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.view.v1.BadgeStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.BadgeStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.view.v1.BadgeStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.app.view.v1.BadgeStyle::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.app.view.v1.BadgeStyle::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.app.view.v1.BadgeStyle::bgStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Bgm(
    val sid: Long = 0L,
    val mid: Long = 0L,
    val title: String = "",
    val author: String = "",
    val jumpUrl: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Bgm = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Bgm> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Bgm> {
        public val defaultInstance: bilibili.app.view.v1.Bgm by lazy { bilibili.app.view.v1.Bgm() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Bgm = bilibili.app.view.v1.Bgm.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Bgm> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Bgm",
            messageClass = bilibili.app.view.v1.Bgm::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.app.view.v1.Bgm::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.Bgm::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Bgm::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.app.view.v1.Bgm::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jumpUrl",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.app.view.v1.Bgm::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.Bgm::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BizFavSeasonParam(
    val seasonId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BizFavSeasonParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizFavSeasonParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BizFavSeasonParam> {
        public val defaultInstance: bilibili.app.view.v1.BizFavSeasonParam by lazy { bilibili.app.view.v1.BizFavSeasonParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BizFavSeasonParam = bilibili.app.view.v1.BizFavSeasonParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizFavSeasonParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BizFavSeasonParam",
            messageClass = bilibili.app.view.v1.BizFavSeasonParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.BizFavSeasonParam::seasonId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BizFollowVideoParam(
    val seasonId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BizFollowVideoParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizFollowVideoParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BizFollowVideoParam> {
        public val defaultInstance: bilibili.app.view.v1.BizFollowVideoParam by lazy { bilibili.app.view.v1.BizFollowVideoParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BizFollowVideoParam = bilibili.app.view.v1.BizFollowVideoParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizFollowVideoParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BizFollowVideoParam",
            messageClass = bilibili.app.view.v1.BizFollowVideoParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.BizFollowVideoParam::seasonId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BizJumpLinkParam(
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BizJumpLinkParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizJumpLinkParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BizJumpLinkParam> {
        public val defaultInstance: bilibili.app.view.v1.BizJumpLinkParam by lazy { bilibili.app.view.v1.BizJumpLinkParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BizJumpLinkParam = bilibili.app.view.v1.BizJumpLinkParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizJumpLinkParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BizJumpLinkParam",
            messageClass = bilibili.app.view.v1.BizJumpLinkParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.BizJumpLinkParam::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BizReserveActivityParam(
    val activityId: Long = 0L,
    val from: String = "",
    val type: String = "",
    val oid: Long = 0L,
    val reserveId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BizReserveActivityParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizReserveActivityParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BizReserveActivityParam> {
        public val defaultInstance: bilibili.app.view.v1.BizReserveActivityParam by lazy { bilibili.app.view.v1.BizReserveActivityParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BizReserveActivityParam = bilibili.app.view.v1.BizReserveActivityParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizReserveActivityParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BizReserveActivityParam",
            messageClass = bilibili.app.view.v1.BizReserveActivityParam::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.app.view.v1.BizReserveActivityParam::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.BizReserveActivityParam::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.BizReserveActivityParam::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.view.v1.BizReserveActivityParam::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.app.view.v1.BizReserveActivityParam::reserveId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BizReserveGameParam(
    val gameId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BizReserveGameParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizReserveGameParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BizReserveGameParam> {
        public val defaultInstance: bilibili.app.view.v1.BizReserveGameParam by lazy { bilibili.app.view.v1.BizReserveGameParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BizReserveGameParam = bilibili.app.view.v1.BizReserveGameParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BizReserveGameParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BizReserveGameParam",
            messageClass = bilibili.app.view.v1.BizReserveGameParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "gameId",
                        value = bilibili.app.view.v1.BizReserveGameParam::gameId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Button> {
        public val defaultInstance: bilibili.app.view.v1.Button by lazy { bilibili.app.view.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Button = bilibili.app.view.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Button",
            messageClass = bilibili.app.view.v1.Button::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Button::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Button::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.Button::icon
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
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val jumpLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ButtonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ButtonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ButtonStyle> {
        public val defaultInstance: bilibili.app.view.v1.ButtonStyle by lazy { bilibili.app.view.v1.ButtonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ButtonStyle = bilibili.app.view.v1.ButtonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ButtonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ButtonStyle",
            messageClass = bilibili.app.view.v1.ButtonStyle::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.ButtonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.ButtonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.view.v1.ButtonStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.ButtonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.view.v1.ButtonStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_link",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpLink",
                        value = bilibili.app.view.v1.ButtonStyle::jumpLink
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BuzzwordConfig(
    val name: String = "",
    val schema: String = "",
    val source: Int = 0,
    val start: Long = 0L,
    val end: Long = 0L,
    val followControl: Boolean = false,
    val id: Long = 0L,
    val buzzwordId: Long = 0L,
    val schemaType: Int = 0,
    val picture: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.BuzzwordConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BuzzwordConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.BuzzwordConfig> {
        public val defaultInstance: bilibili.app.view.v1.BuzzwordConfig by lazy { bilibili.app.view.v1.BuzzwordConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.BuzzwordConfig = bilibili.app.view.v1.BuzzwordConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.BuzzwordConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.BuzzwordConfig",
            messageClass = bilibili.app.view.v1.BuzzwordConfig::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.BuzzwordConfig::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schema",
                        value = bilibili.app.view.v1.BuzzwordConfig::schema
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "source",
                        value = bilibili.app.view.v1.BuzzwordConfig::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "start",
                        value = bilibili.app.view.v1.BuzzwordConfig::start
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "end",
                        value = bilibili.app.view.v1.BuzzwordConfig::end
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_control",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "followControl",
                        value = bilibili.app.view.v1.BuzzwordConfig::followControl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.BuzzwordConfig::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buzzword_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "buzzwordId",
                        value = bilibili.app.view.v1.BuzzwordConfig::buzzwordId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "schemaType",
                        value = bilibili.app.view.v1.BuzzwordConfig::schemaType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "picture",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "picture",
                        value = bilibili.app.view.v1.BuzzwordConfig::picture
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CacheViewReply(
    val arc: bilibili.app.archive.v1.Arc? = null,
    val pages: List<bilibili.app.view.v1.ViewPage> = emptyList(),
    val ownerExt: bilibili.app.view.v1.OnwerExt? = null,
    val reqUser: bilibili.app.view.v1.ReqUser? = null,
    val season: bilibili.app.view.v1.Season? = null,
    val elecRank: bilibili.app.view.v1.ElecRank? = null,
    val history: bilibili.app.view.v1.History? = null,
    val dislike: bilibili.app.view.v1.Dislike? = null,
    val playerIcon: bilibili.app.view.v1.PlayerIcon? = null,
    val bvid: String = "",
    val shortLink: String = "",
    val shareSubtitle: String = "",
    val tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null,
    val online: bilibili.app.view.v1.Online? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CacheViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CacheViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CacheViewReply> {
        public val defaultInstance: bilibili.app.view.v1.CacheViewReply by lazy { bilibili.app.view.v1.CacheViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CacheViewReply = bilibili.app.view.v1.CacheViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CacheViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CacheViewReply",
            messageClass = bilibili.app.view.v1.CacheViewReply::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.app.view.v1.CacheViewReply::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ViewPage>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewPage.Companion)),
                        jsonName = "pages",
                        value = bilibili.app.view.v1.CacheViewReply::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner_ext",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OnwerExt.Companion),
                        jsonName = "ownerExt",
                        value = bilibili.app.view.v1.CacheViewReply::ownerExt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_user",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReqUser.Companion),
                        jsonName = "reqUser",
                        value = bilibili.app.view.v1.CacheViewReply::reqUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Season.Companion),
                        jsonName = "season",
                        value = bilibili.app.view.v1.CacheViewReply::season
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_rank",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ElecRank.Companion),
                        jsonName = "elecRank",
                        value = bilibili.app.view.v1.CacheViewReply::elecRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.History.Companion),
                        jsonName = "history",
                        value = bilibili.app.view.v1.CacheViewReply::history
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Dislike.Companion),
                        jsonName = "dislike",
                        value = bilibili.app.view.v1.CacheViewReply::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PlayerIcon.Companion),
                        jsonName = "playerIcon",
                        value = bilibili.app.view.v1.CacheViewReply::playerIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.CacheViewReply::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.view.v1.CacheViewReply::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.view.v1.CacheViewReply::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tf_panel_customized",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.TFPanelCustomized.Companion),
                        jsonName = "tfPanelCustomized",
                        value = bilibili.app.view.v1.CacheViewReply::tfPanelCustomized
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Online.Companion),
                        jsonName = "online",
                        value = bilibili.app.view.v1.CacheViewReply::online
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CacheViewReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val from: String = "",
    val trackid: String = "",
    val adExtra: String = "",
    val spmid: String = "",
    val fromSpmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CacheViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CacheViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CacheViewReq> {
        public val defaultInstance: bilibili.app.view.v1.CacheViewReq by lazy { bilibili.app.view.v1.CacheViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CacheViewReq = bilibili.app.view.v1.CacheViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CacheViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CacheViewReq",
            messageClass = bilibili.app.view.v1.CacheViewReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.CacheViewReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.CacheViewReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.CacheViewReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.view.v1.CacheViewReq::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.app.view.v1.CacheViewReq::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.CacheViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.CacheViewReq::fromSpmid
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
    val sign: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Chronos = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Chronos> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Chronos> {
        public val defaultInstance: bilibili.app.view.v1.Chronos by lazy { bilibili.app.view.v1.Chronos() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Chronos = bilibili.app.view.v1.Chronos.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Chronos> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Chronos",
            messageClass = bilibili.app.view.v1.Chronos::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.view.v1.Chronos::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "file",
                        value = bilibili.app.view.v1.Chronos::file
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.app.view.v1.Chronos::sign
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ChronosPkgReq(
    val serviceKey: String = "",
    val engineVersion: String = "",
    val messageProtocol: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ChronosPkgReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ChronosPkgReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ChronosPkgReq> {
        public val defaultInstance: bilibili.app.view.v1.ChronosPkgReq by lazy { bilibili.app.view.v1.ChronosPkgReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ChronosPkgReq = bilibili.app.view.v1.ChronosPkgReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ChronosPkgReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ChronosPkgReq",
            messageClass = bilibili.app.view.v1.ChronosPkgReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "service_key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "serviceKey",
                        value = bilibili.app.view.v1.ChronosPkgReq::serviceKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "engine_version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "engineVersion",
                        value = bilibili.app.view.v1.ChronosPkgReq::engineVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message_protocol",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "messageProtocol",
                        value = bilibili.app.view.v1.ChronosPkgReq::messageProtocol
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickActivitySeasonReq(
    val orderType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0),
    val spmid: String = "",
    val action: Long = 0L,
    val orderParam: OrderParam<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class OrderParam<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Reserve(reserve: bilibili.app.view.v1.BizReserveActivityParam) : OrderParam<bilibili.app.view.v1.BizReserveActivityParam>(reserve)
        public class FavSeason(favSeason: bilibili.app.view.v1.BizFavSeasonParam) : OrderParam<bilibili.app.view.v1.BizFavSeasonParam>(favSeason)
    }

    val reserve: bilibili.app.view.v1.BizReserveActivityParam?
        get() = (orderParam as? OrderParam.Reserve)?.value
    val favSeason: bilibili.app.view.v1.BizFavSeasonParam?
        get() = (orderParam as? OrderParam.FavSeason)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ClickActivitySeasonReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickActivitySeasonReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ClickActivitySeasonReq> {
        public val defaultInstance: bilibili.app.view.v1.ClickActivitySeasonReq by lazy { bilibili.app.view.v1.ClickActivitySeasonReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ClickActivitySeasonReq = bilibili.app.view.v1.ClickActivitySeasonReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickActivitySeasonReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ClickActivitySeasonReq",
            messageClass = bilibili.app.view.v1.ClickActivitySeasonReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.BizType.Companion),
                        jsonName = "orderType",
                        value = bilibili.app.view.v1.ClickActivitySeasonReq::orderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ClickActivitySeasonReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "reserve",
                        value = bilibili.app.view.v1.ClickActivitySeasonReq::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_season",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizFavSeasonParam.Companion),
                        oneofMember = true,
                        jsonName = "favSeason",
                        value = bilibili.app.view.v1.ClickActivitySeasonReq::favSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "action",
                        value = bilibili.app.view.v1.ClickActivitySeasonReq::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickPlayerCardReply(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ClickPlayerCardReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickPlayerCardReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ClickPlayerCardReply> {
        public val defaultInstance: bilibili.app.view.v1.ClickPlayerCardReply by lazy { bilibili.app.view.v1.ClickPlayerCardReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ClickPlayerCardReply = bilibili.app.view.v1.ClickPlayerCardReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickPlayerCardReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ClickPlayerCardReply",
            messageClass = bilibili.app.view.v1.ClickPlayerCardReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.view.v1.ClickPlayerCardReply::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickPlayerCardReq(
    val id: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val action: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ClickPlayerCardReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickPlayerCardReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ClickPlayerCardReq> {
        public val defaultInstance: bilibili.app.view.v1.ClickPlayerCardReq by lazy { bilibili.app.view.v1.ClickPlayerCardReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ClickPlayerCardReq = bilibili.app.view.v1.ClickPlayerCardReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ClickPlayerCardReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ClickPlayerCardReq",
            messageClass = bilibili.app.view.v1.ClickPlayerCardReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.ClickPlayerCardReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ClickPlayerCardReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ClickPlayerCardReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "action",
                        value = bilibili.app.view.v1.ClickPlayerCardReq::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ClickPlayerCardReq::spmid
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CM = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CM> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CM> {
        public val defaultInstance: bilibili.app.view.v1.CM by lazy { bilibili.app.view.v1.CM() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CM = bilibili.app.view.v1.CM.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CM> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CM",
            messageClass = bilibili.app.view.v1.CM::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "sourceContent",
                        value = bilibili.app.view.v1.CM::sourceContent
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CMConfig(
    val adsControl: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CMConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CMConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CMConfig> {
        public val defaultInstance: bilibili.app.view.v1.CMConfig by lazy { bilibili.app.view.v1.CMConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CMConfig = bilibili.app.view.v1.CMConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CMConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CMConfig",
            messageClass = bilibili.app.view.v1.CMConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ads_control",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "adsControl",
                        value = bilibili.app.view.v1.CMConfig::adsControl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CmIpad(
    val cm: bilibili.app.view.v1.CM? = null,
    val author: bilibili.app.archive.v1.Author? = null,
    val stat: bilibili.app.archive.v1.Stat? = null,
    val duration: Long = 0L,
    val aid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CmIpad = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CmIpad> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CmIpad> {
        public val defaultInstance: bilibili.app.view.v1.CmIpad by lazy { bilibili.app.view.v1.CmIpad() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CmIpad = bilibili.app.view.v1.CmIpad.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CmIpad> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CmIpad",
            messageClass = bilibili.app.view.v1.CmIpad::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CM.Companion),
                        jsonName = "cm",
                        value = bilibili.app.view.v1.CmIpad::cm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.app.view.v1.CmIpad::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.view.v1.CmIpad::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.view.v1.CmIpad::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.CmIpad::aid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CoinCustom(
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CoinCustom = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CoinCustom> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CoinCustom> {
        public val defaultInstance: bilibili.app.view.v1.CoinCustom by lazy { bilibili.app.view.v1.CoinCustom() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CoinCustom = bilibili.app.view.v1.CoinCustom.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CoinCustom> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CoinCustom",
            messageClass = bilibili.app.view.v1.CoinCustom::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.app.view.v1.CoinCustom::toast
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
    val mid: Long = 0L,
    val command: String = "",
    val content: String = "",
    val progress: Int = 0,
    val ctime: String = "",
    val mtime: String = "",
    val extra: String = "",
    val idStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CommandDm = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CommandDm> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CommandDm> {
        public val defaultInstance: bilibili.app.view.v1.CommandDm by lazy { bilibili.app.view.v1.CommandDm() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CommandDm = bilibili.app.view.v1.CommandDm.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CommandDm> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CommandDm",
            messageClass = bilibili.app.view.v1.CommandDm::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.CommandDm::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.view.v1.CommandDm::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.CommandDm::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "command",
                        value = bilibili.app.view.v1.CommandDm::command
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.app.view.v1.CommandDm::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.app.view.v1.CommandDm::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctime",
                        value = bilibili.app.view.v1.CommandDm::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mtime",
                        value = bilibili.app.view.v1.CommandDm::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extra",
                        value = bilibili.app.view.v1.CommandDm::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id_str",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.app.view.v1.CommandDm::idStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Config(
    val relatesTitle: String = "",
    val relatesStyle: Int = 0,
    val relateGifExp: Int = 0,
    val endPageHalf: Int = 0,
    val endPageFull: Int = 0,
    val autoSwindow: Boolean = false,
    val popupInfo: Boolean = false,
    val abtestSmallWindow: String = "",
    val recThreePointStyle: Int = 0,
    val isAbsoluteTime: Boolean = false,
    val newSwindow: Boolean = false,
    val relatesBiserial: Boolean = false,
    val listenerConf: bilibili.app.view.v1.ListenerConfig? = null,
    val relatesFeedStyle: String = "",
    val relatesFeedPopup: Boolean = false,
    val relatesHasNext: Boolean = false,
    val localPlay: Int = 0,
    val playStory: Boolean = false,
    val arcPlayStory: Boolean = false,
    val storyIcon: String = "",
    val landscapeStory: Boolean = false,
    val arcLandscapeStory: Boolean = false,
    val landscapeIcon: String = "",
    val showListenButton: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Config = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Config> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Config> {
        public val defaultInstance: bilibili.app.view.v1.Config by lazy { bilibili.app.view.v1.Config() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Config = bilibili.app.view.v1.Config.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Config> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Config",
            messageClass = bilibili.app.view.v1.Config::class,
            messageCompanion = this,
            fields = buildList(24) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "relatesTitle",
                        value = bilibili.app.view.v1.Config::relatesTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "relatesStyle",
                        value = bilibili.app.view.v1.Config::relatesStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relate_gif_exp",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "relateGifExp",
                        value = bilibili.app.view.v1.Config::relateGifExp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_page_half",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "endPageHalf",
                        value = bilibili.app.view.v1.Config::endPageHalf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_page_full",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "endPageFull",
                        value = bilibili.app.view.v1.Config::endPageFull
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "auto_swindow",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "autoSwindow",
                        value = bilibili.app.view.v1.Config::autoSwindow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "popup_info",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "popupInfo",
                        value = bilibili.app.view.v1.Config::popupInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "abtest_small_window",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "abtestSmallWindow",
                        value = bilibili.app.view.v1.Config::abtestSmallWindow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_three_point_style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "recThreePointStyle",
                        value = bilibili.app.view.v1.Config::recThreePointStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_absolute_time",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAbsoluteTime",
                        value = bilibili.app.view.v1.Config::isAbsoluteTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_swindow",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "newSwindow",
                        value = bilibili.app.view.v1.Config::newSwindow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_biserial",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "relatesBiserial",
                        value = bilibili.app.view.v1.Config::relatesBiserial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "listener_conf",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ListenerConfig.Companion),
                        jsonName = "listenerConf",
                        value = bilibili.app.view.v1.Config::listenerConf
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_feed_style",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "relatesFeedStyle",
                        value = bilibili.app.view.v1.Config::relatesFeedStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_feed_popup",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "relatesFeedPopup",
                        value = bilibili.app.view.v1.Config::relatesFeedPopup
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_has_next",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "relatesHasNext",
                        value = bilibili.app.view.v1.Config::relatesHasNext
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_play",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localPlay",
                        value = bilibili.app.view.v1.Config::localPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_story",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playStory",
                        value = bilibili.app.view.v1.Config::playStory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_play_story",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "arcPlayStory",
                        value = bilibili.app.view.v1.Config::arcPlayStory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "story_icon",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "storyIcon",
                        value = bilibili.app.view.v1.Config::storyIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_story",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "landscapeStory",
                        value = bilibili.app.view.v1.Config::landscapeStory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_landscape_story",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "arcLandscapeStory",
                        value = bilibili.app.view.v1.Config::arcLandscapeStory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "landscape_icon",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "landscapeIcon",
                        value = bilibili.app.view.v1.Config::landscapeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_listen_button",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showListenButton",
                        value = bilibili.app.view.v1.Config::showListenButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ContinuousPlayReply(
    val relates: List<bilibili.app.view.v1.Relate> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ContinuousPlayReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContinuousPlayReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ContinuousPlayReply> {
        public val defaultInstance: bilibili.app.view.v1.ContinuousPlayReply by lazy { bilibili.app.view.v1.ContinuousPlayReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ContinuousPlayReply = bilibili.app.view.v1.ContinuousPlayReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContinuousPlayReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ContinuousPlayReply",
            messageClass = bilibili.app.view.v1.ContinuousPlayReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Relate.Companion)),
                        jsonName = "relates",
                        value = bilibili.app.view.v1.ContinuousPlayReply::relates
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ContinuousPlayReq(
    val aid: Long = 0L,
    val from: String = "",
    val trackid: String = "",
    val spmid: String = "",
    val fromSpmid: String = "",
    val autoplay: Int = 0,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val deviceType: Long = 0L,
    val sessionId: String = "",
    val displayId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ContinuousPlayReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContinuousPlayReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ContinuousPlayReq> {
        public val defaultInstance: bilibili.app.view.v1.ContinuousPlayReq by lazy { bilibili.app.view.v1.ContinuousPlayReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ContinuousPlayReq = bilibili.app.view.v1.ContinuousPlayReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContinuousPlayReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ContinuousPlayReq",
            messageClass = bilibili.app.view.v1.ContinuousPlayReq::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ContinuousPlayReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.ContinuousPlayReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.view.v1.ContinuousPlayReq::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ContinuousPlayReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.ContinuousPlayReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "autoplay",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoplay",
                        value = bilibili.app.view.v1.ContinuousPlayReq::autoplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.ContinuousPlayReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "deviceType",
                        value = bilibili.app.view.v1.ContinuousPlayReq::deviceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.app.view.v1.ContinuousPlayReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_id",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "displayId",
                        value = bilibili.app.view.v1.ContinuousPlayReq::displayId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ContractCard(
    val displayProgress: Float = 0.0F,
    val displayAccuracy: Long = 0L,
    val displayDuration: Long = 0L,
    val showMode: Int = 0,
    val pageType: Int = 0,
    val upper: bilibili.app.view.v1.UpperInfos? = null,
    val isFollowDisplay: Int = 0,
    val text: bilibili.app.view.v1.ContractText? = null,
    val followDisplayEndDuration: Long = 0L,
    val isPlayDisplay: Int = 0,
    val isInteractDisplay: Int = 0,
    val playDisplaySwitch: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ContractCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContractCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ContractCard> {
        public val defaultInstance: bilibili.app.view.v1.ContractCard by lazy { bilibili.app.view.v1.ContractCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ContractCard = bilibili.app.view.v1.ContractCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContractCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ContractCard",
            messageClass = bilibili.app.view.v1.ContractCard::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_progress",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "displayProgress",
                        value = bilibili.app.view.v1.ContractCard::displayProgress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_accuracy",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "displayAccuracy",
                        value = bilibili.app.view.v1.ContractCard::displayAccuracy
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "displayDuration",
                        value = bilibili.app.view.v1.ContractCard::displayDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showMode",
                        value = bilibili.app.view.v1.ContractCard::showMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageType",
                        value = bilibili.app.view.v1.ContractCard::pageType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upper",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UpperInfos.Companion),
                        jsonName = "upper",
                        value = bilibili.app.view.v1.ContractCard::upper
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow_display",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollowDisplay",
                        value = bilibili.app.view.v1.ContractCard::isFollowDisplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ContractText.Companion),
                        jsonName = "text",
                        value = bilibili.app.view.v1.ContractCard::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_display_end_duration",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "followDisplayEndDuration",
                        value = bilibili.app.view.v1.ContractCard::followDisplayEndDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_play_display",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPlayDisplay",
                        value = bilibili.app.view.v1.ContractCard::isPlayDisplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_interact_display",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isInteractDisplay",
                        value = bilibili.app.view.v1.ContractCard::isInteractDisplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_display_switch",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playDisplaySwitch",
                        value = bilibili.app.view.v1.ContractCard::playDisplaySwitch
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ContractText(
    val title: String = "",
    val subtitle: String = "",
    val inlineTitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ContractText = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContractText> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ContractText> {
        public val defaultInstance: bilibili.app.view.v1.ContractText by lazy { bilibili.app.view.v1.ContractText() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ContractText = bilibili.app.view.v1.ContractText.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ContractText> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ContractText",
            messageClass = bilibili.app.view.v1.ContractText::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.ContractText::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.view.v1.ContractText::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineTitle",
                        value = bilibili.app.view.v1.ContractText::inlineTitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreativeContent(
    val title: String = "",
    val description: String = "",
    val buttonTitle: String = "",
    val videoId: Long = 0L,
    val username: String = "",
    val imageUrl: String = "",
    val imageMd5: String = "",
    val logUrl: String = "",
    val logMd5: String = "",
    val url: String = "",
    val clickUrl: String = "",
    val showUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CreativeContent = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CreativeContent> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CreativeContent> {
        public val defaultInstance: bilibili.app.view.v1.CreativeContent by lazy { bilibili.app.view.v1.CreativeContent() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CreativeContent = bilibili.app.view.v1.CreativeContent.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CreativeContent> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CreativeContent",
            messageClass = bilibili.app.view.v1.CreativeContent::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.CreativeContent::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.app.view.v1.CreativeContent::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.app.view.v1.CreativeContent::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "videoId",
                        value = bilibili.app.view.v1.CreativeContent::videoId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "username",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "username",
                        value = bilibili.app.view.v1.CreativeContent::username
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageUrl",
                        value = bilibili.app.view.v1.CreativeContent::imageUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_md5",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageMd5",
                        value = bilibili.app.view.v1.CreativeContent::imageMd5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "log_url",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logUrl",
                        value = bilibili.app.view.v1.CreativeContent::logUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "log_md5",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logMd5",
                        value = bilibili.app.view.v1.CreativeContent::logMd5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.CreativeContent::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_url",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickUrl",
                        value = bilibili.app.view.v1.CreativeContent::clickUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_url",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showUrl",
                        value = bilibili.app.view.v1.CreativeContent::showUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CustomConfig(
    val redirectUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.CustomConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CustomConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.CustomConfig> {
        public val defaultInstance: bilibili.app.view.v1.CustomConfig by lazy { bilibili.app.view.v1.CustomConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.CustomConfig = bilibili.app.view.v1.CustomConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.CustomConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.CustomConfig",
            messageClass = bilibili.app.view.v1.CustomConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "redirect_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "redirectUrl",
                        value = bilibili.app.view.v1.CustomConfig::redirectUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DescV2(
    val text: String = "",
    val type: bilibili.app.view.v1.DescType = bilibili.app.view.v1.DescType.fromValue(0),
    val uri: String = "",
    val rid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.DescV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DescV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.DescV2> {
        public val defaultInstance: bilibili.app.view.v1.DescV2 by lazy { bilibili.app.view.v1.DescV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.DescV2 = bilibili.app.view.v1.DescV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DescV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.DescV2",
            messageClass = bilibili.app.view.v1.DescV2::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.DescV2::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.DescType.Companion),
                        jsonName = "type",
                        value = bilibili.app.view.v1.DescV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.DescV2::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.app.view.v1.DescV2::rid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dislike(
    val title: String = "",
    val subtitle: String = "",
    val reasons: List<bilibili.app.view.v1.DislikeReasons> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Dislike = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Dislike> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Dislike> {
        public val defaultInstance: bilibili.app.view.v1.Dislike by lazy { bilibili.app.view.v1.Dislike() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Dislike = bilibili.app.view.v1.Dislike.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Dislike> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Dislike",
            messageClass = bilibili.app.view.v1.Dislike::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Dislike::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.view.v1.Dislike::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reasons",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.DislikeReasons>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.DislikeReasons.Companion)),
                        jsonName = "reasons",
                        value = bilibili.app.view.v1.Dislike::reasons
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DislikeReasons(
    val id: Long = 0L,
    val mid: Long = 0L,
    val rid: Int = 0,
    val tagId: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.DislikeReasons = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DislikeReasons> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.DislikeReasons> {
        public val defaultInstance: bilibili.app.view.v1.DislikeReasons by lazy { bilibili.app.view.v1.DislikeReasons() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.DislikeReasons = bilibili.app.view.v1.DislikeReasons.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DislikeReasons> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.DislikeReasons",
            messageClass = bilibili.app.view.v1.DislikeReasons::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.DislikeReasons::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.DislikeReasons::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rid",
                        value = bilibili.app.view.v1.DislikeReasons::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tagId",
                        value = bilibili.app.view.v1.DislikeReasons::tagId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.DislikeReasons::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DM(
    val closed: Boolean = false,
    val realName: Boolean = false,
    val count: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.DM = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DM> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.DM> {
        public val defaultInstance: bilibili.app.view.v1.DM by lazy { bilibili.app.view.v1.DM() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.DM = bilibili.app.view.v1.DM.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.DM> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.DM",
            messageClass = bilibili.app.view.v1.DM::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "closed",
                        value = bilibili.app.view.v1.DM::closed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "real_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "realName",
                        value = bilibili.app.view.v1.DM::realName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.app.view.v1.DM::count
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ElecRank(
    val list: List<bilibili.app.view.v1.ElecRankItem> = emptyList(),
    val count: Long = 0L,
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ElecRank = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ElecRank> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ElecRank> {
        public val defaultInstance: bilibili.app.view.v1.ElecRank by lazy { bilibili.app.view.v1.ElecRank() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ElecRank = bilibili.app.view.v1.ElecRank.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ElecRank> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ElecRank",
            messageClass = bilibili.app.view.v1.ElecRank::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ElecRankItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ElecRankItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.view.v1.ElecRank::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.app.view.v1.ElecRank::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.ElecRank::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ElecRankItem(
    val avatar: String = "",
    val nickname: String = "",
    val message: String = "",
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ElecRankItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ElecRankItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ElecRankItem> {
        public val defaultInstance: bilibili.app.view.v1.ElecRankItem by lazy { bilibili.app.view.v1.ElecRankItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ElecRankItem = bilibili.app.view.v1.ElecRankItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ElecRankItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ElecRankItem",
            messageClass = bilibili.app.view.v1.ElecRankItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.app.view.v1.ElecRankItem::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nickname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nickname",
                        value = bilibili.app.view.v1.ElecRankItem::nickname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.view.v1.ElecRankItem::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.ElecRankItem::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Episode(
    val id: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val coverRightText: String = "",
    val page: bilibili.app.archive.v1.Page? = null,
    val stat: bilibili.app.archive.v1.Stat? = null,
    val bvid: String = "",
    val author: bilibili.app.archive.v1.Author? = null,
    val authorDesc: String = "",
    val badgeStyle: bilibili.app.view.v1.BadgeStyle? = null,
    val needPay: Boolean = false,
    val episodePay: Boolean = false,
    val freeWatch: Boolean = false,
    val firstFrame: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Episode = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Episode> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Episode> {
        public val defaultInstance: bilibili.app.view.v1.Episode by lazy { bilibili.app.view.v1.Episode() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Episode = bilibili.app.view.v1.Episode.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Episode> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Episode",
            messageClass = bilibili.app.view.v1.Episode::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.Episode::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.Episode::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.Episode::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Episode::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.Episode::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coverRightText",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverRightText",
                        value = bilibili.app.view.v1.Episode::coverRightText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Page.Companion),
                        jsonName = "page",
                        value = bilibili.app.view.v1.Episode::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.view.v1.Episode::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.Episode::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.app.view.v1.Episode::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_desc",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "authorDesc",
                        value = bilibili.app.view.v1.Episode::authorDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_style",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BadgeStyle.Companion),
                        jsonName = "badgeStyle",
                        value = bilibili.app.view.v1.Episode::badgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_pay",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needPay",
                        value = bilibili.app.view.v1.Episode::needPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episode_pay",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "episodePay",
                        value = bilibili.app.view.v1.Episode::episodePay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "free_watch",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "freeWatch",
                        value = bilibili.app.view.v1.Episode::freeWatch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_frame",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "firstFrame",
                        value = bilibili.app.view.v1.Episode::firstFrame
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExposePlayerCardReq(
    val cardType: bilibili.app.view.v1.PlayerCardType = bilibili.app.view.v1.PlayerCardType.fromValue(0),
    val aid: Long = 0L,
    val cid: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ExposePlayerCardReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ExposePlayerCardReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ExposePlayerCardReq> {
        public val defaultInstance: bilibili.app.view.v1.ExposePlayerCardReq by lazy { bilibili.app.view.v1.ExposePlayerCardReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ExposePlayerCardReq = bilibili.app.view.v1.ExposePlayerCardReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ExposePlayerCardReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ExposePlayerCardReq",
            messageClass = bilibili.app.view.v1.ExposePlayerCardReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.PlayerCardType.Companion),
                        jsonName = "cardType",
                        value = bilibili.app.view.v1.ExposePlayerCardReq::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ExposePlayerCardReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ExposePlayerCardReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ExposePlayerCardReq::spmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FeedViewItem(
    val view: bilibili.app.view.v1.ViewReply? = null,
    val goto: String = "",
    val uri: String = "",
    val trackId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.FeedViewItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.FeedViewItem> {
        public val defaultInstance: bilibili.app.view.v1.FeedViewItem by lazy { bilibili.app.view.v1.FeedViewItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.FeedViewItem = bilibili.app.view.v1.FeedViewItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.FeedViewItem",
            messageClass = bilibili.app.view.v1.FeedViewItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewReply.Companion),
                        jsonName = "view",
                        value = bilibili.app.view.v1.FeedViewItem::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.view.v1.FeedViewItem::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.FeedViewItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackId",
                        value = bilibili.app.view.v1.FeedViewItem::trackId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FeedViewReply(
    val list: List<bilibili.app.view.v1.FeedViewItem> = emptyList(),
    val hasNext: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.FeedViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.FeedViewReply> {
        public val defaultInstance: bilibili.app.view.v1.FeedViewReply by lazy { bilibili.app.view.v1.FeedViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.FeedViewReply = bilibili.app.view.v1.FeedViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.FeedViewReply",
            messageClass = bilibili.app.view.v1.FeedViewReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.FeedViewItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.FeedViewItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.view.v1.FeedViewReply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_next",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasNext",
                        value = bilibili.app.view.v1.FeedViewReply::hasNext
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FeedViewReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val from: String = "",
    val spmid: String = "",
    val fromSpmid: String = "",
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val displayId: Long = 0L,
    val sessionId: String = "",
    val pageVersion: String = "",
    val fromTrackId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.FeedViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.FeedViewReq> {
        public val defaultInstance: bilibili.app.view.v1.FeedViewReq by lazy { bilibili.app.view.v1.FeedViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.FeedViewReq = bilibili.app.view.v1.FeedViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.FeedViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.FeedViewReq",
            messageClass = bilibili.app.view.v1.FeedViewReq::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.FeedViewReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.FeedViewReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.FeedViewReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.FeedViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.FeedViewReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.FeedViewReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "displayId",
                        value = bilibili.app.view.v1.FeedViewReq::displayId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.app.view.v1.FeedViewReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_version",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pageVersion",
                        value = bilibili.app.view.v1.FeedViewReq::pageVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_track_id",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromTrackId",
                        value = bilibili.app.view.v1.FeedViewReq::fromTrackId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetArcsPlayerReply(
    val arcsPlayer: List<bilibili.app.view.v1.ArcsPlayer> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.GetArcsPlayerReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetArcsPlayerReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.GetArcsPlayerReply> {
        public val defaultInstance: bilibili.app.view.v1.GetArcsPlayerReply by lazy { bilibili.app.view.v1.GetArcsPlayerReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.GetArcsPlayerReply = bilibili.app.view.v1.GetArcsPlayerReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetArcsPlayerReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.GetArcsPlayerReply",
            messageClass = bilibili.app.view.v1.GetArcsPlayerReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arcs_player",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ArcsPlayer>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ArcsPlayer.Companion)),
                        jsonName = "arcsPlayer",
                        value = bilibili.app.view.v1.GetArcsPlayerReply::arcsPlayer
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetArcsPlayerReq(
    val playAvs: List<bilibili.app.view.v1.PlayAv> = emptyList(),
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.GetArcsPlayerReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetArcsPlayerReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.GetArcsPlayerReq> {
        public val defaultInstance: bilibili.app.view.v1.GetArcsPlayerReq by lazy { bilibili.app.view.v1.GetArcsPlayerReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.GetArcsPlayerReq = bilibili.app.view.v1.GetArcsPlayerReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetArcsPlayerReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.GetArcsPlayerReq",
            messageClass = bilibili.app.view.v1.GetArcsPlayerReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_avs",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.PlayAv>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PlayAv.Companion)),
                        jsonName = "playAvs",
                        value = bilibili.app.view.v1.GetArcsPlayerReq::playAvs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.GetArcsPlayerReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetUserReq(
    val mids: List<Long> = emptyList(),
    val aid: Long = 0L,
    val upMid: Long = 0L,
    val onlyFans: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.GetUserReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetUserReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.GetUserReq> {
        public val defaultInstance: bilibili.app.view.v1.GetUserReq by lazy { bilibili.app.view.v1.GetUserReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.GetUserReq = bilibili.app.view.v1.GetUserReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetUserReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.GetUserReq",
            messageClass = bilibili.app.view.v1.GetUserReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "mids",
                        value = bilibili.app.view.v1.GetUserReq::mids
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.GetUserReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.app.view.v1.GetUserReq::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "onlyFans",
                        value = bilibili.app.view.v1.GetUserReq::onlyFans
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetUserReply(
    val likeList: List<bilibili.app.view.v1.User> = emptyList(),
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.GetUserReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetUserReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.GetUserReply> {
        public val defaultInstance: bilibili.app.view.v1.GetUserReply by lazy { bilibili.app.view.v1.GetUserReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.GetUserReply = bilibili.app.view.v1.GetUserReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GetUserReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.GetUserReply",
            messageClass = bilibili.app.view.v1.GetUserReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.User>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.User.Companion)),
                        jsonName = "likeList",
                        value = bilibili.app.view.v1.GetUserReply::likeList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.GetUserReply::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GoodsInfo(
    val goodsId: String = "",
    val category: Int = 0,
    val goodsPrice: Long = 0L,
    val payState: bilibili.app.view.v1.PayState = bilibili.app.view.v1.PayState.fromValue(0),
    val goodsName: String = "",
    val priceFmt: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.GoodsInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GoodsInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.GoodsInfo> {
        public val defaultInstance: bilibili.app.view.v1.GoodsInfo by lazy { bilibili.app.view.v1.GoodsInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.GoodsInfo = bilibili.app.view.v1.GoodsInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.GoodsInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.GoodsInfo",
            messageClass = bilibili.app.view.v1.GoodsInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goodsId",
                        value = bilibili.app.view.v1.GoodsInfo::goodsId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "category",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "category",
                        value = bilibili.app.view.v1.GoodsInfo::category
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_price",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "goodsPrice",
                        value = bilibili.app.view.v1.GoodsInfo::goodsPrice
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_state",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.PayState.Companion),
                        jsonName = "payState",
                        value = bilibili.app.view.v1.GoodsInfo::payState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goodsName",
                        value = bilibili.app.view.v1.GoodsInfo::goodsName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price_fmt",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "priceFmt",
                        value = bilibili.app.view.v1.GoodsInfo::priceFmt
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class History(
    val cid: Long = 0L,
    val progress: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.History = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.History> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.History> {
        public val defaultInstance: bilibili.app.view.v1.History by lazy { bilibili.app.view.v1.History() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.History = bilibili.app.view.v1.History.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.History> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.History",
            messageClass = bilibili.app.view.v1.History::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.History::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.view.v1.History::progress
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Honor(
    val icon: String = "",
    val iconNight: String = "",
    val text: String = "",
    val textExtra: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val url: String = "",
    val urlText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Honor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Honor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Honor> {
        public val defaultInstance: bilibili.app.view.v1.Honor by lazy { bilibili.app.view.v1.Honor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Honor = bilibili.app.view.v1.Honor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Honor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Honor",
            messageClass = bilibili.app.view.v1.Honor::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.Honor::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNight",
                        value = bilibili.app.view.v1.Honor::iconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.Honor::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_extra",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textExtra",
                        value = bilibili.app.view.v1.Honor::textExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.Honor::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.view.v1.Honor::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.Honor::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.view.v1.Honor::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.Honor::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url_text",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "urlText",
                        value = bilibili.app.view.v1.Honor::urlText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class IconData(
    val metaJson: String = "",
    val spritsImg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.IconData = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.IconData> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.IconData> {
        public val defaultInstance: bilibili.app.view.v1.IconData by lazy { bilibili.app.view.v1.IconData() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.IconData = bilibili.app.view.v1.IconData.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.IconData> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.IconData",
            messageClass = bilibili.app.view.v1.IconData::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta_json",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "metaJson",
                        value = bilibili.app.view.v1.IconData::metaJson
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sprits_img",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spritsImg",
                        value = bilibili.app.view.v1.IconData::spritsImg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Interaction(
    val historyNode: bilibili.app.view.v1.Node? = null,
    val graphVersion: Long = 0L,
    val msg: String = "",
    val evaluation: String = "",
    val mark: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Interaction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Interaction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Interaction> {
        public val defaultInstance: bilibili.app.view.v1.Interaction by lazy { bilibili.app.view.v1.Interaction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Interaction = bilibili.app.view.v1.Interaction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Interaction> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Interaction",
            messageClass = bilibili.app.view.v1.Interaction::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_node",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Node.Companion),
                        jsonName = "historyNode",
                        value = bilibili.app.view.v1.Interaction::historyNode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "graph_version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "graphVersion",
                        value = bilibili.app.view.v1.Interaction::graphVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msg",
                        value = bilibili.app.view.v1.Interaction::msg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "evaluation",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "evaluation",
                        value = bilibili.app.view.v1.Interaction::evaluation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mark",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mark",
                        value = bilibili.app.view.v1.Interaction::mark
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Label(
    val type: Int = 0,
    val uri: String = "",
    val icon: String = "",
    val iconNight: String = "",
    val iconWidth: Long = 0L,
    val iconHeight: Long = 0L,
    val lottie: String = "",
    val lottieNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Label = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Label> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Label> {
        public val defaultInstance: bilibili.app.view.v1.Label by lazy { bilibili.app.view.v1.Label() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Label = bilibili.app.view.v1.Label.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Label> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Label",
            messageClass = bilibili.app.view.v1.Label::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.Label::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Label::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.Label::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNight",
                        value = bilibili.app.view.v1.Label::iconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_width",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "iconWidth",
                        value = bilibili.app.view.v1.Label::iconWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_height",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "iconHeight",
                        value = bilibili.app.view.v1.Label::iconHeight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottie",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lottie",
                        value = bilibili.app.view.v1.Label::lottie
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lottie_night",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lottieNight",
                        value = bilibili.app.view.v1.Label::lottieNight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeAnimation(
    val likeIcon: String = "",
    val likedIcon: String = "",
    val likeAnimation: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.LikeAnimation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LikeAnimation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.LikeAnimation> {
        public val defaultInstance: bilibili.app.view.v1.LikeAnimation by lazy { bilibili.app.view.v1.LikeAnimation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.LikeAnimation = bilibili.app.view.v1.LikeAnimation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LikeAnimation> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.LikeAnimation",
            messageClass = bilibili.app.view.v1.LikeAnimation::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likeIcon",
                        value = bilibili.app.view.v1.LikeAnimation::likeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "liked_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likedIcon",
                        value = bilibili.app.view.v1.LikeAnimation::likedIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_animation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likeAnimation",
                        value = bilibili.app.view.v1.LikeAnimation::likeAnimation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeCustom(
    val likeSwitch: Boolean = false,
    val fullToHalfProgress: Long = 0L,
    val nonFullProgress: Long = 0L,
    val updateCount: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.LikeCustom = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LikeCustom> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.LikeCustom> {
        public val defaultInstance: bilibili.app.view.v1.LikeCustom by lazy { bilibili.app.view.v1.LikeCustom() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.LikeCustom = bilibili.app.view.v1.LikeCustom.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LikeCustom> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.LikeCustom",
            messageClass = bilibili.app.view.v1.LikeCustom::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "likeSwitch",
                        value = bilibili.app.view.v1.LikeCustom::likeSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full_to_half_progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fullToHalfProgress",
                        value = bilibili.app.view.v1.LikeCustom::fullToHalfProgress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "non_full_progress",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nonFullProgress",
                        value = bilibili.app.view.v1.LikeCustom::nonFullProgress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "updateCount",
                        value = bilibili.app.view.v1.LikeCustom::updateCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ListenerConfig(
    val jumpStyle: Long = 0L,
    val guideBar: bilibili.app.view.v1.ListenerGuideBar? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ListenerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ListenerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ListenerConfig> {
        public val defaultInstance: bilibili.app.view.v1.ListenerConfig by lazy { bilibili.app.view.v1.ListenerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ListenerConfig = bilibili.app.view.v1.ListenerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ListenerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ListenerConfig",
            messageClass = bilibili.app.view.v1.ListenerConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_style",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "jumpStyle",
                        value = bilibili.app.view.v1.ListenerConfig::jumpStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guide_bar",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ListenerGuideBar.Companion),
                        jsonName = "guideBar",
                        value = bilibili.app.view.v1.ListenerConfig::guideBar
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ListenerGuideBar(
    val showStrategy: Long = 0L,
    val icon: String = "",
    val text: String = "",
    val btnText: String = "",
    val showTime: Long = 0L,
    val backgroundTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ListenerGuideBar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ListenerGuideBar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ListenerGuideBar> {
        public val defaultInstance: bilibili.app.view.v1.ListenerGuideBar by lazy { bilibili.app.view.v1.ListenerGuideBar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ListenerGuideBar = bilibili.app.view.v1.ListenerGuideBar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ListenerGuideBar> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ListenerGuideBar",
            messageClass = bilibili.app.view.v1.ListenerGuideBar::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_strategy",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "showStrategy",
                        value = bilibili.app.view.v1.ListenerGuideBar::showStrategy
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.ListenerGuideBar::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.ListenerGuideBar::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "btn_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "btnText",
                        value = bilibili.app.view.v1.ListenerGuideBar::btnText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_time",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "showTime",
                        value = bilibili.app.view.v1.ListenerGuideBar::showTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_time",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "backgroundTime",
                        value = bilibili.app.view.v1.ListenerGuideBar::backgroundTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Live(
    val mid: Long = 0L,
    val roomid: Long = 0L,
    val uri: String = "",
    val endpageUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Live = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Live> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Live> {
        public val defaultInstance: bilibili.app.view.v1.Live by lazy { bilibili.app.view.v1.Live() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Live = bilibili.app.view.v1.Live.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Live> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Live",
            messageClass = bilibili.app.view.v1.Live::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.Live::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "roomid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomid",
                        value = bilibili.app.view.v1.Live::roomid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Live::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "endpage_uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "endpageUri",
                        value = bilibili.app.view.v1.Live::endpageUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveOrderInfo(
    val sid: Long = 0L,
    val text: String = "",
    val livePlanStartTime: Long = 0L,
    val isFollow: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.LiveOrderInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LiveOrderInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.LiveOrderInfo> {
        public val defaultInstance: bilibili.app.view.v1.LiveOrderInfo by lazy { bilibili.app.view.v1.LiveOrderInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.LiveOrderInfo = bilibili.app.view.v1.LiveOrderInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.LiveOrderInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.LiveOrderInfo",
            messageClass = bilibili.app.view.v1.LiveOrderInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.app.view.v1.LiveOrderInfo::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.LiveOrderInfo::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_plan_start_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "livePlanStartTime",
                        value = bilibili.app.view.v1.LiveOrderInfo::livePlanStartTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFollow",
                        value = bilibili.app.view.v1.LiveOrderInfo::isFollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MaterialLeft(
    val icon: String = "",
    val text: String = "",
    val url: String = "",
    val leftType: String = "",
    val param: String = "",
    val operationalType: String = "",
    val staticIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.MaterialLeft = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.MaterialLeft> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.MaterialLeft> {
        public val defaultInstance: bilibili.app.view.v1.MaterialLeft by lazy { bilibili.app.view.v1.MaterialLeft() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.MaterialLeft = bilibili.app.view.v1.MaterialLeft.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.MaterialLeft> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.MaterialLeft",
            messageClass = bilibili.app.view.v1.MaterialLeft::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.MaterialLeft::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.MaterialLeft::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.MaterialLeft::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "leftType",
                        value = bilibili.app.view.v1.MaterialLeft::leftType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.view.v1.MaterialLeft::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operational_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "operationalType",
                        value = bilibili.app.view.v1.MaterialLeft::operationalType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "static_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "staticIcon",
                        value = bilibili.app.view.v1.MaterialLeft::staticIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MaterialRes(
    val id: Long = 0L,
    val icon: String = "",
    val url: String = "",
    val type: bilibili.app.view.v1.MaterialSource = bilibili.app.view.v1.MaterialSource.fromValue(0),
    val name: String = "",
    val bgColor: String = "",
    val bgPic: String = "",
    val jumpType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.MaterialRes = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.MaterialRes> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.MaterialRes> {
        public val defaultInstance: bilibili.app.view.v1.MaterialRes by lazy { bilibili.app.view.v1.MaterialRes() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.MaterialRes = bilibili.app.view.v1.MaterialRes.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.MaterialRes> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.MaterialRes",
            messageClass = bilibili.app.view.v1.MaterialRes::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.MaterialRes::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.MaterialRes::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.MaterialRes::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.MaterialSource.Companion),
                        jsonName = "type",
                        value = bilibili.app.view.v1.MaterialRes::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.MaterialRes::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.MaterialRes::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_pic",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgPic",
                        value = bilibili.app.view.v1.MaterialRes::bgPic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "jumpType",
                        value = bilibili.app.view.v1.MaterialRes::jumpType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Node(
    val nodeId: Long = 0L,
    val title: String = "",
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Node = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Node> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Node> {
        public val defaultInstance: bilibili.app.view.v1.Node by lazy { bilibili.app.view.v1.Node() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Node = bilibili.app.view.v1.Node.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Node> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Node",
            messageClass = bilibili.app.view.v1.Node::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "node_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nodeId",
                        value = bilibili.app.view.v1.Node::nodeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Node::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.Node::cid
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.NoReply> {
        public val defaultInstance: bilibili.app.view.v1.NoReply by lazy { bilibili.app.view.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.NoReply = bilibili.app.view.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.NoReply",
            messageClass = bilibili.app.view.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class Notice(
    val title: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Notice = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Notice> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Notice> {
        public val defaultInstance: bilibili.app.view.v1.Notice by lazy { bilibili.app.view.v1.Notice() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Notice = bilibili.app.view.v1.Notice.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Notice> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Notice",
            messageClass = bilibili.app.view.v1.Notice::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Notice::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.view.v1.Notice::desc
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OfficialVerify> {
        public val defaultInstance: bilibili.app.view.v1.OfficialVerify by lazy { bilibili.app.view.v1.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OfficialVerify = bilibili.app.view.v1.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OfficialVerify",
            messageClass = bilibili.app.view.v1.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.view.v1.OfficialVerify::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Online(
    val onlineShow: Boolean = false,
    val playerOnlineLogo: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Online = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Online> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Online> {
        public val defaultInstance: bilibili.app.view.v1.Online by lazy { bilibili.app.view.v1.Online() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Online = bilibili.app.view.v1.Online.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Online> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Online",
            messageClass = bilibili.app.view.v1.Online::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "onlineShow",
                        value = bilibili.app.view.v1.Online::onlineShow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_online_logo",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playerOnlineLogo",
                        value = bilibili.app.view.v1.Online::playerOnlineLogo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OnwerExt(
    val officialVerify: bilibili.app.view.v1.OfficialVerify? = null,
    val live: bilibili.app.view.v1.Live? = null,
    val vip: bilibili.app.view.v1.Vip? = null,
    val assists: List<Long> = emptyList(),
    val fans: Long = 0L,
    val arcCount: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OnwerExt = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OnwerExt> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OnwerExt> {
        public val defaultInstance: bilibili.app.view.v1.OnwerExt by lazy { bilibili.app.view.v1.OnwerExt() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OnwerExt = bilibili.app.view.v1.OnwerExt.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OnwerExt> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OnwerExt",
            messageClass = bilibili.app.view.v1.OnwerExt::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.app.view.v1.OnwerExt::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Live.Companion),
                        jsonName = "live",
                        value = bilibili.app.view.v1.OnwerExt::live
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Vip.Companion),
                        jsonName = "vip",
                        value = bilibili.app.view.v1.OnwerExt::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "assists",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "assists",
                        value = bilibili.app.view.v1.OnwerExt::assists
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fans",
                        value = bilibili.app.view.v1.OnwerExt::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_count",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "arcCount",
                        value = bilibili.app.view.v1.OnwerExt::arcCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationCard(
    val startTime: Int = 0,
    val endTime: Int = 0,
    val icon: String = "",
    val title: String = "",
    val buttonText: String = "",
    val url: String = "",
    val content: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OperationCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OperationCard> {
        public val defaultInstance: bilibili.app.view.v1.OperationCard by lazy { bilibili.app.view.v1.OperationCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OperationCard = bilibili.app.view.v1.OperationCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OperationCard",
            messageClass = bilibili.app.view.v1.OperationCard::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "startTime",
                        value = bilibili.app.view.v1.OperationCard::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "endTime",
                        value = bilibili.app.view.v1.OperationCard::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.OperationCard::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.OperationCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonText",
                        value = bilibili.app.view.v1.OperationCard::buttonText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.OperationCard::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.app.view.v1.OperationCard::content
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationCardNew(
    val id: Long = 0L,
    val from: Int = 0,
    val to: Int = 0,
    val status: Boolean = false,
    val cardType: bilibili.app.view.v1.OperationCardType = bilibili.app.view.v1.OperationCardType.fromValue(0),
    val bizType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0),
    val render: Render<*>? = null,
    val param: Param<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Render<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Standard(standard: bilibili.app.view.v1.StandardCard) : Render<bilibili.app.view.v1.StandardCard>(standard)
        public class Skip(skip: bilibili.app.view.v1.OperationCard) : Render<bilibili.app.view.v1.OperationCard>(skip)
    }

    val standard: bilibili.app.view.v1.StandardCard?
        get() = (render as? Render.Standard)?.value
    val skip: bilibili.app.view.v1.OperationCard?
        get() = (render as? Render.Skip)?.value

    public sealed class Param<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Follow(follow: bilibili.app.view.v1.BizFollowVideoParam) : Param<bilibili.app.view.v1.BizFollowVideoParam>(follow)
        public class Reserve(reserve: bilibili.app.view.v1.BizReserveActivityParam) : Param<bilibili.app.view.v1.BizReserveActivityParam>(reserve)
        public class Jump(jump: bilibili.app.view.v1.BizJumpLinkParam) : Param<bilibili.app.view.v1.BizJumpLinkParam>(jump)
        public class Game(game: bilibili.app.view.v1.BizReserveGameParam) : Param<bilibili.app.view.v1.BizReserveGameParam>(game)
    }

    val follow: bilibili.app.view.v1.BizFollowVideoParam?
        get() = (param as? Param.Follow)?.value
    val reserve: bilibili.app.view.v1.BizReserveActivityParam?
        get() = (param as? Param.Reserve)?.value
    val jump: bilibili.app.view.v1.BizJumpLinkParam?
        get() = (param as? Param.Jump)?.value
    val game: bilibili.app.view.v1.BizReserveGameParam?
        get() = (param as? Param.Game)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OperationCardNew = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardNew> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OperationCardNew> {
        public val defaultInstance: bilibili.app.view.v1.OperationCardNew by lazy { bilibili.app.view.v1.OperationCardNew() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OperationCardNew = bilibili.app.view.v1.OperationCardNew.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardNew> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OperationCardNew",
            messageClass = bilibili.app.view.v1.OperationCardNew::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.OperationCardNew::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.OperationCardNew::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "to",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "to",
                        value = bilibili.app.view.v1.OperationCardNew::to
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "status",
                        value = bilibili.app.view.v1.OperationCardNew::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.OperationCardType.Companion),
                        jsonName = "cardType",
                        value = bilibili.app.view.v1.OperationCardNew::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "standard",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.StandardCard.Companion),
                        oneofMember = true,
                        jsonName = "standard",
                        value = bilibili.app.view.v1.OperationCardNew::standard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "skip",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationCard.Companion),
                        oneofMember = true,
                        jsonName = "skip",
                        value = bilibili.app.view.v1.OperationCardNew::skip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.BizType.Companion),
                        jsonName = "bizType",
                        value = bilibili.app.view.v1.OperationCardNew::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizFollowVideoParam.Companion),
                        oneofMember = true,
                        jsonName = "follow",
                        value = bilibili.app.view.v1.OperationCardNew::follow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "reserve",
                        value = bilibili.app.view.v1.OperationCardNew::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizJumpLinkParam.Companion),
                        oneofMember = true,
                        jsonName = "jump",
                        value = bilibili.app.view.v1.OperationCardNew::jump
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "game",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveGameParam.Companion),
                        oneofMember = true,
                        jsonName = "game",
                        value = bilibili.app.view.v1.OperationCardNew::game
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationCardV2(
    val id: Long = 0L,
    val from: Int = 0,
    val to: Int = 0,
    val status: Boolean = false,
    val bizType: Int = 0,
    val content: bilibili.app.view.v1.OperationCardV2Content? = null,
    val param: Param<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Param<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class BizFollowVideoParam(bizFollowVideoParam: bilibili.app.view.v1.BizFollowVideoParam) : Param<bilibili.app.view.v1.BizFollowVideoParam>(bizFollowVideoParam)
        public class BizReserveActivityParam(bizReserveActivityParam: bilibili.app.view.v1.BizReserveActivityParam) : Param<bilibili.app.view.v1.BizReserveActivityParam>(bizReserveActivityParam)
        public class BizJumpLinkParam(bizJumpLinkParam: bilibili.app.view.v1.BizJumpLinkParam) : Param<bilibili.app.view.v1.BizJumpLinkParam>(bizJumpLinkParam)
        public class BizReserveGameParam(bizReserveGameParam: bilibili.app.view.v1.BizReserveGameParam) : Param<bilibili.app.view.v1.BizReserveGameParam>(bizReserveGameParam)
    }

    val bizFollowVideoParam: bilibili.app.view.v1.BizFollowVideoParam?
        get() = (param as? Param.BizFollowVideoParam)?.value
    val bizReserveActivityParam: bilibili.app.view.v1.BizReserveActivityParam?
        get() = (param as? Param.BizReserveActivityParam)?.value
    val bizJumpLinkParam: bilibili.app.view.v1.BizJumpLinkParam?
        get() = (param as? Param.BizJumpLinkParam)?.value
    val bizReserveGameParam: bilibili.app.view.v1.BizReserveGameParam?
        get() = (param as? Param.BizReserveGameParam)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OperationCardV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OperationCardV2> {
        public val defaultInstance: bilibili.app.view.v1.OperationCardV2 by lazy { bilibili.app.view.v1.OperationCardV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OperationCardV2 = bilibili.app.view.v1.OperationCardV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OperationCardV2",
            messageClass = bilibili.app.view.v1.OperationCardV2::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.OperationCardV2::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.OperationCardV2::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "to",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "to",
                        value = bilibili.app.view.v1.OperationCardV2::to
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "status",
                        value = bilibili.app.view.v1.OperationCardV2::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.app.view.v1.OperationCardV2::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationCardV2Content.Companion),
                        jsonName = "content",
                        value = bilibili.app.view.v1.OperationCardV2::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "BizFollowVideoParam",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizFollowVideoParam.Companion),
                        oneofMember = true,
                        jsonName = "BizFollowVideoParam",
                        value = bilibili.app.view.v1.OperationCardV2::bizFollowVideoParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "BizReserveActivityParam",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "BizReserveActivityParam",
                        value = bilibili.app.view.v1.OperationCardV2::bizReserveActivityParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "BizJumpLinkParam",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizJumpLinkParam.Companion),
                        oneofMember = true,
                        jsonName = "BizJumpLinkParam",
                        value = bilibili.app.view.v1.OperationCardV2::bizJumpLinkParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "BizReserveGameParam",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveGameParam.Companion),
                        oneofMember = true,
                        jsonName = "BizReserveGameParam",
                        value = bilibili.app.view.v1.OperationCardV2::bizReserveGameParam
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationCardV2Content(
    val title: String = "",
    val subtitle: String = "",
    val icon: String = "",
    val buttonTitle: String = "",
    val buttonSelectedTitle: String = "",
    val showSelected: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OperationCardV2Content = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardV2Content> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OperationCardV2Content> {
        public val defaultInstance: bilibili.app.view.v1.OperationCardV2Content by lazy { bilibili.app.view.v1.OperationCardV2Content() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OperationCardV2Content = bilibili.app.view.v1.OperationCardV2Content.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationCardV2Content> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OperationCardV2Content",
            messageClass = bilibili.app.view.v1.OperationCardV2Content::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.OperationCardV2Content::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.view.v1.OperationCardV2Content::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.OperationCardV2Content::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.app.view.v1.OperationCardV2Content::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_selected_title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonSelectedTitle",
                        value = bilibili.app.view.v1.OperationCardV2Content::buttonSelectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_selected",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showSelected",
                        value = bilibili.app.view.v1.OperationCardV2Content::showSelected
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OperationRelate(
    val title: String = "",
    val relateItem: List<bilibili.app.view.v1.RelateItem> = emptyList(),
    val aiRelateItem: List<bilibili.app.view.v1.Relate> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.OperationRelate = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationRelate> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.OperationRelate> {
        public val defaultInstance: bilibili.app.view.v1.OperationRelate by lazy { bilibili.app.view.v1.OperationRelate() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.OperationRelate = bilibili.app.view.v1.OperationRelate.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.OperationRelate> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.OperationRelate",
            messageClass = bilibili.app.view.v1.OperationRelate::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.OperationRelate::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relate_item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.RelateItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RelateItem.Companion)),
                        jsonName = "relateItem",
                        value = bilibili.app.view.v1.OperationRelate::relateItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_relate_item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Relate.Companion)),
                        jsonName = "aiRelateItem",
                        value = bilibili.app.view.v1.OperationRelate::aiRelateItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Order(
    val status: Boolean = false,
    val title: String = "",
    val buttonTitle: String = "",
    val buttonSelectedTitle: String = "",
    val seasonStatView: Long = 0L,
    val seasonStatDanmaku: Long = 0L,
    val orderType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0),
    val intro: String = "",
    val orderParam: OrderParam<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class OrderParam<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Reserve(reserve: bilibili.app.view.v1.BizReserveActivityParam) : OrderParam<bilibili.app.view.v1.BizReserveActivityParam>(reserve)
        public class FavSeason(favSeason: bilibili.app.view.v1.BizFavSeasonParam) : OrderParam<bilibili.app.view.v1.BizFavSeasonParam>(favSeason)
    }

    val reserve: bilibili.app.view.v1.BizReserveActivityParam?
        get() = (orderParam as? OrderParam.Reserve)?.value
    val favSeason: bilibili.app.view.v1.BizFavSeasonParam?
        get() = (orderParam as? OrderParam.FavSeason)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Order = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Order> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Order> {
        public val defaultInstance: bilibili.app.view.v1.Order by lazy { bilibili.app.view.v1.Order() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Order = bilibili.app.view.v1.Order.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Order> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Order",
            messageClass = bilibili.app.view.v1.Order::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "status",
                        value = bilibili.app.view.v1.Order::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Order::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.app.view.v1.Order::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_selected_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonSelectedTitle",
                        value = bilibili.app.view.v1.Order::buttonSelectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_stat_view",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonStatView",
                        value = bilibili.app.view.v1.Order::seasonStatView
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_stat_danmaku",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonStatDanmaku",
                        value = bilibili.app.view.v1.Order::seasonStatDanmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.BizType.Companion),
                        jsonName = "orderType",
                        value = bilibili.app.view.v1.Order::orderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizReserveActivityParam.Companion),
                        oneofMember = true,
                        jsonName = "reserve",
                        value = bilibili.app.view.v1.Order::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_season",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BizFavSeasonParam.Companion),
                        oneofMember = true,
                        jsonName = "favSeason",
                        value = bilibili.app.view.v1.Order::favSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "intro",
                        value = bilibili.app.view.v1.Order::intro
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PackInfo(
    val title: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PackInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PackInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PackInfo> {
        public val defaultInstance: bilibili.app.view.v1.PackInfo by lazy { bilibili.app.view.v1.PackInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PackInfo = bilibili.app.view.v1.PackInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PackInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PackInfo",
            messageClass = bilibili.app.view.v1.PackInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.PackInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.PackInfo::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayAv(
    val aid: Long = 0L,
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PlayAv = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayAv> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PlayAv> {
        public val defaultInstance: bilibili.app.view.v1.PlayAv by lazy { bilibili.app.view.v1.PlayAv() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PlayAv = bilibili.app.view.v1.PlayAv.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayAv> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PlayAv",
            messageClass = bilibili.app.view.v1.PlayAv::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.PlayAv::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.PlayAv::cid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerIcon(
    val url1: String = "",
    val hash1: String = "",
    val url2: String = "",
    val hash2: String = "",
    val dragLeftPng: String = "",
    val middlePng: String = "",
    val dragRightPng: String = "",
    val dragData: bilibili.app.view.v1.IconData? = null,
    val nodragData: bilibili.app.view.v1.IconData? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PlayerIcon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerIcon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PlayerIcon> {
        public val defaultInstance: bilibili.app.view.v1.PlayerIcon by lazy { bilibili.app.view.v1.PlayerIcon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PlayerIcon = bilibili.app.view.v1.PlayerIcon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerIcon> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PlayerIcon",
            messageClass = bilibili.app.view.v1.PlayerIcon::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url1",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url1",
                        value = bilibili.app.view.v1.PlayerIcon::url1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hash1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hash1",
                        value = bilibili.app.view.v1.PlayerIcon::hash1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url2",
                        value = bilibili.app.view.v1.PlayerIcon::url2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hash2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hash2",
                        value = bilibili.app.view.v1.PlayerIcon::hash2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "drag_left_png",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dragLeftPng",
                        value = bilibili.app.view.v1.PlayerIcon::dragLeftPng
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "middle_png",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "middlePng",
                        value = bilibili.app.view.v1.PlayerIcon::middlePng
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "drag_right_png",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dragRightPng",
                        value = bilibili.app.view.v1.PlayerIcon::dragRightPng
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "drag_data",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.IconData.Companion),
                        jsonName = "dragData",
                        value = bilibili.app.view.v1.PlayerIcon::dragData
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nodrag_data",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.IconData.Companion),
                        jsonName = "nodragData",
                        value = bilibili.app.view.v1.PlayerIcon::nodragData
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerRelatesReply(
    val list: List<bilibili.app.view.v1.Relate> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PlayerRelatesReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerRelatesReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PlayerRelatesReply> {
        public val defaultInstance: bilibili.app.view.v1.PlayerRelatesReply by lazy { bilibili.app.view.v1.PlayerRelatesReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PlayerRelatesReply = bilibili.app.view.v1.PlayerRelatesReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerRelatesReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PlayerRelatesReply",
            messageClass = bilibili.app.view.v1.PlayerRelatesReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Relate.Companion)),
                        jsonName = "list",
                        value = bilibili.app.view.v1.PlayerRelatesReply::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerRelatesReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val from: String = "",
    val spmid: String = "",
    val fromSpmid: String = "",
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val sessionId: String = "",
    val fromTrackId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PlayerRelatesReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerRelatesReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PlayerRelatesReq> {
        public val defaultInstance: bilibili.app.view.v1.PlayerRelatesReq by lazy { bilibili.app.view.v1.PlayerRelatesReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PlayerRelatesReq = bilibili.app.view.v1.PlayerRelatesReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PlayerRelatesReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PlayerRelatesReq",
            messageClass = bilibili.app.view.v1.PlayerRelatesReq::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.PlayerRelatesReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.PlayerRelatesReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.PlayerRelatesReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.PlayerRelatesReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.PlayerRelatesReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.PlayerRelatesReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.app.view.v1.PlayerRelatesReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_track_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromTrackId",
                        value = bilibili.app.view.v1.PlayerRelatesReq::fromTrackId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PointMaterial(
    val url: String = "",
    val materialSource: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PointMaterial = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PointMaterial> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PointMaterial> {
        public val defaultInstance: bilibili.app.view.v1.PointMaterial by lazy { bilibili.app.view.v1.PointMaterial() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PointMaterial = bilibili.app.view.v1.PointMaterial.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PointMaterial> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PointMaterial",
            messageClass = bilibili.app.view.v1.PointMaterial::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.PointMaterial::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_source",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "materialSource",
                        value = bilibili.app.view.v1.PointMaterial::materialSource
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PowerIconStyle(
    val iconUrl: String = "",
    val iconNightUrl: String = "",
    val iconWidth: Long = 0L,
    val iconHeight: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PowerIconStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PowerIconStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PowerIconStyle> {
        public val defaultInstance: bilibili.app.view.v1.PowerIconStyle by lazy { bilibili.app.view.v1.PowerIconStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PowerIconStyle = bilibili.app.view.v1.PowerIconStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PowerIconStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PowerIconStyle",
            messageClass = bilibili.app.view.v1.PowerIconStyle::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrl",
                        value = bilibili.app.view.v1.PowerIconStyle::iconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNightUrl",
                        value = bilibili.app.view.v1.PowerIconStyle::iconNightUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_width",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "iconWidth",
                        value = bilibili.app.view.v1.PowerIconStyle::iconWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_height",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "iconHeight",
                        value = bilibili.app.view.v1.PowerIconStyle::iconHeight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Premiere(
    val premiereState: bilibili.app.view.v1.PremiereState = bilibili.app.view.v1.PremiereState.fromValue(0),
    val startTime: Long = 0L,
    val serviceTime: Long = 0L,
    val roomId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Premiere = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Premiere> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Premiere> {
        public val defaultInstance: bilibili.app.view.v1.Premiere by lazy { bilibili.app.view.v1.Premiere() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Premiere = bilibili.app.view.v1.Premiere.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Premiere> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Premiere",
            messageClass = bilibili.app.view.v1.Premiere::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "premiere_state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.PremiereState.Companion),
                        jsonName = "premiereState",
                        value = bilibili.app.view.v1.Premiere::premiereState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startTime",
                        value = bilibili.app.view.v1.Premiere::startTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "service_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "serviceTime",
                        value = bilibili.app.view.v1.Premiere::serviceTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.app.view.v1.Premiere::roomId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereArchiveReply(
    val premiere: bilibili.app.view.v1.Premiere? = null,
    val riskStatus: Boolean = false,
    val riskReason: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PremiereArchiveReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereArchiveReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PremiereArchiveReply> {
        public val defaultInstance: bilibili.app.view.v1.PremiereArchiveReply by lazy { bilibili.app.view.v1.PremiereArchiveReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PremiereArchiveReply = bilibili.app.view.v1.PremiereArchiveReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereArchiveReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PremiereArchiveReply",
            messageClass = bilibili.app.view.v1.PremiereArchiveReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "premiere",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Premiere.Companion),
                        jsonName = "premiere",
                        value = bilibili.app.view.v1.PremiereArchiveReply::premiere
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "risk_status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "riskStatus",
                        value = bilibili.app.view.v1.PremiereArchiveReply::riskStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "risk_reason",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "riskReason",
                        value = bilibili.app.view.v1.PremiereArchiveReply::riskReason
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereArchiveReq(
    val aid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PremiereArchiveReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereArchiveReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PremiereArchiveReq> {
        public val defaultInstance: bilibili.app.view.v1.PremiereArchiveReq by lazy { bilibili.app.view.v1.PremiereArchiveReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PremiereArchiveReq = bilibili.app.view.v1.PremiereArchiveReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereArchiveReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PremiereArchiveReq",
            messageClass = bilibili.app.view.v1.PremiereArchiveReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.PremiereArchiveReq::aid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereReserve(
    val reserveId: Long = 0L,
    val count: Long = 0L,
    val isFollow: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PremiereReserve = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereReserve> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PremiereReserve> {
        public val defaultInstance: bilibili.app.view.v1.PremiereReserve by lazy { bilibili.app.view.v1.PremiereReserve() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PremiereReserve = bilibili.app.view.v1.PremiereReserve.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereReserve> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PremiereReserve",
            messageClass = bilibili.app.view.v1.PremiereReserve::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.app.view.v1.PremiereReserve::reserveId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "count",
                        value = bilibili.app.view.v1.PremiereReserve::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFollow",
                        value = bilibili.app.view.v1.PremiereReserve::isFollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereResource(
    val premiere: bilibili.app.view.v1.Premiere? = null,
    val reserve: bilibili.app.view.v1.PremiereReserve? = null,
    val text: bilibili.app.view.v1.PremiereText? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PremiereResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PremiereResource> {
        public val defaultInstance: bilibili.app.view.v1.PremiereResource by lazy { bilibili.app.view.v1.PremiereResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PremiereResource = bilibili.app.view.v1.PremiereResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PremiereResource",
            messageClass = bilibili.app.view.v1.PremiereResource::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "premiere",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Premiere.Companion),
                        jsonName = "premiere",
                        value = bilibili.app.view.v1.PremiereResource::premiere
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PremiereReserve.Companion),
                        jsonName = "reserve",
                        value = bilibili.app.view.v1.PremiereResource::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PremiereText.Companion),
                        jsonName = "text",
                        value = bilibili.app.view.v1.PremiereResource::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereText(
    val title: String = "",
    val subtitle: String = "",
    val onlineText: String = "",
    val onlineIcon: String = "",
    val onlineIconDark: String = "",
    val introTitle: String = "",
    val introIcon: String = "",
    val guidancePulldown: String = "",
    val guidanceEntry: String = "",
    val introIconNight: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PremiereText = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereText> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PremiereText> {
        public val defaultInstance: bilibili.app.view.v1.PremiereText by lazy { bilibili.app.view.v1.PremiereText() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PremiereText = bilibili.app.view.v1.PremiereText.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PremiereText> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PremiereText",
            messageClass = bilibili.app.view.v1.PremiereText::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.PremiereText::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.view.v1.PremiereText::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlineText",
                        value = bilibili.app.view.v1.PremiereText::onlineText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlineIcon",
                        value = bilibili.app.view.v1.PremiereText::onlineIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_icon_dark",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlineIconDark",
                        value = bilibili.app.view.v1.PremiereText::onlineIconDark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "introTitle",
                        value = bilibili.app.view.v1.PremiereText::introTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "introIcon",
                        value = bilibili.app.view.v1.PremiereText::introIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guidance_pulldown",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "guidancePulldown",
                        value = bilibili.app.view.v1.PremiereText::guidancePulldown
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guidance_entry",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "guidanceEntry",
                        value = bilibili.app.view.v1.PremiereText::guidanceEntry
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro_icon_night",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "introIconNight",
                        value = bilibili.app.view.v1.PremiereText::introIconNight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PullClientAction(
    val type: String = "",
    val pullAction: Boolean = false,
    val params: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.PullClientAction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PullClientAction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.PullClientAction> {
        public val defaultInstance: bilibili.app.view.v1.PullClientAction by lazy { bilibili.app.view.v1.PullClientAction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.PullClientAction = bilibili.app.view.v1.PullClientAction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.PullClientAction> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.PullClientAction",
            messageClass = bilibili.app.view.v1.PullClientAction::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.PullClientAction::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pull_action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "pullAction",
                        value = bilibili.app.view.v1.PullClientAction::pullAction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "params",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "params",
                        value = bilibili.app.view.v1.PullClientAction::params
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Rank(
    val icon: String = "",
    val iconNight: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Rank = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Rank> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Rank> {
        public val defaultInstance: bilibili.app.view.v1.Rank by lazy { bilibili.app.view.v1.Rank() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Rank = bilibili.app.view.v1.Rank.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Rank> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Rank",
            messageClass = bilibili.app.view.v1.Rank::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.Rank::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNight",
                        value = bilibili.app.view.v1.Rank::iconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.Rank::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RankInfo(
    val iconUrlNight: String = "",
    val iconUrlDay: String = "",
    val bkgNightColor: String = "",
    val bkgDayColor: String = "",
    val fontNightColor: String = "",
    val fontDayColor: String = "",
    val rankContent: String = "",
    val rankLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RankInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RankInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RankInfo> {
        public val defaultInstance: bilibili.app.view.v1.RankInfo by lazy { bilibili.app.view.v1.RankInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RankInfo = bilibili.app.view.v1.RankInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RankInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RankInfo",
            messageClass = bilibili.app.view.v1.RankInfo::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url_night",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrlNight",
                        value = bilibili.app.view.v1.RankInfo::iconUrlNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url_day",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrlDay",
                        value = bilibili.app.view.v1.RankInfo::iconUrlDay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bkg_night_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bkgNightColor",
                        value = bilibili.app.view.v1.RankInfo::bkgNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bkg_day_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bkgDayColor",
                        value = bilibili.app.view.v1.RankInfo::bkgDayColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "font_night_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fontNightColor",
                        value = bilibili.app.view.v1.RankInfo::fontNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "font_day_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fontDayColor",
                        value = bilibili.app.view.v1.RankInfo::fontDayColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rankContent",
                        value = bilibili.app.view.v1.RankInfo::rankContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_link",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rankLink",
                        value = bilibili.app.view.v1.RankInfo::rankLink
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
    val bgColor: String = "",
    val borderColor: String = "",
    val textColorNight: String = "",
    val bgColorNight: String = "",
    val borderColorNight: String = "",
    val bgStyle: Int = 0,
    val selected: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ReasonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReasonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ReasonStyle> {
        public val defaultInstance: bilibili.app.view.v1.ReasonStyle by lazy { bilibili.app.view.v1.ReasonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ReasonStyle = bilibili.app.view.v1.ReasonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReasonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ReasonStyle",
            messageClass = bilibili.app.view.v1.ReasonStyle::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.ReasonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.ReasonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.view.v1.ReasonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.app.view.v1.ReasonStyle::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.view.v1.ReasonStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.view.v1.ReasonStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.app.view.v1.ReasonStyle::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.app.view.v1.ReasonStyle::bgStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.app.view.v1.ReasonStyle::selected
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RecDislike(
    val title: String = "",
    val subTitle: String = "",
    val closedSubTitle: String = "",
    val pasteText: String = "",
    val closedPasteText: String = "",
    val dislikeReason: List<bilibili.app.view.v1.DislikeReasons> = emptyList(),
    val toast: String = "",
    val closedToast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RecDislike = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RecDislike> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RecDislike> {
        public val defaultInstance: bilibili.app.view.v1.RecDislike by lazy { bilibili.app.view.v1.RecDislike() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RecDislike = bilibili.app.view.v1.RecDislike.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RecDislike> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RecDislike",
            messageClass = bilibili.app.view.v1.RecDislike::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.RecDislike::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.app.view.v1.RecDislike::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed_sub_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closedSubTitle",
                        value = bilibili.app.view.v1.RecDislike::closedSubTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "paste_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pasteText",
                        value = bilibili.app.view.v1.RecDislike::pasteText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed_paste_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closedPasteText",
                        value = bilibili.app.view.v1.RecDislike::closedPasteText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_reason",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.DislikeReasons>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.DislikeReasons.Companion)),
                        jsonName = "dislikeReason",
                        value = bilibili.app.view.v1.RecDislike::dislikeReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.app.view.v1.RecDislike::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed_toast",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closedToast",
                        value = bilibili.app.view.v1.RecDislike::closedToast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RecThreePoint(
    val dislike: bilibili.app.view.v1.RecDislike? = null,
    val feedback: bilibili.app.view.v1.RecDislike? = null,
    val watchLater: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RecThreePoint = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RecThreePoint> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RecThreePoint> {
        public val defaultInstance: bilibili.app.view.v1.RecThreePoint by lazy { bilibili.app.view.v1.RecThreePoint() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RecThreePoint = bilibili.app.view.v1.RecThreePoint.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RecThreePoint> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RecThreePoint",
            messageClass = bilibili.app.view.v1.RecThreePoint::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RecDislike.Companion),
                        jsonName = "dislike",
                        value = bilibili.app.view.v1.RecThreePoint::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedback",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RecDislike.Companion),
                        jsonName = "feedback",
                        value = bilibili.app.view.v1.RecThreePoint::feedback
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_later",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "watchLater",
                        value = bilibili.app.view.v1.RecThreePoint::watchLater
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RefreshPage(
    val refreshable: Int = 0,
    val refreshIcon: Int = 0,
    val refreshText: String = "",
    val refreshShow: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RefreshPage = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RefreshPage> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RefreshPage> {
        public val defaultInstance: bilibili.app.view.v1.RefreshPage by lazy { bilibili.app.view.v1.RefreshPage() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RefreshPage = bilibili.app.view.v1.RefreshPage.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RefreshPage> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RefreshPage",
            messageClass = bilibili.app.view.v1.RefreshPage::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refreshable",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "refreshable",
                        value = bilibili.app.view.v1.RefreshPage::refreshable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "refreshIcon",
                        value = bilibili.app.view.v1.RefreshPage::refreshIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "refreshText",
                        value = bilibili.app.view.v1.RefreshPage::refreshText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_show",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "refreshShow",
                        value = bilibili.app.view.v1.RefreshPage::refreshShow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relate(
    val aid: Long = 0L,
    val pic: String = "",
    val title: String = "",
    val author: bilibili.app.archive.v1.Author? = null,
    val stat: bilibili.app.archive.v1.Stat? = null,
    val duration: Long = 0L,
    val goto: String = "",
    val param: String = "",
    val uri: String = "",
    val jumpUrl: String = "",
    val rating: Double = 0.0,
    val reserve: String = "",
    val from: String = "",
    val desc: String = "",
    val rcmdReason: String = "",
    val badge: String = "",
    val cid: Long = 0L,
    val seasonType: Int = 0,
    val ratingCount: Int = 0,
    val tagName: String = "",
    val packInfo: bilibili.app.view.v1.PackInfo? = null,
    val notice: bilibili.app.view.v1.Notice? = null,
    val button: bilibili.app.view.v1.Button? = null,
    val trackid: String = "",
    val newCard: Int = 0,
    val rcmdReasonStyle: bilibili.app.view.v1.ReasonStyle? = null,
    val coverGif: String = "",
    val cm: bilibili.app.view.v1.CM? = null,
    val reserveStatus: Long = 0L,
    val rcmdReasonExtra: String = "",
    val recThreePoint: bilibili.app.view.v1.RecThreePoint? = null,
    val uniqueId: String = "",
    val materialId: Long = 0L,
    val fromSourceType: Long = 0L,
    val fromSourceId: String = "",
    val dimension: bilibili.app.archive.v1.Dimension? = null,
    val cover: String = "",
    val badgeStyle: bilibili.app.view.v1.ReasonStyle? = null,
    val powerIconStyle: bilibili.app.view.v1.PowerIconStyle? = null,
    val reserveStatusText: String = "",
    val dislikeReportData: String = "",
    val rankInfoGame: bilibili.app.view.v1.RankInfo? = null,
    val firstFrame: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Relate = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Relate> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Relate> {
        public val defaultInstance: bilibili.app.view.v1.Relate by lazy { bilibili.app.view.v1.Relate() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Relate = bilibili.app.view.v1.Relate.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Relate> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Relate",
            messageClass = bilibili.app.view.v1.Relate::class,
            messageCompanion = this,
            fields = buildList(43) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.Relate::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.view.v1.Relate::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Relate::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Author.Companion),
                        jsonName = "author",
                        value = bilibili.app.view.v1.Relate::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.view.v1.Relate::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.view.v1.Relate::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.view.v1.Relate::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.view.v1.Relate::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Relate::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.app.view.v1.Relate::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "rating",
                        value = bilibili.app.view.v1.Relate::rating
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reserve",
                        value = bilibili.app.view.v1.Relate::reserve
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.Relate::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.view.v1.Relate::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReason",
                        value = bilibili.app.view.v1.Relate::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.view.v1.Relate::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.Relate::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "seasonType",
                        value = bilibili.app.view.v1.Relate::seasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rating_count",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ratingCount",
                        value = bilibili.app.view.v1.Relate::ratingCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag_name",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tagName",
                        value = bilibili.app.view.v1.Relate::tagName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pack_info",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PackInfo.Companion),
                        jsonName = "packInfo",
                        value = bilibili.app.view.v1.Relate::packInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notice",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Notice.Companion),
                        jsonName = "notice",
                        value = bilibili.app.view.v1.Relate::notice
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.app.view.v1.Relate::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.view.v1.Relate::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_card",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "newCard",
                        value = bilibili.app.view.v1.Relate::newCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_style",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReasonStyle.Companion),
                        jsonName = "rcmdReasonStyle",
                        value = bilibili.app.view.v1.Relate::rcmdReasonStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_gif",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverGif",
                        value = bilibili.app.view.v1.Relate::coverGif
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CM.Companion),
                        jsonName = "cm",
                        value = bilibili.app.view.v1.Relate::cm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_status",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveStatus",
                        value = bilibili.app.view.v1.Relate::reserveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason_extra",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdReasonExtra",
                        value = bilibili.app.view.v1.Relate::rcmdReasonExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_three_point",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RecThreePoint.Companion),
                        jsonName = "recThreePoint",
                        value = bilibili.app.view.v1.Relate::recThreePoint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unique_id",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uniqueId",
                        value = bilibili.app.view.v1.Relate::uniqueId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_id",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "materialId",
                        value = bilibili.app.view.v1.Relate::materialId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source_type",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fromSourceType",
                        value = bilibili.app.view.v1.Relate::fromSourceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_source_id",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSourceId",
                        value = bilibili.app.view.v1.Relate::fromSourceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.app.view.v1.Relate::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.Relate::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_style",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReasonStyle.Companion),
                        jsonName = "badgeStyle",
                        value = bilibili.app.view.v1.Relate::badgeStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "power_icon_style",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PowerIconStyle.Companion),
                        jsonName = "powerIconStyle",
                        value = bilibili.app.view.v1.Relate::powerIconStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_status_text",
                        number = 40,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reserveStatusText",
                        value = bilibili.app.view.v1.Relate::reserveStatusText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_report_data",
                        number = 41,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dislikeReportData",
                        value = bilibili.app.view.v1.Relate::dislikeReportData
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank_info_game",
                        number = 42,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RankInfo.Companion),
                        jsonName = "rankInfoGame",
                        value = bilibili.app.view.v1.Relate::rankInfoGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_frame",
                        number = 43,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "firstFrame",
                        value = bilibili.app.view.v1.Relate::firstFrame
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RelateItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelateItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RelateItem> {
        public val defaultInstance: bilibili.app.view.v1.RelateItem by lazy { bilibili.app.view.v1.RelateItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RelateItem = bilibili.app.view.v1.RelateItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelateItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RelateItem",
            messageClass = bilibili.app.view.v1.RelateItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.RelateItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.RelateItem::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RelatesFeedReply(
    val list: List<bilibili.app.view.v1.Relate> = emptyList(),
    val hasNext: Boolean = false,
    val pagination: bilibili.pagination.PaginationReply? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RelatesFeedReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelatesFeedReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RelatesFeedReply> {
        public val defaultInstance: bilibili.app.view.v1.RelatesFeedReply by lazy { bilibili.app.view.v1.RelatesFeedReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RelatesFeedReply = bilibili.app.view.v1.RelatesFeedReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelatesFeedReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RelatesFeedReply",
            messageClass = bilibili.app.view.v1.RelatesFeedReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Relate.Companion)),
                        jsonName = "list",
                        value = bilibili.app.view.v1.RelatesFeedReply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_next",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasNext",
                        value = bilibili.app.view.v1.RelatesFeedReply::hasNext
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.PaginationReply.Companion),
                        jsonName = "pagination",
                        value = bilibili.app.view.v1.RelatesFeedReply::pagination
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RelatesFeedReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val from: String = "",
    val spmid: String = "",
    val fromSpmid: String = "",
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val relatesPage: Long = 0L,
    val sessionId: String = "",
    val autoplay: Int = 0,
    val fromTrackId: String = "",
    val bizExtra: String = "",
    val deviceType: Long = 0L,
    val adExtra: String = "",
    val pagination: bilibili.pagination.Pagination? = null,
    val refreshNum: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RelatesFeedReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelatesFeedReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RelatesFeedReq> {
        public val defaultInstance: bilibili.app.view.v1.RelatesFeedReq by lazy { bilibili.app.view.v1.RelatesFeedReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RelatesFeedReq = bilibili.app.view.v1.RelatesFeedReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelatesFeedReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RelatesFeedReq",
            messageClass = bilibili.app.view.v1.RelatesFeedReq::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.RelatesFeedReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.RelatesFeedReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.RelatesFeedReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.RelatesFeedReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.RelatesFeedReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.RelatesFeedReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_page",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "relatesPage",
                        value = bilibili.app.view.v1.RelatesFeedReq::relatesPage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.app.view.v1.RelatesFeedReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "autoplay",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoplay",
                        value = bilibili.app.view.v1.RelatesFeedReq::autoplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_track_id",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromTrackId",
                        value = bilibili.app.view.v1.RelatesFeedReq::fromTrackId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_extra",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bizExtra",
                        value = bilibili.app.view.v1.RelatesFeedReq::bizExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "deviceType",
                        value = bilibili.app.view.v1.RelatesFeedReq::deviceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.app.view.v1.RelatesFeedReq::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.Pagination.Companion),
                        jsonName = "pagination",
                        value = bilibili.app.view.v1.RelatesFeedReq::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_num",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "refreshNum",
                        value = bilibili.app.view.v1.RelatesFeedReq::refreshNum
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RelateTab(
    val id: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.RelateTab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelateTab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.RelateTab> {
        public val defaultInstance: bilibili.app.view.v1.RelateTab by lazy { bilibili.app.view.v1.RelateTab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.RelateTab = bilibili.app.view.v1.RelateTab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.RelateTab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.RelateTab",
            messageClass = bilibili.app.view.v1.RelateTab::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.RelateTab::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.RelateTab::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReplyStyle(
    val badgeUrl: String = "",
    val badgeText: String = "",
    val badgeType: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ReplyStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReplyStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ReplyStyle> {
        public val defaultInstance: bilibili.app.view.v1.ReplyStyle by lazy { bilibili.app.view.v1.ReplyStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ReplyStyle = bilibili.app.view.v1.ReplyStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReplyStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ReplyStyle",
            messageClass = bilibili.app.view.v1.ReplyStyle::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badgeUrl",
                        value = bilibili.app.view.v1.ReplyStyle::badgeUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badgeText",
                        value = bilibili.app.view.v1.ReplyStyle::badgeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "badgeType",
                        value = bilibili.app.view.v1.ReplyStyle::badgeType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqUser(
    val attention: Int = 0,
    val guestAttention: Int = 0,
    val favorite: Int = 0,
    val like: Int = 0,
    val dislike: Int = 0,
    val coin: Int = 0,
    val attentionLevel: Int = 0,
    val favSeason: Int = 0,
    val elecPlusBtn: bilibili.app.view.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ReqUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReqUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ReqUser> {
        public val defaultInstance: bilibili.app.view.v1.ReqUser by lazy { bilibili.app.view.v1.ReqUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ReqUser = bilibili.app.view.v1.ReqUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReqUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ReqUser",
            messageClass = bilibili.app.view.v1.ReqUser::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attention",
                        value = bilibili.app.view.v1.ReqUser::attention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guest_attention",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "guestAttention",
                        value = bilibili.app.view.v1.ReqUser::guestAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favorite",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favorite",
                        value = bilibili.app.view.v1.ReqUser::favorite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.app.view.v1.ReqUser::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dislike",
                        value = bilibili.app.view.v1.ReqUser::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.app.view.v1.ReqUser::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention_level",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attentionLevel",
                        value = bilibili.app.view.v1.ReqUser::attentionLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_season",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favSeason",
                        value = bilibili.app.view.v1.ReqUser::favSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_plus_btn",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Button.Companion),
                        jsonName = "elecPlusBtn",
                        value = bilibili.app.view.v1.ReqUser::elecPlusBtn
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveReply(
    val reserveId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ReserveReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReserveReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ReserveReply> {
        public val defaultInstance: bilibili.app.view.v1.ReserveReply by lazy { bilibili.app.view.v1.ReserveReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ReserveReply = bilibili.app.view.v1.ReserveReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReserveReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ReserveReply",
            messageClass = bilibili.app.view.v1.ReserveReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.app.view.v1.ReserveReply::reserveId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveReq(
    val reserveId: Long = 0L,
    val reserveAction: Long = 0L,
    val upId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ReserveReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReserveReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ReserveReq> {
        public val defaultInstance: bilibili.app.view.v1.ReserveReq by lazy { bilibili.app.view.v1.ReserveReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ReserveReq = bilibili.app.view.v1.ReserveReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ReserveReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ReserveReq",
            messageClass = bilibili.app.view.v1.ReserveReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.app.view.v1.ReserveReq::reserveId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveAction",
                        value = bilibili.app.view.v1.ReserveReq::reserveAction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.app.view.v1.ReserveReq::upId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Restriction(
    val isTeenagers: Boolean = false,
    val isLessons: Boolean = false,
    val isReview: Boolean = false,
    val disableRcmd: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Restriction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Restriction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Restriction> {
        public val defaultInstance: bilibili.app.view.v1.Restriction by lazy { bilibili.app.view.v1.Restriction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Restriction = bilibili.app.view.v1.Restriction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Restriction> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Restriction",
            messageClass = bilibili.app.view.v1.Restriction::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_teenagers",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isTeenagers",
                        value = bilibili.app.view.v1.Restriction::isTeenagers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_lessons",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLessons",
                        value = bilibili.app.view.v1.Restriction::isLessons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_review",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isReview",
                        value = bilibili.app.view.v1.Restriction::isReview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_rcmd",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "disableRcmd",
                        value = bilibili.app.view.v1.Restriction::disableRcmd
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Season(
    val allowDownload: String = "",
    val seasonId: Long = 0L,
    val isJump: Int = 0,
    val title: String = "",
    val cover: String = "",
    val isFinish: Int = 0,
    val newestEpId: Long = 0L,
    val newestEpIndex: String = "",
    val totalCount: Long = 0L,
    val weekday: Int = 0,
    val userSeason: bilibili.app.view.v1.UserSeason? = null,
    val player: bilibili.app.view.v1.SeasonPlayer? = null,
    val ogvPlayurl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Season = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Season> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Season> {
        public val defaultInstance: bilibili.app.view.v1.Season by lazy { bilibili.app.view.v1.Season() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Season = bilibili.app.view.v1.Season.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Season> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Season",
            messageClass = bilibili.app.view.v1.Season::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow_download",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "allowDownload",
                        value = bilibili.app.view.v1.Season::allowDownload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.Season::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_jump",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isJump",
                        value = bilibili.app.view.v1.Season::isJump
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Season::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.Season::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_finish",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFinish",
                        value = bilibili.app.view.v1.Season::isFinish
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "newest_ep_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "newestEpId",
                        value = bilibili.app.view.v1.Season::newestEpId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "newest_ep_index",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "newestEpIndex",
                        value = bilibili.app.view.v1.Season::newestEpIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_count",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "totalCount",
                        value = bilibili.app.view.v1.Season::totalCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weekday",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "weekday",
                        value = bilibili.app.view.v1.Season::weekday
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_season",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UserSeason.Companion),
                        jsonName = "userSeason",
                        value = bilibili.app.view.v1.Season::userSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SeasonPlayer.Companion),
                        jsonName = "player",
                        value = bilibili.app.view.v1.Season::player
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ogv_playurl",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ogvPlayurl",
                        value = bilibili.app.view.v1.Season::ogvPlayurl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonActivityRecordReply(
    val activity: bilibili.app.view.v1.UgcSeasonActivity? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonActivityRecordReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonActivityRecordReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonActivityRecordReply> {
        public val defaultInstance: bilibili.app.view.v1.SeasonActivityRecordReply by lazy { bilibili.app.view.v1.SeasonActivityRecordReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonActivityRecordReply = bilibili.app.view.v1.SeasonActivityRecordReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonActivityRecordReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonActivityRecordReply",
            messageClass = bilibili.app.view.v1.SeasonActivityRecordReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeasonActivity.Companion),
                        jsonName = "activity",
                        value = bilibili.app.view.v1.SeasonActivityRecordReply::activity
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonActivityRecordReq(
    val seasonId: Long = 0L,
    val activityId: Long = 0L,
    val action: Int = 0,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val scene: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonActivityRecordReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonActivityRecordReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonActivityRecordReq> {
        public val defaultInstance: bilibili.app.view.v1.SeasonActivityRecordReq by lazy { bilibili.app.view.v1.SeasonActivityRecordReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonActivityRecordReq = bilibili.app.view.v1.SeasonActivityRecordReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonActivityRecordReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonActivityRecordReq",
            messageClass = bilibili.app.view.v1.SeasonActivityRecordReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "scene",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.SeasonActivityRecordReq::spmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonPlayer(
    val aid: Long = 0L,
    val vid: String = "",
    val cid: Long = 0L,
    val from: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonPlayer = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonPlayer> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonPlayer> {
        public val defaultInstance: bilibili.app.view.v1.SeasonPlayer by lazy { bilibili.app.view.v1.SeasonPlayer() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonPlayer = bilibili.app.view.v1.SeasonPlayer.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonPlayer> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonPlayer",
            messageClass = bilibili.app.view.v1.SeasonPlayer::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.SeasonPlayer::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vid",
                        value = bilibili.app.view.v1.SeasonPlayer::vid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.SeasonPlayer::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.SeasonPlayer::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonReply(
    val season: bilibili.app.view.v1.UgcSeason? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonReply> {
        public val defaultInstance: bilibili.app.view.v1.SeasonReply by lazy { bilibili.app.view.v1.SeasonReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonReply = bilibili.app.view.v1.SeasonReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonReply",
            messageClass = bilibili.app.view.v1.SeasonReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeason.Companion),
                        jsonName = "season",
                        value = bilibili.app.view.v1.SeasonReply::season
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonReq(
    val seasonId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonReq> {
        public val defaultInstance: bilibili.app.view.v1.SeasonReq by lazy { bilibili.app.view.v1.SeasonReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonReq = bilibili.app.view.v1.SeasonReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonReq",
            messageClass = bilibili.app.view.v1.SeasonReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.SeasonReq::seasonId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonShow(
    val buttonText: String = "",
    val joinText: String = "",
    val ruleText: String = "",
    val checkinText: String = "",
    val checkinPrompt: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonShow = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonShow> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonShow> {
        public val defaultInstance: bilibili.app.view.v1.SeasonShow by lazy { bilibili.app.view.v1.SeasonShow() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonShow = bilibili.app.view.v1.SeasonShow.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonShow> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonShow",
            messageClass = bilibili.app.view.v1.SeasonShow::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonText",
                        value = bilibili.app.view.v1.SeasonShow::buttonText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "join_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "joinText",
                        value = bilibili.app.view.v1.SeasonShow::joinText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rule_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ruleText",
                        value = bilibili.app.view.v1.SeasonShow::ruleText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "checkin_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkinText",
                        value = bilibili.app.view.v1.SeasonShow::checkinText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "checkin_prompt",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkinPrompt",
                        value = bilibili.app.view.v1.SeasonShow::checkinPrompt
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonWidgetExposeReply(
    val seasonId: Long = 0L,
    val activityId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonWidgetExposeReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonWidgetExposeReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonWidgetExposeReply> {
        public val defaultInstance: bilibili.app.view.v1.SeasonWidgetExposeReply by lazy { bilibili.app.view.v1.SeasonWidgetExposeReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonWidgetExposeReply = bilibili.app.view.v1.SeasonWidgetExposeReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonWidgetExposeReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonWidgetExposeReply",
            messageClass = bilibili.app.view.v1.SeasonWidgetExposeReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReply::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReply::activityId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SeasonWidgetExposeReq(
    val mid: Long = 0L,
    val type: Int = 0,
    val seasonId: Long = 0L,
    val activityId: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val scene: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SeasonWidgetExposeReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonWidgetExposeReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SeasonWidgetExposeReq> {
        public val defaultInstance: bilibili.app.view.v1.SeasonWidgetExposeReq by lazy { bilibili.app.view.v1.SeasonWidgetExposeReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SeasonWidgetExposeReq = bilibili.app.view.v1.SeasonWidgetExposeReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SeasonWidgetExposeReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SeasonWidgetExposeReq",
            messageClass = bilibili.app.view.v1.SeasonWidgetExposeReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "scene",
                        value = bilibili.app.view.v1.SeasonWidgetExposeReq::scene
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Section(
    val id: Long = 0L,
    val title: String = "",
    val type: Long = 0L,
    val episodes: List<bilibili.app.view.v1.Episode> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Section = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Section> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Section> {
        public val defaultInstance: bilibili.app.view.v1.Section by lazy { bilibili.app.view.v1.Section() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Section = bilibili.app.view.v1.Section.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Section> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Section",
            messageClass = bilibili.app.view.v1.Section::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.Section::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Section::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.Section::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "episodes",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Episode>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Episode.Companion)),
                        jsonName = "episodes",
                        value = bilibili.app.view.v1.Section::episodes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShortFormVideoDownloadReply(
    val hasDownloadUrl: Boolean = false,
    val downloadUrl: String = "",
    val md5: String = "",
    val size: Long = 0L,
    val backupDownloadUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ShortFormVideoDownloadReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ShortFormVideoDownloadReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ShortFormVideoDownloadReply> {
        public val defaultInstance: bilibili.app.view.v1.ShortFormVideoDownloadReply by lazy { bilibili.app.view.v1.ShortFormVideoDownloadReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ShortFormVideoDownloadReply = bilibili.app.view.v1.ShortFormVideoDownloadReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ShortFormVideoDownloadReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ShortFormVideoDownloadReply",
            messageClass = bilibili.app.view.v1.ShortFormVideoDownloadReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_download_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasDownloadUrl",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReply::hasDownloadUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "downloadUrl",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReply::downloadUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReply::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "size",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReply::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_download_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "backupDownloadUrl",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReply::backupDownloadUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShortFormVideoDownloadReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val mid: Long = 0L,
    val buvid: String = "",
    val mobiApp: String = "",
    val build: Long = 0L,
    val device: String = "",
    val platform: String = "",
    val spmid: String = "",
    val restriction: bilibili.app.view.v1.Restriction? = null,
    val tfIsp: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ShortFormVideoDownloadReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ShortFormVideoDownloadReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ShortFormVideoDownloadReq> {
        public val defaultInstance: bilibili.app.view.v1.ShortFormVideoDownloadReq by lazy { bilibili.app.view.v1.ShortFormVideoDownloadReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ShortFormVideoDownloadReq = bilibili.app.view.v1.ShortFormVideoDownloadReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ShortFormVideoDownloadReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ShortFormVideoDownloadReq",
            messageClass = bilibili.app.view.v1.ShortFormVideoDownloadReq::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buvid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buvid",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::buvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobi_app",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiApp",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::mobiApp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "build",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::build
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "platform",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::platform
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "restriction",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Restriction.Companion),
                        jsonName = "restriction",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::restriction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tf_isp",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tfIsp",
                        value = bilibili.app.view.v1.ShortFormVideoDownloadReq::tfIsp
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SpecialCell(
    val icon: String = "",
    val iconNight: String = "",
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val jumpUrl: String = "",
    val cellType: String = "",
    val cellBgcolor: String = "",
    val cellBgcolorNight: String = "",
    val param: String = "",
    val pageTitle: String = "",
    val jumpType: String = "",
    val endIcon: String = "",
    val endIconNight: String = "",
    val notesCount: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SpecialCell = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SpecialCell> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SpecialCell> {
        public val defaultInstance: bilibili.app.view.v1.SpecialCell by lazy { bilibili.app.view.v1.SpecialCell() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SpecialCell = bilibili.app.view.v1.SpecialCell.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SpecialCell> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.SpecialCell",
            messageClass = bilibili.app.view.v1.SpecialCell::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.SpecialCell::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNight",
                        value = bilibili.app.view.v1.SpecialCell::iconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.SpecialCell::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.SpecialCell::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.view.v1.SpecialCell::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.app.view.v1.SpecialCell::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cell_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cellType",
                        value = bilibili.app.view.v1.SpecialCell::cellType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cell_bgcolor",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cellBgcolor",
                        value = bilibili.app.view.v1.SpecialCell::cellBgcolor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cell_bgcolor_night",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cellBgcolorNight",
                        value = bilibili.app.view.v1.SpecialCell::cellBgcolorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.view.v1.SpecialCell::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_title",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pageTitle",
                        value = bilibili.app.view.v1.SpecialCell::pageTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpType",
                        value = bilibili.app.view.v1.SpecialCell::jumpType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_icon",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "endIcon",
                        value = bilibili.app.view.v1.SpecialCell::endIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_icon_night",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "endIconNight",
                        value = bilibili.app.view.v1.SpecialCell::endIconNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notes_count",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "notesCount",
                        value = bilibili.app.view.v1.SpecialCell::notesCount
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
    val face: String = "",
    val name: String = "",
    val officialVerify: bilibili.app.view.v1.OfficialVerify? = null,
    val vip: bilibili.app.view.v1.Vip? = null,
    val attention: Int = 0,
    val labelStyle: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Staff = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Staff> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Staff> {
        public val defaultInstance: bilibili.app.view.v1.Staff by lazy { bilibili.app.view.v1.Staff() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Staff = bilibili.app.view.v1.Staff.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Staff> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Staff",
            messageClass = bilibili.app.view.v1.Staff::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.Staff::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.Staff::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.app.view.v1.Staff::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.Staff::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OfficialVerify.Companion),
                        jsonName = "officialVerify",
                        value = bilibili.app.view.v1.Staff::officialVerify
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Vip.Companion),
                        jsonName = "vip",
                        value = bilibili.app.view.v1.Staff::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attention",
                        value = bilibili.app.view.v1.Staff::attention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "labelStyle",
                        value = bilibili.app.view.v1.Staff::labelStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StandardCard(
    val title: String = "",
    val buttonTitle: String = "",
    val buttonSelectedTitle: String = "",
    val showSelected: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.StandardCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.StandardCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.StandardCard> {
        public val defaultInstance: bilibili.app.view.v1.StandardCard by lazy { bilibili.app.view.v1.StandardCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.StandardCard = bilibili.app.view.v1.StandardCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.StandardCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.StandardCard",
            messageClass = bilibili.app.view.v1.StandardCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.StandardCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.app.view.v1.StandardCard::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_selected_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonSelectedTitle",
                        value = bilibili.app.view.v1.StandardCard::buttonSelectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_selected",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showSelected",
                        value = bilibili.app.view.v1.StandardCard::showSelected
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubTFPanel(
    val rightBtnImg: String = "",
    val rightBtnText: String = "",
    val rightBtnTextColor: String = "",
    val rightBtnLink: String = "",
    val mainLabel: String = "",
    val operator: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.SubTFPanel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SubTFPanel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.SubTFPanel> {
        public val defaultInstance: bilibili.app.view.v1.SubTFPanel by lazy { bilibili.app.view.v1.SubTFPanel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.SubTFPanel = bilibili.app.view.v1.SubTFPanel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.SubTFPanel> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.subTFPanel",
            messageClass = bilibili.app.view.v1.SubTFPanel::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_img",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnImg",
                        value = bilibili.app.view.v1.SubTFPanel::rightBtnImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnText",
                        value = bilibili.app.view.v1.SubTFPanel::rightBtnText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_text_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnTextColor",
                        value = bilibili.app.view.v1.SubTFPanel::rightBtnTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnLink",
                        value = bilibili.app.view.v1.SubTFPanel::rightBtnLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main_label",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mainLabel",
                        value = bilibili.app.view.v1.SubTFPanel::mainLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operator",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "operator",
                        value = bilibili.app.view.v1.SubTFPanel::operator
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Tab(
    val background: String = "",
    val otype: bilibili.app.view.v1.TabOtype = bilibili.app.view.v1.TabOtype.fromValue(0),
    val oid: Long = 0L,
    val uri: String = "",
    val style: bilibili.app.view.v1.TabStyle = bilibili.app.view.v1.TabStyle.fromValue(0),
    val text: String = "",
    val textColor: String = "",
    val textColorSelected: String = "",
    val pic: String = "",
    val id: Long = 0L,
    val adTabInfo: com.google.protobuf.Any? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Tab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Tab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Tab> {
        public val defaultInstance: bilibili.app.view.v1.Tab by lazy { bilibili.app.view.v1.Tab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Tab = bilibili.app.view.v1.Tab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Tab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Tab",
            messageClass = bilibili.app.view.v1.Tab::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "background",
                        value = bilibili.app.view.v1.Tab::background
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "otype",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.TabOtype.Companion),
                        jsonName = "otype",
                        value = bilibili.app.view.v1.Tab::otype
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.view.v1.Tab::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Tab::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.TabStyle.Companion),
                        jsonName = "style",
                        value = bilibili.app.view.v1.Tab::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.Tab::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.view.v1.Tab::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_selected",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorSelected",
                        value = bilibili.app.view.v1.Tab::textColorSelected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.view.v1.Tab::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.Tab::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_tab_info",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "adTabInfo",
                        value = bilibili.app.view.v1.Tab::adTabInfo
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
    val likes: Long = 0L,
    val hates: Long = 0L,
    val liked: Int = 0,
    val hated: Int = 0,
    val uri: String = "",
    val tagType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Tag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Tag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Tag> {
        public val defaultInstance: bilibili.app.view.v1.Tag by lazy { bilibili.app.view.v1.Tag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Tag = bilibili.app.view.v1.Tag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Tag> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Tag",
            messageClass = bilibili.app.view.v1.Tag::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.Tag::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.Tag::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "likes",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "likes",
                        value = bilibili.app.view.v1.Tag::likes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hates",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hates",
                        value = bilibili.app.view.v1.Tag::hates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "liked",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liked",
                        value = bilibili.app.view.v1.Tag::liked
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hated",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hated",
                        value = bilibili.app.view.v1.Tag::hated
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.view.v1.Tag::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tagType",
                        value = bilibili.app.view.v1.Tag::tagType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TFPanelCustomized(
    val rightBtnImg: String = "",
    val rightBtnText: String = "",
    val rightBtnTextColor: String = "",
    val rightBtnLink: String = "",
    val mainLabel: String = "",
    val operator: String = "",
    val subPanel: Map<String, bilibili.app.view.v1.SubTFPanel?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.TFPanelCustomized = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TFPanelCustomized> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.TFPanelCustomized> {
        public val defaultInstance: bilibili.app.view.v1.TFPanelCustomized by lazy { bilibili.app.view.v1.TFPanelCustomized() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.TFPanelCustomized = bilibili.app.view.v1.TFPanelCustomized.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TFPanelCustomized> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.TFPanelCustomized",
            messageClass = bilibili.app.view.v1.TFPanelCustomized::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_img",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnImg",
                        value = bilibili.app.view.v1.TFPanelCustomized::rightBtnImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnText",
                        value = bilibili.app.view.v1.TFPanelCustomized::rightBtnText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_text_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnTextColor",
                        value = bilibili.app.view.v1.TFPanelCustomized::rightBtnTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_btn_link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rightBtnLink",
                        value = bilibili.app.view.v1.TFPanelCustomized::rightBtnLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main_label",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mainLabel",
                        value = bilibili.app.view.v1.TFPanelCustomized::mainLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operator",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "operator",
                        value = bilibili.app.view.v1.TFPanelCustomized::operator
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_panel",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.app.view.v1.SubTFPanel?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SubTFPanel.Companion)),
                        jsonName = "subPanel",
                        value = bilibili.app.view.v1.TFPanelCustomized::subPanel
                    )
                )
            }
        )
    }

    public data class SubPanelEntry(
        override val key: String = "",
        override val value: bilibili.app.view.v1.SubTFPanel? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.app.view.v1.SubTFPanel?> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry> {
            public val defaultInstance: bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry by lazy { bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry = bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry",
                messageClass = bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SubTFPanel.Companion),
                            jsonName = "value",
                            value = bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class TIcon(
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.TIcon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TIcon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.TIcon> {
        public val defaultInstance: bilibili.app.view.v1.TIcon by lazy { bilibili.app.view.v1.TIcon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.TIcon = bilibili.app.view.v1.TIcon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.TIcon> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.TIcon",
            messageClass = bilibili.app.view.v1.TIcon::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.view.v1.TIcon::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class User(
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val isFollow: Boolean = false,
    val isAttention: Long = 0L,
    val isInterrelation: Long = 0L,
    val follower: Long = 0L,
    val interactDesc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.User = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.User> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.User> {
        public val defaultInstance: bilibili.app.view.v1.User by lazy { bilibili.app.view.v1.User() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.User = bilibili.app.view.v1.User.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.User> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.User",
            messageClass = bilibili.app.view.v1.User::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.User::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.view.v1.User::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.app.view.v1.User::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isFollow",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFollow",
                        value = bilibili.app.view.v1.User::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isAttention",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "isAttention",
                        value = bilibili.app.view.v1.User::isAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isInterrelation",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "isInterrelation",
                        value = bilibili.app.view.v1.User::isInterrelation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follower",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "follower",
                        value = bilibili.app.view.v1.User::follower
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interactDesc",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "interactDesc",
                        value = bilibili.app.view.v1.User::interactDesc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UgcSeason(
    val id: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val intro: String = "",
    val sections: List<bilibili.app.view.v1.Section> = emptyList(),
    val stat: bilibili.app.view.v1.UgcSeasonStat? = null,
    val labelText: String = "",
    val labelTextColor: String = "",
    val labelBgColor: String = "",
    val labelTextNightColor: String = "",
    val labelBgNightColor: String = "",
    val descRight: String = "",
    val epCount: Long = 0L,
    val seasonType: bilibili.app.view.v1.SeasonType = bilibili.app.view.v1.SeasonType.fromValue(0),
    val showContinualButton: Boolean = false,
    val epNum: Long = 0L,
    val seasonPay: Boolean = false,
    val goodsInfo: bilibili.app.view.v1.GoodsInfo? = null,
    val payButton: bilibili.app.view.v1.ButtonStyle? = null,
    val labelTextNew: String = "",
    val activity: bilibili.app.view.v1.UgcSeasonActivity? = null,
    val seasonAbility: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UgcSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UgcSeason> {
        public val defaultInstance: bilibili.app.view.v1.UgcSeason by lazy { bilibili.app.view.v1.UgcSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UgcSeason = bilibili.app.view.v1.UgcSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UgcSeason",
            messageClass = bilibili.app.view.v1.UgcSeason::class,
            messageCompanion = this,
            fields = buildList(22) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.view.v1.UgcSeason::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.UgcSeason::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.UgcSeason::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "intro",
                        value = bilibili.app.view.v1.UgcSeason::intro
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sections",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Section>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Section.Companion)),
                        jsonName = "sections",
                        value = bilibili.app.view.v1.UgcSeason::sections
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeasonStat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.view.v1.UgcSeason::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelText",
                        value = bilibili.app.view.v1.UgcSeason::labelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text_color",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTextColor",
                        value = bilibili.app.view.v1.UgcSeason::labelTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_bg_color",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelBgColor",
                        value = bilibili.app.view.v1.UgcSeason::labelBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text_night_color",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTextNightColor",
                        value = bilibili.app.view.v1.UgcSeason::labelTextNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_bg_night_color",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelBgNightColor",
                        value = bilibili.app.view.v1.UgcSeason::labelBgNightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "descRight",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descRight",
                        value = bilibili.app.view.v1.UgcSeason::descRight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_count",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epCount",
                        value = bilibili.app.view.v1.UgcSeason::epCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_type",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.SeasonType.Companion),
                        jsonName = "seasonType",
                        value = bilibili.app.view.v1.UgcSeason::seasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_continual_button",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showContinualButton",
                        value = bilibili.app.view.v1.UgcSeason::showContinualButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_num",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epNum",
                        value = bilibili.app.view.v1.UgcSeason::epNum
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_pay",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "seasonPay",
                        value = bilibili.app.view.v1.UgcSeason::seasonPay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_info",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.GoodsInfo.Companion),
                        jsonName = "goodsInfo",
                        value = bilibili.app.view.v1.UgcSeason::goodsInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pay_button",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ButtonStyle.Companion),
                        jsonName = "payButton",
                        value = bilibili.app.view.v1.UgcSeason::payButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text_new",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTextNew",
                        value = bilibili.app.view.v1.UgcSeason::labelTextNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeasonActivity.Companion),
                        jsonName = "activity",
                        value = bilibili.app.view.v1.UgcSeason::activity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_ability",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "seasonAbility",
                        value = bilibili.app.view.v1.UgcSeason::seasonAbility
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UgcSeasonActivity(
    val type: Int = 0,
    val oid: Long = 0L,
    val activityId: Long = 0L,
    val title: String = "",
    val intro: String = "",
    val dayCount: Int = 0,
    val userCount: Int = 0,
    val joinDeadline: Long = 0L,
    val activityDeadline: Long = 0L,
    val checkinViewTime: Int = 0,
    val newActivity: Boolean = false,
    val userActivity: bilibili.app.view.v1.UserActivity? = null,
    val seasonShow: bilibili.app.view.v1.SeasonShow? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UgcSeasonActivity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeasonActivity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UgcSeasonActivity> {
        public val defaultInstance: bilibili.app.view.v1.UgcSeasonActivity by lazy { bilibili.app.view.v1.UgcSeasonActivity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UgcSeasonActivity = bilibili.app.view.v1.UgcSeasonActivity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeasonActivity> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UgcSeasonActivity",
            messageClass = bilibili.app.view.v1.UgcSeasonActivity::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.UgcSeasonActivity::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.view.v1.UgcSeasonActivity::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityId",
                        value = bilibili.app.view.v1.UgcSeasonActivity::activityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.UgcSeasonActivity::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intro",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "intro",
                        value = bilibili.app.view.v1.UgcSeasonActivity::intro
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "day_count",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dayCount",
                        value = bilibili.app.view.v1.UgcSeasonActivity::dayCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_count",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userCount",
                        value = bilibili.app.view.v1.UgcSeasonActivity::userCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "join_deadline",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "joinDeadline",
                        value = bilibili.app.view.v1.UgcSeasonActivity::joinDeadline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_deadline",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "activityDeadline",
                        value = bilibili.app.view.v1.UgcSeasonActivity::activityDeadline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "checkin_view_time",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "checkinViewTime",
                        value = bilibili.app.view.v1.UgcSeasonActivity::checkinViewTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_activity",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "newActivity",
                        value = bilibili.app.view.v1.UgcSeasonActivity::newActivity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_activity",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UserActivity.Companion),
                        jsonName = "userActivity",
                        value = bilibili.app.view.v1.UgcSeasonActivity::userActivity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_show",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SeasonShow.Companion),
                        jsonName = "seasonShow",
                        value = bilibili.app.view.v1.UgcSeasonActivity::seasonShow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UgcSeasonStat(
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UgcSeasonStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeasonStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UgcSeasonStat> {
        public val defaultInstance: bilibili.app.view.v1.UgcSeasonStat by lazy { bilibili.app.view.v1.UgcSeasonStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UgcSeasonStat = bilibili.app.view.v1.UgcSeasonStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UgcSeasonStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UgcSeasonStat",
            messageClass = bilibili.app.view.v1.UgcSeasonStat::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.view.v1.UgcSeasonStat::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.app.view.v1.UgcSeasonStat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmaku",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "danmaku",
                        value = bilibili.app.view.v1.UgcSeasonStat::danmaku
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.app.view.v1.UgcSeasonStat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fav",
                        value = bilibili.app.view.v1.UgcSeasonStat::fav
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.app.view.v1.UgcSeasonStat::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "share",
                        value = bilibili.app.view.v1.UgcSeasonStat::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "now_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "nowRank",
                        value = bilibili.app.view.v1.UgcSeasonStat::nowRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "his_rank",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hisRank",
                        value = bilibili.app.view.v1.UgcSeasonStat::hisRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.app.view.v1.UgcSeasonStat::like
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpAct(
    val sid: Long = 0L,
    val mid: Long = 0L,
    val title: String = "",
    val statement: String = "",
    val image: String = "",
    val url: String = "",
    val button: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UpAct = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpAct> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UpAct> {
        public val defaultInstance: bilibili.app.view.v1.UpAct by lazy { bilibili.app.view.v1.UpAct() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UpAct = bilibili.app.view.v1.UpAct.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpAct> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UpAct",
            messageClass = bilibili.app.view.v1.UpAct::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.app.view.v1.UpAct::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.UpAct::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.UpAct::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "statement",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "statement",
                        value = bilibili.app.view.v1.UpAct::statement
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.app.view.v1.UpAct::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.view.v1.UpAct::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "button",
                        value = bilibili.app.view.v1.UpAct::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpLikeImg(
    val preImg: String = "",
    val sucImg: String = "",
    val content: String = "",
    val type: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UpLikeImg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpLikeImg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UpLikeImg> {
        public val defaultInstance: bilibili.app.view.v1.UpLikeImg by lazy { bilibili.app.view.v1.UpLikeImg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UpLikeImg = bilibili.app.view.v1.UpLikeImg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpLikeImg> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UpLikeImg",
            messageClass = bilibili.app.view.v1.UpLikeImg::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pre_img",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "preImg",
                        value = bilibili.app.view.v1.UpLikeImg::preImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "suc_img",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sucImg",
                        value = bilibili.app.view.v1.UpLikeImg::sucImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.app.view.v1.UpLikeImg::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.UpLikeImg::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpperInfos(
    val fansCount: Long = 0L,
    val arcCountLastHalfYear: Long = 0L,
    val firstUpDates: Long = 0L,
    val totalPlayCount: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UpperInfos = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpperInfos> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UpperInfos> {
        public val defaultInstance: bilibili.app.view.v1.UpperInfos by lazy { bilibili.app.view.v1.UpperInfos() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UpperInfos = bilibili.app.view.v1.UpperInfos.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UpperInfos> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UpperInfos",
            messageClass = bilibili.app.view.v1.UpperInfos::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_count",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fansCount",
                        value = bilibili.app.view.v1.UpperInfos::fansCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_count_last_half_year",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "arcCountLastHalfYear",
                        value = bilibili.app.view.v1.UpperInfos::arcCountLastHalfYear
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_up_dates",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "firstUpDates",
                        value = bilibili.app.view.v1.UpperInfos::firstUpDates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_play_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "totalPlayCount",
                        value = bilibili.app.view.v1.UpperInfos::totalPlayCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserActivity(
    val userState: Int = 0,
    val lastCheckinDate: Long = 0L,
    val checkinToday: Int = 0,
    val userDayCount: Int = 0,
    val userViewTime: Int = 0,
    val portrait: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UserActivity = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserActivity> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UserActivity> {
        public val defaultInstance: bilibili.app.view.v1.UserActivity by lazy { bilibili.app.view.v1.UserActivity() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UserActivity = bilibili.app.view.v1.UserActivity.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserActivity> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UserActivity",
            messageClass = bilibili.app.view.v1.UserActivity::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userState",
                        value = bilibili.app.view.v1.UserActivity::userState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_checkin_date",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastCheckinDate",
                        value = bilibili.app.view.v1.UserActivity::lastCheckinDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "checkin_today",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "checkinToday",
                        value = bilibili.app.view.v1.UserActivity::checkinToday
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_day_count",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userDayCount",
                        value = bilibili.app.view.v1.UserActivity::userDayCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_view_time",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userViewTime",
                        value = bilibili.app.view.v1.UserActivity::userViewTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "portrait",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "portrait",
                        value = bilibili.app.view.v1.UserActivity::portrait
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserGarb(
    val urlImageAniCut: String = "",
    val likeToast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UserGarb = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserGarb> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UserGarb> {
        public val defaultInstance: bilibili.app.view.v1.UserGarb by lazy { bilibili.app.view.v1.UserGarb() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UserGarb = bilibili.app.view.v1.UserGarb.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserGarb> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UserGarb",
            messageClass = bilibili.app.view.v1.UserGarb::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url_image_ani_cut",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "urlImageAniCut",
                        value = bilibili.app.view.v1.UserGarb::urlImageAniCut
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likeToast",
                        value = bilibili.app.view.v1.UserGarb::likeToast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserSeason(
    val attention: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.UserSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.UserSeason> {
        public val defaultInstance: bilibili.app.view.v1.UserSeason by lazy { bilibili.app.view.v1.UserSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.UserSeason = bilibili.app.view.v1.UserSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.UserSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.UserSeason",
            messageClass = bilibili.app.view.v1.UserSeason::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "attention",
                        value = bilibili.app.view.v1.UserSeason::attention
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoGuide(
    val attention: List<bilibili.app.view.v1.Attention> = emptyList(),
    val commandDms: List<bilibili.app.view.v1.CommandDm> = emptyList(),
    val operationCard: List<bilibili.app.view.v1.OperationCard> = emptyList(),
    val operationCardNew: List<bilibili.app.view.v1.OperationCardNew> = emptyList(),
    val contractCard: bilibili.app.view.v1.ContractCard? = null,
    val cardsSecond: List<bilibili.app.view.v1.OperationCardV2> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.VideoGuide = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoGuide> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.VideoGuide> {
        public val defaultInstance: bilibili.app.view.v1.VideoGuide by lazy { bilibili.app.view.v1.VideoGuide() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.VideoGuide = bilibili.app.view.v1.VideoGuide.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoGuide> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.VideoGuide",
            messageClass = bilibili.app.view.v1.VideoGuide::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Attention>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Attention.Companion)),
                        jsonName = "attention",
                        value = bilibili.app.view.v1.VideoGuide::attention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commandDms",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.CommandDm>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CommandDm.Companion)),
                        jsonName = "commandDms",
                        value = bilibili.app.view.v1.VideoGuide::commandDms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operation_card",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.OperationCard>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationCard.Companion)),
                        jsonName = "operationCard",
                        value = bilibili.app.view.v1.VideoGuide::operationCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operation_card_new",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.OperationCardNew>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationCardNew.Companion)),
                        jsonName = "operationCardNew",
                        value = bilibili.app.view.v1.VideoGuide::operationCardNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "contract_card",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ContractCard.Companion),
                        jsonName = "contractCard",
                        value = bilibili.app.view.v1.VideoGuide::contractCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cards_second",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.OperationCardV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OperationCardV2.Companion)),
                        jsonName = "cardsSecond",
                        value = bilibili.app.view.v1.VideoGuide::cardsSecond
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoPoint(
    val type: Int = 0,
    val from: Long = 0L,
    val to: Long = 0L,
    val content: String = "",
    val cover: String = "",
    val logoUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.VideoPoint = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoPoint> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.VideoPoint> {
        public val defaultInstance: bilibili.app.view.v1.VideoPoint by lazy { bilibili.app.view.v1.VideoPoint() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.VideoPoint = bilibili.app.view.v1.VideoPoint.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoPoint> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.VideoPoint",
            messageClass = bilibili.app.view.v1.VideoPoint::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.VideoPoint::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.VideoPoint::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "to",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "to",
                        value = bilibili.app.view.v1.VideoPoint::to
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.app.view.v1.VideoPoint::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.view.v1.VideoPoint::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "logo_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logoUrl",
                        value = bilibili.app.view.v1.VideoPoint::logoUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoShot(
    val pvData: String = "",
    val imgXLen: Int = 0,
    val imgYLen: Int = 0,
    val imgXSize: Int = 0,
    val imgYSize: Int = 0,
    val image: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.VideoShot = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoShot> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.VideoShot> {
        public val defaultInstance: bilibili.app.view.v1.VideoShot by lazy { bilibili.app.view.v1.VideoShot() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.VideoShot = bilibili.app.view.v1.VideoShot.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VideoShot> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.VideoShot",
            messageClass = bilibili.app.view.v1.VideoShot::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pv_data",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pvData",
                        value = bilibili.app.view.v1.VideoShot::pvData
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_x_len",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "imgXLen",
                        value = bilibili.app.view.v1.VideoShot::imgXLen
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_y_len",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "imgYLen",
                        value = bilibili.app.view.v1.VideoShot::imgYLen
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_x_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "imgXSize",
                        value = bilibili.app.view.v1.VideoShot::imgXSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_y_size",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "imgYSize",
                        value = bilibili.app.view.v1.VideoShot::imgYSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "image",
                        value = bilibili.app.view.v1.VideoShot::image
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewMaterial(
    val oid: Long = 0L,
    val mid: Long = 0L,
    val title: String = "",
    val author: String = "",
    val jumpUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewMaterial = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterial> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewMaterial> {
        public val defaultInstance: bilibili.app.view.v1.ViewMaterial by lazy { bilibili.app.view.v1.ViewMaterial() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewMaterial = bilibili.app.view.v1.ViewMaterial.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterial> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewMaterial",
            messageClass = bilibili.app.view.v1.ViewMaterial::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.view.v1.ViewMaterial::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.view.v1.ViewMaterial::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.view.v1.ViewMaterial::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.app.view.v1.ViewMaterial::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.app.view.v1.ViewMaterial::jumpUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewMaterialReply(
    val materialRes: List<bilibili.app.view.v1.MaterialRes> = emptyList(),
    val materialLeft: bilibili.app.view.v1.MaterialLeft? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewMaterialReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterialReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewMaterialReply> {
        public val defaultInstance: bilibili.app.view.v1.ViewMaterialReply by lazy { bilibili.app.view.v1.ViewMaterialReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewMaterialReply = bilibili.app.view.v1.ViewMaterialReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterialReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewMaterialReply",
            messageClass = bilibili.app.view.v1.ViewMaterialReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_res",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.MaterialRes>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.MaterialRes.Companion)),
                        jsonName = "materialRes",
                        value = bilibili.app.view.v1.ViewMaterialReply::materialRes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_left",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.MaterialLeft.Companion),
                        jsonName = "materialLeft",
                        value = bilibili.app.view.v1.ViewMaterialReply::materialLeft
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewMaterialReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val cid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewMaterialReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterialReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewMaterialReq> {
        public val defaultInstance: bilibili.app.view.v1.ViewMaterialReq by lazy { bilibili.app.view.v1.ViewMaterialReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewMaterialReq = bilibili.app.view.v1.ViewMaterialReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewMaterialReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewMaterialReq",
            messageClass = bilibili.app.view.v1.ViewMaterialReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ViewMaterialReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.ViewMaterialReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ViewMaterialReq::cid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewPage(
    val page: bilibili.app.archive.v1.Page? = null,
    val audio: bilibili.app.view.v1.Audio? = null,
    val dm: bilibili.app.view.v1.DM? = null,
    val downloadTitle: String = "",
    val downloadSubtitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewPage = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewPage> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewPage> {
        public val defaultInstance: bilibili.app.view.v1.ViewPage by lazy { bilibili.app.view.v1.ViewPage() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewPage = bilibili.app.view.v1.ViewPage.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewPage> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewPage",
            messageClass = bilibili.app.view.v1.ViewPage::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Page.Companion),
                        jsonName = "page",
                        value = bilibili.app.view.v1.ViewPage::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Audio.Companion),
                        jsonName = "audio",
                        value = bilibili.app.view.v1.ViewPage::audio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.DM.Companion),
                        jsonName = "dm",
                        value = bilibili.app.view.v1.ViewPage::dm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "downloadTitle",
                        value = bilibili.app.view.v1.ViewPage::downloadTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "download_subtitle",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "downloadSubtitle",
                        value = bilibili.app.view.v1.ViewPage::downloadSubtitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewProgressReply(
    val videoGuide: bilibili.app.view.v1.VideoGuide? = null,
    val chronos: bilibili.app.view.v1.Chronos? = null,
    val arcShot: bilibili.app.view.v1.VideoShot? = null,
    val points: List<bilibili.app.view.v1.VideoPoint> = emptyList(),
    val pointMaterial: bilibili.app.view.v1.PointMaterial? = null,
    val pointPermanent: Boolean = false,
    val buzzwordPeriods: List<bilibili.app.view.v1.BuzzwordConfig> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewProgressReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewProgressReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewProgressReply> {
        public val defaultInstance: bilibili.app.view.v1.ViewProgressReply by lazy { bilibili.app.view.v1.ViewProgressReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewProgressReply = bilibili.app.view.v1.ViewProgressReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewProgressReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewProgressReply",
            messageClass = bilibili.app.view.v1.ViewProgressReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_guide",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.VideoGuide.Companion),
                        jsonName = "videoGuide",
                        value = bilibili.app.view.v1.ViewProgressReply::videoGuide
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "chronos",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Chronos.Companion),
                        jsonName = "chronos",
                        value = bilibili.app.view.v1.ViewProgressReply::chronos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_shot",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.VideoShot.Companion),
                        jsonName = "arcShot",
                        value = bilibili.app.view.v1.ViewProgressReply::arcShot
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "points",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.VideoPoint>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.VideoPoint.Companion)),
                        jsonName = "points",
                        value = bilibili.app.view.v1.ViewProgressReply::points
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "point_material",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PointMaterial.Companion),
                        jsonName = "pointMaterial",
                        value = bilibili.app.view.v1.ViewProgressReply::pointMaterial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "point_permanent",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "pointPermanent",
                        value = bilibili.app.view.v1.ViewProgressReply::pointPermanent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buzzword_periods",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.BuzzwordConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.BuzzwordConfig.Companion)),
                        jsonName = "buzzwordPeriods",
                        value = bilibili.app.view.v1.ViewProgressReply::buzzwordPeriods
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewProgressReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val upMid: Long = 0L,
    val engineVersion: String = "",
    val messageProtocol: String = "",
    val serviceKey: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewProgressReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewProgressReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewProgressReq> {
        public val defaultInstance: bilibili.app.view.v1.ViewProgressReq by lazy { bilibili.app.view.v1.ViewProgressReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewProgressReq = bilibili.app.view.v1.ViewProgressReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewProgressReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewProgressReq",
            messageClass = bilibili.app.view.v1.ViewProgressReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ViewProgressReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ViewProgressReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.app.view.v1.ViewProgressReq::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "engine_version",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "engineVersion",
                        value = bilibili.app.view.v1.ViewProgressReq::engineVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message_protocol",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "messageProtocol",
                        value = bilibili.app.view.v1.ViewProgressReq::messageProtocol
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "service_key",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "serviceKey",
                        value = bilibili.app.view.v1.ViewProgressReq::serviceKey
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewReply(
    val arc: bilibili.app.archive.v1.Arc? = null,
    val pages: List<bilibili.app.view.v1.ViewPage> = emptyList(),
    val ownerExt: bilibili.app.view.v1.OnwerExt? = null,
    val reqUser: bilibili.app.view.v1.ReqUser? = null,
    val tag: List<bilibili.app.view.v1.Tag> = emptyList(),
    val tIcon: Map<String, bilibili.app.view.v1.TIcon?> = emptyMap(),
    val season: bilibili.app.view.v1.Season? = null,
    val elecRank: bilibili.app.view.v1.ElecRank? = null,
    val history: bilibili.app.view.v1.History? = null,
    val relates: List<bilibili.app.view.v1.Relate> = emptyList(),
    val dislike: bilibili.app.view.v1.Dislike? = null,
    val playerIcon: bilibili.app.view.v1.PlayerIcon? = null,
    val vipActive: String = "",
    val bvid: String = "",
    val honor: bilibili.app.view.v1.Honor? = null,
    val relateTab: List<bilibili.app.view.v1.RelateTab> = emptyList(),
    val activityUrl: String = "",
    val bgm: List<bilibili.app.view.v1.Bgm> = emptyList(),
    val staff: List<bilibili.app.view.v1.Staff> = emptyList(),
    val argueMsg: String = "",
    val shortLink: String = "",
    val playParam: Int = 0,
    val label: bilibili.app.view.v1.Label? = null,
    val ugcSeason: bilibili.app.view.v1.UgcSeason? = null,
    val config: bilibili.app.view.v1.Config? = null,
    val shareSubtitle: String = "",
    val interaction: bilibili.app.view.v1.Interaction? = null,
    val ecode: bilibili.app.view.v1.ECode = bilibili.app.view.v1.ECode.fromValue(0),
    val customConfig: bilibili.app.view.v1.CustomConfig? = null,
    val cms: List<bilibili.app.view.v1.CM> = emptyList(),
    val cmConfig: bilibili.app.view.v1.CMConfig? = null,
    val tab: bilibili.app.view.v1.Tab? = null,
    val rank: bilibili.app.view.v1.Rank? = null,
    val tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null,
    val upAct: bilibili.app.view.v1.UpAct? = null,
    val userGarb: bilibili.app.view.v1.UserGarb? = null,
    val activitySeason: bilibili.app.view.v1.ActivitySeason? = null,
    val badgeUrl: String = "",
    val liveOrderInfo: bilibili.app.view.v1.LiveOrderInfo? = null,
    val descV2: List<bilibili.app.view.v1.DescV2> = emptyList(),
    val cmIpad: bilibili.app.view.v1.CmIpad? = null,
    val sticker: List<bilibili.app.view.v1.ViewMaterial> = emptyList(),
    val upLikeImg: bilibili.app.view.v1.UpLikeImg? = null,
    val likeCustom: bilibili.app.view.v1.LikeCustom? = null,
    val descTag: List<bilibili.app.view.v1.Tag> = emptyList(),
    val specialCell: bilibili.app.view.v1.SpecialCell? = null,
    val online: bilibili.app.view.v1.Online? = null,
    val cmUnderPlayer: com.google.protobuf.Any? = null,
    val videoSource: List<bilibili.app.view.v1.ViewMaterial> = emptyList(),
    val specialCellNew: List<bilibili.app.view.v1.SpecialCell> = emptyList(),
    val premiere: bilibili.app.view.v1.PremiereResource? = null,
    val refreshSpecialCell: Boolean = false,
    val materialLeft: bilibili.app.view.v1.MaterialLeft? = null,
    val notesCount: Long = 0L,
    val pullAction: bilibili.app.view.v1.PullClientAction? = null,
    val arcExtra: bilibili.app.view.v1.ArcExtra? = null,
    val pagination: bilibili.pagination.PaginationReply? = null,
    val likeAnimation: bilibili.app.view.v1.LikeAnimation? = null,
    val replyPreface: bilibili.app.view.v1.ReplyStyle? = null,
    val refreshPage: bilibili.app.view.v1.RefreshPage? = null,
    val coinCustom: bilibili.app.view.v1.CoinCustom? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewReply> {
        public val defaultInstance: bilibili.app.view.v1.ViewReply by lazy { bilibili.app.view.v1.ViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewReply = bilibili.app.view.v1.ViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewReply",
            messageClass = bilibili.app.view.v1.ViewReply::class,
            messageCompanion = this,
            fields = buildList(61) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.app.view.v1.ViewReply::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pages",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ViewPage>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewPage.Companion)),
                        jsonName = "pages",
                        value = bilibili.app.view.v1.ViewReply::pages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner_ext",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.OnwerExt.Companion),
                        jsonName = "ownerExt",
                        value = bilibili.app.view.v1.ViewReply::ownerExt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "req_user",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReqUser.Companion),
                        jsonName = "reqUser",
                        value = bilibili.app.view.v1.ViewReply::reqUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Tag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Tag.Companion)),
                        jsonName = "tag",
                        value = bilibili.app.view.v1.ViewReply::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "t_icon",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.app.view.v1.TIcon?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.TIcon.Companion)),
                        jsonName = "tIcon",
                        value = bilibili.app.view.v1.ViewReply::tIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Season.Companion),
                        jsonName = "season",
                        value = bilibili.app.view.v1.ViewReply::season
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elec_rank",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ElecRank.Companion),
                        jsonName = "elecRank",
                        value = bilibili.app.view.v1.ViewReply::elecRank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.History.Companion),
                        jsonName = "history",
                        value = bilibili.app.view.v1.ViewReply::history
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Relate>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Relate.Companion)),
                        jsonName = "relates",
                        value = bilibili.app.view.v1.ViewReply::relates
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Dislike.Companion),
                        jsonName = "dislike",
                        value = bilibili.app.view.v1.ViewReply::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_icon",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PlayerIcon.Companion),
                        jsonName = "playerIcon",
                        value = bilibili.app.view.v1.ViewReply::playerIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_active",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipActive",
                        value = bilibili.app.view.v1.ViewReply::vipActive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.ViewReply::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "honor",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Honor.Companion),
                        jsonName = "honor",
                        value = bilibili.app.view.v1.ViewReply::honor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relate_tab",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.RelateTab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RelateTab.Companion)),
                        jsonName = "relateTab",
                        value = bilibili.app.view.v1.ViewReply::relateTab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_url",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityUrl",
                        value = bilibili.app.view.v1.ViewReply::activityUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bgm",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Bgm>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Bgm.Companion)),
                        jsonName = "bgm",
                        value = bilibili.app.view.v1.ViewReply::bgm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "staff",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Staff>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Staff.Companion)),
                        jsonName = "staff",
                        value = bilibili.app.view.v1.ViewReply::staff
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "argue_msg",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "argueMsg",
                        value = bilibili.app.view.v1.ViewReply::argueMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.view.v1.ViewReply::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_param",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playParam",
                        value = bilibili.app.view.v1.ViewReply::playParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Label.Companion),
                        jsonName = "label",
                        value = bilibili.app.view.v1.ViewReply::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_season",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UgcSeason.Companion),
                        jsonName = "ugcSeason",
                        value = bilibili.app.view.v1.ViewReply::ugcSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Config.Companion),
                        jsonName = "config",
                        value = bilibili.app.view.v1.ViewReply::config
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.view.v1.ViewReply::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interaction",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Interaction.Companion),
                        jsonName = "interaction",
                        value = bilibili.app.view.v1.ViewReply::interaction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ecode",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.view.v1.ECode.Companion),
                        jsonName = "ecode",
                        value = bilibili.app.view.v1.ViewReply::ecode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "custom_config",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CustomConfig.Companion),
                        jsonName = "customConfig",
                        value = bilibili.app.view.v1.ViewReply::customConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cms",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.CM>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CM.Companion)),
                        jsonName = "cms",
                        value = bilibili.app.view.v1.ViewReply::cms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm_config",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CMConfig.Companion),
                        jsonName = "cmConfig",
                        value = bilibili.app.view.v1.ViewReply::cmConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Tab.Companion),
                        jsonName = "tab",
                        value = bilibili.app.view.v1.ViewReply::tab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Rank.Companion),
                        jsonName = "rank",
                        value = bilibili.app.view.v1.ViewReply::rank
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tf_panel_customized",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.TFPanelCustomized.Companion),
                        jsonName = "tfPanelCustomized",
                        value = bilibili.app.view.v1.ViewReply::tfPanelCustomized
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_act",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UpAct.Companion),
                        jsonName = "upAct",
                        value = bilibili.app.view.v1.ViewReply::upAct
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_garb",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UserGarb.Companion),
                        jsonName = "userGarb",
                        value = bilibili.app.view.v1.ViewReply::userGarb
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_season",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ActivitySeason.Companion),
                        jsonName = "activitySeason",
                        value = bilibili.app.view.v1.ViewReply::activitySeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_url",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badgeUrl",
                        value = bilibili.app.view.v1.ViewReply::badgeUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_order_info",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.LiveOrderInfo.Companion),
                        jsonName = "liveOrderInfo",
                        value = bilibili.app.view.v1.ViewReply::liveOrderInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_v2",
                        number = 40,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.DescV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.DescV2.Companion)),
                        jsonName = "descV2",
                        value = bilibili.app.view.v1.ViewReply::descV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm_ipad",
                        number = 41,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CmIpad.Companion),
                        jsonName = "cmIpad",
                        value = bilibili.app.view.v1.ViewReply::cmIpad
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sticker",
                        number = 42,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ViewMaterial>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewMaterial.Companion)),
                        jsonName = "sticker",
                        value = bilibili.app.view.v1.ViewReply::sticker
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_like_img",
                        number = 43,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.UpLikeImg.Companion),
                        jsonName = "upLikeImg",
                        value = bilibili.app.view.v1.ViewReply::upLikeImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_custom",
                        number = 44,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.LikeCustom.Companion),
                        jsonName = "likeCustom",
                        value = bilibili.app.view.v1.ViewReply::likeCustom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_tag",
                        number = 45,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.Tag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Tag.Companion)),
                        jsonName = "descTag",
                        value = bilibili.app.view.v1.ViewReply::descTag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_cell",
                        number = 46,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SpecialCell.Companion),
                        jsonName = "specialCell",
                        value = bilibili.app.view.v1.ViewReply::specialCell
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online",
                        number = 47,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.Online.Companion),
                        jsonName = "online",
                        value = bilibili.app.view.v1.ViewReply::online
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm_under_player",
                        number = 48,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "cmUnderPlayer",
                        value = bilibili.app.view.v1.ViewReply::cmUnderPlayer
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_source",
                        number = 49,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.ViewMaterial>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ViewMaterial.Companion)),
                        jsonName = "videoSource",
                        value = bilibili.app.view.v1.ViewReply::videoSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_cell_new",
                        number = 50,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.SpecialCell>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SpecialCell.Companion)),
                        jsonName = "specialCellNew",
                        value = bilibili.app.view.v1.ViewReply::specialCellNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "premiere",
                        number = 51,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PremiereResource.Companion),
                        jsonName = "premiere",
                        value = bilibili.app.view.v1.ViewReply::premiere
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_special_cell",
                        number = 52,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "refreshSpecialCell",
                        value = bilibili.app.view.v1.ViewReply::refreshSpecialCell
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_left",
                        number = 53,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.MaterialLeft.Companion),
                        jsonName = "materialLeft",
                        value = bilibili.app.view.v1.ViewReply::materialLeft
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notes_count",
                        number = 54,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "notesCount",
                        value = bilibili.app.view.v1.ViewReply::notesCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pull_action",
                        number = 55,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.PullClientAction.Companion),
                        jsonName = "pullAction",
                        value = bilibili.app.view.v1.ViewReply::pullAction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc_extra",
                        number = 56,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ArcExtra.Companion),
                        jsonName = "arcExtra",
                        value = bilibili.app.view.v1.ViewReply::arcExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 57,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.PaginationReply.Companion),
                        jsonName = "pagination",
                        value = bilibili.app.view.v1.ViewReply::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_animation",
                        number = 58,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.LikeAnimation.Companion),
                        jsonName = "likeAnimation",
                        value = bilibili.app.view.v1.ViewReply::likeAnimation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_preface",
                        number = 59,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.ReplyStyle.Companion),
                        jsonName = "replyPreface",
                        value = bilibili.app.view.v1.ViewReply::replyPreface
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_page",
                        number = 60,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.RefreshPage.Companion),
                        jsonName = "refreshPage",
                        value = bilibili.app.view.v1.ViewReply::refreshPage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin_custom",
                        number = 61,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.CoinCustom.Companion),
                        jsonName = "coinCustom",
                        value = bilibili.app.view.v1.ViewReply::coinCustom
                    )
                )
            }
        )
    }

    public data class TIconEntry(
        override val key: String = "",
        override val value: bilibili.app.view.v1.TIcon? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.app.view.v1.TIcon?> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewReply.TIconEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReply.TIconEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewReply.TIconEntry> {
            public val defaultInstance: bilibili.app.view.v1.ViewReply.TIconEntry by lazy { bilibili.app.view.v1.ViewReply.TIconEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewReply.TIconEntry = bilibili.app.view.v1.ViewReply.TIconEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReply.TIconEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.view.v1.ViewReply.TIconEntry",
                messageClass = bilibili.app.view.v1.ViewReply.TIconEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.app.view.v1.ViewReply.TIconEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.TIcon.Companion),
                            jsonName = "value",
                            value = bilibili.app.view.v1.ViewReply.TIconEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ViewReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val from: String = "",
    val trackid: String = "",
    val adExtra: String = "",
    val qn: Int = 0,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val forceHost: Int = 0,
    val fourk: Int = 0,
    val spmid: String = "",
    val fromSpmid: String = "",
    val autoplay: Int = 0,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val pageVersion: String = "",
    val bizExtra: String = "",
    val deviceType: Long = 0L,
    val relatesPage: Long = 0L,
    val sessionId: String = "",
    val inFeedPlay: Int = 0,
    val playMode: String = "",
    val pagination: bilibili.pagination.Pagination? = null,
    val refresh: Int = 0,
    val refreshNum: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewReq> {
        public val defaultInstance: bilibili.app.view.v1.ViewReq by lazy { bilibili.app.view.v1.ViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewReq = bilibili.app.view.v1.ViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewReq",
            messageClass = bilibili.app.view.v1.ViewReq::class,
            messageCompanion = this,
            fields = buildList(24) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ViewReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.ViewReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.app.view.v1.ViewReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "trackid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackid",
                        value = bilibili.app.view.v1.ViewReq::trackid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.app.view.v1.ViewReq::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "qn",
                        value = bilibili.app.view.v1.ViewReq::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.view.v1.ViewReq::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.view.v1.ViewReq::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.app.view.v1.ViewReq::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fourk",
                        value = bilibili.app.view.v1.ViewReq::fourk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.view.v1.ViewReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "autoplay",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoplay",
                        value = bilibili.app.view.v1.ViewReq::autoplay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.view.v1.ViewReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_version",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pageVersion",
                        value = bilibili.app.view.v1.ViewReq::pageVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_extra",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bizExtra",
                        value = bilibili.app.view.v1.ViewReq::bizExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device_type",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "deviceType",
                        value = bilibili.app.view.v1.ViewReq::deviceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relates_page",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "relatesPage",
                        value = bilibili.app.view.v1.ViewReq::relatesPage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_id",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sessionId",
                        value = bilibili.app.view.v1.ViewReq::sessionId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "in_feed_play",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "inFeedPlay",
                        value = bilibili.app.view.v1.ViewReq::inFeedPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_mode",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playMode",
                        value = bilibili.app.view.v1.ViewReq::playMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pagination",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.Pagination.Companion),
                        jsonName = "pagination",
                        value = bilibili.app.view.v1.ViewReq::pagination
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "refresh",
                        value = bilibili.app.view.v1.ViewReq::refresh
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_num",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "refreshNum",
                        value = bilibili.app.view.v1.ViewReq::refreshNum
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewTagReply(
    val specialCellNew: List<bilibili.app.view.v1.SpecialCell> = emptyList(),
    val materialLeft: bilibili.app.view.v1.MaterialLeft? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewTagReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewTagReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewTagReply> {
        public val defaultInstance: bilibili.app.view.v1.ViewTagReply by lazy { bilibili.app.view.v1.ViewTagReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewTagReply = bilibili.app.view.v1.ViewTagReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewTagReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewTagReply",
            messageClass = bilibili.app.view.v1.ViewTagReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_cell_new",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.view.v1.SpecialCell>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.SpecialCell.Companion)),
                        jsonName = "specialCellNew",
                        value = bilibili.app.view.v1.ViewTagReply::specialCellNew
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material_left",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.MaterialLeft.Companion),
                        jsonName = "materialLeft",
                        value = bilibili.app.view.v1.ViewTagReply::materialLeft
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ViewTagReq(
    val aid: Long = 0L,
    val bvid: String = "",
    val cid: Long = 0L,
    val spmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.ViewTagReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewTagReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.ViewTagReq> {
        public val defaultInstance: bilibili.app.view.v1.ViewTagReq by lazy { bilibili.app.view.v1.ViewTagReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.ViewTagReq = bilibili.app.view.v1.ViewTagReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.ViewTagReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.ViewTagReq",
            messageClass = bilibili.app.view.v1.ViewTagReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.view.v1.ViewTagReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.view.v1.ViewTagReq::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.view.v1.ViewTagReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.app.view.v1.ViewTagReq::spmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Vip(
    val type: Int = 0,
    val dueDate: Long = 0L,
    val dueRemark: String = "",
    val accessStatus: Int = 0,
    val vipStatus: Int = 0,
    val vipStatusWarn: String = "",
    val themeType: Int = 0,
    val label: bilibili.app.view.v1.VipLabel? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.Vip = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Vip> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.Vip> {
        public val defaultInstance: bilibili.app.view.v1.Vip by lazy { bilibili.app.view.v1.Vip() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.Vip = bilibili.app.view.v1.Vip.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.Vip> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.Vip",
            messageClass = bilibili.app.view.v1.Vip::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.view.v1.Vip::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_date",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dueDate",
                        value = bilibili.app.view.v1.Vip::dueDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_remark",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dueRemark",
                        value = bilibili.app.view.v1.Vip::dueRemark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "access_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "accessStatus",
                        value = bilibili.app.view.v1.Vip::accessStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "vipStatus",
                        value = bilibili.app.view.v1.Vip::vipStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_status_warn",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vipStatusWarn",
                        value = bilibili.app.view.v1.Vip::vipStatusWarn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.app.view.v1.Vip::themeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.view.v1.VipLabel.Companion),
                        jsonName = "label",
                        value = bilibili.app.view.v1.Vip::label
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
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.view.v1.VipLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VipLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.view.v1.VipLabel> {
        public val defaultInstance: bilibili.app.view.v1.VipLabel by lazy { bilibili.app.view.v1.VipLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.view.v1.VipLabel = bilibili.app.view.v1.VipLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.view.v1.VipLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.view.v1.VipLabel",
            messageClass = bilibili.app.view.v1.VipLabel::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "path",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "path",
                        value = bilibili.app.view.v1.VipLabel::path
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.view.v1.VipLabel::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_theme",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTheme",
                        value = bilibili.app.view.v1.VipLabel::labelTheme
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivityResource")
public fun ActivityResource?.orDefault(): bilibili.app.view.v1.ActivityResource = this ?: ActivityResource.defaultInstance

private fun ActivityResource.protoMergeImpl(plus: pbandk.Message?): ActivityResource = (plus as? ActivityResource)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivityResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivityResource {
    var modPoolName = ""
    var modResourceName = ""
    var bgColor = ""
    var selectedBgColor = ""
    var textColor = ""
    var lightTextColor = ""
    var darkTextColor = ""
    var dividerColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> modPoolName = _fieldValue as String
            2 -> modResourceName = _fieldValue as String
            3 -> bgColor = _fieldValue as String
            4 -> selectedBgColor = _fieldValue as String
            5 -> textColor = _fieldValue as String
            6 -> lightTextColor = _fieldValue as String
            7 -> darkTextColor = _fieldValue as String
            8 -> dividerColor = _fieldValue as String
        }
    }

    return ActivityResource(modPoolName, modResourceName, bgColor, selectedBgColor,
        textColor, lightTextColor, darkTextColor, dividerColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForActivitySeason")
public fun ActivitySeason?.orDefault(): bilibili.app.view.v1.ActivitySeason = this ?: ActivitySeason.defaultInstance

private fun ActivitySeason.protoMergeImpl(plus: pbandk.Message?): ActivitySeason = (plus as? ActivitySeason)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        ownerExt = ownerExt?.plus(plus.ownerExt) ?: plus.ownerExt,
        reqUser = reqUser?.plus(plus.reqUser) ?: plus.reqUser,
        elecRank = elecRank?.plus(plus.elecRank) ?: plus.elecRank,
        history = history?.plus(plus.history) ?: plus.history,
        honor = honor?.plus(plus.honor) ?: plus.honor,
        staff = staff + plus.staff,
        ugcSeason = ugcSeason?.plus(plus.ugcSeason) ?: plus.ugcSeason,
        tab = tab?.plus(plus.tab) ?: plus.tab,
        rank = rank?.plus(plus.rank) ?: plus.rank,
        order = order?.plus(plus.order) ?: plus.order,
        operationRelate = operationRelate?.plus(plus.operationRelate) ?: plus.operationRelate,
        activityResource = activityResource?.plus(plus.activityResource) ?: plus.activityResource,
        label = label?.plus(plus.label) ?: plus.label,
        dislike = dislike?.plus(plus.dislike) ?: plus.dislike,
        playerIcon = playerIcon?.plus(plus.playerIcon) ?: plus.playerIcon,
        cmConfig = cmConfig?.plus(plus.cmConfig) ?: plus.cmConfig,
        tfPanelCustomized = tfPanelCustomized?.plus(plus.tfPanelCustomized) ?: plus.tfPanelCustomized,
        customConfig = customConfig?.plus(plus.customConfig) ?: plus.customConfig,
        descV2 = descV2 + plus.descV2,
        config = config?.plus(plus.config) ?: plus.config,
        online = online?.plus(plus.online) ?: plus.online,
        arcExtra = arcExtra?.plus(plus.arcExtra) ?: plus.arcExtra,
        replyPreface = replyPreface?.plus(plus.replyPreface) ?: plus.replyPreface,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ActivitySeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ActivitySeason {
    var arc: bilibili.app.archive.v1.Arc? = null
    var pages: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ViewPage>? = null
    var ownerExt: bilibili.app.view.v1.OnwerExt? = null
    var reqUser: bilibili.app.view.v1.ReqUser? = null
    var elecRank: bilibili.app.view.v1.ElecRank? = null
    var history: bilibili.app.view.v1.History? = null
    var bvid = ""
    var honor: bilibili.app.view.v1.Honor? = null
    var staff: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Staff>? = null
    var ugcSeason: bilibili.app.view.v1.UgcSeason? = null
    var tab: bilibili.app.view.v1.Tab? = null
    var rank: bilibili.app.view.v1.Rank? = null
    var order: bilibili.app.view.v1.Order? = null
    var supportDislike = false
    var operationRelate: bilibili.app.view.v1.OperationRelate? = null
    var activityResource: bilibili.app.view.v1.ActivityResource? = null
    var shortLink = ""
    var label: bilibili.app.view.v1.Label? = null
    var dislike: bilibili.app.view.v1.Dislike? = null
    var playerIcon: bilibili.app.view.v1.PlayerIcon? = null
    var shareSubtitle = ""
    var cmConfig: bilibili.app.view.v1.CMConfig? = null
    var tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null
    var argueMsg = ""
    var ecode: bilibili.app.view.v1.ECode = bilibili.app.view.v1.ECode.fromValue(0)
    var customConfig: bilibili.app.view.v1.CustomConfig? = null
    var badgeUrl = ""
    var descV2: pbandk.ListWithSize.Builder<bilibili.app.view.v1.DescV2>? = null
    var config: bilibili.app.view.v1.Config? = null
    var online: bilibili.app.view.v1.Online? = null
    var arcExtra: bilibili.app.view.v1.ArcExtra? = null
    var replyPreface: bilibili.app.view.v1.ReplyStyle? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.app.archive.v1.Arc
            2 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ViewPage> }
            3 -> ownerExt = _fieldValue as bilibili.app.view.v1.OnwerExt
            4 -> reqUser = _fieldValue as bilibili.app.view.v1.ReqUser
            5 -> elecRank = _fieldValue as bilibili.app.view.v1.ElecRank
            6 -> history = _fieldValue as bilibili.app.view.v1.History
            7 -> bvid = _fieldValue as String
            8 -> honor = _fieldValue as bilibili.app.view.v1.Honor
            9 -> staff = (staff ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Staff> }
            10 -> ugcSeason = _fieldValue as bilibili.app.view.v1.UgcSeason
            11 -> tab = _fieldValue as bilibili.app.view.v1.Tab
            12 -> rank = _fieldValue as bilibili.app.view.v1.Rank
            13 -> order = _fieldValue as bilibili.app.view.v1.Order
            14 -> supportDislike = _fieldValue as Boolean
            15 -> operationRelate = _fieldValue as bilibili.app.view.v1.OperationRelate
            16 -> activityResource = _fieldValue as bilibili.app.view.v1.ActivityResource
            17 -> shortLink = _fieldValue as String
            18 -> label = _fieldValue as bilibili.app.view.v1.Label
            19 -> dislike = _fieldValue as bilibili.app.view.v1.Dislike
            20 -> playerIcon = _fieldValue as bilibili.app.view.v1.PlayerIcon
            21 -> shareSubtitle = _fieldValue as String
            22 -> cmConfig = _fieldValue as bilibili.app.view.v1.CMConfig
            23 -> tfPanelCustomized = _fieldValue as bilibili.app.view.v1.TFPanelCustomized
            24 -> argueMsg = _fieldValue as String
            25 -> ecode = _fieldValue as bilibili.app.view.v1.ECode
            26 -> customConfig = _fieldValue as bilibili.app.view.v1.CustomConfig
            27 -> badgeUrl = _fieldValue as String
            28 -> descV2 = (descV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.DescV2> }
            29 -> config = _fieldValue as bilibili.app.view.v1.Config
            30 -> online = _fieldValue as bilibili.app.view.v1.Online
            31 -> arcExtra = _fieldValue as bilibili.app.view.v1.ArcExtra
            32 -> replyPreface = _fieldValue as bilibili.app.view.v1.ReplyStyle
        }
    }

    return ActivitySeason(arc, pbandk.ListWithSize.Builder.fixed(pages), ownerExt, reqUser,
        elecRank, history, bvid, honor,
        pbandk.ListWithSize.Builder.fixed(staff), ugcSeason, tab, rank,
        order, supportDislike, operationRelate, activityResource,
        shortLink, label, dislike, playerIcon,
        shareSubtitle, cmConfig, tfPanelCustomized, argueMsg,
        ecode, customConfig, badgeUrl, pbandk.ListWithSize.Builder.fixed(descV2),
        config, online, arcExtra, replyPreface, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAddContractReq")
public fun AddContractReq?.orDefault(): bilibili.app.view.v1.AddContractReq = this ?: AddContractReq.defaultInstance

private fun AddContractReq.protoMergeImpl(plus: pbandk.Message?): AddContractReq = (plus as? AddContractReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AddContractReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AddContractReq {
    var aid = 0L
    var upMid = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> upMid = _fieldValue as Long
            3 -> spmid = _fieldValue as String
        }
    }

    return AddContractReq(aid, upMid, spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdInfo")
public fun AdInfo?.orDefault(): bilibili.app.view.v1.AdInfo = this ?: AdInfo.defaultInstance

private fun AdInfo.protoMergeImpl(plus: pbandk.Message?): AdInfo = (plus as? AdInfo)?.let {
    it.copy(
        creativeContent = creativeContent?.plus(plus.creativeContent) ?: plus.creativeContent,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdInfo {
    var creativeId = 0L
    var creativeType = 0L
    var creativeContent: bilibili.app.view.v1.CreativeContent? = null
    var adCb = ""
    var cardType = 0
    var extra: pbandk.ByteArr = pbandk.ByteArr.empty

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> creativeId = _fieldValue as Long
            2 -> creativeType = _fieldValue as Long
            3 -> creativeContent = _fieldValue as bilibili.app.view.v1.CreativeContent
            4 -> adCb = _fieldValue as String
            5 -> cardType = _fieldValue as Int
            6 -> extra = _fieldValue as pbandk.ByteArr
        }
    }

    return AdInfo(creativeId, creativeType, creativeContent, adCb,
        cardType, extra, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArcExtra")
public fun ArcExtra?.orDefault(): bilibili.app.view.v1.ArcExtra = this ?: ArcExtra.defaultInstance

private fun ArcExtra.protoMergeImpl(plus: pbandk.Message?): ArcExtra = (plus as? ArcExtra)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArcExtra.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArcExtra {
    var arcPubLocation = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arcPubLocation = _fieldValue as String
        }
    }

    return ArcExtra(arcPubLocation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArcsPlayer")
public fun ArcsPlayer?.orDefault(): bilibili.app.view.v1.ArcsPlayer = this ?: ArcsPlayer.defaultInstance

private fun ArcsPlayer.protoMergeImpl(plus: pbandk.Message?): ArcsPlayer = (plus as? ArcsPlayer)?.let {
    it.copy(
        playerInfo = playerInfo + plus.playerInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArcsPlayer.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArcsPlayer {
    var aid = 0L
    var playerInfo: pbandk.MessageMap.Builder<Long, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> playerInfo = (playerInfo ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Long, String>> }
        }
    }

    return ArcsPlayer(aid, pbandk.MessageMap.Builder.fixed(playerInfo), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForArcsPlayerPlayerInfoEntry")
public fun ArcsPlayer.PlayerInfoEntry?.orDefault(): bilibili.app.view.v1.ArcsPlayer.PlayerInfoEntry = this ?: ArcsPlayer.PlayerInfoEntry.defaultInstance

private fun ArcsPlayer.PlayerInfoEntry.protoMergeImpl(plus: pbandk.Message?): ArcsPlayer.PlayerInfoEntry = (plus as? ArcsPlayer.PlayerInfoEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ArcsPlayer.PlayerInfoEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ArcsPlayer.PlayerInfoEntry {
    var key = 0L
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Long
            2 -> value = _fieldValue as String
        }
    }

    return ArcsPlayer.PlayerInfoEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAsset")
public fun Asset?.orDefault(): bilibili.app.view.v1.Asset = this ?: Asset.defaultInstance

private fun Asset.protoMergeImpl(plus: pbandk.Message?): Asset = (plus as? Asset)?.let {
    it.copy(
        msg = msg?.plus(plus.msg) ?: plus.msg,
        previewMsg = previewMsg?.plus(plus.previewMsg) ?: plus.previewMsg,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Asset.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Asset {
    var paid = 0
    var price = 0L
    var msg: bilibili.app.view.v1.AssetMsg? = null
    var previewMsg: bilibili.app.view.v1.AssetMsg? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> paid = _fieldValue as Int
            2 -> price = _fieldValue as Long
            3 -> msg = _fieldValue as bilibili.app.view.v1.AssetMsg
            4 -> previewMsg = _fieldValue as bilibili.app.view.v1.AssetMsg
        }
    }

    return Asset(paid, price, msg, previewMsg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAssetMsg")
public fun AssetMsg?.orDefault(): bilibili.app.view.v1.AssetMsg = this ?: AssetMsg.defaultInstance

private fun AssetMsg.protoMergeImpl(plus: pbandk.Message?): AssetMsg = (plus as? AssetMsg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AssetMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AssetMsg {
    var desc1 = ""
    var desc2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> desc1 = _fieldValue as String
            2 -> desc2 = _fieldValue as String
        }
    }

    return AssetMsg(desc1, desc2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAttention")
public fun Attention?.orDefault(): bilibili.app.view.v1.Attention = this ?: Attention.defaultInstance

private fun Attention.protoMergeImpl(plus: pbandk.Message?): Attention = (plus as? Attention)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Attention.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Attention {
    var startTime = 0
    var endTime = 0
    var posX = 0.0
    var posY = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> startTime = _fieldValue as Int
            2 -> endTime = _fieldValue as Int
            3 -> posX = _fieldValue as Double
            4 -> posY = _fieldValue as Double
        }
    }

    return Attention(startTime, endTime, posX, posY, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAudio")
public fun Audio?.orDefault(): bilibili.app.view.v1.Audio = this ?: Audio.defaultInstance

private fun Audio.protoMergeImpl(plus: pbandk.Message?): Audio = (plus as? Audio)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Audio.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Audio {
    var title = ""
    var coverUrl = ""
    var songId = 0L
    var playCount = 0L
    var replyCount = 0L
    var upperId = 0L
    var entrance = ""
    var songAttr = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> coverUrl = _fieldValue as String
            3 -> songId = _fieldValue as Long
            4 -> playCount = _fieldValue as Long
            5 -> replyCount = _fieldValue as Long
            6 -> upperId = _fieldValue as Long
            7 -> entrance = _fieldValue as String
            8 -> songAttr = _fieldValue as Long
        }
    }

    return Audio(title, coverUrl, songId, playCount,
        replyCount, upperId, entrance, songAttr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBadgeStyle")
public fun BadgeStyle?.orDefault(): bilibili.app.view.v1.BadgeStyle = this ?: BadgeStyle.defaultInstance

private fun BadgeStyle.protoMergeImpl(plus: pbandk.Message?): BadgeStyle = (plus as? BadgeStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BadgeStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BadgeStyle {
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

    return BadgeStyle(text, textColor, textColorNight, bgColor,
        bgColorNight, borderColor, borderColorNight, bgStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBgm")
public fun Bgm?.orDefault(): bilibili.app.view.v1.Bgm = this ?: Bgm.defaultInstance

private fun Bgm.protoMergeImpl(plus: pbandk.Message?): Bgm = (plus as? Bgm)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Bgm.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Bgm {
    var sid = 0L
    var mid = 0L
    var title = ""
    var author = ""
    var jumpUrl = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sid = _fieldValue as Long
            2 -> mid = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> author = _fieldValue as String
            5 -> jumpUrl = _fieldValue as String
            6 -> cover = _fieldValue as String
        }
    }

    return Bgm(sid, mid, title, author,
        jumpUrl, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBizFavSeasonParam")
public fun BizFavSeasonParam?.orDefault(): bilibili.app.view.v1.BizFavSeasonParam = this ?: BizFavSeasonParam.defaultInstance

private fun BizFavSeasonParam.protoMergeImpl(plus: pbandk.Message?): BizFavSeasonParam = (plus as? BizFavSeasonParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BizFavSeasonParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BizFavSeasonParam {
    var seasonId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
        }
    }

    return BizFavSeasonParam(seasonId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBizFollowVideoParam")
public fun BizFollowVideoParam?.orDefault(): bilibili.app.view.v1.BizFollowVideoParam = this ?: BizFollowVideoParam.defaultInstance

private fun BizFollowVideoParam.protoMergeImpl(plus: pbandk.Message?): BizFollowVideoParam = (plus as? BizFollowVideoParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BizFollowVideoParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BizFollowVideoParam {
    var seasonId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
        }
    }

    return BizFollowVideoParam(seasonId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBizJumpLinkParam")
public fun BizJumpLinkParam?.orDefault(): bilibili.app.view.v1.BizJumpLinkParam = this ?: BizJumpLinkParam.defaultInstance

private fun BizJumpLinkParam.protoMergeImpl(plus: pbandk.Message?): BizJumpLinkParam = (plus as? BizJumpLinkParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BizJumpLinkParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BizJumpLinkParam {
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
        }
    }

    return BizJumpLinkParam(url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBizReserveActivityParam")
public fun BizReserveActivityParam?.orDefault(): bilibili.app.view.v1.BizReserveActivityParam = this ?: BizReserveActivityParam.defaultInstance

private fun BizReserveActivityParam.protoMergeImpl(plus: pbandk.Message?): BizReserveActivityParam = (plus as? BizReserveActivityParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BizReserveActivityParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BizReserveActivityParam {
    var activityId = 0L
    var from = ""
    var type = ""
    var oid = 0L
    var reserveId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activityId = _fieldValue as Long
            2 -> from = _fieldValue as String
            3 -> type = _fieldValue as String
            4 -> oid = _fieldValue as Long
            5 -> reserveId = _fieldValue as Long
        }
    }

    return BizReserveActivityParam(activityId, from, type, oid,
        reserveId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBizReserveGameParam")
public fun BizReserveGameParam?.orDefault(): bilibili.app.view.v1.BizReserveGameParam = this ?: BizReserveGameParam.defaultInstance

private fun BizReserveGameParam.protoMergeImpl(plus: pbandk.Message?): BizReserveGameParam = (plus as? BizReserveGameParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BizReserveGameParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BizReserveGameParam {
    var gameId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> gameId = _fieldValue as Long
        }
    }

    return BizReserveGameParam(gameId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.app.view.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var title = ""
    var uri = ""
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> icon = _fieldValue as String
        }
    }

    return Button(title, uri, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButtonStyle")
public fun ButtonStyle?.orDefault(): bilibili.app.view.v1.ButtonStyle = this ?: ButtonStyle.defaultInstance

private fun ButtonStyle.protoMergeImpl(plus: pbandk.Message?): ButtonStyle = (plus as? ButtonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ButtonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ButtonStyle {
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""
    var jumpLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> textColorNight = _fieldValue as String
            4 -> bgColor = _fieldValue as String
            5 -> bgColorNight = _fieldValue as String
            6 -> jumpLink = _fieldValue as String
        }
    }

    return ButtonStyle(text, textColor, textColorNight, bgColor,
        bgColorNight, jumpLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBuzzwordConfig")
public fun BuzzwordConfig?.orDefault(): bilibili.app.view.v1.BuzzwordConfig = this ?: BuzzwordConfig.defaultInstance

private fun BuzzwordConfig.protoMergeImpl(plus: pbandk.Message?): BuzzwordConfig = (plus as? BuzzwordConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BuzzwordConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BuzzwordConfig {
    var name = ""
    var schema = ""
    var source = 0
    var start = 0L
    var end = 0L
    var followControl = false
    var id = 0L
    var buzzwordId = 0L
    var schemaType = 0
    var picture = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> schema = _fieldValue as String
            3 -> source = _fieldValue as Int
            4 -> start = _fieldValue as Long
            5 -> end = _fieldValue as Long
            6 -> followControl = _fieldValue as Boolean
            7 -> id = _fieldValue as Long
            8 -> buzzwordId = _fieldValue as Long
            9 -> schemaType = _fieldValue as Int
            10 -> picture = _fieldValue as String
        }
    }

    return BuzzwordConfig(name, schema, source, start,
        end, followControl, id, buzzwordId,
        schemaType, picture, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCacheViewReply")
public fun CacheViewReply?.orDefault(): bilibili.app.view.v1.CacheViewReply = this ?: CacheViewReply.defaultInstance

private fun CacheViewReply.protoMergeImpl(plus: pbandk.Message?): CacheViewReply = (plus as? CacheViewReply)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        ownerExt = ownerExt?.plus(plus.ownerExt) ?: plus.ownerExt,
        reqUser = reqUser?.plus(plus.reqUser) ?: plus.reqUser,
        season = season?.plus(plus.season) ?: plus.season,
        elecRank = elecRank?.plus(plus.elecRank) ?: plus.elecRank,
        history = history?.plus(plus.history) ?: plus.history,
        dislike = dislike?.plus(plus.dislike) ?: plus.dislike,
        playerIcon = playerIcon?.plus(plus.playerIcon) ?: plus.playerIcon,
        tfPanelCustomized = tfPanelCustomized?.plus(plus.tfPanelCustomized) ?: plus.tfPanelCustomized,
        online = online?.plus(plus.online) ?: plus.online,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CacheViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CacheViewReply {
    var arc: bilibili.app.archive.v1.Arc? = null
    var pages: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ViewPage>? = null
    var ownerExt: bilibili.app.view.v1.OnwerExt? = null
    var reqUser: bilibili.app.view.v1.ReqUser? = null
    var season: bilibili.app.view.v1.Season? = null
    var elecRank: bilibili.app.view.v1.ElecRank? = null
    var history: bilibili.app.view.v1.History? = null
    var dislike: bilibili.app.view.v1.Dislike? = null
    var playerIcon: bilibili.app.view.v1.PlayerIcon? = null
    var bvid = ""
    var shortLink = ""
    var shareSubtitle = ""
    var tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null
    var online: bilibili.app.view.v1.Online? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.app.archive.v1.Arc
            2 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ViewPage> }
            3 -> ownerExt = _fieldValue as bilibili.app.view.v1.OnwerExt
            4 -> reqUser = _fieldValue as bilibili.app.view.v1.ReqUser
            5 -> season = _fieldValue as bilibili.app.view.v1.Season
            6 -> elecRank = _fieldValue as bilibili.app.view.v1.ElecRank
            7 -> history = _fieldValue as bilibili.app.view.v1.History
            8 -> dislike = _fieldValue as bilibili.app.view.v1.Dislike
            9 -> playerIcon = _fieldValue as bilibili.app.view.v1.PlayerIcon
            10 -> bvid = _fieldValue as String
            11 -> shortLink = _fieldValue as String
            12 -> shareSubtitle = _fieldValue as String
            13 -> tfPanelCustomized = _fieldValue as bilibili.app.view.v1.TFPanelCustomized
            14 -> online = _fieldValue as bilibili.app.view.v1.Online
        }
    }

    return CacheViewReply(arc, pbandk.ListWithSize.Builder.fixed(pages), ownerExt, reqUser,
        season, elecRank, history, dislike,
        playerIcon, bvid, shortLink, shareSubtitle,
        tfPanelCustomized, online, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCacheViewReq")
public fun CacheViewReq?.orDefault(): bilibili.app.view.v1.CacheViewReq = this ?: CacheViewReq.defaultInstance

private fun CacheViewReq.protoMergeImpl(plus: pbandk.Message?): CacheViewReq = (plus as? CacheViewReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CacheViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CacheViewReq {
    var aid = 0L
    var bvid = ""
    var from = ""
    var trackid = ""
    var adExtra = ""
    var spmid = ""
    var fromSpmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> from = _fieldValue as String
            4 -> trackid = _fieldValue as String
            5 -> adExtra = _fieldValue as String
            6 -> spmid = _fieldValue as String
            7 -> fromSpmid = _fieldValue as String
        }
    }

    return CacheViewReq(aid, bvid, from, trackid,
        adExtra, spmid, fromSpmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChronos")
public fun Chronos?.orDefault(): bilibili.app.view.v1.Chronos = this ?: Chronos.defaultInstance

private fun Chronos.protoMergeImpl(plus: pbandk.Message?): Chronos = (plus as? Chronos)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Chronos.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Chronos {
    var md5 = ""
    var file = ""
    var sign = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> md5 = _fieldValue as String
            2 -> file = _fieldValue as String
            3 -> sign = _fieldValue as String
        }
    }

    return Chronos(md5, file, sign, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForChronosPkgReq")
public fun ChronosPkgReq?.orDefault(): bilibili.app.view.v1.ChronosPkgReq = this ?: ChronosPkgReq.defaultInstance

private fun ChronosPkgReq.protoMergeImpl(plus: pbandk.Message?): ChronosPkgReq = (plus as? ChronosPkgReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ChronosPkgReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ChronosPkgReq {
    var serviceKey = ""
    var engineVersion = ""
    var messageProtocol = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> serviceKey = _fieldValue as String
            2 -> engineVersion = _fieldValue as String
            3 -> messageProtocol = _fieldValue as String
        }
    }

    return ChronosPkgReq(serviceKey, engineVersion, messageProtocol, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickActivitySeasonReq")
public fun ClickActivitySeasonReq?.orDefault(): bilibili.app.view.v1.ClickActivitySeasonReq = this ?: ClickActivitySeasonReq.defaultInstance

private fun ClickActivitySeasonReq.protoMergeImpl(plus: pbandk.Message?): ClickActivitySeasonReq = (plus as? ClickActivitySeasonReq)?.let {
    it.copy(
        orderParam = when {
            orderParam is ClickActivitySeasonReq.OrderParam.Reserve && plus.orderParam is ClickActivitySeasonReq.OrderParam.Reserve ->
                ClickActivitySeasonReq.OrderParam.Reserve(orderParam.value + plus.orderParam.value)
            orderParam is ClickActivitySeasonReq.OrderParam.FavSeason && plus.orderParam is ClickActivitySeasonReq.OrderParam.FavSeason ->
                ClickActivitySeasonReq.OrderParam.FavSeason(orderParam.value + plus.orderParam.value)
            else ->
                plus.orderParam ?: orderParam
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickActivitySeasonReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickActivitySeasonReq {
    var orderType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0)
    var spmid = ""
    var action = 0L
    var orderParam: ClickActivitySeasonReq.OrderParam<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> orderType = _fieldValue as bilibili.app.view.v1.BizType
            2 -> spmid = _fieldValue as String
            3 -> orderParam = ClickActivitySeasonReq.OrderParam.Reserve(_fieldValue as bilibili.app.view.v1.BizReserveActivityParam)
            4 -> orderParam = ClickActivitySeasonReq.OrderParam.FavSeason(_fieldValue as bilibili.app.view.v1.BizFavSeasonParam)
            5 -> action = _fieldValue as Long
        }
    }

    return ClickActivitySeasonReq(orderType, spmid, action, orderParam, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickPlayerCardReply")
public fun ClickPlayerCardReply?.orDefault(): bilibili.app.view.v1.ClickPlayerCardReply = this ?: ClickPlayerCardReply.defaultInstance

private fun ClickPlayerCardReply.protoMergeImpl(plus: pbandk.Message?): ClickPlayerCardReply = (plus as? ClickPlayerCardReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickPlayerCardReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickPlayerCardReply {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return ClickPlayerCardReply(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickPlayerCardReq")
public fun ClickPlayerCardReq?.orDefault(): bilibili.app.view.v1.ClickPlayerCardReq = this ?: ClickPlayerCardReq.defaultInstance

private fun ClickPlayerCardReq.protoMergeImpl(plus: pbandk.Message?): ClickPlayerCardReq = (plus as? ClickPlayerCardReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickPlayerCardReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickPlayerCardReq {
    var id = 0L
    var aid = 0L
    var cid = 0L
    var action = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> action = _fieldValue as Long
            5 -> spmid = _fieldValue as String
        }
    }

    return ClickPlayerCardReq(id, aid, cid, action,
        spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCM")
public fun CM?.orDefault(): bilibili.app.view.v1.CM = this ?: CM.defaultInstance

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
@pbandk.JsName("orDefaultForCMConfig")
public fun CMConfig?.orDefault(): bilibili.app.view.v1.CMConfig = this ?: CMConfig.defaultInstance

private fun CMConfig.protoMergeImpl(plus: pbandk.Message?): CMConfig = (plus as? CMConfig)?.let {
    it.copy(
        adsControl = adsControl?.plus(plus.adsControl) ?: plus.adsControl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CMConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CMConfig {
    var adsControl: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> adsControl = _fieldValue as com.google.protobuf.Any
        }
    }

    return CMConfig(adsControl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCmIpad")
public fun CmIpad?.orDefault(): bilibili.app.view.v1.CmIpad = this ?: CmIpad.defaultInstance

private fun CmIpad.protoMergeImpl(plus: pbandk.Message?): CmIpad = (plus as? CmIpad)?.let {
    it.copy(
        cm = cm?.plus(plus.cm) ?: plus.cm,
        author = author?.plus(plus.author) ?: plus.author,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CmIpad.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CmIpad {
    var cm: bilibili.app.view.v1.CM? = null
    var author: bilibili.app.archive.v1.Author? = null
    var stat: bilibili.app.archive.v1.Stat? = null
    var duration = 0L
    var aid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cm = _fieldValue as bilibili.app.view.v1.CM
            2 -> author = _fieldValue as bilibili.app.archive.v1.Author
            3 -> stat = _fieldValue as bilibili.app.archive.v1.Stat
            4 -> duration = _fieldValue as Long
            5 -> aid = _fieldValue as Long
        }
    }

    return CmIpad(cm, author, stat, duration,
        aid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCoinCustom")
public fun CoinCustom?.orDefault(): bilibili.app.view.v1.CoinCustom = this ?: CoinCustom.defaultInstance

private fun CoinCustom.protoMergeImpl(plus: pbandk.Message?): CoinCustom = (plus as? CoinCustom)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CoinCustom.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CoinCustom {
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> toast = _fieldValue as String
        }
    }

    return CoinCustom(toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommandDm")
public fun CommandDm?.orDefault(): bilibili.app.view.v1.CommandDm = this ?: CommandDm.defaultInstance

private fun CommandDm.protoMergeImpl(plus: pbandk.Message?): CommandDm = (plus as? CommandDm)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommandDm.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommandDm {
    var id = 0L
    var oid = 0L
    var mid = 0L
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
            3 -> mid = _fieldValue as Long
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
@pbandk.JsName("orDefaultForConfig")
public fun Config?.orDefault(): bilibili.app.view.v1.Config = this ?: Config.defaultInstance

private fun Config.protoMergeImpl(plus: pbandk.Message?): Config = (plus as? Config)?.let {
    it.copy(
        listenerConf = listenerConf?.plus(plus.listenerConf) ?: plus.listenerConf,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Config.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Config {
    var relatesTitle = ""
    var relatesStyle = 0
    var relateGifExp = 0
    var endPageHalf = 0
    var endPageFull = 0
    var autoSwindow = false
    var popupInfo = false
    var abtestSmallWindow = ""
    var recThreePointStyle = 0
    var isAbsoluteTime = false
    var newSwindow = false
    var relatesBiserial = false
    var listenerConf: bilibili.app.view.v1.ListenerConfig? = null
    var relatesFeedStyle = ""
    var relatesFeedPopup = false
    var relatesHasNext = false
    var localPlay = 0
    var playStory = false
    var arcPlayStory = false
    var storyIcon = ""
    var landscapeStory = false
    var arcLandscapeStory = false
    var landscapeIcon = ""
    var showListenButton = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> relatesTitle = _fieldValue as String
            2 -> relatesStyle = _fieldValue as Int
            3 -> relateGifExp = _fieldValue as Int
            4 -> endPageHalf = _fieldValue as Int
            5 -> endPageFull = _fieldValue as Int
            6 -> autoSwindow = _fieldValue as Boolean
            7 -> popupInfo = _fieldValue as Boolean
            8 -> abtestSmallWindow = _fieldValue as String
            9 -> recThreePointStyle = _fieldValue as Int
            10 -> isAbsoluteTime = _fieldValue as Boolean
            11 -> newSwindow = _fieldValue as Boolean
            12 -> relatesBiserial = _fieldValue as Boolean
            13 -> listenerConf = _fieldValue as bilibili.app.view.v1.ListenerConfig
            14 -> relatesFeedStyle = _fieldValue as String
            15 -> relatesFeedPopup = _fieldValue as Boolean
            16 -> relatesHasNext = _fieldValue as Boolean
            17 -> localPlay = _fieldValue as Int
            18 -> playStory = _fieldValue as Boolean
            19 -> arcPlayStory = _fieldValue as Boolean
            20 -> storyIcon = _fieldValue as String
            21 -> landscapeStory = _fieldValue as Boolean
            22 -> arcLandscapeStory = _fieldValue as Boolean
            23 -> landscapeIcon = _fieldValue as String
            24 -> showListenButton = _fieldValue as Boolean
        }
    }

    return Config(relatesTitle, relatesStyle, relateGifExp, endPageHalf,
        endPageFull, autoSwindow, popupInfo, abtestSmallWindow,
        recThreePointStyle, isAbsoluteTime, newSwindow, relatesBiserial,
        listenerConf, relatesFeedStyle, relatesFeedPopup, relatesHasNext,
        localPlay, playStory, arcPlayStory, storyIcon,
        landscapeStory, arcLandscapeStory, landscapeIcon, showListenButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContinuousPlayReply")
public fun ContinuousPlayReply?.orDefault(): bilibili.app.view.v1.ContinuousPlayReply = this ?: ContinuousPlayReply.defaultInstance

private fun ContinuousPlayReply.protoMergeImpl(plus: pbandk.Message?): ContinuousPlayReply = (plus as? ContinuousPlayReply)?.let {
    it.copy(
        relates = relates + plus.relates,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ContinuousPlayReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ContinuousPlayReply {
    var relates: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Relate>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> relates = (relates ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Relate> }
        }
    }

    return ContinuousPlayReply(pbandk.ListWithSize.Builder.fixed(relates), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContinuousPlayReq")
public fun ContinuousPlayReq?.orDefault(): bilibili.app.view.v1.ContinuousPlayReq = this ?: ContinuousPlayReq.defaultInstance

private fun ContinuousPlayReq.protoMergeImpl(plus: pbandk.Message?): ContinuousPlayReq = (plus as? ContinuousPlayReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ContinuousPlayReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ContinuousPlayReq {
    var aid = 0L
    var from = ""
    var trackid = ""
    var spmid = ""
    var fromSpmid = ""
    var autoplay = 0
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var deviceType = 0L
    var sessionId = ""
    var displayId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> from = _fieldValue as String
            3 -> trackid = _fieldValue as String
            4 -> spmid = _fieldValue as String
            5 -> fromSpmid = _fieldValue as String
            6 -> autoplay = _fieldValue as Int
            7 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            8 -> deviceType = _fieldValue as Long
            9 -> sessionId = _fieldValue as String
            10 -> displayId = _fieldValue as Long
        }
    }

    return ContinuousPlayReq(aid, from, trackid, spmid,
        fromSpmid, autoplay, playerArgs, deviceType,
        sessionId, displayId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContractCard")
public fun ContractCard?.orDefault(): bilibili.app.view.v1.ContractCard = this ?: ContractCard.defaultInstance

private fun ContractCard.protoMergeImpl(plus: pbandk.Message?): ContractCard = (plus as? ContractCard)?.let {
    it.copy(
        upper = upper?.plus(plus.upper) ?: plus.upper,
        text = text?.plus(plus.text) ?: plus.text,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ContractCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ContractCard {
    var displayProgress = 0.0F
    var displayAccuracy = 0L
    var displayDuration = 0L
    var showMode = 0
    var pageType = 0
    var upper: bilibili.app.view.v1.UpperInfos? = null
    var isFollowDisplay = 0
    var text: bilibili.app.view.v1.ContractText? = null
    var followDisplayEndDuration = 0L
    var isPlayDisplay = 0
    var isInteractDisplay = 0
    var playDisplaySwitch = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> displayProgress = _fieldValue as Float
            2 -> displayAccuracy = _fieldValue as Long
            3 -> displayDuration = _fieldValue as Long
            4 -> showMode = _fieldValue as Int
            5 -> pageType = _fieldValue as Int
            6 -> upper = _fieldValue as bilibili.app.view.v1.UpperInfos
            7 -> isFollowDisplay = _fieldValue as Int
            8 -> text = _fieldValue as bilibili.app.view.v1.ContractText
            9 -> followDisplayEndDuration = _fieldValue as Long
            10 -> isPlayDisplay = _fieldValue as Int
            11 -> isInteractDisplay = _fieldValue as Int
            12 -> playDisplaySwitch = _fieldValue as Boolean
        }
    }

    return ContractCard(displayProgress, displayAccuracy, displayDuration, showMode,
        pageType, upper, isFollowDisplay, text,
        followDisplayEndDuration, isPlayDisplay, isInteractDisplay, playDisplaySwitch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForContractText")
public fun ContractText?.orDefault(): bilibili.app.view.v1.ContractText = this ?: ContractText.defaultInstance

private fun ContractText.protoMergeImpl(plus: pbandk.Message?): ContractText = (plus as? ContractText)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ContractText.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ContractText {
    var title = ""
    var subtitle = ""
    var inlineTitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> inlineTitle = _fieldValue as String
        }
    }

    return ContractText(title, subtitle, inlineTitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreativeContent")
public fun CreativeContent?.orDefault(): bilibili.app.view.v1.CreativeContent = this ?: CreativeContent.defaultInstance

private fun CreativeContent.protoMergeImpl(plus: pbandk.Message?): CreativeContent = (plus as? CreativeContent)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreativeContent.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreativeContent {
    var title = ""
    var description = ""
    var buttonTitle = ""
    var videoId = 0L
    var username = ""
    var imageUrl = ""
    var imageMd5 = ""
    var logUrl = ""
    var logMd5 = ""
    var url = ""
    var clickUrl = ""
    var showUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> description = _fieldValue as String
            3 -> buttonTitle = _fieldValue as String
            4 -> videoId = _fieldValue as Long
            5 -> username = _fieldValue as String
            6 -> imageUrl = _fieldValue as String
            7 -> imageMd5 = _fieldValue as String
            8 -> logUrl = _fieldValue as String
            9 -> logMd5 = _fieldValue as String
            10 -> url = _fieldValue as String
            11 -> clickUrl = _fieldValue as String
            12 -> showUrl = _fieldValue as String
        }
    }

    return CreativeContent(title, description, buttonTitle, videoId,
        username, imageUrl, imageMd5, logUrl,
        logMd5, url, clickUrl, showUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCustomConfig")
public fun CustomConfig?.orDefault(): bilibili.app.view.v1.CustomConfig = this ?: CustomConfig.defaultInstance

private fun CustomConfig.protoMergeImpl(plus: pbandk.Message?): CustomConfig = (plus as? CustomConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CustomConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CustomConfig {
    var redirectUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> redirectUrl = _fieldValue as String
        }
    }

    return CustomConfig(redirectUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDescV2")
public fun DescV2?.orDefault(): bilibili.app.view.v1.DescV2 = this ?: DescV2.defaultInstance

private fun DescV2.protoMergeImpl(plus: pbandk.Message?): DescV2 = (plus as? DescV2)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DescV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DescV2 {
    var text = ""
    var type: bilibili.app.view.v1.DescType = bilibili.app.view.v1.DescType.fromValue(0)
    var uri = ""
    var rid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> type = _fieldValue as bilibili.app.view.v1.DescType
            3 -> uri = _fieldValue as String
            4 -> rid = _fieldValue as Long
        }
    }

    return DescV2(text, type, uri, rid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDislike")
public fun Dislike?.orDefault(): bilibili.app.view.v1.Dislike = this ?: Dislike.defaultInstance

private fun Dislike.protoMergeImpl(plus: pbandk.Message?): Dislike = (plus as? Dislike)?.let {
    it.copy(
        reasons = reasons + plus.reasons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dislike.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dislike {
    var title = ""
    var subtitle = ""
    var reasons: pbandk.ListWithSize.Builder<bilibili.app.view.v1.DislikeReasons>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> reasons = (reasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.DislikeReasons> }
        }
    }

    return Dislike(title, subtitle, pbandk.ListWithSize.Builder.fixed(reasons), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDislikeReasons")
public fun DislikeReasons?.orDefault(): bilibili.app.view.v1.DislikeReasons = this ?: DislikeReasons.defaultInstance

private fun DislikeReasons.protoMergeImpl(plus: pbandk.Message?): DislikeReasons = (plus as? DislikeReasons)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DislikeReasons.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DislikeReasons {
    var id = 0L
    var mid = 0L
    var rid = 0
    var tagId = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> mid = _fieldValue as Long
            3 -> rid = _fieldValue as Int
            4 -> tagId = _fieldValue as Long
            5 -> name = _fieldValue as String
        }
    }

    return DislikeReasons(id, mid, rid, tagId,
        name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDM")
public fun DM?.orDefault(): bilibili.app.view.v1.DM = this ?: DM.defaultInstance

private fun DM.protoMergeImpl(plus: pbandk.Message?): DM = (plus as? DM)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DM.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DM {
    var closed = false
    var realName = false
    var count = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> closed = _fieldValue as Boolean
            2 -> realName = _fieldValue as Boolean
            3 -> count = _fieldValue as Long
        }
    }

    return DM(closed, realName, count, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForElecRank")
public fun ElecRank?.orDefault(): bilibili.app.view.v1.ElecRank = this ?: ElecRank.defaultInstance

private fun ElecRank.protoMergeImpl(plus: pbandk.Message?): ElecRank = (plus as? ElecRank)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ElecRank.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ElecRank {
    var list: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ElecRankItem>? = null
    var count = 0L
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ElecRankItem> }
            2 -> count = _fieldValue as Long
            3 -> text = _fieldValue as String
        }
    }

    return ElecRank(pbandk.ListWithSize.Builder.fixed(list), count, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForElecRankItem")
public fun ElecRankItem?.orDefault(): bilibili.app.view.v1.ElecRankItem = this ?: ElecRankItem.defaultInstance

private fun ElecRankItem.protoMergeImpl(plus: pbandk.Message?): ElecRankItem = (plus as? ElecRankItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ElecRankItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ElecRankItem {
    var avatar = ""
    var nickname = ""
    var message = ""
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> avatar = _fieldValue as String
            2 -> nickname = _fieldValue as String
            3 -> message = _fieldValue as String
            4 -> mid = _fieldValue as Long
        }
    }

    return ElecRankItem(avatar, nickname, message, mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEpisode")
public fun Episode?.orDefault(): bilibili.app.view.v1.Episode = this ?: Episode.defaultInstance

private fun Episode.protoMergeImpl(plus: pbandk.Message?): Episode = (plus as? Episode)?.let {
    it.copy(
        page = page?.plus(plus.page) ?: plus.page,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        author = author?.plus(plus.author) ?: plus.author,
        badgeStyle = badgeStyle?.plus(plus.badgeStyle) ?: plus.badgeStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Episode.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Episode {
    var id = 0L
    var aid = 0L
    var cid = 0L
    var title = ""
    var cover = ""
    var coverRightText = ""
    var page: bilibili.app.archive.v1.Page? = null
    var stat: bilibili.app.archive.v1.Stat? = null
    var bvid = ""
    var author: bilibili.app.archive.v1.Author? = null
    var authorDesc = ""
    var badgeStyle: bilibili.app.view.v1.BadgeStyle? = null
    var needPay = false
    var episodePay = false
    var freeWatch = false
    var firstFrame = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> title = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> coverRightText = _fieldValue as String
            7 -> page = _fieldValue as bilibili.app.archive.v1.Page
            8 -> stat = _fieldValue as bilibili.app.archive.v1.Stat
            9 -> bvid = _fieldValue as String
            10 -> author = _fieldValue as bilibili.app.archive.v1.Author
            11 -> authorDesc = _fieldValue as String
            12 -> badgeStyle = _fieldValue as bilibili.app.view.v1.BadgeStyle
            13 -> needPay = _fieldValue as Boolean
            14 -> episodePay = _fieldValue as Boolean
            15 -> freeWatch = _fieldValue as Boolean
            16 -> firstFrame = _fieldValue as String
        }
    }

    return Episode(id, aid, cid, title,
        cover, coverRightText, page, stat,
        bvid, author, authorDesc, badgeStyle,
        needPay, episodePay, freeWatch, firstFrame, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExposePlayerCardReq")
public fun ExposePlayerCardReq?.orDefault(): bilibili.app.view.v1.ExposePlayerCardReq = this ?: ExposePlayerCardReq.defaultInstance

private fun ExposePlayerCardReq.protoMergeImpl(plus: pbandk.Message?): ExposePlayerCardReq = (plus as? ExposePlayerCardReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExposePlayerCardReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExposePlayerCardReq {
    var cardType: bilibili.app.view.v1.PlayerCardType = bilibili.app.view.v1.PlayerCardType.fromValue(0)
    var aid = 0L
    var cid = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardType = _fieldValue as bilibili.app.view.v1.PlayerCardType
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> spmid = _fieldValue as String
        }
    }

    return ExposePlayerCardReq(cardType, aid, cid, spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFeedViewItem")
public fun FeedViewItem?.orDefault(): bilibili.app.view.v1.FeedViewItem = this ?: FeedViewItem.defaultInstance

private fun FeedViewItem.protoMergeImpl(plus: pbandk.Message?): FeedViewItem = (plus as? FeedViewItem)?.let {
    it.copy(
        view = view?.plus(plus.view) ?: plus.view,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FeedViewItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FeedViewItem {
    var view: bilibili.app.view.v1.ViewReply? = null
    var goto = ""
    var uri = ""
    var trackId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> view = _fieldValue as bilibili.app.view.v1.ViewReply
            2 -> goto = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> trackId = _fieldValue as String
        }
    }

    return FeedViewItem(view, goto, uri, trackId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFeedViewReply")
public fun FeedViewReply?.orDefault(): bilibili.app.view.v1.FeedViewReply = this ?: FeedViewReply.defaultInstance

private fun FeedViewReply.protoMergeImpl(plus: pbandk.Message?): FeedViewReply = (plus as? FeedViewReply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FeedViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FeedViewReply {
    var list: pbandk.ListWithSize.Builder<bilibili.app.view.v1.FeedViewItem>? = null
    var hasNext = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.FeedViewItem> }
            2 -> hasNext = _fieldValue as Boolean
        }
    }

    return FeedViewReply(pbandk.ListWithSize.Builder.fixed(list), hasNext, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFeedViewReq")
public fun FeedViewReq?.orDefault(): bilibili.app.view.v1.FeedViewReq = this ?: FeedViewReq.defaultInstance

private fun FeedViewReq.protoMergeImpl(plus: pbandk.Message?): FeedViewReq = (plus as? FeedViewReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FeedViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FeedViewReq {
    var aid = 0L
    var bvid = ""
    var from = ""
    var spmid = ""
    var fromSpmid = ""
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var displayId = 0L
    var sessionId = ""
    var pageVersion = ""
    var fromTrackId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> from = _fieldValue as String
            4 -> spmid = _fieldValue as String
            5 -> fromSpmid = _fieldValue as String
            6 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            7 -> displayId = _fieldValue as Long
            8 -> sessionId = _fieldValue as String
            9 -> pageVersion = _fieldValue as String
            10 -> fromTrackId = _fieldValue as String
        }
    }

    return FeedViewReq(aid, bvid, from, spmid,
        fromSpmid, playerArgs, displayId, sessionId,
        pageVersion, fromTrackId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetArcsPlayerReply")
public fun GetArcsPlayerReply?.orDefault(): bilibili.app.view.v1.GetArcsPlayerReply = this ?: GetArcsPlayerReply.defaultInstance

private fun GetArcsPlayerReply.protoMergeImpl(plus: pbandk.Message?): GetArcsPlayerReply = (plus as? GetArcsPlayerReply)?.let {
    it.copy(
        arcsPlayer = arcsPlayer + plus.arcsPlayer,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetArcsPlayerReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetArcsPlayerReply {
    var arcsPlayer: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ArcsPlayer>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arcsPlayer = (arcsPlayer ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ArcsPlayer> }
        }
    }

    return GetArcsPlayerReply(pbandk.ListWithSize.Builder.fixed(arcsPlayer), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetArcsPlayerReq")
public fun GetArcsPlayerReq?.orDefault(): bilibili.app.view.v1.GetArcsPlayerReq = this ?: GetArcsPlayerReq.defaultInstance

private fun GetArcsPlayerReq.protoMergeImpl(plus: pbandk.Message?): GetArcsPlayerReq = (plus as? GetArcsPlayerReq)?.let {
    it.copy(
        playAvs = playAvs + plus.playAvs,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetArcsPlayerReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetArcsPlayerReq {
    var playAvs: pbandk.ListWithSize.Builder<bilibili.app.view.v1.PlayAv>? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playAvs = (playAvs ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.PlayAv> }
            2 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return GetArcsPlayerReq(pbandk.ListWithSize.Builder.fixed(playAvs), playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetUserReq")
public fun GetUserReq?.orDefault(): bilibili.app.view.v1.GetUserReq = this ?: GetUserReq.defaultInstance

private fun GetUserReq.protoMergeImpl(plus: pbandk.Message?): GetUserReq = (plus as? GetUserReq)?.let {
    it.copy(
        mids = mids + plus.mids,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetUserReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetUserReq {
    var mids: pbandk.ListWithSize.Builder<Long>? = null
    var aid = 0L
    var upMid = 0L
    var onlyFans = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mids = (mids ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            2 -> aid = _fieldValue as Long
            3 -> upMid = _fieldValue as Long
            4 -> onlyFans = _fieldValue as Boolean
        }
    }

    return GetUserReq(pbandk.ListWithSize.Builder.fixed(mids), aid, upMid, onlyFans, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetUserReply")
public fun GetUserReply?.orDefault(): bilibili.app.view.v1.GetUserReply = this ?: GetUserReply.defaultInstance

private fun GetUserReply.protoMergeImpl(plus: pbandk.Message?): GetUserReply = (plus as? GetUserReply)?.let {
    it.copy(
        likeList = likeList + plus.likeList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetUserReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetUserReply {
    var likeList: pbandk.ListWithSize.Builder<bilibili.app.view.v1.User>? = null
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> likeList = (likeList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.User> }
            2 -> title = _fieldValue as String
        }
    }

    return GetUserReply(pbandk.ListWithSize.Builder.fixed(likeList), title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsInfo")
public fun GoodsInfo?.orDefault(): bilibili.app.view.v1.GoodsInfo = this ?: GoodsInfo.defaultInstance

private fun GoodsInfo.protoMergeImpl(plus: pbandk.Message?): GoodsInfo = (plus as? GoodsInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsInfo {
    var goodsId = ""
    var category = 0
    var goodsPrice = 0L
    var payState: bilibili.app.view.v1.PayState = bilibili.app.view.v1.PayState.fromValue(0)
    var goodsName = ""
    var priceFmt = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> goodsId = _fieldValue as String
            2 -> category = _fieldValue as Int
            3 -> goodsPrice = _fieldValue as Long
            4 -> payState = _fieldValue as bilibili.app.view.v1.PayState
            5 -> goodsName = _fieldValue as String
            6 -> priceFmt = _fieldValue as String
        }
    }

    return GoodsInfo(goodsId, category, goodsPrice, payState,
        goodsName, priceFmt, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHistory")
public fun History?.orDefault(): bilibili.app.view.v1.History = this ?: History.defaultInstance

private fun History.protoMergeImpl(plus: pbandk.Message?): History = (plus as? History)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun History.Companion.decodeWithImpl(u: pbandk.MessageDecoder): History {
    var cid = 0L
    var progress = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cid = _fieldValue as Long
            2 -> progress = _fieldValue as Long
        }
    }

    return History(cid, progress, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHonor")
public fun Honor?.orDefault(): bilibili.app.view.v1.Honor = this ?: Honor.defaultInstance

private fun Honor.protoMergeImpl(plus: pbandk.Message?): Honor = (plus as? Honor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Honor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Honor {
    var icon = ""
    var iconNight = ""
    var text = ""
    var textExtra = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""
    var url = ""
    var urlText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> iconNight = _fieldValue as String
            3 -> text = _fieldValue as String
            4 -> textExtra = _fieldValue as String
            5 -> textColor = _fieldValue as String
            6 -> textColorNight = _fieldValue as String
            7 -> bgColor = _fieldValue as String
            8 -> bgColorNight = _fieldValue as String
            9 -> url = _fieldValue as String
            10 -> urlText = _fieldValue as String
        }
    }

    return Honor(icon, iconNight, text, textExtra,
        textColor, textColorNight, bgColor, bgColorNight,
        url, urlText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForIconData")
public fun IconData?.orDefault(): bilibili.app.view.v1.IconData = this ?: IconData.defaultInstance

private fun IconData.protoMergeImpl(plus: pbandk.Message?): IconData = (plus as? IconData)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun IconData.Companion.decodeWithImpl(u: pbandk.MessageDecoder): IconData {
    var metaJson = ""
    var spritsImg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> metaJson = _fieldValue as String
            2 -> spritsImg = _fieldValue as String
        }
    }

    return IconData(metaJson, spritsImg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInteraction")
public fun Interaction?.orDefault(): bilibili.app.view.v1.Interaction = this ?: Interaction.defaultInstance

private fun Interaction.protoMergeImpl(plus: pbandk.Message?): Interaction = (plus as? Interaction)?.let {
    it.copy(
        historyNode = historyNode?.plus(plus.historyNode) ?: plus.historyNode,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Interaction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Interaction {
    var historyNode: bilibili.app.view.v1.Node? = null
    var graphVersion = 0L
    var msg = ""
    var evaluation = ""
    var mark = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> historyNode = _fieldValue as bilibili.app.view.v1.Node
            2 -> graphVersion = _fieldValue as Long
            3 -> msg = _fieldValue as String
            4 -> evaluation = _fieldValue as String
            5 -> mark = _fieldValue as Long
        }
    }

    return Interaction(historyNode, graphVersion, msg, evaluation,
        mark, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLabel")
public fun Label?.orDefault(): bilibili.app.view.v1.Label = this ?: Label.defaultInstance

private fun Label.protoMergeImpl(plus: pbandk.Message?): Label = (plus as? Label)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Label.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Label {
    var type = 0
    var uri = ""
    var icon = ""
    var iconNight = ""
    var iconWidth = 0L
    var iconHeight = 0L
    var lottie = ""
    var lottieNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> uri = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> iconNight = _fieldValue as String
            5 -> iconWidth = _fieldValue as Long
            6 -> iconHeight = _fieldValue as Long
            7 -> lottie = _fieldValue as String
            8 -> lottieNight = _fieldValue as String
        }
    }

    return Label(type, uri, icon, iconNight,
        iconWidth, iconHeight, lottie, lottieNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeAnimation")
public fun LikeAnimation?.orDefault(): bilibili.app.view.v1.LikeAnimation = this ?: LikeAnimation.defaultInstance

private fun LikeAnimation.protoMergeImpl(plus: pbandk.Message?): LikeAnimation = (plus as? LikeAnimation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeAnimation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeAnimation {
    var likeIcon = ""
    var likedIcon = ""
    var likeAnimation = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> likeIcon = _fieldValue as String
            2 -> likedIcon = _fieldValue as String
            3 -> likeAnimation = _fieldValue as String
        }
    }

    return LikeAnimation(likeIcon, likedIcon, likeAnimation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeCustom")
public fun LikeCustom?.orDefault(): bilibili.app.view.v1.LikeCustom = this ?: LikeCustom.defaultInstance

private fun LikeCustom.protoMergeImpl(plus: pbandk.Message?): LikeCustom = (plus as? LikeCustom)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeCustom.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeCustom {
    var likeSwitch = false
    var fullToHalfProgress = 0L
    var nonFullProgress = 0L
    var updateCount = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> likeSwitch = _fieldValue as Boolean
            2 -> fullToHalfProgress = _fieldValue as Long
            3 -> nonFullProgress = _fieldValue as Long
            4 -> updateCount = _fieldValue as Long
        }
    }

    return LikeCustom(likeSwitch, fullToHalfProgress, nonFullProgress, updateCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForListenerConfig")
public fun ListenerConfig?.orDefault(): bilibili.app.view.v1.ListenerConfig = this ?: ListenerConfig.defaultInstance

private fun ListenerConfig.protoMergeImpl(plus: pbandk.Message?): ListenerConfig = (plus as? ListenerConfig)?.let {
    it.copy(
        guideBar = guideBar?.plus(plus.guideBar) ?: plus.guideBar,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ListenerConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ListenerConfig {
    var jumpStyle = 0L
    var guideBar: bilibili.app.view.v1.ListenerGuideBar? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> jumpStyle = _fieldValue as Long
            2 -> guideBar = _fieldValue as bilibili.app.view.v1.ListenerGuideBar
        }
    }

    return ListenerConfig(jumpStyle, guideBar, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForListenerGuideBar")
public fun ListenerGuideBar?.orDefault(): bilibili.app.view.v1.ListenerGuideBar = this ?: ListenerGuideBar.defaultInstance

private fun ListenerGuideBar.protoMergeImpl(plus: pbandk.Message?): ListenerGuideBar = (plus as? ListenerGuideBar)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ListenerGuideBar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ListenerGuideBar {
    var showStrategy = 0L
    var icon = ""
    var text = ""
    var btnText = ""
    var showTime = 0L
    var backgroundTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> showStrategy = _fieldValue as Long
            2 -> icon = _fieldValue as String
            3 -> text = _fieldValue as String
            4 -> btnText = _fieldValue as String
            5 -> showTime = _fieldValue as Long
            6 -> backgroundTime = _fieldValue as Long
        }
    }

    return ListenerGuideBar(showStrategy, icon, text, btnText,
        showTime, backgroundTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLive")
public fun Live?.orDefault(): bilibili.app.view.v1.Live = this ?: Live.defaultInstance

private fun Live.protoMergeImpl(plus: pbandk.Message?): Live = (plus as? Live)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Live.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Live {
    var mid = 0L
    var roomid = 0L
    var uri = ""
    var endpageUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> roomid = _fieldValue as Long
            3 -> uri = _fieldValue as String
            4 -> endpageUri = _fieldValue as String
        }
    }

    return Live(mid, roomid, uri, endpageUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveOrderInfo")
public fun LiveOrderInfo?.orDefault(): bilibili.app.view.v1.LiveOrderInfo = this ?: LiveOrderInfo.defaultInstance

private fun LiveOrderInfo.protoMergeImpl(plus: pbandk.Message?): LiveOrderInfo = (plus as? LiveOrderInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveOrderInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveOrderInfo {
    var sid = 0L
    var text = ""
    var livePlanStartTime = 0L
    var isFollow = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sid = _fieldValue as Long
            2 -> text = _fieldValue as String
            3 -> livePlanStartTime = _fieldValue as Long
            4 -> isFollow = _fieldValue as Boolean
        }
    }

    return LiveOrderInfo(sid, text, livePlanStartTime, isFollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMaterialLeft")
public fun MaterialLeft?.orDefault(): bilibili.app.view.v1.MaterialLeft = this ?: MaterialLeft.defaultInstance

private fun MaterialLeft.protoMergeImpl(plus: pbandk.Message?): MaterialLeft = (plus as? MaterialLeft)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MaterialLeft.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MaterialLeft {
    var icon = ""
    var text = ""
    var url = ""
    var leftType = ""
    var param = ""
    var operationalType = ""
    var staticIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> url = _fieldValue as String
            4 -> leftType = _fieldValue as String
            5 -> param = _fieldValue as String
            6 -> operationalType = _fieldValue as String
            7 -> staticIcon = _fieldValue as String
        }
    }

    return MaterialLeft(icon, text, url, leftType,
        param, operationalType, staticIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMaterialRes")
public fun MaterialRes?.orDefault(): bilibili.app.view.v1.MaterialRes = this ?: MaterialRes.defaultInstance

private fun MaterialRes.protoMergeImpl(plus: pbandk.Message?): MaterialRes = (plus as? MaterialRes)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MaterialRes.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MaterialRes {
    var id = 0L
    var icon = ""
    var url = ""
    var type: bilibili.app.view.v1.MaterialSource = bilibili.app.view.v1.MaterialSource.fromValue(0)
    var name = ""
    var bgColor = ""
    var bgPic = ""
    var jumpType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> icon = _fieldValue as String
            3 -> url = _fieldValue as String
            4 -> type = _fieldValue as bilibili.app.view.v1.MaterialSource
            5 -> name = _fieldValue as String
            6 -> bgColor = _fieldValue as String
            7 -> bgPic = _fieldValue as String
            8 -> jumpType = _fieldValue as Int
        }
    }

    return MaterialRes(id, icon, url, type,
        name, bgColor, bgPic, jumpType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNode")
public fun Node?.orDefault(): bilibili.app.view.v1.Node = this ?: Node.defaultInstance

private fun Node.protoMergeImpl(plus: pbandk.Message?): Node = (plus as? Node)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Node.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Node {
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

    return Node(nodeId, title, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.app.view.v1.NoReply = this ?: NoReply.defaultInstance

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
@pbandk.JsName("orDefaultForNotice")
public fun Notice?.orDefault(): bilibili.app.view.v1.Notice = this ?: Notice.defaultInstance

private fun Notice.protoMergeImpl(plus: pbandk.Message?): Notice = (plus as? Notice)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Notice.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Notice {
    var title = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
        }
    }

    return Notice(title, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.app.view.v1.OfficialVerify = this ?: OfficialVerify.defaultInstance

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
@pbandk.JsName("orDefaultForOnline")
public fun Online?.orDefault(): bilibili.app.view.v1.Online = this ?: Online.defaultInstance

private fun Online.protoMergeImpl(plus: pbandk.Message?): Online = (plus as? Online)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Online.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Online {
    var onlineShow = false
    var playerOnlineLogo = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> onlineShow = _fieldValue as Boolean
            2 -> playerOnlineLogo = _fieldValue as String
        }
    }

    return Online(onlineShow, playerOnlineLogo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOnwerExt")
public fun OnwerExt?.orDefault(): bilibili.app.view.v1.OnwerExt = this ?: OnwerExt.defaultInstance

private fun OnwerExt.protoMergeImpl(plus: pbandk.Message?): OnwerExt = (plus as? OnwerExt)?.let {
    it.copy(
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        live = live?.plus(plus.live) ?: plus.live,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        assists = assists + plus.assists,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OnwerExt.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OnwerExt {
    var officialVerify: bilibili.app.view.v1.OfficialVerify? = null
    var live: bilibili.app.view.v1.Live? = null
    var vip: bilibili.app.view.v1.Vip? = null
    var assists: pbandk.ListWithSize.Builder<Long>? = null
    var fans = 0L
    var arcCount = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> officialVerify = _fieldValue as bilibili.app.view.v1.OfficialVerify
            2 -> live = _fieldValue as bilibili.app.view.v1.Live
            3 -> vip = _fieldValue as bilibili.app.view.v1.Vip
            4 -> assists = (assists ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            5 -> fans = _fieldValue as Long
            6 -> arcCount = _fieldValue as String
        }
    }

    return OnwerExt(officialVerify, live, vip, pbandk.ListWithSize.Builder.fixed(assists),
        fans, arcCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationCard")
public fun OperationCard?.orDefault(): bilibili.app.view.v1.OperationCard = this ?: OperationCard.defaultInstance

private fun OperationCard.protoMergeImpl(plus: pbandk.Message?): OperationCard = (plus as? OperationCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationCard {
    var startTime = 0
    var endTime = 0
    var icon = ""
    var title = ""
    var buttonText = ""
    var url = ""
    var content = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> startTime = _fieldValue as Int
            2 -> endTime = _fieldValue as Int
            3 -> icon = _fieldValue as String
            4 -> title = _fieldValue as String
            5 -> buttonText = _fieldValue as String
            6 -> url = _fieldValue as String
            7 -> content = _fieldValue as String
        }
    }

    return OperationCard(startTime, endTime, icon, title,
        buttonText, url, content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationCardNew")
public fun OperationCardNew?.orDefault(): bilibili.app.view.v1.OperationCardNew = this ?: OperationCardNew.defaultInstance

private fun OperationCardNew.protoMergeImpl(plus: pbandk.Message?): OperationCardNew = (plus as? OperationCardNew)?.let {
    it.copy(
        render = when {
            render is OperationCardNew.Render.Standard && plus.render is OperationCardNew.Render.Standard ->
                OperationCardNew.Render.Standard(render.value + plus.render.value)
            render is OperationCardNew.Render.Skip && plus.render is OperationCardNew.Render.Skip ->
                OperationCardNew.Render.Skip(render.value + plus.render.value)
            else ->
                plus.render ?: render
        },
        param = when {
            param is OperationCardNew.Param.Follow && plus.param is OperationCardNew.Param.Follow ->
                OperationCardNew.Param.Follow(param.value + plus.param.value)
            param is OperationCardNew.Param.Reserve && plus.param is OperationCardNew.Param.Reserve ->
                OperationCardNew.Param.Reserve(param.value + plus.param.value)
            param is OperationCardNew.Param.Jump && plus.param is OperationCardNew.Param.Jump ->
                OperationCardNew.Param.Jump(param.value + plus.param.value)
            param is OperationCardNew.Param.Game && plus.param is OperationCardNew.Param.Game ->
                OperationCardNew.Param.Game(param.value + plus.param.value)
            else ->
                plus.param ?: param
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationCardNew.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationCardNew {
    var id = 0L
    var from = 0
    var to = 0
    var status = false
    var cardType: bilibili.app.view.v1.OperationCardType = bilibili.app.view.v1.OperationCardType.fromValue(0)
    var bizType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0)
    var render: OperationCardNew.Render<*>? = null
    var param: OperationCardNew.Param<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> from = _fieldValue as Int
            3 -> to = _fieldValue as Int
            4 -> status = _fieldValue as Boolean
            5 -> cardType = _fieldValue as bilibili.app.view.v1.OperationCardType
            6 -> render = OperationCardNew.Render.Standard(_fieldValue as bilibili.app.view.v1.StandardCard)
            7 -> render = OperationCardNew.Render.Skip(_fieldValue as bilibili.app.view.v1.OperationCard)
            8 -> bizType = _fieldValue as bilibili.app.view.v1.BizType
            9 -> param = OperationCardNew.Param.Follow(_fieldValue as bilibili.app.view.v1.BizFollowVideoParam)
            10 -> param = OperationCardNew.Param.Reserve(_fieldValue as bilibili.app.view.v1.BizReserveActivityParam)
            11 -> param = OperationCardNew.Param.Jump(_fieldValue as bilibili.app.view.v1.BizJumpLinkParam)
            12 -> param = OperationCardNew.Param.Game(_fieldValue as bilibili.app.view.v1.BizReserveGameParam)
        }
    }

    return OperationCardNew(id, from, to, status,
        cardType, bizType, render, param, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationCardV2")
public fun OperationCardV2?.orDefault(): bilibili.app.view.v1.OperationCardV2 = this ?: OperationCardV2.defaultInstance

private fun OperationCardV2.protoMergeImpl(plus: pbandk.Message?): OperationCardV2 = (plus as? OperationCardV2)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        param = when {
            param is OperationCardV2.Param.BizFollowVideoParam && plus.param is OperationCardV2.Param.BizFollowVideoParam ->
                OperationCardV2.Param.BizFollowVideoParam(param.value + plus.param.value)
            param is OperationCardV2.Param.BizReserveActivityParam && plus.param is OperationCardV2.Param.BizReserveActivityParam ->
                OperationCardV2.Param.BizReserveActivityParam(param.value + plus.param.value)
            param is OperationCardV2.Param.BizJumpLinkParam && plus.param is OperationCardV2.Param.BizJumpLinkParam ->
                OperationCardV2.Param.BizJumpLinkParam(param.value + plus.param.value)
            param is OperationCardV2.Param.BizReserveGameParam && plus.param is OperationCardV2.Param.BizReserveGameParam ->
                OperationCardV2.Param.BizReserveGameParam(param.value + plus.param.value)
            else ->
                plus.param ?: param
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationCardV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationCardV2 {
    var id = 0L
    var from = 0
    var to = 0
    var status = false
    var bizType = 0
    var content: bilibili.app.view.v1.OperationCardV2Content? = null
    var param: OperationCardV2.Param<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> from = _fieldValue as Int
            3 -> to = _fieldValue as Int
            4 -> status = _fieldValue as Boolean
            5 -> bizType = _fieldValue as Int
            6 -> content = _fieldValue as bilibili.app.view.v1.OperationCardV2Content
            7 -> param = OperationCardV2.Param.BizFollowVideoParam(_fieldValue as bilibili.app.view.v1.BizFollowVideoParam)
            8 -> param = OperationCardV2.Param.BizReserveActivityParam(_fieldValue as bilibili.app.view.v1.BizReserveActivityParam)
            9 -> param = OperationCardV2.Param.BizJumpLinkParam(_fieldValue as bilibili.app.view.v1.BizJumpLinkParam)
            10 -> param = OperationCardV2.Param.BizReserveGameParam(_fieldValue as bilibili.app.view.v1.BizReserveGameParam)
        }
    }

    return OperationCardV2(id, from, to, status,
        bizType, content, param, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationCardV2Content")
public fun OperationCardV2Content?.orDefault(): bilibili.app.view.v1.OperationCardV2Content = this ?: OperationCardV2Content.defaultInstance

private fun OperationCardV2Content.protoMergeImpl(plus: pbandk.Message?): OperationCardV2Content = (plus as? OperationCardV2Content)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OperationCardV2Content.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OperationCardV2Content {
    var title = ""
    var subtitle = ""
    var icon = ""
    var buttonTitle = ""
    var buttonSelectedTitle = ""
    var showSelected = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> buttonTitle = _fieldValue as String
            5 -> buttonSelectedTitle = _fieldValue as String
            6 -> showSelected = _fieldValue as Boolean
        }
    }

    return OperationCardV2Content(title, subtitle, icon, buttonTitle,
        buttonSelectedTitle, showSelected, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOperationRelate")
public fun OperationRelate?.orDefault(): bilibili.app.view.v1.OperationRelate = this ?: OperationRelate.defaultInstance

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
    var relateItem: pbandk.ListWithSize.Builder<bilibili.app.view.v1.RelateItem>? = null
    var aiRelateItem: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Relate>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> relateItem = (relateItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.RelateItem> }
            3 -> aiRelateItem = (aiRelateItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Relate> }
        }
    }

    return OperationRelate(title, pbandk.ListWithSize.Builder.fixed(relateItem), pbandk.ListWithSize.Builder.fixed(aiRelateItem), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOrder")
public fun Order?.orDefault(): bilibili.app.view.v1.Order = this ?: Order.defaultInstance

private fun Order.protoMergeImpl(plus: pbandk.Message?): Order = (plus as? Order)?.let {
    it.copy(
        orderParam = when {
            orderParam is Order.OrderParam.Reserve && plus.orderParam is Order.OrderParam.Reserve ->
                Order.OrderParam.Reserve(orderParam.value + plus.orderParam.value)
            orderParam is Order.OrderParam.FavSeason && plus.orderParam is Order.OrderParam.FavSeason ->
                Order.OrderParam.FavSeason(orderParam.value + plus.orderParam.value)
            else ->
                plus.orderParam ?: orderParam
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Order.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Order {
    var status = false
    var title = ""
    var buttonTitle = ""
    var buttonSelectedTitle = ""
    var seasonStatView = 0L
    var seasonStatDanmaku = 0L
    var orderType: bilibili.app.view.v1.BizType = bilibili.app.view.v1.BizType.fromValue(0)
    var intro = ""
    var orderParam: Order.OrderParam<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Boolean
            2 -> title = _fieldValue as String
            3 -> buttonTitle = _fieldValue as String
            4 -> buttonSelectedTitle = _fieldValue as String
            5 -> seasonStatView = _fieldValue as Long
            6 -> seasonStatDanmaku = _fieldValue as Long
            7 -> orderType = _fieldValue as bilibili.app.view.v1.BizType
            8 -> orderParam = Order.OrderParam.Reserve(_fieldValue as bilibili.app.view.v1.BizReserveActivityParam)
            9 -> orderParam = Order.OrderParam.FavSeason(_fieldValue as bilibili.app.view.v1.BizFavSeasonParam)
            10 -> intro = _fieldValue as String
        }
    }

    return Order(status, title, buttonTitle, buttonSelectedTitle,
        seasonStatView, seasonStatDanmaku, orderType, intro,
        orderParam, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPackInfo")
public fun PackInfo?.orDefault(): bilibili.app.view.v1.PackInfo = this ?: PackInfo.defaultInstance

private fun PackInfo.protoMergeImpl(plus: pbandk.Message?): PackInfo = (plus as? PackInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PackInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PackInfo {
    var title = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return PackInfo(title, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayAv")
public fun PlayAv?.orDefault(): bilibili.app.view.v1.PlayAv = this ?: PlayAv.defaultInstance

private fun PlayAv.protoMergeImpl(plus: pbandk.Message?): PlayAv = (plus as? PlayAv)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayAv.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayAv {
    var aid = 0L
    var cid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
        }
    }

    return PlayAv(aid, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerIcon")
public fun PlayerIcon?.orDefault(): bilibili.app.view.v1.PlayerIcon = this ?: PlayerIcon.defaultInstance

private fun PlayerIcon.protoMergeImpl(plus: pbandk.Message?): PlayerIcon = (plus as? PlayerIcon)?.let {
    it.copy(
        dragData = dragData?.plus(plus.dragData) ?: plus.dragData,
        nodragData = nodragData?.plus(plus.nodragData) ?: plus.nodragData,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerIcon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerIcon {
    var url1 = ""
    var hash1 = ""
    var url2 = ""
    var hash2 = ""
    var dragLeftPng = ""
    var middlePng = ""
    var dragRightPng = ""
    var dragData: bilibili.app.view.v1.IconData? = null
    var nodragData: bilibili.app.view.v1.IconData? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url1 = _fieldValue as String
            2 -> hash1 = _fieldValue as String
            3 -> url2 = _fieldValue as String
            4 -> hash2 = _fieldValue as String
            5 -> dragLeftPng = _fieldValue as String
            6 -> middlePng = _fieldValue as String
            7 -> dragRightPng = _fieldValue as String
            8 -> dragData = _fieldValue as bilibili.app.view.v1.IconData
            9 -> nodragData = _fieldValue as bilibili.app.view.v1.IconData
        }
    }

    return PlayerIcon(url1, hash1, url2, hash2,
        dragLeftPng, middlePng, dragRightPng, dragData,
        nodragData, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerRelatesReply")
public fun PlayerRelatesReply?.orDefault(): bilibili.app.view.v1.PlayerRelatesReply = this ?: PlayerRelatesReply.defaultInstance

private fun PlayerRelatesReply.protoMergeImpl(plus: pbandk.Message?): PlayerRelatesReply = (plus as? PlayerRelatesReply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerRelatesReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerRelatesReply {
    var list: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Relate>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Relate> }
        }
    }

    return PlayerRelatesReply(pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerRelatesReq")
public fun PlayerRelatesReq?.orDefault(): bilibili.app.view.v1.PlayerRelatesReq = this ?: PlayerRelatesReq.defaultInstance

private fun PlayerRelatesReq.protoMergeImpl(plus: pbandk.Message?): PlayerRelatesReq = (plus as? PlayerRelatesReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerRelatesReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerRelatesReq {
    var aid = 0L
    var bvid = ""
    var from = ""
    var spmid = ""
    var fromSpmid = ""
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var sessionId = ""
    var fromTrackId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> from = _fieldValue as String
            4 -> spmid = _fieldValue as String
            5 -> fromSpmid = _fieldValue as String
            6 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            7 -> sessionId = _fieldValue as String
            8 -> fromTrackId = _fieldValue as String
        }
    }

    return PlayerRelatesReq(aid, bvid, from, spmid,
        fromSpmid, playerArgs, sessionId, fromTrackId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPointMaterial")
public fun PointMaterial?.orDefault(): bilibili.app.view.v1.PointMaterial = this ?: PointMaterial.defaultInstance

private fun PointMaterial.protoMergeImpl(plus: pbandk.Message?): PointMaterial = (plus as? PointMaterial)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PointMaterial.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PointMaterial {
    var url = ""
    var materialSource = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> materialSource = _fieldValue as Int
        }
    }

    return PointMaterial(url, materialSource, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPowerIconStyle")
public fun PowerIconStyle?.orDefault(): bilibili.app.view.v1.PowerIconStyle = this ?: PowerIconStyle.defaultInstance

private fun PowerIconStyle.protoMergeImpl(plus: pbandk.Message?): PowerIconStyle = (plus as? PowerIconStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PowerIconStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PowerIconStyle {
    var iconUrl = ""
    var iconNightUrl = ""
    var iconWidth = 0L
    var iconHeight = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconUrl = _fieldValue as String
            2 -> iconNightUrl = _fieldValue as String
            3 -> iconWidth = _fieldValue as Long
            4 -> iconHeight = _fieldValue as Long
        }
    }

    return PowerIconStyle(iconUrl, iconNightUrl, iconWidth, iconHeight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiere")
public fun Premiere?.orDefault(): bilibili.app.view.v1.Premiere = this ?: Premiere.defaultInstance

private fun Premiere.protoMergeImpl(plus: pbandk.Message?): Premiere = (plus as? Premiere)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Premiere.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Premiere {
    var premiereState: bilibili.app.view.v1.PremiereState = bilibili.app.view.v1.PremiereState.fromValue(0)
    var startTime = 0L
    var serviceTime = 0L
    var roomId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> premiereState = _fieldValue as bilibili.app.view.v1.PremiereState
            2 -> startTime = _fieldValue as Long
            3 -> serviceTime = _fieldValue as Long
            4 -> roomId = _fieldValue as Long
        }
    }

    return Premiere(premiereState, startTime, serviceTime, roomId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereArchiveReply")
public fun PremiereArchiveReply?.orDefault(): bilibili.app.view.v1.PremiereArchiveReply = this ?: PremiereArchiveReply.defaultInstance

private fun PremiereArchiveReply.protoMergeImpl(plus: pbandk.Message?): PremiereArchiveReply = (plus as? PremiereArchiveReply)?.let {
    it.copy(
        premiere = premiere?.plus(plus.premiere) ?: plus.premiere,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereArchiveReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereArchiveReply {
    var premiere: bilibili.app.view.v1.Premiere? = null
    var riskStatus = false
    var riskReason = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> premiere = _fieldValue as bilibili.app.view.v1.Premiere
            2 -> riskStatus = _fieldValue as Boolean
            3 -> riskReason = _fieldValue as String
        }
    }

    return PremiereArchiveReply(premiere, riskStatus, riskReason, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereArchiveReq")
public fun PremiereArchiveReq?.orDefault(): bilibili.app.view.v1.PremiereArchiveReq = this ?: PremiereArchiveReq.defaultInstance

private fun PremiereArchiveReq.protoMergeImpl(plus: pbandk.Message?): PremiereArchiveReq = (plus as? PremiereArchiveReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereArchiveReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereArchiveReq {
    var aid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
        }
    }

    return PremiereArchiveReq(aid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereReserve")
public fun PremiereReserve?.orDefault(): bilibili.app.view.v1.PremiereReserve = this ?: PremiereReserve.defaultInstance

private fun PremiereReserve.protoMergeImpl(plus: pbandk.Message?): PremiereReserve = (plus as? PremiereReserve)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereReserve.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereReserve {
    var reserveId = 0L
    var count = 0L
    var isFollow = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> reserveId = _fieldValue as Long
            2 -> count = _fieldValue as Long
            3 -> isFollow = _fieldValue as Boolean
        }
    }

    return PremiereReserve(reserveId, count, isFollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereResource")
public fun PremiereResource?.orDefault(): bilibili.app.view.v1.PremiereResource = this ?: PremiereResource.defaultInstance

private fun PremiereResource.protoMergeImpl(plus: pbandk.Message?): PremiereResource = (plus as? PremiereResource)?.let {
    it.copy(
        premiere = premiere?.plus(plus.premiere) ?: plus.premiere,
        reserve = reserve?.plus(plus.reserve) ?: plus.reserve,
        text = text?.plus(plus.text) ?: plus.text,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereResource {
    var premiere: bilibili.app.view.v1.Premiere? = null
    var reserve: bilibili.app.view.v1.PremiereReserve? = null
    var text: bilibili.app.view.v1.PremiereText? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> premiere = _fieldValue as bilibili.app.view.v1.Premiere
            2 -> reserve = _fieldValue as bilibili.app.view.v1.PremiereReserve
            3 -> text = _fieldValue as bilibili.app.view.v1.PremiereText
        }
    }

    return PremiereResource(premiere, reserve, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereText")
public fun PremiereText?.orDefault(): bilibili.app.view.v1.PremiereText = this ?: PremiereText.defaultInstance

private fun PremiereText.protoMergeImpl(plus: pbandk.Message?): PremiereText = (plus as? PremiereText)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereText.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereText {
    var title = ""
    var subtitle = ""
    var onlineText = ""
    var onlineIcon = ""
    var onlineIconDark = ""
    var introTitle = ""
    var introIcon = ""
    var guidancePulldown = ""
    var guidanceEntry = ""
    var introIconNight = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> onlineText = _fieldValue as String
            4 -> onlineIcon = _fieldValue as String
            5 -> onlineIconDark = _fieldValue as String
            6 -> introTitle = _fieldValue as String
            7 -> introIcon = _fieldValue as String
            8 -> guidancePulldown = _fieldValue as String
            9 -> guidanceEntry = _fieldValue as String
            10 -> introIconNight = _fieldValue as String
        }
    }

    return PremiereText(title, subtitle, onlineText, onlineIcon,
        onlineIconDark, introTitle, introIcon, guidancePulldown,
        guidanceEntry, introIconNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPullClientAction")
public fun PullClientAction?.orDefault(): bilibili.app.view.v1.PullClientAction = this ?: PullClientAction.defaultInstance

private fun PullClientAction.protoMergeImpl(plus: pbandk.Message?): PullClientAction = (plus as? PullClientAction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PullClientAction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PullClientAction {
    var type = ""
    var pullAction = false
    var params = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as String
            2 -> pullAction = _fieldValue as Boolean
            3 -> params = _fieldValue as String
        }
    }

    return PullClientAction(type, pullAction, params, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRank")
public fun Rank?.orDefault(): bilibili.app.view.v1.Rank = this ?: Rank.defaultInstance

private fun Rank.protoMergeImpl(plus: pbandk.Message?): Rank = (plus as? Rank)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Rank.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Rank {
    var icon = ""
    var iconNight = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> iconNight = _fieldValue as String
            3 -> text = _fieldValue as String
        }
    }

    return Rank(icon, iconNight, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRankInfo")
public fun RankInfo?.orDefault(): bilibili.app.view.v1.RankInfo = this ?: RankInfo.defaultInstance

private fun RankInfo.protoMergeImpl(plus: pbandk.Message?): RankInfo = (plus as? RankInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RankInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RankInfo {
    var iconUrlNight = ""
    var iconUrlDay = ""
    var bkgNightColor = ""
    var bkgDayColor = ""
    var fontNightColor = ""
    var fontDayColor = ""
    var rankContent = ""
    var rankLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconUrlNight = _fieldValue as String
            2 -> iconUrlDay = _fieldValue as String
            3 -> bkgNightColor = _fieldValue as String
            4 -> bkgDayColor = _fieldValue as String
            5 -> fontNightColor = _fieldValue as String
            6 -> fontDayColor = _fieldValue as String
            7 -> rankContent = _fieldValue as String
            8 -> rankLink = _fieldValue as String
        }
    }

    return RankInfo(iconUrlNight, iconUrlDay, bkgNightColor, bkgDayColor,
        fontNightColor, fontDayColor, rankContent, rankLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReasonStyle")
public fun ReasonStyle?.orDefault(): bilibili.app.view.v1.ReasonStyle = this ?: ReasonStyle.defaultInstance

private fun ReasonStyle.protoMergeImpl(plus: pbandk.Message?): ReasonStyle = (plus as? ReasonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReasonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReasonStyle {
    var text = ""
    var textColor = ""
    var bgColor = ""
    var borderColor = ""
    var textColorNight = ""
    var bgColorNight = ""
    var borderColorNight = ""
    var bgStyle = 0
    var selected = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> bgColor = _fieldValue as String
            4 -> borderColor = _fieldValue as String
            5 -> textColorNight = _fieldValue as String
            6 -> bgColorNight = _fieldValue as String
            7 -> borderColorNight = _fieldValue as String
            8 -> bgStyle = _fieldValue as Int
            9 -> selected = _fieldValue as Int
        }
    }

    return ReasonStyle(text, textColor, bgColor, borderColor,
        textColorNight, bgColorNight, borderColorNight, bgStyle,
        selected, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRecDislike")
public fun RecDislike?.orDefault(): bilibili.app.view.v1.RecDislike = this ?: RecDislike.defaultInstance

private fun RecDislike.protoMergeImpl(plus: pbandk.Message?): RecDislike = (plus as? RecDislike)?.let {
    it.copy(
        dislikeReason = dislikeReason + plus.dislikeReason,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RecDislike.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RecDislike {
    var title = ""
    var subTitle = ""
    var closedSubTitle = ""
    var pasteText = ""
    var closedPasteText = ""
    var dislikeReason: pbandk.ListWithSize.Builder<bilibili.app.view.v1.DislikeReasons>? = null
    var toast = ""
    var closedToast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subTitle = _fieldValue as String
            3 -> closedSubTitle = _fieldValue as String
            4 -> pasteText = _fieldValue as String
            5 -> closedPasteText = _fieldValue as String
            6 -> dislikeReason = (dislikeReason ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.DislikeReasons> }
            7 -> toast = _fieldValue as String
            8 -> closedToast = _fieldValue as String
        }
    }

    return RecDislike(title, subTitle, closedSubTitle, pasteText,
        closedPasteText, pbandk.ListWithSize.Builder.fixed(dislikeReason), toast, closedToast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRecThreePoint")
public fun RecThreePoint?.orDefault(): bilibili.app.view.v1.RecThreePoint = this ?: RecThreePoint.defaultInstance

private fun RecThreePoint.protoMergeImpl(plus: pbandk.Message?): RecThreePoint = (plus as? RecThreePoint)?.let {
    it.copy(
        dislike = dislike?.plus(plus.dislike) ?: plus.dislike,
        feedback = feedback?.plus(plus.feedback) ?: plus.feedback,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RecThreePoint.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RecThreePoint {
    var dislike: bilibili.app.view.v1.RecDislike? = null
    var feedback: bilibili.app.view.v1.RecDislike? = null
    var watchLater = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dislike = _fieldValue as bilibili.app.view.v1.RecDislike
            2 -> feedback = _fieldValue as bilibili.app.view.v1.RecDislike
            3 -> watchLater = _fieldValue as Boolean
        }
    }

    return RecThreePoint(dislike, feedback, watchLater, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRefreshPage")
public fun RefreshPage?.orDefault(): bilibili.app.view.v1.RefreshPage = this ?: RefreshPage.defaultInstance

private fun RefreshPage.protoMergeImpl(plus: pbandk.Message?): RefreshPage = (plus as? RefreshPage)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RefreshPage.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RefreshPage {
    var refreshable = 0
    var refreshIcon = 0
    var refreshText = ""
    var refreshShow = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> refreshable = _fieldValue as Int
            2 -> refreshIcon = _fieldValue as Int
            3 -> refreshText = _fieldValue as String
            4 -> refreshShow = _fieldValue as Float
        }
    }

    return RefreshPage(refreshable, refreshIcon, refreshText, refreshShow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelate")
public fun Relate?.orDefault(): bilibili.app.view.v1.Relate = this ?: Relate.defaultInstance

private fun Relate.protoMergeImpl(plus: pbandk.Message?): Relate = (plus as? Relate)?.let {
    it.copy(
        author = author?.plus(plus.author) ?: plus.author,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        packInfo = packInfo?.plus(plus.packInfo) ?: plus.packInfo,
        notice = notice?.plus(plus.notice) ?: plus.notice,
        button = button?.plus(plus.button) ?: plus.button,
        rcmdReasonStyle = rcmdReasonStyle?.plus(plus.rcmdReasonStyle) ?: plus.rcmdReasonStyle,
        cm = cm?.plus(plus.cm) ?: plus.cm,
        recThreePoint = recThreePoint?.plus(plus.recThreePoint) ?: plus.recThreePoint,
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        badgeStyle = badgeStyle?.plus(plus.badgeStyle) ?: plus.badgeStyle,
        powerIconStyle = powerIconStyle?.plus(plus.powerIconStyle) ?: plus.powerIconStyle,
        rankInfoGame = rankInfoGame?.plus(plus.rankInfoGame) ?: plus.rankInfoGame,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relate.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relate {
    var aid = 0L
    var pic = ""
    var title = ""
    var author: bilibili.app.archive.v1.Author? = null
    var stat: bilibili.app.archive.v1.Stat? = null
    var duration = 0L
    var goto = ""
    var param = ""
    var uri = ""
    var jumpUrl = ""
    var rating = 0.0
    var reserve = ""
    var from = ""
    var desc = ""
    var rcmdReason = ""
    var badge = ""
    var cid = 0L
    var seasonType = 0
    var ratingCount = 0
    var tagName = ""
    var packInfo: bilibili.app.view.v1.PackInfo? = null
    var notice: bilibili.app.view.v1.Notice? = null
    var button: bilibili.app.view.v1.Button? = null
    var trackid = ""
    var newCard = 0
    var rcmdReasonStyle: bilibili.app.view.v1.ReasonStyle? = null
    var coverGif = ""
    var cm: bilibili.app.view.v1.CM? = null
    var reserveStatus = 0L
    var rcmdReasonExtra = ""
    var recThreePoint: bilibili.app.view.v1.RecThreePoint? = null
    var uniqueId = ""
    var materialId = 0L
    var fromSourceType = 0L
    var fromSourceId = ""
    var dimension: bilibili.app.archive.v1.Dimension? = null
    var cover = ""
    var badgeStyle: bilibili.app.view.v1.ReasonStyle? = null
    var powerIconStyle: bilibili.app.view.v1.PowerIconStyle? = null
    var reserveStatusText = ""
    var dislikeReportData = ""
    var rankInfoGame: bilibili.app.view.v1.RankInfo? = null
    var firstFrame = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> pic = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> author = _fieldValue as bilibili.app.archive.v1.Author
            5 -> stat = _fieldValue as bilibili.app.archive.v1.Stat
            6 -> duration = _fieldValue as Long
            7 -> goto = _fieldValue as String
            8 -> param = _fieldValue as String
            9 -> uri = _fieldValue as String
            10 -> jumpUrl = _fieldValue as String
            11 -> rating = _fieldValue as Double
            12 -> reserve = _fieldValue as String
            13 -> from = _fieldValue as String
            14 -> desc = _fieldValue as String
            15 -> rcmdReason = _fieldValue as String
            16 -> badge = _fieldValue as String
            17 -> cid = _fieldValue as Long
            18 -> seasonType = _fieldValue as Int
            19 -> ratingCount = _fieldValue as Int
            20 -> tagName = _fieldValue as String
            21 -> packInfo = _fieldValue as bilibili.app.view.v1.PackInfo
            22 -> notice = _fieldValue as bilibili.app.view.v1.Notice
            23 -> button = _fieldValue as bilibili.app.view.v1.Button
            24 -> trackid = _fieldValue as String
            25 -> newCard = _fieldValue as Int
            26 -> rcmdReasonStyle = _fieldValue as bilibili.app.view.v1.ReasonStyle
            27 -> coverGif = _fieldValue as String
            28 -> cm = _fieldValue as bilibili.app.view.v1.CM
            29 -> reserveStatus = _fieldValue as Long
            30 -> rcmdReasonExtra = _fieldValue as String
            31 -> recThreePoint = _fieldValue as bilibili.app.view.v1.RecThreePoint
            32 -> uniqueId = _fieldValue as String
            33 -> materialId = _fieldValue as Long
            34 -> fromSourceType = _fieldValue as Long
            35 -> fromSourceId = _fieldValue as String
            36 -> dimension = _fieldValue as bilibili.app.archive.v1.Dimension
            37 -> cover = _fieldValue as String
            38 -> badgeStyle = _fieldValue as bilibili.app.view.v1.ReasonStyle
            39 -> powerIconStyle = _fieldValue as bilibili.app.view.v1.PowerIconStyle
            40 -> reserveStatusText = _fieldValue as String
            41 -> dislikeReportData = _fieldValue as String
            42 -> rankInfoGame = _fieldValue as bilibili.app.view.v1.RankInfo
            43 -> firstFrame = _fieldValue as String
        }
    }

    return Relate(aid, pic, title, author,
        stat, duration, goto, param,
        uri, jumpUrl, rating, reserve,
        from, desc, rcmdReason, badge,
        cid, seasonType, ratingCount, tagName,
        packInfo, notice, button, trackid,
        newCard, rcmdReasonStyle, coverGif, cm,
        reserveStatus, rcmdReasonExtra, recThreePoint, uniqueId,
        materialId, fromSourceType, fromSourceId, dimension,
        cover, badgeStyle, powerIconStyle, reserveStatusText,
        dislikeReportData, rankInfoGame, firstFrame, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelateItem")
public fun RelateItem?.orDefault(): bilibili.app.view.v1.RelateItem = this ?: RelateItem.defaultInstance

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
@pbandk.JsName("orDefaultForRelatesFeedReply")
public fun RelatesFeedReply?.orDefault(): bilibili.app.view.v1.RelatesFeedReply = this ?: RelatesFeedReply.defaultInstance

private fun RelatesFeedReply.protoMergeImpl(plus: pbandk.Message?): RelatesFeedReply = (plus as? RelatesFeedReply)?.let {
    it.copy(
        list = list + plus.list,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RelatesFeedReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RelatesFeedReply {
    var list: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Relate>? = null
    var hasNext = false
    var pagination: bilibili.pagination.PaginationReply? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Relate> }
            2 -> hasNext = _fieldValue as Boolean
            3 -> pagination = _fieldValue as bilibili.pagination.PaginationReply
        }
    }

    return RelatesFeedReply(pbandk.ListWithSize.Builder.fixed(list), hasNext, pagination, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelatesFeedReq")
public fun RelatesFeedReq?.orDefault(): bilibili.app.view.v1.RelatesFeedReq = this ?: RelatesFeedReq.defaultInstance

private fun RelatesFeedReq.protoMergeImpl(plus: pbandk.Message?): RelatesFeedReq = (plus as? RelatesFeedReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RelatesFeedReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RelatesFeedReq {
    var aid = 0L
    var bvid = ""
    var from = ""
    var spmid = ""
    var fromSpmid = ""
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var relatesPage = 0L
    var sessionId = ""
    var autoplay = 0
    var fromTrackId = ""
    var bizExtra = ""
    var deviceType = 0L
    var adExtra = ""
    var pagination: bilibili.pagination.Pagination? = null
    var refreshNum = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> from = _fieldValue as String
            4 -> spmid = _fieldValue as String
            5 -> fromSpmid = _fieldValue as String
            6 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            7 -> relatesPage = _fieldValue as Long
            8 -> sessionId = _fieldValue as String
            9 -> autoplay = _fieldValue as Int
            10 -> fromTrackId = _fieldValue as String
            11 -> bizExtra = _fieldValue as String
            12 -> deviceType = _fieldValue as Long
            13 -> adExtra = _fieldValue as String
            14 -> pagination = _fieldValue as bilibili.pagination.Pagination
            15 -> refreshNum = _fieldValue as Int
        }
    }

    return RelatesFeedReq(aid, bvid, from, spmid,
        fromSpmid, playerArgs, relatesPage, sessionId,
        autoplay, fromTrackId, bizExtra, deviceType,
        adExtra, pagination, refreshNum, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelateTab")
public fun RelateTab?.orDefault(): bilibili.app.view.v1.RelateTab = this ?: RelateTab.defaultInstance

private fun RelateTab.protoMergeImpl(plus: pbandk.Message?): RelateTab = (plus as? RelateTab)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RelateTab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RelateTab {
    var id = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as String
            2 -> title = _fieldValue as String
        }
    }

    return RelateTab(id, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReplyStyle")
public fun ReplyStyle?.orDefault(): bilibili.app.view.v1.ReplyStyle = this ?: ReplyStyle.defaultInstance

private fun ReplyStyle.protoMergeImpl(plus: pbandk.Message?): ReplyStyle = (plus as? ReplyStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReplyStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReplyStyle {
    var badgeUrl = ""
    var badgeText = ""
    var badgeType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> badgeUrl = _fieldValue as String
            2 -> badgeText = _fieldValue as String
            3 -> badgeType = _fieldValue as Long
        }
    }

    return ReplyStyle(badgeUrl, badgeText, badgeType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqUser")
public fun ReqUser?.orDefault(): bilibili.app.view.v1.ReqUser = this ?: ReqUser.defaultInstance

private fun ReqUser.protoMergeImpl(plus: pbandk.Message?): ReqUser = (plus as? ReqUser)?.let {
    it.copy(
        elecPlusBtn = elecPlusBtn?.plus(plus.elecPlusBtn) ?: plus.elecPlusBtn,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqUser {
    var attention = 0
    var guestAttention = 0
    var favorite = 0
    var like = 0
    var dislike = 0
    var coin = 0
    var attentionLevel = 0
    var favSeason = 0
    var elecPlusBtn: bilibili.app.view.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> attention = _fieldValue as Int
            2 -> guestAttention = _fieldValue as Int
            3 -> favorite = _fieldValue as Int
            4 -> like = _fieldValue as Int
            5 -> dislike = _fieldValue as Int
            6 -> coin = _fieldValue as Int
            7 -> attentionLevel = _fieldValue as Int
            8 -> favSeason = _fieldValue as Int
            9 -> elecPlusBtn = _fieldValue as bilibili.app.view.v1.Button
        }
    }

    return ReqUser(attention, guestAttention, favorite, like,
        dislike, coin, attentionLevel, favSeason,
        elecPlusBtn, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveReply")
public fun ReserveReply?.orDefault(): bilibili.app.view.v1.ReserveReply = this ?: ReserveReply.defaultInstance

private fun ReserveReply.protoMergeImpl(plus: pbandk.Message?): ReserveReply = (plus as? ReserveReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveReply {
    var reserveId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> reserveId = _fieldValue as Long
        }
    }

    return ReserveReply(reserveId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveReq")
public fun ReserveReq?.orDefault(): bilibili.app.view.v1.ReserveReq = this ?: ReserveReq.defaultInstance

private fun ReserveReq.protoMergeImpl(plus: pbandk.Message?): ReserveReq = (plus as? ReserveReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveReq {
    var reserveId = 0L
    var reserveAction = 0L
    var upId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> reserveId = _fieldValue as Long
            2 -> reserveAction = _fieldValue as Long
            3 -> upId = _fieldValue as Long
        }
    }

    return ReserveReq(reserveId, reserveAction, upId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRestriction")
public fun Restriction?.orDefault(): bilibili.app.view.v1.Restriction = this ?: Restriction.defaultInstance

private fun Restriction.protoMergeImpl(plus: pbandk.Message?): Restriction = (plus as? Restriction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Restriction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Restriction {
    var isTeenagers = false
    var isLessons = false
    var isReview = false
    var disableRcmd = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isTeenagers = _fieldValue as Boolean
            2 -> isLessons = _fieldValue as Boolean
            3 -> isReview = _fieldValue as Boolean
            4 -> disableRcmd = _fieldValue as Boolean
        }
    }

    return Restriction(isTeenagers, isLessons, isReview, disableRcmd, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeason")
public fun Season?.orDefault(): bilibili.app.view.v1.Season = this ?: Season.defaultInstance

private fun Season.protoMergeImpl(plus: pbandk.Message?): Season = (plus as? Season)?.let {
    it.copy(
        userSeason = userSeason?.plus(plus.userSeason) ?: plus.userSeason,
        player = player?.plus(plus.player) ?: plus.player,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Season.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Season {
    var allowDownload = ""
    var seasonId = 0L
    var isJump = 0
    var title = ""
    var cover = ""
    var isFinish = 0
    var newestEpId = 0L
    var newestEpIndex = ""
    var totalCount = 0L
    var weekday = 0
    var userSeason: bilibili.app.view.v1.UserSeason? = null
    var player: bilibili.app.view.v1.SeasonPlayer? = null
    var ogvPlayurl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> allowDownload = _fieldValue as String
            2 -> seasonId = _fieldValue as Long
            3 -> isJump = _fieldValue as Int
            4 -> title = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> isFinish = _fieldValue as Int
            7 -> newestEpId = _fieldValue as Long
            8 -> newestEpIndex = _fieldValue as String
            9 -> totalCount = _fieldValue as Long
            10 -> weekday = _fieldValue as Int
            11 -> userSeason = _fieldValue as bilibili.app.view.v1.UserSeason
            12 -> player = _fieldValue as bilibili.app.view.v1.SeasonPlayer
            13 -> ogvPlayurl = _fieldValue as String
        }
    }

    return Season(allowDownload, seasonId, isJump, title,
        cover, isFinish, newestEpId, newestEpIndex,
        totalCount, weekday, userSeason, player,
        ogvPlayurl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonActivityRecordReply")
public fun SeasonActivityRecordReply?.orDefault(): bilibili.app.view.v1.SeasonActivityRecordReply = this ?: SeasonActivityRecordReply.defaultInstance

private fun SeasonActivityRecordReply.protoMergeImpl(plus: pbandk.Message?): SeasonActivityRecordReply = (plus as? SeasonActivityRecordReply)?.let {
    it.copy(
        activity = activity?.plus(plus.activity) ?: plus.activity,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonActivityRecordReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonActivityRecordReply {
    var activity: bilibili.app.view.v1.UgcSeasonActivity? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> activity = _fieldValue as bilibili.app.view.v1.UgcSeasonActivity
        }
    }

    return SeasonActivityRecordReply(activity, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonActivityRecordReq")
public fun SeasonActivityRecordReq?.orDefault(): bilibili.app.view.v1.SeasonActivityRecordReq = this ?: SeasonActivityRecordReq.defaultInstance

private fun SeasonActivityRecordReq.protoMergeImpl(plus: pbandk.Message?): SeasonActivityRecordReq = (plus as? SeasonActivityRecordReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonActivityRecordReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonActivityRecordReq {
    var seasonId = 0L
    var activityId = 0L
    var action = 0
    var aid = 0L
    var cid = 0L
    var scene = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> activityId = _fieldValue as Long
            3 -> action = _fieldValue as Int
            4 -> aid = _fieldValue as Long
            5 -> cid = _fieldValue as Long
            6 -> scene = _fieldValue as Long
            7 -> spmid = _fieldValue as String
        }
    }

    return SeasonActivityRecordReq(seasonId, activityId, action, aid,
        cid, scene, spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonPlayer")
public fun SeasonPlayer?.orDefault(): bilibili.app.view.v1.SeasonPlayer = this ?: SeasonPlayer.defaultInstance

private fun SeasonPlayer.protoMergeImpl(plus: pbandk.Message?): SeasonPlayer = (plus as? SeasonPlayer)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonPlayer.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonPlayer {
    var aid = 0L
    var vid = ""
    var cid = 0L
    var from = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> vid = _fieldValue as String
            3 -> cid = _fieldValue as Long
            4 -> from = _fieldValue as String
        }
    }

    return SeasonPlayer(aid, vid, cid, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonReply")
public fun SeasonReply?.orDefault(): bilibili.app.view.v1.SeasonReply = this ?: SeasonReply.defaultInstance

private fun SeasonReply.protoMergeImpl(plus: pbandk.Message?): SeasonReply = (plus as? SeasonReply)?.let {
    it.copy(
        season = season?.plus(plus.season) ?: plus.season,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonReply {
    var season: bilibili.app.view.v1.UgcSeason? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> season = _fieldValue as bilibili.app.view.v1.UgcSeason
        }
    }

    return SeasonReply(season, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonReq")
public fun SeasonReq?.orDefault(): bilibili.app.view.v1.SeasonReq = this ?: SeasonReq.defaultInstance

private fun SeasonReq.protoMergeImpl(plus: pbandk.Message?): SeasonReq = (plus as? SeasonReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonReq {
    var seasonId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
        }
    }

    return SeasonReq(seasonId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonShow")
public fun SeasonShow?.orDefault(): bilibili.app.view.v1.SeasonShow = this ?: SeasonShow.defaultInstance

private fun SeasonShow.protoMergeImpl(plus: pbandk.Message?): SeasonShow = (plus as? SeasonShow)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonShow.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonShow {
    var buttonText = ""
    var joinText = ""
    var ruleText = ""
    var checkinText = ""
    var checkinPrompt = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> buttonText = _fieldValue as String
            2 -> joinText = _fieldValue as String
            3 -> ruleText = _fieldValue as String
            4 -> checkinText = _fieldValue as String
            5 -> checkinPrompt = _fieldValue as String
        }
    }

    return SeasonShow(buttonText, joinText, ruleText, checkinText,
        checkinPrompt, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonWidgetExposeReply")
public fun SeasonWidgetExposeReply?.orDefault(): bilibili.app.view.v1.SeasonWidgetExposeReply = this ?: SeasonWidgetExposeReply.defaultInstance

private fun SeasonWidgetExposeReply.protoMergeImpl(plus: pbandk.Message?): SeasonWidgetExposeReply = (plus as? SeasonWidgetExposeReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonWidgetExposeReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonWidgetExposeReply {
    var seasonId = 0L
    var activityId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> activityId = _fieldValue as Long
        }
    }

    return SeasonWidgetExposeReply(seasonId, activityId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSeasonWidgetExposeReq")
public fun SeasonWidgetExposeReq?.orDefault(): bilibili.app.view.v1.SeasonWidgetExposeReq = this ?: SeasonWidgetExposeReq.defaultInstance

private fun SeasonWidgetExposeReq.protoMergeImpl(plus: pbandk.Message?): SeasonWidgetExposeReq = (plus as? SeasonWidgetExposeReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SeasonWidgetExposeReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SeasonWidgetExposeReq {
    var mid = 0L
    var type = 0
    var seasonId = 0L
    var activityId = 0L
    var aid = 0L
    var cid = 0L
    var scene = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> type = _fieldValue as Int
            3 -> seasonId = _fieldValue as Long
            4 -> activityId = _fieldValue as Long
            5 -> aid = _fieldValue as Long
            6 -> cid = _fieldValue as Long
            7 -> scene = _fieldValue as Long
        }
    }

    return SeasonWidgetExposeReq(mid, type, seasonId, activityId,
        aid, cid, scene, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSection")
public fun Section?.orDefault(): bilibili.app.view.v1.Section = this ?: Section.defaultInstance

private fun Section.protoMergeImpl(plus: pbandk.Message?): Section = (plus as? Section)?.let {
    it.copy(
        episodes = episodes + plus.episodes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Section.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Section {
    var id = 0L
    var title = ""
    var type = 0L
    var episodes: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Episode>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> type = _fieldValue as Long
            4 -> episodes = (episodes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Episode> }
        }
    }

    return Section(id, title, type, pbandk.ListWithSize.Builder.fixed(episodes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShortFormVideoDownloadReply")
public fun ShortFormVideoDownloadReply?.orDefault(): bilibili.app.view.v1.ShortFormVideoDownloadReply = this ?: ShortFormVideoDownloadReply.defaultInstance

private fun ShortFormVideoDownloadReply.protoMergeImpl(plus: pbandk.Message?): ShortFormVideoDownloadReply = (plus as? ShortFormVideoDownloadReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShortFormVideoDownloadReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShortFormVideoDownloadReply {
    var hasDownloadUrl = false
    var downloadUrl = ""
    var md5 = ""
    var size = 0L
    var backupDownloadUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasDownloadUrl = _fieldValue as Boolean
            2 -> downloadUrl = _fieldValue as String
            3 -> md5 = _fieldValue as String
            4 -> size = _fieldValue as Long
            5 -> backupDownloadUrl = _fieldValue as String
        }
    }

    return ShortFormVideoDownloadReply(hasDownloadUrl, downloadUrl, md5, size,
        backupDownloadUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShortFormVideoDownloadReq")
public fun ShortFormVideoDownloadReq?.orDefault(): bilibili.app.view.v1.ShortFormVideoDownloadReq = this ?: ShortFormVideoDownloadReq.defaultInstance

private fun ShortFormVideoDownloadReq.protoMergeImpl(plus: pbandk.Message?): ShortFormVideoDownloadReq = (plus as? ShortFormVideoDownloadReq)?.let {
    it.copy(
        restriction = restriction?.plus(plus.restriction) ?: plus.restriction,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShortFormVideoDownloadReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShortFormVideoDownloadReq {
    var aid = 0L
    var cid = 0L
    var mid = 0L
    var buvid = ""
    var mobiApp = ""
    var build = 0L
    var device = ""
    var platform = ""
    var spmid = ""
    var restriction: bilibili.app.view.v1.Restriction? = null
    var tfIsp = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> mid = _fieldValue as Long
            4 -> buvid = _fieldValue as String
            5 -> mobiApp = _fieldValue as String
            6 -> build = _fieldValue as Long
            7 -> device = _fieldValue as String
            8 -> platform = _fieldValue as String
            9 -> spmid = _fieldValue as String
            10 -> restriction = _fieldValue as bilibili.app.view.v1.Restriction
            11 -> tfIsp = _fieldValue as String
        }
    }

    return ShortFormVideoDownloadReq(aid, cid, mid, buvid,
        mobiApp, build, device, platform,
        spmid, restriction, tfIsp, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSpecialCell")
public fun SpecialCell?.orDefault(): bilibili.app.view.v1.SpecialCell = this ?: SpecialCell.defaultInstance

private fun SpecialCell.protoMergeImpl(plus: pbandk.Message?): SpecialCell = (plus as? SpecialCell)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SpecialCell.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SpecialCell {
    var icon = ""
    var iconNight = ""
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var jumpUrl = ""
    var cellType = ""
    var cellBgcolor = ""
    var cellBgcolorNight = ""
    var param = ""
    var pageTitle = ""
    var jumpType = ""
    var endIcon = ""
    var endIconNight = ""
    var notesCount = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> iconNight = _fieldValue as String
            3 -> text = _fieldValue as String
            4 -> textColor = _fieldValue as String
            5 -> textColorNight = _fieldValue as String
            6 -> jumpUrl = _fieldValue as String
            7 -> cellType = _fieldValue as String
            8 -> cellBgcolor = _fieldValue as String
            9 -> cellBgcolorNight = _fieldValue as String
            10 -> param = _fieldValue as String
            11 -> pageTitle = _fieldValue as String
            12 -> jumpType = _fieldValue as String
            13 -> endIcon = _fieldValue as String
            14 -> endIconNight = _fieldValue as String
            15 -> notesCount = _fieldValue as Long
        }
    }

    return SpecialCell(icon, iconNight, text, textColor,
        textColorNight, jumpUrl, cellType, cellBgcolor,
        cellBgcolorNight, param, pageTitle, jumpType,
        endIcon, endIconNight, notesCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStaff")
public fun Staff?.orDefault(): bilibili.app.view.v1.Staff = this ?: Staff.defaultInstance

private fun Staff.protoMergeImpl(plus: pbandk.Message?): Staff = (plus as? Staff)?.let {
    it.copy(
        officialVerify = officialVerify?.plus(plus.officialVerify) ?: plus.officialVerify,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Staff.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Staff {
    var mid = 0L
    var title = ""
    var face = ""
    var name = ""
    var officialVerify: bilibili.app.view.v1.OfficialVerify? = null
    var vip: bilibili.app.view.v1.Vip? = null
    var attention = 0
    var labelStyle = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> name = _fieldValue as String
            5 -> officialVerify = _fieldValue as bilibili.app.view.v1.OfficialVerify
            6 -> vip = _fieldValue as bilibili.app.view.v1.Vip
            7 -> attention = _fieldValue as Int
            8 -> labelStyle = _fieldValue as Int
        }
    }

    return Staff(mid, title, face, name,
        officialVerify, vip, attention, labelStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStandardCard")
public fun StandardCard?.orDefault(): bilibili.app.view.v1.StandardCard = this ?: StandardCard.defaultInstance

private fun StandardCard.protoMergeImpl(plus: pbandk.Message?): StandardCard = (plus as? StandardCard)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StandardCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StandardCard {
    var title = ""
    var buttonTitle = ""
    var buttonSelectedTitle = ""
    var showSelected = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> buttonTitle = _fieldValue as String
            3 -> buttonSelectedTitle = _fieldValue as String
            4 -> showSelected = _fieldValue as Boolean
        }
    }

    return StandardCard(title, buttonTitle, buttonSelectedTitle, showSelected, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubTFPanel")
public fun SubTFPanel?.orDefault(): bilibili.app.view.v1.SubTFPanel = this ?: SubTFPanel.defaultInstance

private fun SubTFPanel.protoMergeImpl(plus: pbandk.Message?): SubTFPanel = (plus as? SubTFPanel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubTFPanel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubTFPanel {
    var rightBtnImg = ""
    var rightBtnText = ""
    var rightBtnTextColor = ""
    var rightBtnLink = ""
    var mainLabel = ""
    var operator = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rightBtnImg = _fieldValue as String
            2 -> rightBtnText = _fieldValue as String
            3 -> rightBtnTextColor = _fieldValue as String
            4 -> rightBtnLink = _fieldValue as String
            5 -> mainLabel = _fieldValue as String
            6 -> operator = _fieldValue as String
        }
    }

    return SubTFPanel(rightBtnImg, rightBtnText, rightBtnTextColor, rightBtnLink,
        mainLabel, operator, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTab")
public fun Tab?.orDefault(): bilibili.app.view.v1.Tab = this ?: Tab.defaultInstance

private fun Tab.protoMergeImpl(plus: pbandk.Message?): Tab = (plus as? Tab)?.let {
    it.copy(
        adTabInfo = adTabInfo?.plus(plus.adTabInfo) ?: plus.adTabInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Tab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Tab {
    var background = ""
    var otype: bilibili.app.view.v1.TabOtype = bilibili.app.view.v1.TabOtype.fromValue(0)
    var oid = 0L
    var uri = ""
    var style: bilibili.app.view.v1.TabStyle = bilibili.app.view.v1.TabStyle.fromValue(0)
    var text = ""
    var textColor = ""
    var textColorSelected = ""
    var pic = ""
    var id = 0L
    var adTabInfo: com.google.protobuf.Any? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> background = _fieldValue as String
            2 -> otype = _fieldValue as bilibili.app.view.v1.TabOtype
            3 -> oid = _fieldValue as Long
            4 -> uri = _fieldValue as String
            5 -> style = _fieldValue as bilibili.app.view.v1.TabStyle
            6 -> text = _fieldValue as String
            7 -> textColor = _fieldValue as String
            8 -> textColorSelected = _fieldValue as String
            9 -> pic = _fieldValue as String
            10 -> id = _fieldValue as Long
            11 -> adTabInfo = _fieldValue as com.google.protobuf.Any
        }
    }

    return Tab(background, otype, oid, uri,
        style, text, textColor, textColorSelected,
        pic, id, adTabInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTag")
public fun Tag?.orDefault(): bilibili.app.view.v1.Tag = this ?: Tag.defaultInstance

private fun Tag.protoMergeImpl(plus: pbandk.Message?): Tag = (plus as? Tag)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Tag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Tag {
    var id = 0L
    var name = ""
    var likes = 0L
    var hates = 0L
    var liked = 0
    var hated = 0
    var uri = ""
    var tagType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> likes = _fieldValue as Long
            4 -> hates = _fieldValue as Long
            5 -> liked = _fieldValue as Int
            6 -> hated = _fieldValue as Int
            7 -> uri = _fieldValue as String
            8 -> tagType = _fieldValue as String
        }
    }

    return Tag(id, name, likes, hates,
        liked, hated, uri, tagType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTFPanelCustomized")
public fun TFPanelCustomized?.orDefault(): bilibili.app.view.v1.TFPanelCustomized = this ?: TFPanelCustomized.defaultInstance

private fun TFPanelCustomized.protoMergeImpl(plus: pbandk.Message?): TFPanelCustomized = (plus as? TFPanelCustomized)?.let {
    it.copy(
        subPanel = subPanel + plus.subPanel,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TFPanelCustomized.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TFPanelCustomized {
    var rightBtnImg = ""
    var rightBtnText = ""
    var rightBtnTextColor = ""
    var rightBtnLink = ""
    var mainLabel = ""
    var operator = ""
    var subPanel: pbandk.MessageMap.Builder<String, bilibili.app.view.v1.SubTFPanel?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rightBtnImg = _fieldValue as String
            2 -> rightBtnText = _fieldValue as String
            3 -> rightBtnTextColor = _fieldValue as String
            4 -> rightBtnLink = _fieldValue as String
            5 -> mainLabel = _fieldValue as String
            6 -> operator = _fieldValue as String
            7 -> subPanel = (subPanel ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.app.view.v1.SubTFPanel?>> }
        }
    }

    return TFPanelCustomized(rightBtnImg, rightBtnText, rightBtnTextColor, rightBtnLink,
        mainLabel, operator, pbandk.MessageMap.Builder.fixed(subPanel), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTFPanelCustomizedSubPanelEntry")
public fun TFPanelCustomized.SubPanelEntry?.orDefault(): bilibili.app.view.v1.TFPanelCustomized.SubPanelEntry = this ?: TFPanelCustomized.SubPanelEntry.defaultInstance

private fun TFPanelCustomized.SubPanelEntry.protoMergeImpl(plus: pbandk.Message?): TFPanelCustomized.SubPanelEntry = (plus as? TFPanelCustomized.SubPanelEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TFPanelCustomized.SubPanelEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TFPanelCustomized.SubPanelEntry {
    var key = ""
    var value: bilibili.app.view.v1.SubTFPanel? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.app.view.v1.SubTFPanel
        }
    }

    return TFPanelCustomized.SubPanelEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTIcon")
public fun TIcon?.orDefault(): bilibili.app.view.v1.TIcon = this ?: TIcon.defaultInstance

private fun TIcon.protoMergeImpl(plus: pbandk.Message?): TIcon = (plus as? TIcon)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TIcon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TIcon {
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
        }
    }

    return TIcon(icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUser")
public fun User?.orDefault(): bilibili.app.view.v1.User = this ?: User.defaultInstance

private fun User.protoMergeImpl(plus: pbandk.Message?): User = (plus as? User)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun User.Companion.decodeWithImpl(u: pbandk.MessageDecoder): User {
    var mid = 0L
    var name = ""
    var face = ""
    var isFollow = false
    var isAttention = 0L
    var isInterrelation = 0L
    var follower = 0L
    var interactDesc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> isFollow = _fieldValue as Boolean
            5 -> isAttention = _fieldValue as Long
            6 -> isInterrelation = _fieldValue as Long
            7 -> follower = _fieldValue as Long
            8 -> interactDesc = _fieldValue as String
        }
    }

    return User(mid, name, face, isFollow,
        isAttention, isInterrelation, follower, interactDesc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUgcSeason")
public fun UgcSeason?.orDefault(): bilibili.app.view.v1.UgcSeason = this ?: UgcSeason.defaultInstance

private fun UgcSeason.protoMergeImpl(plus: pbandk.Message?): UgcSeason = (plus as? UgcSeason)?.let {
    it.copy(
        sections = sections + plus.sections,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        goodsInfo = goodsInfo?.plus(plus.goodsInfo) ?: plus.goodsInfo,
        payButton = payButton?.plus(plus.payButton) ?: plus.payButton,
        activity = activity?.plus(plus.activity) ?: plus.activity,
        seasonAbility = seasonAbility + plus.seasonAbility,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UgcSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UgcSeason {
    var id = 0L
    var title = ""
    var cover = ""
    var intro = ""
    var sections: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Section>? = null
    var stat: bilibili.app.view.v1.UgcSeasonStat? = null
    var labelText = ""
    var labelTextColor = ""
    var labelBgColor = ""
    var labelTextNightColor = ""
    var labelBgNightColor = ""
    var descRight = ""
    var epCount = 0L
    var seasonType: bilibili.app.view.v1.SeasonType = bilibili.app.view.v1.SeasonType.fromValue(0)
    var showContinualButton = false
    var epNum = 0L
    var seasonPay = false
    var goodsInfo: bilibili.app.view.v1.GoodsInfo? = null
    var payButton: bilibili.app.view.v1.ButtonStyle? = null
    var labelTextNew = ""
    var activity: bilibili.app.view.v1.UgcSeasonActivity? = null
    var seasonAbility: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> intro = _fieldValue as String
            5 -> sections = (sections ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Section> }
            6 -> stat = _fieldValue as bilibili.app.view.v1.UgcSeasonStat
            7 -> labelText = _fieldValue as String
            8 -> labelTextColor = _fieldValue as String
            9 -> labelBgColor = _fieldValue as String
            10 -> labelTextNightColor = _fieldValue as String
            11 -> labelBgNightColor = _fieldValue as String
            12 -> descRight = _fieldValue as String
            13 -> epCount = _fieldValue as Long
            14 -> seasonType = _fieldValue as bilibili.app.view.v1.SeasonType
            15 -> showContinualButton = _fieldValue as Boolean
            16 -> epNum = _fieldValue as Long
            17 -> seasonPay = _fieldValue as Boolean
            18 -> goodsInfo = _fieldValue as bilibili.app.view.v1.GoodsInfo
            19 -> payButton = _fieldValue as bilibili.app.view.v1.ButtonStyle
            20 -> labelTextNew = _fieldValue as String
            21 -> activity = _fieldValue as bilibili.app.view.v1.UgcSeasonActivity
            22 -> seasonAbility = (seasonAbility ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return UgcSeason(id, title, cover, intro,
        pbandk.ListWithSize.Builder.fixed(sections), stat, labelText, labelTextColor,
        labelBgColor, labelTextNightColor, labelBgNightColor, descRight,
        epCount, seasonType, showContinualButton, epNum,
        seasonPay, goodsInfo, payButton, labelTextNew,
        activity, pbandk.ListWithSize.Builder.fixed(seasonAbility), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUgcSeasonActivity")
public fun UgcSeasonActivity?.orDefault(): bilibili.app.view.v1.UgcSeasonActivity = this ?: UgcSeasonActivity.defaultInstance

private fun UgcSeasonActivity.protoMergeImpl(plus: pbandk.Message?): UgcSeasonActivity = (plus as? UgcSeasonActivity)?.let {
    it.copy(
        userActivity = userActivity?.plus(plus.userActivity) ?: plus.userActivity,
        seasonShow = seasonShow?.plus(plus.seasonShow) ?: plus.seasonShow,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UgcSeasonActivity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UgcSeasonActivity {
    var type = 0
    var oid = 0L
    var activityId = 0L
    var title = ""
    var intro = ""
    var dayCount = 0
    var userCount = 0
    var joinDeadline = 0L
    var activityDeadline = 0L
    var checkinViewTime = 0
    var newActivity = false
    var userActivity: bilibili.app.view.v1.UserActivity? = null
    var seasonShow: bilibili.app.view.v1.SeasonShow? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> oid = _fieldValue as Long
            3 -> activityId = _fieldValue as Long
            4 -> title = _fieldValue as String
            5 -> intro = _fieldValue as String
            6 -> dayCount = _fieldValue as Int
            7 -> userCount = _fieldValue as Int
            8 -> joinDeadline = _fieldValue as Long
            9 -> activityDeadline = _fieldValue as Long
            10 -> checkinViewTime = _fieldValue as Int
            11 -> newActivity = _fieldValue as Boolean
            12 -> userActivity = _fieldValue as bilibili.app.view.v1.UserActivity
            13 -> seasonShow = _fieldValue as bilibili.app.view.v1.SeasonShow
        }
    }

    return UgcSeasonActivity(type, oid, activityId, title,
        intro, dayCount, userCount, joinDeadline,
        activityDeadline, checkinViewTime, newActivity, userActivity,
        seasonShow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUgcSeasonStat")
public fun UgcSeasonStat?.orDefault(): bilibili.app.view.v1.UgcSeasonStat = this ?: UgcSeasonStat.defaultInstance

private fun UgcSeasonStat.protoMergeImpl(plus: pbandk.Message?): UgcSeasonStat = (plus as? UgcSeasonStat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UgcSeasonStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UgcSeasonStat {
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

    return UgcSeasonStat(seasonId, view, danmaku, reply,
        fav, coin, share, nowRank,
        hisRank, like, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpAct")
public fun UpAct?.orDefault(): bilibili.app.view.v1.UpAct = this ?: UpAct.defaultInstance

private fun UpAct.protoMergeImpl(plus: pbandk.Message?): UpAct = (plus as? UpAct)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpAct.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpAct {
    var sid = 0L
    var mid = 0L
    var title = ""
    var statement = ""
    var image = ""
    var url = ""
    var button = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sid = _fieldValue as Long
            2 -> mid = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> statement = _fieldValue as String
            5 -> image = _fieldValue as String
            6 -> url = _fieldValue as String
            7 -> button = _fieldValue as String
        }
    }

    return UpAct(sid, mid, title, statement,
        image, url, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpLikeImg")
public fun UpLikeImg?.orDefault(): bilibili.app.view.v1.UpLikeImg = this ?: UpLikeImg.defaultInstance

private fun UpLikeImg.protoMergeImpl(plus: pbandk.Message?): UpLikeImg = (plus as? UpLikeImg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpLikeImg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpLikeImg {
    var preImg = ""
    var sucImg = ""
    var content = ""
    var type = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> preImg = _fieldValue as String
            2 -> sucImg = _fieldValue as String
            3 -> content = _fieldValue as String
            4 -> type = _fieldValue as Long
        }
    }

    return UpLikeImg(preImg, sucImg, content, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpperInfos")
public fun UpperInfos?.orDefault(): bilibili.app.view.v1.UpperInfos = this ?: UpperInfos.defaultInstance

private fun UpperInfos.protoMergeImpl(plus: pbandk.Message?): UpperInfos = (plus as? UpperInfos)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpperInfos.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpperInfos {
    var fansCount = 0L
    var arcCountLastHalfYear = 0L
    var firstUpDates = 0L
    var totalPlayCount = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fansCount = _fieldValue as Long
            2 -> arcCountLastHalfYear = _fieldValue as Long
            3 -> firstUpDates = _fieldValue as Long
            4 -> totalPlayCount = _fieldValue as Long
        }
    }

    return UpperInfos(fansCount, arcCountLastHalfYear, firstUpDates, totalPlayCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserActivity")
public fun UserActivity?.orDefault(): bilibili.app.view.v1.UserActivity = this ?: UserActivity.defaultInstance

private fun UserActivity.protoMergeImpl(plus: pbandk.Message?): UserActivity = (plus as? UserActivity)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserActivity.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserActivity {
    var userState = 0
    var lastCheckinDate = 0L
    var checkinToday = 0
    var userDayCount = 0
    var userViewTime = 0
    var portrait = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> userState = _fieldValue as Int
            2 -> lastCheckinDate = _fieldValue as Long
            3 -> checkinToday = _fieldValue as Int
            4 -> userDayCount = _fieldValue as Int
            5 -> userViewTime = _fieldValue as Int
            6 -> portrait = _fieldValue as String
        }
    }

    return UserActivity(userState, lastCheckinDate, checkinToday, userDayCount,
        userViewTime, portrait, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserGarb")
public fun UserGarb?.orDefault(): bilibili.app.view.v1.UserGarb = this ?: UserGarb.defaultInstance

private fun UserGarb.protoMergeImpl(plus: pbandk.Message?): UserGarb = (plus as? UserGarb)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserGarb.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserGarb {
    var urlImageAniCut = ""
    var likeToast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> urlImageAniCut = _fieldValue as String
            2 -> likeToast = _fieldValue as String
        }
    }

    return UserGarb(urlImageAniCut, likeToast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserSeason")
public fun UserSeason?.orDefault(): bilibili.app.view.v1.UserSeason = this ?: UserSeason.defaultInstance

private fun UserSeason.protoMergeImpl(plus: pbandk.Message?): UserSeason = (plus as? UserSeason)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserSeason {
    var attention = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> attention = _fieldValue as String
        }
    }

    return UserSeason(attention, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoGuide")
public fun VideoGuide?.orDefault(): bilibili.app.view.v1.VideoGuide = this ?: VideoGuide.defaultInstance

private fun VideoGuide.protoMergeImpl(plus: pbandk.Message?): VideoGuide = (plus as? VideoGuide)?.let {
    it.copy(
        attention = attention + plus.attention,
        commandDms = commandDms + plus.commandDms,
        operationCard = operationCard + plus.operationCard,
        operationCardNew = operationCardNew + plus.operationCardNew,
        contractCard = contractCard?.plus(plus.contractCard) ?: plus.contractCard,
        cardsSecond = cardsSecond + plus.cardsSecond,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoGuide.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoGuide {
    var attention: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Attention>? = null
    var commandDms: pbandk.ListWithSize.Builder<bilibili.app.view.v1.CommandDm>? = null
    var operationCard: pbandk.ListWithSize.Builder<bilibili.app.view.v1.OperationCard>? = null
    var operationCardNew: pbandk.ListWithSize.Builder<bilibili.app.view.v1.OperationCardNew>? = null
    var contractCard: bilibili.app.view.v1.ContractCard? = null
    var cardsSecond: pbandk.ListWithSize.Builder<bilibili.app.view.v1.OperationCardV2>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> attention = (attention ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Attention> }
            2 -> commandDms = (commandDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.CommandDm> }
            3 -> operationCard = (operationCard ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.OperationCard> }
            4 -> operationCardNew = (operationCardNew ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.OperationCardNew> }
            5 -> contractCard = _fieldValue as bilibili.app.view.v1.ContractCard
            6 -> cardsSecond = (cardsSecond ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.OperationCardV2> }
        }
    }

    return VideoGuide(pbandk.ListWithSize.Builder.fixed(attention), pbandk.ListWithSize.Builder.fixed(commandDms), pbandk.ListWithSize.Builder.fixed(operationCard), pbandk.ListWithSize.Builder.fixed(operationCardNew),
        contractCard, pbandk.ListWithSize.Builder.fixed(cardsSecond), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoPoint")
public fun VideoPoint?.orDefault(): bilibili.app.view.v1.VideoPoint = this ?: VideoPoint.defaultInstance

private fun VideoPoint.protoMergeImpl(plus: pbandk.Message?): VideoPoint = (plus as? VideoPoint)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoPoint.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoPoint {
    var type = 0
    var from = 0L
    var to = 0L
    var content = ""
    var cover = ""
    var logoUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> from = _fieldValue as Long
            3 -> to = _fieldValue as Long
            4 -> content = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> logoUrl = _fieldValue as String
        }
    }

    return VideoPoint(type, from, to, content,
        cover, logoUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoShot")
public fun VideoShot?.orDefault(): bilibili.app.view.v1.VideoShot = this ?: VideoShot.defaultInstance

private fun VideoShot.protoMergeImpl(plus: pbandk.Message?): VideoShot = (plus as? VideoShot)?.let {
    it.copy(
        image = image + plus.image,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoShot.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoShot {
    var pvData = ""
    var imgXLen = 0
    var imgYLen = 0
    var imgXSize = 0
    var imgYSize = 0
    var image: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pvData = _fieldValue as String
            2 -> imgXLen = _fieldValue as Int
            3 -> imgYLen = _fieldValue as Int
            4 -> imgXSize = _fieldValue as Int
            5 -> imgYSize = _fieldValue as Int
            6 -> image = (image ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return VideoShot(pvData, imgXLen, imgYLen, imgXSize,
        imgYSize, pbandk.ListWithSize.Builder.fixed(image), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewMaterial")
public fun ViewMaterial?.orDefault(): bilibili.app.view.v1.ViewMaterial = this ?: ViewMaterial.defaultInstance

private fun ViewMaterial.protoMergeImpl(plus: pbandk.Message?): ViewMaterial = (plus as? ViewMaterial)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewMaterial.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewMaterial {
    var oid = 0L
    var mid = 0L
    var title = ""
    var author = ""
    var jumpUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> mid = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> author = _fieldValue as String
            5 -> jumpUrl = _fieldValue as String
        }
    }

    return ViewMaterial(oid, mid, title, author,
        jumpUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewMaterialReply")
public fun ViewMaterialReply?.orDefault(): bilibili.app.view.v1.ViewMaterialReply = this ?: ViewMaterialReply.defaultInstance

private fun ViewMaterialReply.protoMergeImpl(plus: pbandk.Message?): ViewMaterialReply = (plus as? ViewMaterialReply)?.let {
    it.copy(
        materialRes = materialRes + plus.materialRes,
        materialLeft = materialLeft?.plus(plus.materialLeft) ?: plus.materialLeft,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewMaterialReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewMaterialReply {
    var materialRes: pbandk.ListWithSize.Builder<bilibili.app.view.v1.MaterialRes>? = null
    var materialLeft: bilibili.app.view.v1.MaterialLeft? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> materialRes = (materialRes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.MaterialRes> }
            2 -> materialLeft = _fieldValue as bilibili.app.view.v1.MaterialLeft
        }
    }

    return ViewMaterialReply(pbandk.ListWithSize.Builder.fixed(materialRes), materialLeft, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewMaterialReq")
public fun ViewMaterialReq?.orDefault(): bilibili.app.view.v1.ViewMaterialReq = this ?: ViewMaterialReq.defaultInstance

private fun ViewMaterialReq.protoMergeImpl(plus: pbandk.Message?): ViewMaterialReq = (plus as? ViewMaterialReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewMaterialReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewMaterialReq {
    var aid = 0L
    var bvid = ""
    var cid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> cid = _fieldValue as Long
        }
    }

    return ViewMaterialReq(aid, bvid, cid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewPage")
public fun ViewPage?.orDefault(): bilibili.app.view.v1.ViewPage = this ?: ViewPage.defaultInstance

private fun ViewPage.protoMergeImpl(plus: pbandk.Message?): ViewPage = (plus as? ViewPage)?.let {
    it.copy(
        page = page?.plus(plus.page) ?: plus.page,
        audio = audio?.plus(plus.audio) ?: plus.audio,
        dm = dm?.plus(plus.dm) ?: plus.dm,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewPage.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewPage {
    var page: bilibili.app.archive.v1.Page? = null
    var audio: bilibili.app.view.v1.Audio? = null
    var dm: bilibili.app.view.v1.DM? = null
    var downloadTitle = ""
    var downloadSubtitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> page = _fieldValue as bilibili.app.archive.v1.Page
            2 -> audio = _fieldValue as bilibili.app.view.v1.Audio
            3 -> dm = _fieldValue as bilibili.app.view.v1.DM
            4 -> downloadTitle = _fieldValue as String
            5 -> downloadSubtitle = _fieldValue as String
        }
    }

    return ViewPage(page, audio, dm, downloadTitle,
        downloadSubtitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewProgressReply")
public fun ViewProgressReply?.orDefault(): bilibili.app.view.v1.ViewProgressReply = this ?: ViewProgressReply.defaultInstance

private fun ViewProgressReply.protoMergeImpl(plus: pbandk.Message?): ViewProgressReply = (plus as? ViewProgressReply)?.let {
    it.copy(
        videoGuide = videoGuide?.plus(plus.videoGuide) ?: plus.videoGuide,
        chronos = chronos?.plus(plus.chronos) ?: plus.chronos,
        arcShot = arcShot?.plus(plus.arcShot) ?: plus.arcShot,
        points = points + plus.points,
        pointMaterial = pointMaterial?.plus(plus.pointMaterial) ?: plus.pointMaterial,
        buzzwordPeriods = buzzwordPeriods + plus.buzzwordPeriods,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewProgressReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewProgressReply {
    var videoGuide: bilibili.app.view.v1.VideoGuide? = null
    var chronos: bilibili.app.view.v1.Chronos? = null
    var arcShot: bilibili.app.view.v1.VideoShot? = null
    var points: pbandk.ListWithSize.Builder<bilibili.app.view.v1.VideoPoint>? = null
    var pointMaterial: bilibili.app.view.v1.PointMaterial? = null
    var pointPermanent = false
    var buzzwordPeriods: pbandk.ListWithSize.Builder<bilibili.app.view.v1.BuzzwordConfig>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> videoGuide = _fieldValue as bilibili.app.view.v1.VideoGuide
            2 -> chronos = _fieldValue as bilibili.app.view.v1.Chronos
            3 -> arcShot = _fieldValue as bilibili.app.view.v1.VideoShot
            4 -> points = (points ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.VideoPoint> }
            5 -> pointMaterial = _fieldValue as bilibili.app.view.v1.PointMaterial
            6 -> pointPermanent = _fieldValue as Boolean
            7 -> buzzwordPeriods = (buzzwordPeriods ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.BuzzwordConfig> }
        }
    }

    return ViewProgressReply(videoGuide, chronos, arcShot, pbandk.ListWithSize.Builder.fixed(points),
        pointMaterial, pointPermanent, pbandk.ListWithSize.Builder.fixed(buzzwordPeriods), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewProgressReq")
public fun ViewProgressReq?.orDefault(): bilibili.app.view.v1.ViewProgressReq = this ?: ViewProgressReq.defaultInstance

private fun ViewProgressReq.protoMergeImpl(plus: pbandk.Message?): ViewProgressReq = (plus as? ViewProgressReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewProgressReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewProgressReq {
    var aid = 0L
    var cid = 0L
    var upMid = 0L
    var engineVersion = ""
    var messageProtocol = ""
    var serviceKey = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> upMid = _fieldValue as Long
            4 -> engineVersion = _fieldValue as String
            5 -> messageProtocol = _fieldValue as String
            6 -> serviceKey = _fieldValue as String
        }
    }

    return ViewProgressReq(aid, cid, upMid, engineVersion,
        messageProtocol, serviceKey, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewReply")
public fun ViewReply?.orDefault(): bilibili.app.view.v1.ViewReply = this ?: ViewReply.defaultInstance

private fun ViewReply.protoMergeImpl(plus: pbandk.Message?): ViewReply = (plus as? ViewReply)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        pages = pages + plus.pages,
        ownerExt = ownerExt?.plus(plus.ownerExt) ?: plus.ownerExt,
        reqUser = reqUser?.plus(plus.reqUser) ?: plus.reqUser,
        tag = tag + plus.tag,
        tIcon = tIcon + plus.tIcon,
        season = season?.plus(plus.season) ?: plus.season,
        elecRank = elecRank?.plus(plus.elecRank) ?: plus.elecRank,
        history = history?.plus(plus.history) ?: plus.history,
        relates = relates + plus.relates,
        dislike = dislike?.plus(plus.dislike) ?: plus.dislike,
        playerIcon = playerIcon?.plus(plus.playerIcon) ?: plus.playerIcon,
        honor = honor?.plus(plus.honor) ?: plus.honor,
        relateTab = relateTab + plus.relateTab,
        bgm = bgm + plus.bgm,
        staff = staff + plus.staff,
        label = label?.plus(plus.label) ?: plus.label,
        ugcSeason = ugcSeason?.plus(plus.ugcSeason) ?: plus.ugcSeason,
        config = config?.plus(plus.config) ?: plus.config,
        interaction = interaction?.plus(plus.interaction) ?: plus.interaction,
        customConfig = customConfig?.plus(plus.customConfig) ?: plus.customConfig,
        cms = cms + plus.cms,
        cmConfig = cmConfig?.plus(plus.cmConfig) ?: plus.cmConfig,
        tab = tab?.plus(plus.tab) ?: plus.tab,
        rank = rank?.plus(plus.rank) ?: plus.rank,
        tfPanelCustomized = tfPanelCustomized?.plus(plus.tfPanelCustomized) ?: plus.tfPanelCustomized,
        upAct = upAct?.plus(plus.upAct) ?: plus.upAct,
        userGarb = userGarb?.plus(plus.userGarb) ?: plus.userGarb,
        activitySeason = activitySeason?.plus(plus.activitySeason) ?: plus.activitySeason,
        liveOrderInfo = liveOrderInfo?.plus(plus.liveOrderInfo) ?: plus.liveOrderInfo,
        descV2 = descV2 + plus.descV2,
        cmIpad = cmIpad?.plus(plus.cmIpad) ?: plus.cmIpad,
        sticker = sticker + plus.sticker,
        upLikeImg = upLikeImg?.plus(plus.upLikeImg) ?: plus.upLikeImg,
        likeCustom = likeCustom?.plus(plus.likeCustom) ?: plus.likeCustom,
        descTag = descTag + plus.descTag,
        specialCell = specialCell?.plus(plus.specialCell) ?: plus.specialCell,
        online = online?.plus(plus.online) ?: plus.online,
        cmUnderPlayer = cmUnderPlayer?.plus(plus.cmUnderPlayer) ?: plus.cmUnderPlayer,
        videoSource = videoSource + plus.videoSource,
        specialCellNew = specialCellNew + plus.specialCellNew,
        premiere = premiere?.plus(plus.premiere) ?: plus.premiere,
        materialLeft = materialLeft?.plus(plus.materialLeft) ?: plus.materialLeft,
        pullAction = pullAction?.plus(plus.pullAction) ?: plus.pullAction,
        arcExtra = arcExtra?.plus(plus.arcExtra) ?: plus.arcExtra,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        likeAnimation = likeAnimation?.plus(plus.likeAnimation) ?: plus.likeAnimation,
        replyPreface = replyPreface?.plus(plus.replyPreface) ?: plus.replyPreface,
        refreshPage = refreshPage?.plus(plus.refreshPage) ?: plus.refreshPage,
        coinCustom = coinCustom?.plus(plus.coinCustom) ?: plus.coinCustom,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewReply {
    var arc: bilibili.app.archive.v1.Arc? = null
    var pages: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ViewPage>? = null
    var ownerExt: bilibili.app.view.v1.OnwerExt? = null
    var reqUser: bilibili.app.view.v1.ReqUser? = null
    var tag: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Tag>? = null
    var tIcon: pbandk.MessageMap.Builder<String, bilibili.app.view.v1.TIcon?>? = null
    var season: bilibili.app.view.v1.Season? = null
    var elecRank: bilibili.app.view.v1.ElecRank? = null
    var history: bilibili.app.view.v1.History? = null
    var relates: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Relate>? = null
    var dislike: bilibili.app.view.v1.Dislike? = null
    var playerIcon: bilibili.app.view.v1.PlayerIcon? = null
    var vipActive = ""
    var bvid = ""
    var honor: bilibili.app.view.v1.Honor? = null
    var relateTab: pbandk.ListWithSize.Builder<bilibili.app.view.v1.RelateTab>? = null
    var activityUrl = ""
    var bgm: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Bgm>? = null
    var staff: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Staff>? = null
    var argueMsg = ""
    var shortLink = ""
    var playParam = 0
    var label: bilibili.app.view.v1.Label? = null
    var ugcSeason: bilibili.app.view.v1.UgcSeason? = null
    var config: bilibili.app.view.v1.Config? = null
    var shareSubtitle = ""
    var interaction: bilibili.app.view.v1.Interaction? = null
    var ecode: bilibili.app.view.v1.ECode = bilibili.app.view.v1.ECode.fromValue(0)
    var customConfig: bilibili.app.view.v1.CustomConfig? = null
    var cms: pbandk.ListWithSize.Builder<bilibili.app.view.v1.CM>? = null
    var cmConfig: bilibili.app.view.v1.CMConfig? = null
    var tab: bilibili.app.view.v1.Tab? = null
    var rank: bilibili.app.view.v1.Rank? = null
    var tfPanelCustomized: bilibili.app.view.v1.TFPanelCustomized? = null
    var upAct: bilibili.app.view.v1.UpAct? = null
    var userGarb: bilibili.app.view.v1.UserGarb? = null
    var activitySeason: bilibili.app.view.v1.ActivitySeason? = null
    var badgeUrl = ""
    var liveOrderInfo: bilibili.app.view.v1.LiveOrderInfo? = null
    var descV2: pbandk.ListWithSize.Builder<bilibili.app.view.v1.DescV2>? = null
    var cmIpad: bilibili.app.view.v1.CmIpad? = null
    var sticker: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ViewMaterial>? = null
    var upLikeImg: bilibili.app.view.v1.UpLikeImg? = null
    var likeCustom: bilibili.app.view.v1.LikeCustom? = null
    var descTag: pbandk.ListWithSize.Builder<bilibili.app.view.v1.Tag>? = null
    var specialCell: bilibili.app.view.v1.SpecialCell? = null
    var online: bilibili.app.view.v1.Online? = null
    var cmUnderPlayer: com.google.protobuf.Any? = null
    var videoSource: pbandk.ListWithSize.Builder<bilibili.app.view.v1.ViewMaterial>? = null
    var specialCellNew: pbandk.ListWithSize.Builder<bilibili.app.view.v1.SpecialCell>? = null
    var premiere: bilibili.app.view.v1.PremiereResource? = null
    var refreshSpecialCell = false
    var materialLeft: bilibili.app.view.v1.MaterialLeft? = null
    var notesCount = 0L
    var pullAction: bilibili.app.view.v1.PullClientAction? = null
    var arcExtra: bilibili.app.view.v1.ArcExtra? = null
    var pagination: bilibili.pagination.PaginationReply? = null
    var likeAnimation: bilibili.app.view.v1.LikeAnimation? = null
    var replyPreface: bilibili.app.view.v1.ReplyStyle? = null
    var refreshPage: bilibili.app.view.v1.RefreshPage? = null
    var coinCustom: bilibili.app.view.v1.CoinCustom? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.app.archive.v1.Arc
            2 -> pages = (pages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ViewPage> }
            3 -> ownerExt = _fieldValue as bilibili.app.view.v1.OnwerExt
            4 -> reqUser = _fieldValue as bilibili.app.view.v1.ReqUser
            5 -> tag = (tag ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Tag> }
            6 -> tIcon = (tIcon ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.app.view.v1.TIcon?>> }
            7 -> season = _fieldValue as bilibili.app.view.v1.Season
            8 -> elecRank = _fieldValue as bilibili.app.view.v1.ElecRank
            9 -> history = _fieldValue as bilibili.app.view.v1.History
            10 -> relates = (relates ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Relate> }
            11 -> dislike = _fieldValue as bilibili.app.view.v1.Dislike
            12 -> playerIcon = _fieldValue as bilibili.app.view.v1.PlayerIcon
            13 -> vipActive = _fieldValue as String
            14 -> bvid = _fieldValue as String
            15 -> honor = _fieldValue as bilibili.app.view.v1.Honor
            16 -> relateTab = (relateTab ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.RelateTab> }
            17 -> activityUrl = _fieldValue as String
            18 -> bgm = (bgm ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Bgm> }
            19 -> staff = (staff ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Staff> }
            20 -> argueMsg = _fieldValue as String
            21 -> shortLink = _fieldValue as String
            22 -> playParam = _fieldValue as Int
            23 -> label = _fieldValue as bilibili.app.view.v1.Label
            24 -> ugcSeason = _fieldValue as bilibili.app.view.v1.UgcSeason
            25 -> config = _fieldValue as bilibili.app.view.v1.Config
            26 -> shareSubtitle = _fieldValue as String
            27 -> interaction = _fieldValue as bilibili.app.view.v1.Interaction
            28 -> ecode = _fieldValue as bilibili.app.view.v1.ECode
            29 -> customConfig = _fieldValue as bilibili.app.view.v1.CustomConfig
            30 -> cms = (cms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.CM> }
            31 -> cmConfig = _fieldValue as bilibili.app.view.v1.CMConfig
            32 -> tab = _fieldValue as bilibili.app.view.v1.Tab
            33 -> rank = _fieldValue as bilibili.app.view.v1.Rank
            34 -> tfPanelCustomized = _fieldValue as bilibili.app.view.v1.TFPanelCustomized
            35 -> upAct = _fieldValue as bilibili.app.view.v1.UpAct
            36 -> userGarb = _fieldValue as bilibili.app.view.v1.UserGarb
            37 -> activitySeason = _fieldValue as bilibili.app.view.v1.ActivitySeason
            38 -> badgeUrl = _fieldValue as String
            39 -> liveOrderInfo = _fieldValue as bilibili.app.view.v1.LiveOrderInfo
            40 -> descV2 = (descV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.DescV2> }
            41 -> cmIpad = _fieldValue as bilibili.app.view.v1.CmIpad
            42 -> sticker = (sticker ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ViewMaterial> }
            43 -> upLikeImg = _fieldValue as bilibili.app.view.v1.UpLikeImg
            44 -> likeCustom = _fieldValue as bilibili.app.view.v1.LikeCustom
            45 -> descTag = (descTag ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.Tag> }
            46 -> specialCell = _fieldValue as bilibili.app.view.v1.SpecialCell
            47 -> online = _fieldValue as bilibili.app.view.v1.Online
            48 -> cmUnderPlayer = _fieldValue as com.google.protobuf.Any
            49 -> videoSource = (videoSource ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.ViewMaterial> }
            50 -> specialCellNew = (specialCellNew ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.SpecialCell> }
            51 -> premiere = _fieldValue as bilibili.app.view.v1.PremiereResource
            52 -> refreshSpecialCell = _fieldValue as Boolean
            53 -> materialLeft = _fieldValue as bilibili.app.view.v1.MaterialLeft
            54 -> notesCount = _fieldValue as Long
            55 -> pullAction = _fieldValue as bilibili.app.view.v1.PullClientAction
            56 -> arcExtra = _fieldValue as bilibili.app.view.v1.ArcExtra
            57 -> pagination = _fieldValue as bilibili.pagination.PaginationReply
            58 -> likeAnimation = _fieldValue as bilibili.app.view.v1.LikeAnimation
            59 -> replyPreface = _fieldValue as bilibili.app.view.v1.ReplyStyle
            60 -> refreshPage = _fieldValue as bilibili.app.view.v1.RefreshPage
            61 -> coinCustom = _fieldValue as bilibili.app.view.v1.CoinCustom
        }
    }

    return ViewReply(arc, pbandk.ListWithSize.Builder.fixed(pages), ownerExt, reqUser,
        pbandk.ListWithSize.Builder.fixed(tag), pbandk.MessageMap.Builder.fixed(tIcon), season, elecRank,
        history, pbandk.ListWithSize.Builder.fixed(relates), dislike, playerIcon,
        vipActive, bvid, honor, pbandk.ListWithSize.Builder.fixed(relateTab),
        activityUrl, pbandk.ListWithSize.Builder.fixed(bgm), pbandk.ListWithSize.Builder.fixed(staff), argueMsg,
        shortLink, playParam, label, ugcSeason,
        config, shareSubtitle, interaction, ecode,
        customConfig, pbandk.ListWithSize.Builder.fixed(cms), cmConfig, tab,
        rank, tfPanelCustomized, upAct, userGarb,
        activitySeason, badgeUrl, liveOrderInfo, pbandk.ListWithSize.Builder.fixed(descV2),
        cmIpad, pbandk.ListWithSize.Builder.fixed(sticker), upLikeImg, likeCustom,
        pbandk.ListWithSize.Builder.fixed(descTag), specialCell, online, cmUnderPlayer,
        pbandk.ListWithSize.Builder.fixed(videoSource), pbandk.ListWithSize.Builder.fixed(specialCellNew), premiere, refreshSpecialCell,
        materialLeft, notesCount, pullAction, arcExtra,
        pagination, likeAnimation, replyPreface, refreshPage,
        coinCustom, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewReplyTIconEntry")
public fun ViewReply.TIconEntry?.orDefault(): bilibili.app.view.v1.ViewReply.TIconEntry = this ?: ViewReply.TIconEntry.defaultInstance

private fun ViewReply.TIconEntry.protoMergeImpl(plus: pbandk.Message?): ViewReply.TIconEntry = (plus as? ViewReply.TIconEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewReply.TIconEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewReply.TIconEntry {
    var key = ""
    var value: bilibili.app.view.v1.TIcon? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.app.view.v1.TIcon
        }
    }

    return ViewReply.TIconEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewReq")
public fun ViewReq?.orDefault(): bilibili.app.view.v1.ViewReq = this ?: ViewReq.defaultInstance

private fun ViewReq.protoMergeImpl(plus: pbandk.Message?): ViewReq = (plus as? ViewReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        pagination = pagination?.plus(plus.pagination) ?: plus.pagination,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewReq {
    var aid = 0L
    var bvid = ""
    var from = ""
    var trackid = ""
    var adExtra = ""
    var qn = 0
    var fnver = 0
    var fnval = 0
    var forceHost = 0
    var fourk = 0
    var spmid = ""
    var fromSpmid = ""
    var autoplay = 0
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var pageVersion = ""
    var bizExtra = ""
    var deviceType = 0L
    var relatesPage = 0L
    var sessionId = ""
    var inFeedPlay = 0
    var playMode = ""
    var pagination: bilibili.pagination.Pagination? = null
    var refresh = 0
    var refreshNum = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> from = _fieldValue as String
            4 -> trackid = _fieldValue as String
            5 -> adExtra = _fieldValue as String
            6 -> qn = _fieldValue as Int
            7 -> fnver = _fieldValue as Int
            8 -> fnval = _fieldValue as Int
            9 -> forceHost = _fieldValue as Int
            10 -> fourk = _fieldValue as Int
            11 -> spmid = _fieldValue as String
            12 -> fromSpmid = _fieldValue as String
            13 -> autoplay = _fieldValue as Int
            14 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            15 -> pageVersion = _fieldValue as String
            16 -> bizExtra = _fieldValue as String
            17 -> deviceType = _fieldValue as Long
            18 -> relatesPage = _fieldValue as Long
            19 -> sessionId = _fieldValue as String
            20 -> inFeedPlay = _fieldValue as Int
            21 -> playMode = _fieldValue as String
            22 -> pagination = _fieldValue as bilibili.pagination.Pagination
            23 -> refresh = _fieldValue as Int
            24 -> refreshNum = _fieldValue as Int
        }
    }

    return ViewReq(aid, bvid, from, trackid,
        adExtra, qn, fnver, fnval,
        forceHost, fourk, spmid, fromSpmid,
        autoplay, playerArgs, pageVersion, bizExtra,
        deviceType, relatesPage, sessionId, inFeedPlay,
        playMode, pagination, refresh, refreshNum, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewTagReply")
public fun ViewTagReply?.orDefault(): bilibili.app.view.v1.ViewTagReply = this ?: ViewTagReply.defaultInstance

private fun ViewTagReply.protoMergeImpl(plus: pbandk.Message?): ViewTagReply = (plus as? ViewTagReply)?.let {
    it.copy(
        specialCellNew = specialCellNew + plus.specialCellNew,
        materialLeft = materialLeft?.plus(plus.materialLeft) ?: plus.materialLeft,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewTagReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewTagReply {
    var specialCellNew: pbandk.ListWithSize.Builder<bilibili.app.view.v1.SpecialCell>? = null
    var materialLeft: bilibili.app.view.v1.MaterialLeft? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> specialCellNew = (specialCellNew ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.view.v1.SpecialCell> }
            2 -> materialLeft = _fieldValue as bilibili.app.view.v1.MaterialLeft
        }
    }

    return ViewTagReply(pbandk.ListWithSize.Builder.fixed(specialCellNew), materialLeft, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForViewTagReq")
public fun ViewTagReq?.orDefault(): bilibili.app.view.v1.ViewTagReq = this ?: ViewTagReq.defaultInstance

private fun ViewTagReq.protoMergeImpl(plus: pbandk.Message?): ViewTagReq = (plus as? ViewTagReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ViewTagReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ViewTagReq {
    var aid = 0L
    var bvid = ""
    var cid = 0L
    var spmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
            3 -> cid = _fieldValue as Long
            4 -> spmid = _fieldValue as String
        }
    }

    return ViewTagReq(aid, bvid, cid, spmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVip")
public fun Vip?.orDefault(): bilibili.app.view.v1.Vip = this ?: Vip.defaultInstance

private fun Vip.protoMergeImpl(plus: pbandk.Message?): Vip = (plus as? Vip)?.let {
    it.copy(
        label = label?.plus(plus.label) ?: plus.label,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Vip.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Vip {
    var type = 0
    var dueDate = 0L
    var dueRemark = ""
    var accessStatus = 0
    var vipStatus = 0
    var vipStatusWarn = ""
    var themeType = 0
    var label: bilibili.app.view.v1.VipLabel? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> dueDate = _fieldValue as Long
            3 -> dueRemark = _fieldValue as String
            4 -> accessStatus = _fieldValue as Int
            5 -> vipStatus = _fieldValue as Int
            6 -> vipStatusWarn = _fieldValue as String
            7 -> themeType = _fieldValue as Int
            8 -> label = _fieldValue as bilibili.app.view.v1.VipLabel
        }
    }

    return Vip(type, dueDate, dueRemark, accessStatus,
        vipStatus, vipStatusWarn, themeType, label, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipLabel")
public fun VipLabel?.orDefault(): bilibili.app.view.v1.VipLabel = this ?: VipLabel.defaultInstance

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

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> path = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> labelTheme = _fieldValue as String
        }
    }

    return VipLabel(path, text, labelTheme, unknownFields)
}
