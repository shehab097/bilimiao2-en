@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dynamic.gateway

@pbandk.Export
public sealed class AddButtonBgStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AddButtonBgStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AddButtonBgStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object FILL : AddButtonBgStyle(0, "fill")
    public object STROKE : AddButtonBgStyle(1, "stroke")
    public object GRAY : AddButtonBgStyle(2, "gray")
    public class UNRECOGNIZED(value: Int) : AddButtonBgStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AddButtonBgStyle> {
        public val values: List<bilibili.dynamic.gateway.AddButtonBgStyle> by lazy { listOf(FILL, STROKE, GRAY) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AddButtonBgStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AddButtonBgStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AddButtonBgStyle with name: $name")
    }
}

@pbandk.Export
public sealed class AddButtonType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AddButtonType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AddButtonType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object BT_NONE : AddButtonType(0, "bt_none")
    public object BT_JUMP : AddButtonType(1, "bt_jump")
    public object BT_BUTTON : AddButtonType(2, "bt_button")
    public class UNRECOGNIZED(value: Int) : AddButtonType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AddButtonType> {
        public val values: List<bilibili.dynamic.gateway.AddButtonType> by lazy { listOf(BT_NONE, BT_JUMP, BT_BUTTON) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AddButtonType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AddButtonType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AddButtonType with name: $name")
    }
}

@pbandk.Export
public sealed class AdditionVoteState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AdditionVoteState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AdditionVoteState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : AdditionVoteState(0, "addition_vote_state_none")
    public object OPEN : AdditionVoteState(1, "addition_vote_state_open")
    public object CLOSE : AdditionVoteState(2, "addition_vote_state_close")
    public class UNRECOGNIZED(value: Int) : AdditionVoteState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AdditionVoteState> {
        public val values: List<bilibili.dynamic.gateway.AdditionVoteState> by lazy { listOf(NONE, OPEN, CLOSE) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AdditionVoteState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AdditionVoteState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AdditionVoteState with name: $name")
    }
}

@pbandk.Export
public sealed class AdditionVoteType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AdditionVoteType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AdditionVoteType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : AdditionVoteType(0, "addition_vote_type_none")
    public object WORD : AdditionVoteType(1, "addition_vote_type_word")
    public object PIC : AdditionVoteType(2, "addition_vote_type_pic")
    public object DEFAULT : AdditionVoteType(3, "addition_vote_type_default")
    public class UNRECOGNIZED(value: Int) : AdditionVoteType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AdditionVoteType> {
        public val values: List<bilibili.dynamic.gateway.AdditionVoteType> by lazy { listOf(NONE, WORD, PIC, DEFAULT) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AdditionVoteType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AdditionVoteType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AdditionVoteType with name: $name")
    }
}

@pbandk.Export
public sealed class AdditionalButtonClickType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AdditionalButtonClickType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AdditionalButtonClickType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CLICK_NONE : AdditionalButtonClickType(0, "click_none")
    public object CLICK_UP : AdditionalButtonClickType(1, "click_up")
    public class UNRECOGNIZED(value: Int) : AdditionalButtonClickType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AdditionalButtonClickType> {
        public val values: List<bilibili.dynamic.gateway.AdditionalButtonClickType> by lazy { listOf(CLICK_NONE, CLICK_UP) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AdditionalButtonClickType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AdditionalButtonClickType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AdditionalButtonClickType with name: $name")
    }
}

@pbandk.Export
public sealed class AdditionalButtonStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AdditionalButtonStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AdditionalButtonStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : AdditionalButtonStatus(0, "none")
    public object UNCHECK : AdditionalButtonStatus(1, "uncheck")
    public object CHECK : AdditionalButtonStatus(2, "check")
    public class UNRECOGNIZED(value: Int) : AdditionalButtonStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AdditionalButtonStatus> {
        public val values: List<bilibili.dynamic.gateway.AdditionalButtonStatus> by lazy { listOf(NONE, UNCHECK, CHECK) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AdditionalButtonStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AdditionalButtonStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AdditionalButtonStatus with name: $name")
    }
}

@pbandk.Export
public sealed class AdditionalType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.AdditionalType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AdditionalType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ADDITIONAL_NONE : AdditionalType(0, "additional_none")
    public object PGC : AdditionalType(1, "additional_type_pgc")
    public object GOODS : AdditionalType(2, "additional_type_goods")
    public object VOTE : AdditionalType(3, "additional_type_vote")
    public object COMMON : AdditionalType(4, "additional_type_common")
    public object ESPORT : AdditionalType(5, "additional_type_esport")
    public object UP_RCMD : AdditionalType(6, "additional_type_up_rcmd")
    public object UGC : AdditionalType(7, "additional_type_ugc")
    public object UP_RESERVATION : AdditionalType(8, "additional_type_up_reservation")
    public class UNRECOGNIZED(value: Int) : AdditionalType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.AdditionalType> {
        public val values: List<bilibili.dynamic.gateway.AdditionalType> by lazy { listOf(ADDITIONAL_NONE, PGC, GOODS, VOTE, COMMON, ESPORT, UP_RCMD, UGC, UP_RESERVATION) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.AdditionalType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.AdditionalType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AdditionalType with name: $name")
    }
}

@pbandk.Export
public sealed class DescType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DescType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DescType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : DescType(0, "desc_type_none")
    public object TEXT : DescType(1, "desc_type_text")
    public object AITE : DescType(2, "desc_type_aite")
    public object LOTTERY : DescType(3, "desc_type_lottery")
    public object VOTE : DescType(4, "desc_type_vote")
    public object TOPIC : DescType(5, "desc_type_topic")
    public object GOODS : DescType(6, "desc_type_goods")
    public object BV : DescType(7, "desc_type_bv")
    public object AV : DescType(8, "desc_type_av")
    public object EMOJI : DescType(9, "desc_type_emoji")
    public object USER : DescType(10, "desc_type_user")
    public object CV : DescType(11, "desc_type_cv")
    public object VC : DescType(12, "desc_type_vc")
    public object WEB : DescType(13, "desc_type_web")
    public object TAOBAO : DescType(14, "desc_type_taobao")
    public object MAIL : DescType(15, "desc_type_mail")
    public object OGV_SEASON : DescType(16, "desc_type_ogv_season")
    public object OGV_EP : DescType(17, "desc_type_ogv_ep")
    public class UNRECOGNIZED(value: Int) : DescType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DescType> {
        public val values: List<bilibili.dynamic.gateway.DescType> by lazy { listOf(NONE, TEXT, AITE, LOTTERY, VOTE, TOPIC, GOODS, BV, AV, EMOJI, USER, CV, VC, WEB, TAOBAO, MAIL, OGV_SEASON, OGV_EP) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DescType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DescType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DescType with name: $name")
    }
}

@pbandk.Export
public sealed class DisableState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DisableState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DisableState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object HIGHLIGHT : DisableState(0, "highlight")
    public object GARY : DisableState(1, "gary")
    public class UNRECOGNIZED(value: Int) : DisableState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DisableState> {
        public val values: List<bilibili.dynamic.gateway.DisableState> by lazy { listOf(HIGHLIGHT, GARY) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DisableState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DisableState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DisableState with name: $name")
    }
}

@pbandk.Export
public sealed class DynExtendType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DynExtendType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DynExtendType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DYN_EXT_TYPE_NONE : DynExtendType(0, "dyn_ext_type_none")
    public object DYN_EXT_TYPE_TOPIC : DynExtendType(1, "dyn_ext_type_topic")
    public object DYN_EXT_TYPE_LBS : DynExtendType(2, "dyn_ext_type_lbs")
    public object DYN_EXT_TYPE_HOT : DynExtendType(3, "dyn_ext_type_hot")
    public object DYN_EXT_TYPE_GAME : DynExtendType(4, "dyn_ext_type_game")
    public object DYN_EXT_TYPE_COMMON : DynExtendType(5, "dyn_ext_type_common")
    public object DYN_EXT_TYPE_BILI_CUT : DynExtendType(6, "dyn_ext_type_biliCut")
    public object DYN_EXT_TYPE_OGV : DynExtendType(7, "dyn_ext_type_ogv")
    public object DYN_EXT_TYPE_AUTO_OGV : DynExtendType(8, "dyn_ext_type_auto_ogv")
    public class UNRECOGNIZED(value: Int) : DynExtendType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DynExtendType> {
        public val values: List<bilibili.dynamic.gateway.DynExtendType> by lazy { listOf(DYN_EXT_TYPE_NONE, DYN_EXT_TYPE_TOPIC, DYN_EXT_TYPE_LBS, DYN_EXT_TYPE_HOT, DYN_EXT_TYPE_GAME, DYN_EXT_TYPE_COMMON, DYN_EXT_TYPE_BILI_CUT, DYN_EXT_TYPE_OGV, DYN_EXT_TYPE_AUTO_OGV) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DynExtendType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DynExtendType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DynExtendType with name: $name")
    }
}

@pbandk.Export
public sealed class DynModuleType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DynModuleType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DynModuleType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MODULE_NONE : DynModuleType(0, "module_none")
    public object MODULE_AUTHOR : DynModuleType(1, "module_author")
    public object MODULE_DISPUTE : DynModuleType(2, "module_dispute")
    public object MODULE_DESC : DynModuleType(3, "module_desc")
    public object MODULE_DYNAMIC : DynModuleType(4, "module_dynamic")
    public object MODULE_FORWARD : DynModuleType(5, "module_forward")
    public object MODULE_LIKE_USER : DynModuleType(6, "module_likeUser")
    public object MODULE_EXTEND : DynModuleType(7, "module_extend")
    public object MODULE_ADDITIONAL : DynModuleType(8, "module_additional")
    public object MODULE_STAT : DynModuleType(9, "module_stat")
    public object MODULE_FOLD : DynModuleType(10, "module_fold")
    public object MODULE_COMMENT : DynModuleType(11, "module_comment")
    public object MODULE_INTERACTION : DynModuleType(12, "module_interaction")
    public object MODULE_AUTHOR_FORWARD : DynModuleType(13, "module_author_forward")
    public object MODULE_AD : DynModuleType(14, "module_ad")
    public object MODULE_BANNER : DynModuleType(15, "module_banner")
    public object MODULE_ITEM_NULL : DynModuleType(16, "module_item_null")
    public object MODULE_SHARE_INFO : DynModuleType(17, "module_share_info")
    public object MODULE_RECOMMEND : DynModuleType(18, "module_recommend")
    public object MODULE_STAT_FORWARD : DynModuleType(19, "module_stat_forward")
    public object MODULE_TOP : DynModuleType(20, "module_top")
    public object MODULE_BOTTOM : DynModuleType(21, "module_bottom")
    public class UNRECOGNIZED(value: Int) : DynModuleType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DynModuleType> {
        public val values: List<bilibili.dynamic.gateway.DynModuleType> by lazy { listOf(MODULE_NONE, MODULE_AUTHOR, MODULE_DISPUTE, MODULE_DESC, MODULE_DYNAMIC, MODULE_FORWARD, MODULE_LIKE_USER, MODULE_EXTEND, MODULE_ADDITIONAL, MODULE_STAT, MODULE_FOLD, MODULE_COMMENT, MODULE_INTERACTION, MODULE_AUTHOR_FORWARD, MODULE_AD, MODULE_BANNER, MODULE_ITEM_NULL, MODULE_SHARE_INFO, MODULE_RECOMMEND, MODULE_STAT_FORWARD, MODULE_TOP, MODULE_BOTTOM) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DynModuleType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DynModuleType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DynModuleType with name: $name")
    }
}

@pbandk.Export
public sealed class DynUriType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DynUriType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DynUriType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : DynUriType(0, "dyn_uri_type_none")
    public object DIRECT : DynUriType(1, "dyn_uri_type_direct")
    public object SUFFIX : DynUriType(2, "dyn_uri_type_suffix")
    public class UNRECOGNIZED(value: Int) : DynUriType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DynUriType> {
        public val values: List<bilibili.dynamic.gateway.DynUriType> by lazy { listOf(NONE, DIRECT, SUFFIX) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DynUriType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DynUriType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DynUriType with name: $name")
    }
}

@pbandk.Export
public sealed class DynamicType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.DynamicType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DynamicType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DYN_NONE : DynamicType(0, "dyn_none")
    public object FORWARD : DynamicType(1, "forward")
    public object AV : DynamicType(2, "av")
    public object PGC : DynamicType(3, "pgc")
    public object COURSES : DynamicType(4, "courses")
    public object FOLD : DynamicType(5, "fold")
    public object WORD : DynamicType(6, "word")
    public object DRAW : DynamicType(7, "draw")
    public object ARTICLE : DynamicType(8, "article")
    public object MUSIC : DynamicType(9, "music")
    public object COMMON_SQUARE : DynamicType(10, "common_square")
    public object COMMON_VERTICAL : DynamicType(11, "common_vertical")
    public object LIVE : DynamicType(12, "live")
    public object MEDIALIST : DynamicType(13, "medialist")
    public object COURSES_SEASON : DynamicType(14, "courses_season")
    public object AD : DynamicType(15, "ad")
    public object APPLET : DynamicType(16, "applet")
    public object SUBSCRIPTION : DynamicType(17, "subscription")
    public object LIVE_RCMD : DynamicType(18, "live_rcmd")
    public object BANNER : DynamicType(19, "banner")
    public object UGC_SEASON : DynamicType(20, "ugc_season")
    public object SUBSCRIPTION_NEW : DynamicType(21, "subscription_new")
    public class UNRECOGNIZED(value: Int) : DynamicType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.DynamicType> {
        public val values: List<bilibili.dynamic.gateway.DynamicType> by lazy { listOf(DYN_NONE, FORWARD, AV, PGC, COURSES, FOLD, WORD, DRAW, ARTICLE, MUSIC, COMMON_SQUARE, COMMON_VERTICAL, LIVE, MEDIALIST, COURSES_SEASON, AD, APPLET, SUBSCRIPTION, LIVE_RCMD, BANNER, UGC_SEASON, SUBSCRIPTION_NEW) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.DynamicType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.DynamicType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DynamicType with name: $name")
    }
}

@pbandk.Export
public sealed class EmojiType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.EmojiType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "EmojiType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object EMOJI_NONE : EmojiType(0, "emoji_none")
    public object EMOJI_OLD : EmojiType(1, "emoji_old")
    public object EMOJI_NEW : EmojiType(2, "emoji_new")
    public object VIP : EmojiType(3, "vip")
    public class UNRECOGNIZED(value: Int) : EmojiType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.EmojiType> {
        public val values: List<bilibili.dynamic.gateway.EmojiType> by lazy { listOf(EMOJI_NONE, EMOJI_OLD, EMOJI_NEW, VIP) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.EmojiType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.EmojiType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No EmojiType with name: $name")
    }
}

@pbandk.Export
public sealed class EspaceStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.EspaceStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "EspaceStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MOBA : EspaceStyle(0, "moba")
    public class UNRECOGNIZED(value: Int) : EspaceStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.EspaceStyle> {
        public val values: List<bilibili.dynamic.gateway.EspaceStyle> by lazy { listOf(MOBA) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.EspaceStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.EspaceStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No EspaceStyle with name: $name")
    }
}

@pbandk.Export
public sealed class FoldType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.FoldType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "FoldType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ZORE : FoldType(0, "FoldTypeZore")
    public object PUBLISH : FoldType(1, "FoldTypePublish")
    public object FREQUENT : FoldType(2, "FoldTypeFrequent")
    public object UNITE : FoldType(3, "FoldTypeUnite")
    public object LIMIT : FoldType(4, "FoldTypeLimit")
    public class UNRECOGNIZED(value: Int) : FoldType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.FoldType> {
        public val values: List<bilibili.dynamic.gateway.FoldType> by lazy { listOf(ZORE, PUBLISH, FREQUENT, UNITE, LIMIT) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.FoldType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.FoldType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No FoldType with name: $name")
    }
}

@pbandk.Export
public sealed class FollowType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.FollowType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "FollowType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object FT_NOT_FOLLOW : FollowType(0, "ft_not_follow")
    public object FT_FOLLOW : FollowType(1, "ft_follow")
    public class UNRECOGNIZED(value: Int) : FollowType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.FollowType> {
        public val values: List<bilibili.dynamic.gateway.FollowType> by lazy { listOf(FT_NOT_FOLLOW, FT_FOLLOW) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.FollowType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.FollowType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No FollowType with name: $name")
    }
}

@pbandk.Export
public sealed class HighlightTextStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.HighlightTextStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "HighlightTextStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object STYLE_NONE : HighlightTextStyle(0, "style_none")
    public object STYLE_HIGHLIGHT : HighlightTextStyle(1, "style_highlight")
    public class UNRECOGNIZED(value: Int) : HighlightTextStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.HighlightTextStyle> {
        public val values: List<bilibili.dynamic.gateway.HighlightTextStyle> by lazy { listOf(STYLE_NONE, STYLE_HIGHLIGHT) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.HighlightTextStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.HighlightTextStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No HighlightTextStyle with name: $name")
    }
}

@pbandk.Export
public sealed class ImageStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ImageStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ImageStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ADD_STYLE_VERTICAL : ImageStyle(0, "add_style_vertical")
    public object ADD_STYLE_SQUARE : ImageStyle(1, "add_style_square")
    public class UNRECOGNIZED(value: Int) : ImageStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ImageStyle> {
        public val values: List<bilibili.dynamic.gateway.ImageStyle> by lazy { listOf(ADD_STYLE_VERTICAL, ADD_STYLE_SQUARE) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ImageStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ImageStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ImageStyle with name: $name")
    }
}

@pbandk.Export
public sealed class LiveState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.LiveState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "LiveState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object LIVE_NONE : LiveState(0, "live_none")
    public object LIVE_LIVE : LiveState(1, "live_live")
    public object LIVE_ROTATION : LiveState(2, "live_rotation")
    public class UNRECOGNIZED(value: Int) : LiveState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.LiveState> {
        public val values: List<bilibili.dynamic.gateway.LiveState> by lazy { listOf(LIVE_NONE, LIVE_LIVE, LIVE_ROTATION) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.LiveState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.LiveState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No LiveState with name: $name")
    }
}

@pbandk.Export
public sealed class LocalIconType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.LocalIconType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "LocalIconType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object LOCAL_ICON_COMMENT : LocalIconType(0, "local_icon_comment")
    public object LOCAL_ICON_LIKE : LocalIconType(1, "local_icon_like")
    public class UNRECOGNIZED(value: Int) : LocalIconType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.LocalIconType> {
        public val values: List<bilibili.dynamic.gateway.LocalIconType> by lazy { listOf(LOCAL_ICON_COMMENT, LOCAL_ICON_LIKE) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.LocalIconType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.LocalIconType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No LocalIconType with name: $name")
    }
}

@pbandk.Export
public sealed class MdlDynCommonType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.MdlDynCommonType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MdlDynCommonType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MDL_DYN_COMMON_NONE : MdlDynCommonType(0, "mdl_dyn_common_none")
    public object MDL_DYN_COMMON_SQUARE : MdlDynCommonType(1, "mdl_dyn_common_square")
    public object MDL_DYN_COMMON_VERTICA : MdlDynCommonType(2, "mdl_dyn_common_vertica")
    public class UNRECOGNIZED(value: Int) : MdlDynCommonType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.MdlDynCommonType> {
        public val values: List<bilibili.dynamic.gateway.MdlDynCommonType> by lazy { listOf(MDL_DYN_COMMON_NONE, MDL_DYN_COMMON_SQUARE, MDL_DYN_COMMON_VERTICA) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.MdlDynCommonType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.MdlDynCommonType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MdlDynCommonType with name: $name")
    }
}

@pbandk.Export
public sealed class MdlDynDrawTagType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.MdlDynDrawTagType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MdlDynDrawTagType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MDL_DRAW_TAG_NONE : MdlDynDrawTagType(0, "mdl_draw_tag_none")
    public object MDL_DRAW_TAG_COMMON : MdlDynDrawTagType(1, "mdl_draw_tag_common")
    public object MDL_DRAW_TAG_GOODS : MdlDynDrawTagType(2, "mdl_draw_tag_goods")
    public object MDL_DRAW_TAG_USER : MdlDynDrawTagType(3, "mdl_draw_tag_user")
    public object MDL_DRAW_TAG_TOPIC : MdlDynDrawTagType(4, "mdl_draw_tag_topic")
    public object MDL_DRAW_TAG_LBS : MdlDynDrawTagType(5, "mdl_draw_tag_lbs")
    public class UNRECOGNIZED(value: Int) : MdlDynDrawTagType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.MdlDynDrawTagType> {
        public val values: List<bilibili.dynamic.gateway.MdlDynDrawTagType> by lazy { listOf(MDL_DRAW_TAG_NONE, MDL_DRAW_TAG_COMMON, MDL_DRAW_TAG_GOODS, MDL_DRAW_TAG_USER, MDL_DRAW_TAG_TOPIC, MDL_DRAW_TAG_LBS) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.MdlDynDrawTagType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.MdlDynDrawTagType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MdlDynDrawTagType with name: $name")
    }
}

@pbandk.Export
public sealed class MdlDynSubscriptionNewStyle(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MdlDynSubscriptionNewStyle.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONT : MdlDynSubscriptionNewStyle(0, "mdl_dyn_subscription_new_style_nont")
    public object LIVE : MdlDynSubscriptionNewStyle(1, "mdl_dyn_subscription_new_style_live")
    public object DRAW : MdlDynSubscriptionNewStyle(2, "mdl_dyn_subscription_new_style_draw")
    public class UNRECOGNIZED(value: Int) : MdlDynSubscriptionNewStyle(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle> {
        public val values: List<bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle> by lazy { listOf(NONT, LIVE, DRAW) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MdlDynSubscriptionNewStyle with name: $name")
    }
}

@pbandk.Export
public sealed class MediaType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.MediaType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MediaType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : MediaType(0, "MediaTypeNone")
    public object UGC : MediaType(1, "MediaTypeUGC")
    public object PGC : MediaType(2, "MediaTypePGC")
    public object LIVE : MediaType(3, "MediaTypeLive")
    public object VCS : MediaType(4, "MediaTypeVCS")
    public class UNRECOGNIZED(value: Int) : MediaType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.MediaType> {
        public val values: List<bilibili.dynamic.gateway.MediaType> by lazy { listOf(NONE, UGC, PGC, LIVE, VCS) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.MediaType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.MediaType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MediaType with name: $name")
    }
}

@pbandk.Export
public sealed class ModuleAuthorBadgeType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ModuleAuthorBadgeType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ModuleAuthorBadgeType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ModuleAuthorBadgeType(0, "module_author_badge_type_none")
    public object THREE_POINT : ModuleAuthorBadgeType(1, "module_author_badge_type_threePoint")
    public object BUTTON : ModuleAuthorBadgeType(2, "module_author_badge_type_button")
    public object WEIGHT : ModuleAuthorBadgeType(3, "module_author_badge_type_weight")
    public class UNRECOGNIZED(value: Int) : ModuleAuthorBadgeType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ModuleAuthorBadgeType> {
        public val values: List<bilibili.dynamic.gateway.ModuleAuthorBadgeType> by lazy { listOf(NONE, THREE_POINT, BUTTON, WEIGHT) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ModuleAuthorBadgeType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ModuleAuthorBadgeType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ModuleAuthorBadgeType with name: $name")
    }
}

@pbandk.Export
public sealed class ModuleBannerType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ModuleBannerType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ModuleBannerType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ModuleBannerType(0, "module_banner_type_none")
    public object USER : ModuleBannerType(1, "module_banner_type_user")
    public class UNRECOGNIZED(value: Int) : ModuleBannerType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ModuleBannerType> {
        public val values: List<bilibili.dynamic.gateway.ModuleBannerType> by lazy { listOf(NONE, USER) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ModuleBannerType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ModuleBannerType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ModuleBannerType with name: $name")
    }
}

@pbandk.Export
public sealed class ModuleDynamicType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ModuleDynamicType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ModuleDynamicType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MDL_DYN_ARCHIVE : ModuleDynamicType(0, "mdl_dyn_archive")
    public object MDL_DYN_PGC : ModuleDynamicType(1, "mdl_dyn_pgc")
    public object MDL_DYN_COUR_SEASON : ModuleDynamicType(2, "mdl_dyn_cour_season")
    public object MDL_DYN_COUR_BATCH : ModuleDynamicType(3, "mdl_dyn_cour_batch")
    public object MDL_DYN_FORWARD : ModuleDynamicType(4, "mdl_dyn_forward")
    public object MDL_DYN_DRAW : ModuleDynamicType(5, "mdl_dyn_draw")
    public object MDL_DYN_ARTICLE : ModuleDynamicType(6, "mdl_dyn_article")
    public object MDL_DYN_MUSIC : ModuleDynamicType(7, "mdl_dyn_music")
    public object MDL_DYN_COMMON : ModuleDynamicType(8, "mdl_dyn_common")
    public object MDL_DYN_LIVE : ModuleDynamicType(9, "mdl_dyn_live")
    public object MDL_DYN_MEDIALIST : ModuleDynamicType(10, "mdl_dyn_medialist")
    public object MDL_DYN_APPLET : ModuleDynamicType(11, "mdl_dyn_applet")
    public object MDL_DYN_SUBSCRIPTION : ModuleDynamicType(12, "mdl_dyn_subscription")
    public object MDL_DYN_LIVE_RCMD : ModuleDynamicType(13, "mdl_dyn_live_rcmd")
    public object MDL_DYN_UGC_SEASON : ModuleDynamicType(14, "mdl_dyn_ugc_season")
    public object MDL_DYN_SUBSCRIPTION_NEW : ModuleDynamicType(15, "mdl_dyn_subscription_new")
    public class UNRECOGNIZED(value: Int) : ModuleDynamicType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ModuleDynamicType> {
        public val values: List<bilibili.dynamic.gateway.ModuleDynamicType> by lazy { listOf(MDL_DYN_ARCHIVE, MDL_DYN_PGC, MDL_DYN_COUR_SEASON, MDL_DYN_COUR_BATCH, MDL_DYN_FORWARD, MDL_DYN_DRAW, MDL_DYN_ARTICLE, MDL_DYN_MUSIC, MDL_DYN_COMMON, MDL_DYN_LIVE, MDL_DYN_MEDIALIST, MDL_DYN_APPLET, MDL_DYN_SUBSCRIPTION, MDL_DYN_LIVE_RCMD, MDL_DYN_UGC_SEASON, MDL_DYN_SUBSCRIPTION_NEW) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ModuleDynamicType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ModuleDynamicType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ModuleDynamicType with name: $name")
    }
}

@pbandk.Export
public sealed class Refresh(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.Refresh && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "Refresh.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NEW : Refresh(0, "refresh_new")
    public object HISTORY : Refresh(1, "refresh_history")
    public class UNRECOGNIZED(value: Int) : Refresh(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.Refresh> {
        public val values: List<bilibili.dynamic.gateway.Refresh> by lazy { listOf(NEW, HISTORY) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.Refresh = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.Refresh = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No Refresh with name: $name")
    }
}

@pbandk.Export
public sealed class RelationStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.RelationStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "RelationStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : RelationStatus(0, "relation_status_none")
    public object NOFOLLOW : RelationStatus(1, "relation_status_nofollow")
    public object FOLLOW : RelationStatus(2, "relation_status_follow")
    public object FOLLOWED : RelationStatus(3, "relation_status_followed")
    public object MUTUAL_CONCERN : RelationStatus(4, "relation_status_mutual_concern")
    public object SPECIAL : RelationStatus(5, "relation_status_special")
    public class UNRECOGNIZED(value: Int) : RelationStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.RelationStatus> {
        public val values: List<bilibili.dynamic.gateway.RelationStatus> by lazy { listOf(NONE, NOFOLLOW, FOLLOW, FOLLOWED, MUTUAL_CONCERN, SPECIAL) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.RelationStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.RelationStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RelationStatus with name: $name")
    }
}

@pbandk.Export
public sealed class ReserveType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ReserveType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ReserveType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object RESERVE_NONE : ReserveType(0, "reserve_none")
    public object RESERVE_RECALL : ReserveType(1, "reserve_recall")
    public class UNRECOGNIZED(value: Int) : ReserveType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ReserveType> {
        public val values: List<bilibili.dynamic.gateway.ReserveType> by lazy { listOf(RESERVE_NONE, RESERVE_RECALL) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ReserveType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ReserveType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ReserveType with name: $name")
    }
}

@pbandk.Export
public sealed class ThreePointAttentionStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ThreePointAttentionStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ThreePointAttentionStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TP_NOT_ATTENTION : ThreePointAttentionStatus(0, "tp_not_attention")
    public object TP_ATTENTION : ThreePointAttentionStatus(1, "tp_attention")
    public class UNRECOGNIZED(value: Int) : ThreePointAttentionStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ThreePointAttentionStatus> {
        public val values: List<bilibili.dynamic.gateway.ThreePointAttentionStatus> by lazy { listOf(TP_NOT_ATTENTION, TP_ATTENTION) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ThreePointAttentionStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ThreePointAttentionStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ThreePointAttentionStatus with name: $name")
    }
}

@pbandk.Export
public sealed class ThreePointType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ThreePointType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ThreePointType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TP_NONE : ThreePointType(0, "tp_none")
    public object BACKGROUND : ThreePointType(1, "background")
    public object AUTO_PLAY : ThreePointType(2, "auto_play")
    public object SHARE : ThreePointType(3, "share")
    public object WAIT : ThreePointType(4, "wait")
    public object ATTENTION : ThreePointType(5, "attention")
    public object REPORT : ThreePointType(6, "report")
    public object DELETE : ThreePointType(7, "delete")
    public object DISLIKE : ThreePointType(8, "dislike")
    public object FAVORITE : ThreePointType(9, "favorite")
    public class UNRECOGNIZED(value: Int) : ThreePointType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ThreePointType> {
        public val values: List<bilibili.dynamic.gateway.ThreePointType> by lazy { listOf(TP_NONE, BACKGROUND, AUTO_PLAY, SHARE, WAIT, ATTENTION, REPORT, DELETE, DISLIKE, FAVORITE) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ThreePointType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ThreePointType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ThreePointType with name: $name")
    }
}

@pbandk.Export
public sealed class ThumbType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.ThumbType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ThumbType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CANCEL : ThumbType(0, "cancel")
    public object THUMB : ThumbType(1, "thumb")
    public class UNRECOGNIZED(value: Int) : ThumbType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.ThumbType> {
        public val values: List<bilibili.dynamic.gateway.ThumbType> by lazy { listOf(CANCEL, THUMB) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.ThumbType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.ThumbType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ThumbType with name: $name")
    }
}

@pbandk.Export
public sealed class UserItemType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.UserItemType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "UserItemType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : UserItemType(0, "user_item_type_none")
    public object LIVE : UserItemType(1, "user_item_type_live")
    public object LIVE_CUSTOM : UserItemType(2, "user_item_type_live_custom")
    public object NORMAL : UserItemType(3, "user_item_type_normal")
    public object EXTEND : UserItemType(4, "user_item_type_extend")
    public class UNRECOGNIZED(value: Int) : UserItemType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.UserItemType> {
        public val values: List<bilibili.dynamic.gateway.UserItemType> by lazy { listOf(NONE, LIVE, LIVE_CUSTOM, NORMAL, EXTEND) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.UserItemType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.UserItemType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No UserItemType with name: $name")
    }
}

@pbandk.Export
public sealed class VideoSubType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.VideoSubType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "VideoSubType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : VideoSubType(0, "VideoSubTypeNone")
    public object BANGUMI : VideoSubType(1, "VideoSubTypeBangumi")
    public object MOVIE : VideoSubType(2, "VideoSubTypeMovie")
    public object DOCUMENTARY : VideoSubType(3, "VideoSubTypeDocumentary")
    public object DOMESTIC : VideoSubType(4, "VideoSubTypeDomestic")
    public object TELEPLAY : VideoSubType(5, "VideoSubTypeTeleplay")
    public class UNRECOGNIZED(value: Int) : VideoSubType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.VideoSubType> {
        public val values: List<bilibili.dynamic.gateway.VideoSubType> by lazy { listOf(NONE, BANGUMI, MOVIE, DOCUMENTARY, DOMESTIC, TELEPLAY) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.VideoSubType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.VideoSubType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No VideoSubType with name: $name")
    }
}

@pbandk.Export
public sealed class VideoType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.VideoType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "VideoType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object GENERAL : VideoType(0, "video_type_general")
    public object DYNAMIC : VideoType(1, "video_type_dynamic")
    public object PLAYBACK : VideoType(2, "video_type_playback")
    public class UNRECOGNIZED(value: Int) : VideoType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.VideoType> {
        public val values: List<bilibili.dynamic.gateway.VideoType> by lazy { listOf(GENERAL, DYNAMIC, PLAYBACK) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.VideoType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.VideoType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No VideoType with name: $name")
    }
}

@pbandk.Export
public sealed class VoteStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.VoteStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "VoteStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NORMAL : VoteStatus(0, "normal")
    public object ANONYMOUS : VoteStatus(1, "anonymous")
    public class UNRECOGNIZED(value: Int) : VoteStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.VoteStatus> {
        public val values: List<bilibili.dynamic.gateway.VoteStatus> by lazy { listOf(NORMAL, ANONYMOUS) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.VoteStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.VoteStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No VoteStatus with name: $name")
    }
}

@pbandk.Export
public sealed class WeightType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.gateway.WeightType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "WeightType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object WEIGHT_NONE : WeightType(0, "weight_none")
    public object WEIGHT_DISLIKE : WeightType(1, "weight_dislike")
    public object WEIGHT_JUMP : WeightType(2, "weight_jump")
    public class UNRECOGNIZED(value: Int) : WeightType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.gateway.WeightType> {
        public val values: List<bilibili.dynamic.gateway.WeightType> by lazy { listOf(WEIGHT_NONE, WEIGHT_DISLIKE, WEIGHT_JUMP) }
        override fun fromValue(value: Int): bilibili.dynamic.gateway.WeightType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.gateway.WeightType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No WeightType with name: $name")
    }
}

@pbandk.Export
public data class AdParam(
    val adExtra: String = "",
    val requestId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdParam> {
        public val defaultInstance: bilibili.dynamic.gateway.AdParam by lazy { bilibili.dynamic.gateway.AdParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdParam = bilibili.dynamic.gateway.AdParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdParam",
            messageClass = bilibili.dynamic.gateway.AdParam::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.dynamic.gateway.AdParam::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "request_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "requestId",
                        value = bilibili.dynamic.gateway.AdParam::requestId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionCommon(
    val headText: String = "",
    val title: String = "",
    val imageUrl: String = "",
    val descText1: String = "",
    val descText2: String = "",
    val url: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    val headIcon: String = "",
    val style: bilibili.dynamic.gateway.ImageStyle = bilibili.dynamic.gateway.ImageStyle.fromValue(0),
    val type: String = "",
    val cardType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionCommon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionCommon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionCommon> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionCommon by lazy { bilibili.dynamic.gateway.AdditionCommon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionCommon = bilibili.dynamic.gateway.AdditionCommon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionCommon> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionCommon",
            messageClass = bilibili.dynamic.gateway.AdditionCommon::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headText",
                        value = bilibili.dynamic.gateway.AdditionCommon::headText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionCommon::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageUrl",
                        value = bilibili.dynamic.gateway.AdditionCommon::imageUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText1",
                        value = bilibili.dynamic.gateway.AdditionCommon::descText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText2",
                        value = bilibili.dynamic.gateway.AdditionCommon::descText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.AdditionCommon::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.AdditionCommon::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headIcon",
                        value = bilibili.dynamic.gateway.AdditionCommon::headIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ImageStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.gateway.AdditionCommon::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.AdditionCommon::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionCommon::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionEsport(
    val style: bilibili.dynamic.gateway.EspaceStyle = bilibili.dynamic.gateway.EspaceStyle.fromValue(0),
    val type: String = "",
    val cardType: String = "",
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class AdditionEsportMoba(additionEsportMoba: bilibili.dynamic.gateway.AdditionEsportMoba) : Item<bilibili.dynamic.gateway.AdditionEsportMoba>(additionEsportMoba)
    }

    val additionEsportMoba: bilibili.dynamic.gateway.AdditionEsportMoba?
        get() = (item as? Item.AdditionEsportMoba)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionEsport = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsport> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionEsport> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionEsport by lazy { bilibili.dynamic.gateway.AdditionEsport() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionEsport = bilibili.dynamic.gateway.AdditionEsport.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsport> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionEsport",
            messageClass = bilibili.dynamic.gateway.AdditionEsport::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.EspaceStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.gateway.AdditionEsport::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_esport_moba",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionEsportMoba.Companion),
                        oneofMember = true,
                        jsonName = "additionEsportMoba",
                        value = bilibili.dynamic.gateway.AdditionEsport::additionEsportMoba
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.AdditionEsport::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionEsport::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionEsportMoba(
    val headText: String = "",
    val title: String = "",
    val matchTeam: List<bilibili.dynamic.gateway.MatchTeam> = emptyList(),
    val additionEsportMobaStatus: bilibili.dynamic.gateway.AdditionEsportMobaStatus? = null,
    val uri: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    val subTitle: String = "",
    val type: String = "",
    val cardType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionEsportMoba = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMoba> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionEsportMoba> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionEsportMoba by lazy { bilibili.dynamic.gateway.AdditionEsportMoba() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionEsportMoba = bilibili.dynamic.gateway.AdditionEsportMoba.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMoba> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionEsportMoba",
            messageClass = bilibili.dynamic.gateway.AdditionEsportMoba::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headText",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::headText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "match_team",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.MatchTeam>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MatchTeam.Companion)),
                        jsonName = "matchTeam",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::matchTeam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_esport_moba_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionEsportMobaStatus.Companion),
                        jsonName = "additionEsportMobaStatus",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::additionEsportMobaStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionEsportMoba::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionEsportMobaStatus(
    val additionEsportMobaStatusDesc: List<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc> = emptyList(),
    val title: String = "",
    val status: Int = 0,
    val color: String = "",
    val nightColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionEsportMobaStatus = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMobaStatus> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionEsportMobaStatus> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionEsportMobaStatus by lazy { bilibili.dynamic.gateway.AdditionEsportMobaStatus() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionEsportMobaStatus = bilibili.dynamic.gateway.AdditionEsportMobaStatus.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMobaStatus> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionEsportMobaStatus",
            messageClass = bilibili.dynamic.gateway.AdditionEsportMobaStatus::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_esport_moba_status_desc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc.Companion)),
                        jsonName = "additionEsportMobaStatusDesc",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatus::additionEsportMobaStatusDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatus::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatus::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "color",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatus::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nightColor",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatus::nightColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionEsportMobaStatusDesc(
    val title: String = "",
    val color: String = "",
    val nightColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc by lazy { bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc",
            messageClass = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "color",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nightColor",
                        value = bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc::nightColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionGoods(
    val rcmdDesc: String = "",
    val goodsItems: List<bilibili.dynamic.gateway.GoodsItem> = emptyList(),
    val cardType: String = "",
    val icon: String = "",
    val uri: String = "",
    val sourceType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionGoods = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionGoods> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionGoods> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionGoods by lazy { bilibili.dynamic.gateway.AdditionGoods() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionGoods = bilibili.dynamic.gateway.AdditionGoods.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionGoods> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionGoods",
            messageClass = bilibili.dynamic.gateway.AdditionGoods::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_desc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmdDesc",
                        value = bilibili.dynamic.gateway.AdditionGoods::rcmdDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_items",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.GoodsItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.GoodsItem.Companion)),
                        jsonName = "goodsItems",
                        value = bilibili.dynamic.gateway.AdditionGoods::goodsItems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionGoods::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.AdditionGoods::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.AdditionGoods::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceType",
                        value = bilibili.dynamic.gateway.AdditionGoods::sourceType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionUP(
    val title: String = "",
    val descText1: bilibili.dynamic.gateway.HighlightText? = null,
    val descText2: String = "",
    val url: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    val cardType: String = "",
    val reserveTotal: Long = 0L,
    val actSkin: bilibili.dynamic.gateway.AdditionalActSkin? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionUP = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionUP> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionUP> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionUP by lazy { bilibili.dynamic.gateway.AdditionUP() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionUP = bilibili.dynamic.gateway.AdditionUP.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionUP> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionUP",
            messageClass = bilibili.dynamic.gateway.AdditionUP::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionUP::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.HighlightText.Companion),
                        jsonName = "descText1",
                        value = bilibili.dynamic.gateway.AdditionUP::descText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText2",
                        value = bilibili.dynamic.gateway.AdditionUP::descText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.AdditionUP::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.AdditionUP::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionUP::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_total",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveTotal",
                        value = bilibili.dynamic.gateway.AdditionUP::reserveTotal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "act_skin",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalActSkin.Companion),
                        jsonName = "actSkin",
                        value = bilibili.dynamic.gateway.AdditionUP::actSkin
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionUgc(
    val headText: String = "",
    val title: String = "",
    val cover: String = "",
    val descText1: String = "",
    val descText2: String = "",
    val uri: String = "",
    val duration: String = "",
    val lineFeed: Boolean = false,
    val cardType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionUgc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionUgc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionUgc> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionUgc by lazy { bilibili.dynamic.gateway.AdditionUgc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionUgc = bilibili.dynamic.gateway.AdditionUgc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionUgc> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionUgc",
            messageClass = bilibili.dynamic.gateway.AdditionUgc::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headText",
                        value = bilibili.dynamic.gateway.AdditionUgc::headText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionUgc::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.AdditionUgc::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText1",
                        value = bilibili.dynamic.gateway.AdditionUgc::descText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText2",
                        value = bilibili.dynamic.gateway.AdditionUgc::descText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.AdditionUgc::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "duration",
                        value = bilibili.dynamic.gateway.AdditionUgc::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "line_feed",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "lineFeed",
                        value = bilibili.dynamic.gateway.AdditionUgc::lineFeed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionUgc::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVote(
    val imageUrl: String = "",
    val title: String = "",
    val text1: String = "",
    val buttonText: String = "",
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVote = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVote> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVote> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVote by lazy { bilibili.dynamic.gateway.AdditionVote() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVote = bilibili.dynamic.gateway.AdditionVote.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVote> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVote",
            messageClass = bilibili.dynamic.gateway.AdditionVote::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageUrl",
                        value = bilibili.dynamic.gateway.AdditionVote::imageUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionVote::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text1",
                        value = bilibili.dynamic.gateway.AdditionVote::text1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonText",
                        value = bilibili.dynamic.gateway.AdditionVote::buttonText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.AdditionVote::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVote2(
    val additionVoteType: bilibili.dynamic.gateway.AdditionVoteType = bilibili.dynamic.gateway.AdditionVoteType.fromValue(0),
    val voteId: Long = 0L,
    val title: String = "",
    val label: String = "",
    val deadline: Long = 0L,
    val openText: String = "",
    val closeText: String = "",
    val votedText: String = "",
    val state: bilibili.dynamic.gateway.AdditionVoteState = bilibili.dynamic.gateway.AdditionVoteState.fromValue(0),
    val bizType: Int = 0,
    val total: Long = 0L,
    val cardType: String = "",
    val tips: String = "",
    val uri: String = "",
    val isVoted: Boolean = false,
    val choiceCnt: Int = 0,
    val defauleSelectShare: Boolean = false,
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class AdditionVoteWord(additionVoteWord: bilibili.dynamic.gateway.AdditionVoteWord) : Item<bilibili.dynamic.gateway.AdditionVoteWord>(additionVoteWord)
        public class AdditionVotePic(additionVotePic: bilibili.dynamic.gateway.AdditionVotePic) : Item<bilibili.dynamic.gateway.AdditionVotePic>(additionVotePic)
        public class AdditionVoteDefaule(additionVoteDefaule: bilibili.dynamic.gateway.AdditionVoteDefaule) : Item<bilibili.dynamic.gateway.AdditionVoteDefaule>(additionVoteDefaule)
    }

    val additionVoteWord: bilibili.dynamic.gateway.AdditionVoteWord?
        get() = (item as? Item.AdditionVoteWord)?.value
    val additionVotePic: bilibili.dynamic.gateway.AdditionVotePic?
        get() = (item as? Item.AdditionVotePic)?.value
    val additionVoteDefaule: bilibili.dynamic.gateway.AdditionVoteDefaule?
        get() = (item as? Item.AdditionVoteDefaule)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVote2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVote2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVote2> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVote2 by lazy { bilibili.dynamic.gateway.AdditionVote2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVote2 = bilibili.dynamic.gateway.AdditionVote2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVote2> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVote2",
            messageClass = bilibili.dynamic.gateway.AdditionVote2::class,
            messageCompanion = this,
            fields = buildList(20) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_vote_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionVoteType.Companion),
                        jsonName = "additionVoteType",
                        value = bilibili.dynamic.gateway.AdditionVote2::additionVoteType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "voteId",
                        value = bilibili.dynamic.gateway.AdditionVote2::voteId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionVote2::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.AdditionVote2::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "deadline",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "deadline",
                        value = bilibili.dynamic.gateway.AdditionVote2::deadline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_text",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openText",
                        value = bilibili.dynamic.gateway.AdditionVote2::openText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closeText",
                        value = bilibili.dynamic.gateway.AdditionVote2::closeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "voted_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "votedText",
                        value = bilibili.dynamic.gateway.AdditionVote2::votedText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionVoteState.Companion),
                        jsonName = "state",
                        value = bilibili.dynamic.gateway.AdditionVote2::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_vote_word",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVoteWord.Companion),
                        oneofMember = true,
                        jsonName = "additionVoteWord",
                        value = bilibili.dynamic.gateway.AdditionVote2::additionVoteWord
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_vote_pic",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVotePic.Companion),
                        oneofMember = true,
                        jsonName = "additionVotePic",
                        value = bilibili.dynamic.gateway.AdditionVote2::additionVotePic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_vote_defaule",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVoteDefaule.Companion),
                        oneofMember = true,
                        jsonName = "additionVoteDefaule",
                        value = bilibili.dynamic.gateway.AdditionVote2::additionVoteDefaule
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.dynamic.gateway.AdditionVote2::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.dynamic.gateway.AdditionVote2::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.AdditionVote2::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tips",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tips",
                        value = bilibili.dynamic.gateway.AdditionVote2::tips
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.AdditionVote2::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_voted",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isVoted",
                        value = bilibili.dynamic.gateway.AdditionVote2::isVoted
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "choice_cnt",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "choiceCnt",
                        value = bilibili.dynamic.gateway.AdditionVote2::choiceCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "defaule_select_share",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "defauleSelectShare",
                        value = bilibili.dynamic.gateway.AdditionVote2::defauleSelectShare
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVoteDefaule(
    val cover: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVoteDefaule = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteDefaule> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVoteDefaule> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVoteDefaule by lazy { bilibili.dynamic.gateway.AdditionVoteDefaule() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVoteDefaule = bilibili.dynamic.gateway.AdditionVoteDefaule.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteDefaule> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVoteDefaule",
            messageClass = bilibili.dynamic.gateway.AdditionVoteDefaule::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.AdditionVoteDefaule::cover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVotePic(
    val item: List<bilibili.dynamic.gateway.AdditionVotePicItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVotePic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVotePic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVotePic> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVotePic by lazy { bilibili.dynamic.gateway.AdditionVotePic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVotePic = bilibili.dynamic.gateway.AdditionVotePic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVotePic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVotePic",
            messageClass = bilibili.dynamic.gateway.AdditionVotePic::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.AdditionVotePicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVotePicItem.Companion)),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.AdditionVotePic::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVotePicItem(
    val optIdx: Int = 0,
    val cover: String = "",
    val isVote: Boolean = false,
    val total: Int = 0,
    val persent: Double = 0.0,
    val title: String = "",
    val isMaxOption: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVotePicItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVotePicItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVotePicItem> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVotePicItem by lazy { bilibili.dynamic.gateway.AdditionVotePicItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVotePicItem = bilibili.dynamic.gateway.AdditionVotePicItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVotePicItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVotePicItem",
            messageClass = bilibili.dynamic.gateway.AdditionVotePicItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opt_idx",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "optIdx",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::optIdx
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_vote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isVote",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::isVote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "persent",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "persent",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::persent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_max_option",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isMaxOption",
                        value = bilibili.dynamic.gateway.AdditionVotePicItem::isMaxOption
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVoteWord(
    val item: List<bilibili.dynamic.gateway.AdditionVoteWordItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVoteWord = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteWord> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVoteWord> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVoteWord by lazy { bilibili.dynamic.gateway.AdditionVoteWord() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVoteWord = bilibili.dynamic.gateway.AdditionVoteWord.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteWord> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVoteWord",
            messageClass = bilibili.dynamic.gateway.AdditionVoteWord::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.AdditionVoteWordItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVoteWordItem.Companion)),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.AdditionVoteWord::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionVoteWordItem(
    val optIdx: Int = 0,
    val title: String = "",
    val isVote: Boolean = false,
    val total: Int = 0,
    val persent: Double = 0.0,
    val isMaxOption: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionVoteWordItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteWordItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionVoteWordItem> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionVoteWordItem by lazy { bilibili.dynamic.gateway.AdditionVoteWordItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionVoteWordItem = bilibili.dynamic.gateway.AdditionVoteWordItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionVoteWordItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionVoteWordItem",
            messageClass = bilibili.dynamic.gateway.AdditionVoteWordItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opt_idx",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "optIdx",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::optIdx
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_vote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isVote",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::isVote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "persent",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "persent",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::persent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_max_option",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isMaxOption",
                        value = bilibili.dynamic.gateway.AdditionVoteWordItem::isMaxOption
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionalActSkin(
    val svga: String = "",
    val lastImage: String = "",
    val playTimes: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionalActSkin = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalActSkin> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionalActSkin> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionalActSkin by lazy { bilibili.dynamic.gateway.AdditionalActSkin() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionalActSkin = bilibili.dynamic.gateway.AdditionalActSkin.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalActSkin> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionalActSkin",
            messageClass = bilibili.dynamic.gateway.AdditionalActSkin::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "svga",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "svga",
                        value = bilibili.dynamic.gateway.AdditionalActSkin::svga
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_image",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lastImage",
                        value = bilibili.dynamic.gateway.AdditionalActSkin::lastImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_times",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playTimes",
                        value = bilibili.dynamic.gateway.AdditionalActSkin::playTimes
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionalButton(
    val type: bilibili.dynamic.gateway.AddButtonType = bilibili.dynamic.gateway.AddButtonType.fromValue(0),
    val jumpStyle: bilibili.dynamic.gateway.AdditionalButtonStyle? = null,
    val jumpUrl: String = "",
    val uncheck: bilibili.dynamic.gateway.AdditionalButtonStyle? = null,
    val check: bilibili.dynamic.gateway.AdditionalButtonStyle? = null,
    val status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0),
    val clickType: bilibili.dynamic.gateway.AdditionalButtonClickType = bilibili.dynamic.gateway.AdditionalButtonClickType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionalButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionalButton> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionalButton by lazy { bilibili.dynamic.gateway.AdditionalButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionalButton = bilibili.dynamic.gateway.AdditionalButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionalButton",
            messageClass = bilibili.dynamic.gateway.AdditionalButton::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AddButtonType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.AdditionalButton::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButtonStyle.Companion),
                        jsonName = "jumpStyle",
                        value = bilibili.dynamic.gateway.AdditionalButton::jumpStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.AdditionalButton::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uncheck",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButtonStyle.Companion),
                        jsonName = "uncheck",
                        value = bilibili.dynamic.gateway.AdditionalButton::uncheck
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButtonStyle.Companion),
                        jsonName = "check",
                        value = bilibili.dynamic.gateway.AdditionalButton::check
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionalButtonStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.AdditionalButton::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionalButtonClickType.Companion),
                        jsonName = "clickType",
                        value = bilibili.dynamic.gateway.AdditionalButton::clickType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionalButtonInteractive(
    val popups: String = "",
    val confirm: String = "",
    val cancel: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionalButtonInteractive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButtonInteractive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionalButtonInteractive> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionalButtonInteractive by lazy { bilibili.dynamic.gateway.AdditionalButtonInteractive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionalButtonInteractive = bilibili.dynamic.gateway.AdditionalButtonInteractive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButtonInteractive> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionalButtonInteractive",
            messageClass = bilibili.dynamic.gateway.AdditionalButtonInteractive::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "popups",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "popups",
                        value = bilibili.dynamic.gateway.AdditionalButtonInteractive::popups
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "confirm",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "confirm",
                        value = bilibili.dynamic.gateway.AdditionalButtonInteractive::confirm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cancel",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cancel",
                        value = bilibili.dynamic.gateway.AdditionalButtonInteractive::cancel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.AdditionalButtonInteractive::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionalButtonStyle(
    val icon: String = "",
    val text: String = "",
    val interactive: bilibili.dynamic.gateway.AdditionalButtonInteractive? = null,
    val bgStyle: bilibili.dynamic.gateway.AddButtonBgStyle = bilibili.dynamic.gateway.AddButtonBgStyle.fromValue(0),
    val toast: String = "",
    val disable: bilibili.dynamic.gateway.DisableState = bilibili.dynamic.gateway.DisableState.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionalButtonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButtonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionalButtonStyle> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionalButtonStyle by lazy { bilibili.dynamic.gateway.AdditionalButtonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionalButtonStyle = bilibili.dynamic.gateway.AdditionalButtonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalButtonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionalButtonStyle",
            messageClass = bilibili.dynamic.gateway.AdditionalButtonStyle::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interactive",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButtonInteractive.Companion),
                        jsonName = "interactive",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::interactive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AddButtonBgStyle.Companion),
                        jsonName = "bgStyle",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::bgStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DisableState.Companion),
                        jsonName = "disable",
                        value = bilibili.dynamic.gateway.AdditionalButtonStyle::disable
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AdditionalPGC(
    val headText: String = "",
    val title: String = "",
    val imageUrl: String = "",
    val descText1: String = "",
    val descText2: String = "",
    val url: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    val headIcon: String = "",
    val style: bilibili.dynamic.gateway.ImageStyle = bilibili.dynamic.gateway.ImageStyle.fromValue(0),
    val type: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.AdditionalPGC = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalPGC> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.AdditionalPGC> {
        public val defaultInstance: bilibili.dynamic.gateway.AdditionalPGC by lazy { bilibili.dynamic.gateway.AdditionalPGC() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.AdditionalPGC = bilibili.dynamic.gateway.AdditionalPGC.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.AdditionalPGC> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.AdditionalPGC",
            messageClass = bilibili.dynamic.gateway.AdditionalPGC::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headText",
                        value = bilibili.dynamic.gateway.AdditionalPGC::headText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.AdditionalPGC::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageUrl",
                        value = bilibili.dynamic.gateway.AdditionalPGC::imageUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText1",
                        value = bilibili.dynamic.gateway.AdditionalPGC::descText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descText2",
                        value = bilibili.dynamic.gateway.AdditionalPGC::descText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.AdditionalPGC::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.AdditionalPGC::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head_icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "headIcon",
                        value = bilibili.dynamic.gateway.AdditionalPGC::headIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ImageStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.gateway.AdditionalPGC::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.AdditionalPGC::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardVideoDynList(
    val list: List<bilibili.dynamic.gateway.DynamicItem> = emptyList(),
    val updateNum: Long = 0L,
    val historyOffset: String = "",
    val updateBaseline: String = "",
    val hasMore: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.CardVideoDynList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoDynList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.CardVideoDynList> {
        public val defaultInstance: bilibili.dynamic.gateway.CardVideoDynList by lazy { bilibili.dynamic.gateway.CardVideoDynList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.CardVideoDynList = bilibili.dynamic.gateway.CardVideoDynList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoDynList> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.CardVideoDynList",
            messageClass = bilibili.dynamic.gateway.CardVideoDynList::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.DynamicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.CardVideoDynList::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_num",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "updateNum",
                        value = bilibili.dynamic.gateway.CardVideoDynList::updateNum
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_offset",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "historyOffset",
                        value = bilibili.dynamic.gateway.CardVideoDynList::historyOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_baseline",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "updateBaseline",
                        value = bilibili.dynamic.gateway.CardVideoDynList::updateBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.gateway.CardVideoDynList::hasMore
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardVideoFollowList(
    val viewAllLink: String = "",
    val list: List<bilibili.dynamic.gateway.FollowListItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.CardVideoFollowList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoFollowList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.CardVideoFollowList> {
        public val defaultInstance: bilibili.dynamic.gateway.CardVideoFollowList by lazy { bilibili.dynamic.gateway.CardVideoFollowList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.CardVideoFollowList = bilibili.dynamic.gateway.CardVideoFollowList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoFollowList> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.CardVideoFollowList",
            messageClass = bilibili.dynamic.gateway.CardVideoFollowList::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view_all_link",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "viewAllLink",
                        value = bilibili.dynamic.gateway.CardVideoFollowList::viewAllLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.FollowListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.FollowListItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.CardVideoFollowList::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardVideoUpList(
    val title: String = "",
    val list: List<bilibili.dynamic.gateway.UpListItem> = emptyList(),
    val footprint: String = "",
    val showLiveNum: Int = 0,
    val moreLabel: bilibili.dynamic.gateway.UpListMoreLabel? = null,
    val titleSwitch: Int = 0,
    val showMoreLabel: Boolean = false,
    val showInPersonal: Boolean = false,
    val showMoreButton: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.CardVideoUpList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoUpList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.CardVideoUpList> {
        public val defaultInstance: bilibili.dynamic.gateway.CardVideoUpList by lazy { bilibili.dynamic.gateway.CardVideoUpList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.CardVideoUpList = bilibili.dynamic.gateway.CardVideoUpList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CardVideoUpList> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.CardVideoUpList",
            messageClass = bilibili.dynamic.gateway.CardVideoUpList::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.CardVideoUpList::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.UpListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UpListItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.CardVideoUpList::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "footprint",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "footprint",
                        value = bilibili.dynamic.gateway.CardVideoUpList::footprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_live_num",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showLiveNum",
                        value = bilibili.dynamic.gateway.CardVideoUpList::showLiveNum
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_label",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UpListMoreLabel.Companion),
                        jsonName = "moreLabel",
                        value = bilibili.dynamic.gateway.CardVideoUpList::moreLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_switch",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "titleSwitch",
                        value = bilibili.dynamic.gateway.CardVideoUpList::titleSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_more_label",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showMoreLabel",
                        value = bilibili.dynamic.gateway.CardVideoUpList::showMoreLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_in_personal",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showInPersonal",
                        value = bilibili.dynamic.gateway.CardVideoUpList::showInPersonal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_more_button",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showMoreButton",
                        value = bilibili.dynamic.gateway.CardVideoUpList::showMoreButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CmtShowItem(
    val uid: Long = 0L,
    val uname: String = "",
    val uri: String = "",
    val comment: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.CmtShowItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CmtShowItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.CmtShowItem> {
        public val defaultInstance: bilibili.dynamic.gateway.CmtShowItem by lazy { bilibili.dynamic.gateway.CmtShowItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.CmtShowItem = bilibili.dynamic.gateway.CmtShowItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.CmtShowItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.CmtShowItem",
            messageClass = bilibili.dynamic.gateway.CmtShowItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.CmtShowItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uname",
                        value = bilibili.dynamic.gateway.CmtShowItem::uname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.CmtShowItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comment",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "comment",
                        value = bilibili.dynamic.gateway.CmtShowItem::comment
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DecoCardFan(
    val isFan: Int = 0,
    val number: Int = 0,
    val numberStr: String = "",
    val color: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DecoCardFan = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DecoCardFan> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DecoCardFan> {
        public val defaultInstance: bilibili.dynamic.gateway.DecoCardFan by lazy { bilibili.dynamic.gateway.DecoCardFan() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DecoCardFan = bilibili.dynamic.gateway.DecoCardFan.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DecoCardFan> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DecoCardFan",
            messageClass = bilibili.dynamic.gateway.DecoCardFan::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_fan",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFan",
                        value = bilibili.dynamic.gateway.DecoCardFan::isFan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "number",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "number",
                        value = bilibili.dynamic.gateway.DecoCardFan::number
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "number_str",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "numberStr",
                        value = bilibili.dynamic.gateway.DecoCardFan::numberStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "color",
                        value = bilibili.dynamic.gateway.DecoCardFan::color
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DecorateCard(
    val id: Long = 0L,
    val cardUrl: String = "",
    val jumpUrl: String = "",
    val fan: bilibili.dynamic.gateway.DecoCardFan? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DecorateCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DecorateCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DecorateCard> {
        public val defaultInstance: bilibili.dynamic.gateway.DecorateCard by lazy { bilibili.dynamic.gateway.DecorateCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DecorateCard = bilibili.dynamic.gateway.DecorateCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DecorateCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DecorateCard",
            messageClass = bilibili.dynamic.gateway.DecorateCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.DecorateCard::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardUrl",
                        value = bilibili.dynamic.gateway.DecorateCard::cardUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.DecorateCard::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fan",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DecoCardFan.Companion),
                        jsonName = "fan",
                        value = bilibili.dynamic.gateway.DecorateCard::fan
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Description(
    val text: String = "",
    val type: bilibili.dynamic.gateway.DescType = bilibili.dynamic.gateway.DescType.fromValue(0),
    val uri: String = "",
    val emojiType: bilibili.dynamic.gateway.EmojiType = bilibili.dynamic.gateway.EmojiType.fromValue(0),
    val goodsType: String = "",
    val iconUrl: String = "",
    val iconName: String = "",
    val rid: String = "",
    val goods: bilibili.dynamic.gateway.ModuleDescGoods? = null,
    val origText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Description = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Description> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Description> {
        public val defaultInstance: bilibili.dynamic.gateway.Description by lazy { bilibili.dynamic.gateway.Description() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Description = bilibili.dynamic.gateway.Description.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Description> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Description",
            messageClass = bilibili.dynamic.gateway.Description::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.Description::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DescType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.Description::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.Description::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "emoji_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.EmojiType.Companion),
                        jsonName = "emojiType",
                        value = bilibili.dynamic.gateway.Description::emojiType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goodsType",
                        value = bilibili.dynamic.gateway.Description::goodsType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrl",
                        value = bilibili.dynamic.gateway.Description::iconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_name",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconName",
                        value = bilibili.dynamic.gateway.Description::iconName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rid",
                        value = bilibili.dynamic.gateway.Description::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleDescGoods.Companion),
                        jsonName = "goods",
                        value = bilibili.dynamic.gateway.Description::goods
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_text",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origText",
                        value = bilibili.dynamic.gateway.Description::origText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dimension(
    val height: Long = 0L,
    val width: Long = 0L,
    val rotate: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Dimension = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Dimension> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Dimension> {
        public val defaultInstance: bilibili.dynamic.gateway.Dimension by lazy { bilibili.dynamic.gateway.Dimension() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Dimension = bilibili.dynamic.gateway.Dimension.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Dimension> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Dimension",
            messageClass = bilibili.dynamic.gateway.Dimension::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "height",
                        value = bilibili.dynamic.gateway.Dimension::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "width",
                        value = bilibili.dynamic.gateway.Dimension::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rotate",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rotate",
                        value = bilibili.dynamic.gateway.Dimension::rotate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAdditionCommonFollowReply(
    val status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAdditionCommonFollowReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAdditionCommonFollowReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAdditionCommonFollowReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAdditionCommonFollowReply by lazy { bilibili.dynamic.gateway.DynAdditionCommonFollowReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAdditionCommonFollowReply = bilibili.dynamic.gateway.DynAdditionCommonFollowReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAdditionCommonFollowReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAdditionCommonFollowReply",
            messageClass = bilibili.dynamic.gateway.DynAdditionCommonFollowReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionalButtonStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.DynAdditionCommonFollowReply::status
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAdditionCommonFollowReq(
    val status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0),
    val dynId: String = "",
    val cardType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAdditionCommonFollowReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAdditionCommonFollowReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAdditionCommonFollowReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAdditionCommonFollowReq by lazy { bilibili.dynamic.gateway.DynAdditionCommonFollowReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAdditionCommonFollowReq = bilibili.dynamic.gateway.DynAdditionCommonFollowReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAdditionCommonFollowReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAdditionCommonFollowReq",
            messageClass = bilibili.dynamic.gateway.DynAdditionCommonFollowReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionalButtonStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.DynAdditionCommonFollowReq::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.gateway.DynAdditionCommonFollowReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.DynAdditionCommonFollowReq::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAllPersonalReply(
    val list: List<bilibili.dynamic.gateway.DynamicItem> = emptyList(),
    val offset: String = "",
    val hasMore: Boolean = false,
    val readOffset: String = "",
    val relation: bilibili.dynamic.gateway.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAllPersonalReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllPersonalReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAllPersonalReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAllPersonalReply by lazy { bilibili.dynamic.gateway.DynAllPersonalReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAllPersonalReply = bilibili.dynamic.gateway.DynAllPersonalReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllPersonalReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAllPersonalReply",
            messageClass = bilibili.dynamic.gateway.DynAllPersonalReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.DynamicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.DynAllPersonalReply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynAllPersonalReply::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.gateway.DynAllPersonalReply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_offset",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "readOffset",
                        value = bilibili.dynamic.gateway.DynAllPersonalReply::readOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.dynamic.gateway.DynAllPersonalReply::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAllPersonalReq(
    val hostUid: Long = 0L,
    val offset: String = "",
    val page: Int = 0,
    val isPreload: Int = 0,
    val playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null,
    val localTime: Int = 0,
    val footprint: String = "",
    val from: String = "",
    val playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAllPersonalReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllPersonalReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAllPersonalReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAllPersonalReq by lazy { bilibili.dynamic.gateway.DynAllPersonalReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAllPersonalReq = bilibili.dynamic.gateway.DynAllPersonalReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllPersonalReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAllPersonalReq",
            messageClass = bilibili.dynamic.gateway.DynAllPersonalReq::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hostUid",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::hostUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preload",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPreload",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::isPreload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playurl_param",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayurlParam.Companion),
                        jsonName = "playurlParam",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::playurlParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "footprint",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "footprint",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::footprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.dynamic.gateway.DynAllPersonalReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAllReply(
    val dynamicList: bilibili.dynamic.gateway.DynamicList? = null,
    val upList: bilibili.dynamic.gateway.CardVideoUpList? = null,
    val topicList: bilibili.dynamic.gateway.TopicList? = null,
    val unfollow: bilibili.dynamic.gateway.Unfollow? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAllReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAllReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAllReply by lazy { bilibili.dynamic.gateway.DynAllReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAllReply = bilibili.dynamic.gateway.DynAllReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAllReply",
            messageClass = bilibili.dynamic.gateway.DynAllReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicList.Companion),
                        jsonName = "dynamicList",
                        value = bilibili.dynamic.gateway.DynAllReply::dynamicList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.CardVideoUpList.Companion),
                        jsonName = "upList",
                        value = bilibili.dynamic.gateway.DynAllReply::upList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.TopicList.Companion),
                        jsonName = "topicList",
                        value = bilibili.dynamic.gateway.DynAllReply::topicList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Unfollow.Companion),
                        jsonName = "unfollow",
                        value = bilibili.dynamic.gateway.DynAllReply::unfollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAllReq(
    val updateBaseline: String = "",
    val offset: String = "",
    val page: Int = 0,
    val refreshType: bilibili.dynamic.gateway.Refresh = bilibili.dynamic.gateway.Refresh.fromValue(0),
    val playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null,
    val assistBaseline: String = "",
    val localTime: Int = 0,
    val rcmdUpsParam: bilibili.dynamic.gateway.RcmdUPsParam? = null,
    val adParam: bilibili.dynamic.gateway.AdParam? = null,
    val coldStart: Int = 0,
    val from: String = "",
    val playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAllReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAllReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAllReq by lazy { bilibili.dynamic.gateway.DynAllReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAllReq = bilibili.dynamic.gateway.DynAllReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAllReq",
            messageClass = bilibili.dynamic.gateway.DynAllReq::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_baseline",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "updateBaseline",
                        value = bilibili.dynamic.gateway.DynAllReq::updateBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynAllReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.gateway.DynAllReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.Refresh.Companion),
                        jsonName = "refreshType",
                        value = bilibili.dynamic.gateway.DynAllReq::refreshType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playurl_param",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayurlParam.Companion),
                        jsonName = "playurlParam",
                        value = bilibili.dynamic.gateway.DynAllReq::playurlParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "assist_baseline",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "assistBaseline",
                        value = bilibili.dynamic.gateway.DynAllReq::assistBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.dynamic.gateway.DynAllReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_ups_param",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.RcmdUPsParam.Companion),
                        jsonName = "rcmdUpsParam",
                        value = bilibili.dynamic.gateway.DynAllReq::rcmdUpsParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_param",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdParam.Companion),
                        jsonName = "adParam",
                        value = bilibili.dynamic.gateway.DynAllReq::adParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cold_start",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coldStart",
                        value = bilibili.dynamic.gateway.DynAllReq::coldStart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.gateway.DynAllReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.dynamic.gateway.DynAllReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynAllUpdOffsetReq(
    val hostUid: Long = 0L,
    val readOffset: String = "",
    val footprint: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynAllUpdOffsetReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllUpdOffsetReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynAllUpdOffsetReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynAllUpdOffsetReq by lazy { bilibili.dynamic.gateway.DynAllUpdOffsetReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynAllUpdOffsetReq = bilibili.dynamic.gateway.DynAllUpdOffsetReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynAllUpdOffsetReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynAllUpdOffsetReq",
            messageClass = bilibili.dynamic.gateway.DynAllUpdOffsetReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hostUid",
                        value = bilibili.dynamic.gateway.DynAllUpdOffsetReq::hostUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "readOffset",
                        value = bilibili.dynamic.gateway.DynAllUpdOffsetReq::readOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "footprint",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "footprint",
                        value = bilibili.dynamic.gateway.DynAllUpdOffsetReq::footprint
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynDetailReply(
    val item: bilibili.dynamic.gateway.DynamicItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynDetailReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynDetailReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynDetailReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynDetailReply by lazy { bilibili.dynamic.gateway.DynDetailReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynDetailReply = bilibili.dynamic.gateway.DynDetailReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynDetailReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynDetailReply",
            messageClass = bilibili.dynamic.gateway.DynDetailReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.DynDetailReply::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynDetailsReq(
    val dynamicIds: String = "",
    val playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null,
    val localTime: Int = 0,
    val playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynDetailsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynDetailsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynDetailsReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynDetailsReq by lazy { bilibili.dynamic.gateway.DynDetailsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynDetailsReq = bilibili.dynamic.gateway.DynDetailsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynDetailsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynDetailsReq",
            messageClass = bilibili.dynamic.gateway.DynDetailsReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_ids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicIds",
                        value = bilibili.dynamic.gateway.DynDetailsReq::dynamicIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playurl_param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayurlParam.Companion),
                        jsonName = "playurlParam",
                        value = bilibili.dynamic.gateway.DynDetailsReq::playurlParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.dynamic.gateway.DynDetailsReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.dynamic.gateway.DynDetailsReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynFakeCardReply(
    val item: bilibili.dynamic.gateway.DynamicItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynFakeCardReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynFakeCardReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynFakeCardReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynFakeCardReply by lazy { bilibili.dynamic.gateway.DynFakeCardReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynFakeCardReply = bilibili.dynamic.gateway.DynFakeCardReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynFakeCardReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynFakeCardReply",
            messageClass = bilibili.dynamic.gateway.DynFakeCardReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.DynFakeCardReply::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynFakeCardReq(
    val content: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynFakeCardReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynFakeCardReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynFakeCardReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynFakeCardReq by lazy { bilibili.dynamic.gateway.DynFakeCardReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynFakeCardReq = bilibili.dynamic.gateway.DynFakeCardReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynFakeCardReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynFakeCardReq",
            messageClass = bilibili.dynamic.gateway.DynFakeCardReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.dynamic.gateway.DynFakeCardReq::content
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynMixUpListViewMoreReply(
    val items: List<bilibili.dynamic.gateway.MixUpListItem> = emptyList(),
    val searchDefaultText: String = "",
    val sortTypes: List<bilibili.dynamic.gateway.SortType> = emptyList(),
    val showMoreSortTypes: Boolean = false,
    val defaultSortType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynMixUpListViewMoreReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynMixUpListViewMoreReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynMixUpListViewMoreReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynMixUpListViewMoreReply by lazy { bilibili.dynamic.gateway.DynMixUpListViewMoreReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynMixUpListViewMoreReply = bilibili.dynamic.gateway.DynMixUpListViewMoreReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynMixUpListViewMoreReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynMixUpListViewMoreReply",
            messageClass = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.MixUpListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MixUpListItem.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "search_default_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "searchDefaultText",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::searchDefaultText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_types",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.SortType>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.SortType.Companion)),
                        jsonName = "sortTypes",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::sortTypes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_more_sort_types",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showMoreSortTypes",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::showMoreSortTypes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_sort_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "defaultSortType",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReply::defaultSortType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynMixUpListViewMoreReq(
    val sortType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynMixUpListViewMoreReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynMixUpListViewMoreReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynMixUpListViewMoreReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynMixUpListViewMoreReq by lazy { bilibili.dynamic.gateway.DynMixUpListViewMoreReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynMixUpListViewMoreReq = bilibili.dynamic.gateway.DynMixUpListViewMoreReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynMixUpListViewMoreReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynMixUpListViewMoreReq",
            messageClass = bilibili.dynamic.gateway.DynMixUpListViewMoreReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sortType",
                        value = bilibili.dynamic.gateway.DynMixUpListViewMoreReq::sortType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynRcmdUpExchangeReply(
    val unfollow: bilibili.dynamic.gateway.Unfollow? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynRcmdUpExchangeReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynRcmdUpExchangeReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynRcmdUpExchangeReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynRcmdUpExchangeReply by lazy { bilibili.dynamic.gateway.DynRcmdUpExchangeReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynRcmdUpExchangeReply = bilibili.dynamic.gateway.DynRcmdUpExchangeReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynRcmdUpExchangeReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynRcmdUpExchangeReply",
            messageClass = bilibili.dynamic.gateway.DynRcmdUpExchangeReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Unfollow.Companion),
                        jsonName = "unfollow",
                        value = bilibili.dynamic.gateway.DynRcmdUpExchangeReply::unfollow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynRcmdUpExchangeReq(
    val uid: Long = 0L,
    val dislikeTs: Long = 0L,
    val from: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynRcmdUpExchangeReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynRcmdUpExchangeReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynRcmdUpExchangeReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynRcmdUpExchangeReq by lazy { bilibili.dynamic.gateway.DynRcmdUpExchangeReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynRcmdUpExchangeReq = bilibili.dynamic.gateway.DynRcmdUpExchangeReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynRcmdUpExchangeReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynRcmdUpExchangeReq",
            messageClass = bilibili.dynamic.gateway.DynRcmdUpExchangeReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.DynRcmdUpExchangeReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislikeTs",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dislikeTs",
                        value = bilibili.dynamic.gateway.DynRcmdUpExchangeReq::dislikeTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.gateway.DynRcmdUpExchangeReq::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynThumbReq(
    val uid: Long = 0L,
    val dynId: String = "",
    val dynType: Long = 0L,
    val rid: String = "",
    val type: bilibili.dynamic.gateway.ThumbType = bilibili.dynamic.gateway.ThumbType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynThumbReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynThumbReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynThumbReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynThumbReq by lazy { bilibili.dynamic.gateway.DynThumbReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynThumbReq = bilibili.dynamic.gateway.DynThumbReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynThumbReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynThumbReq",
            messageClass = bilibili.dynamic.gateway.DynThumbReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.DynThumbReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.gateway.DynThumbReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.gateway.DynThumbReq::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rid",
                        value = bilibili.dynamic.gateway.DynThumbReq::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ThumbType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.DynThumbReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoPersonalReply(
    val list: List<bilibili.dynamic.gateway.DynamicItem> = emptyList(),
    val offset: String = "",
    val hasMore: Boolean = false,
    val readOffset: String = "",
    val relation: bilibili.dynamic.gateway.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVideoPersonalReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoPersonalReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVideoPersonalReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVideoPersonalReply by lazy { bilibili.dynamic.gateway.DynVideoPersonalReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVideoPersonalReply = bilibili.dynamic.gateway.DynVideoPersonalReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoPersonalReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVideoPersonalReply",
            messageClass = bilibili.dynamic.gateway.DynVideoPersonalReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.DynamicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReply::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_offset",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "readOffset",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReply::readOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReply::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoPersonalReq(
    val hostUid: Long = 0L,
    val offset: String = "",
    val page: Int = 0,
    val isPreload: Int = 0,
    val playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null,
    val localTime: Int = 0,
    val footprint: String = "",
    val from: String = "",
    val playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVideoPersonalReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoPersonalReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVideoPersonalReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVideoPersonalReq by lazy { bilibili.dynamic.gateway.DynVideoPersonalReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVideoPersonalReq = bilibili.dynamic.gateway.DynVideoPersonalReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoPersonalReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVideoPersonalReq",
            messageClass = bilibili.dynamic.gateway.DynVideoPersonalReq::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hostUid",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::hostUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preload",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPreload",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::isPreload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playurl_param",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayurlParam.Companion),
                        jsonName = "playurlParam",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::playurlParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "footprint",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "footprint",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::footprint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.dynamic.gateway.DynVideoPersonalReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoReply(
    val dynamicList: bilibili.dynamic.gateway.CardVideoDynList? = null,
    val videoUpList: bilibili.dynamic.gateway.CardVideoUpList? = null,
    val videoFollowList: bilibili.dynamic.gateway.CardVideoFollowList? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVideoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVideoReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVideoReply by lazy { bilibili.dynamic.gateway.DynVideoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVideoReply = bilibili.dynamic.gateway.DynVideoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVideoReply",
            messageClass = bilibili.dynamic.gateway.DynVideoReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.CardVideoDynList.Companion),
                        jsonName = "dynamicList",
                        value = bilibili.dynamic.gateway.DynVideoReply::dynamicList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_up_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.CardVideoUpList.Companion),
                        jsonName = "videoUpList",
                        value = bilibili.dynamic.gateway.DynVideoReply::videoUpList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_follow_list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.CardVideoFollowList.Companion),
                        jsonName = "videoFollowList",
                        value = bilibili.dynamic.gateway.DynVideoReply::videoFollowList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoReq(
    val updateBaseline: String = "",
    val offset: String = "",
    val page: Int = 0,
    val refreshType: bilibili.dynamic.gateway.Refresh = bilibili.dynamic.gateway.Refresh.fromValue(0),
    val playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null,
    val assistBaseline: String = "",
    val localTime: Int = 0,
    val from: String = "",
    val playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVideoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVideoReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVideoReq by lazy { bilibili.dynamic.gateway.DynVideoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVideoReq = bilibili.dynamic.gateway.DynVideoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVideoReq",
            messageClass = bilibili.dynamic.gateway.DynVideoReq::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_baseline",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "updateBaseline",
                        value = bilibili.dynamic.gateway.DynVideoReq::updateBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.dynamic.gateway.DynVideoReq::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.gateway.DynVideoReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "refresh_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.Refresh.Companion),
                        jsonName = "refreshType",
                        value = bilibili.dynamic.gateway.DynVideoReq::refreshType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playurl_param",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayurlParam.Companion),
                        jsonName = "playurlParam",
                        value = bilibili.dynamic.gateway.DynVideoReq::playurlParam
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "assist_baseline",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "assistBaseline",
                        value = bilibili.dynamic.gateway.DynVideoReq::assistBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_time",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "localTime",
                        value = bilibili.dynamic.gateway.DynVideoReq::localTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.gateway.DynVideoReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.dynamic.gateway.DynVideoReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVideoUpdOffsetReq(
    val hostUid: Long = 0L,
    val readOffset: String = "",
    val footprint: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVideoUpdOffsetReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoUpdOffsetReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVideoUpdOffsetReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVideoUpdOffsetReq by lazy { bilibili.dynamic.gateway.DynVideoUpdOffsetReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVideoUpdOffsetReq = bilibili.dynamic.gateway.DynVideoUpdOffsetReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVideoUpdOffsetReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVideoUpdOffsetReq",
            messageClass = bilibili.dynamic.gateway.DynVideoUpdOffsetReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "host_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "hostUid",
                        value = bilibili.dynamic.gateway.DynVideoUpdOffsetReq::hostUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "read_offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "readOffset",
                        value = bilibili.dynamic.gateway.DynVideoUpdOffsetReq::readOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "footprint",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "footprint",
                        value = bilibili.dynamic.gateway.DynVideoUpdOffsetReq::footprint
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVoteReply(
    val item: bilibili.dynamic.gateway.AdditionVote2? = null,
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVoteReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVoteReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVoteReply> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVoteReply by lazy { bilibili.dynamic.gateway.DynVoteReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVoteReply = bilibili.dynamic.gateway.DynVoteReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVoteReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVoteReply",
            messageClass = bilibili.dynamic.gateway.DynVoteReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVote2.Companion),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.DynVoteReply::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.gateway.DynVoteReply::toast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynVoteReq(
    val voteId: Long = 0L,
    val votes: List<Long> = emptyList(),
    val status: bilibili.dynamic.gateway.VoteStatus = bilibili.dynamic.gateway.VoteStatus.fromValue(0),
    val dynamicId: String = "",
    val share: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynVoteReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVoteReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynVoteReq> {
        public val defaultInstance: bilibili.dynamic.gateway.DynVoteReq by lazy { bilibili.dynamic.gateway.DynVoteReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynVoteReq = bilibili.dynamic.gateway.DynVoteReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynVoteReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynVoteReq",
            messageClass = bilibili.dynamic.gateway.DynVoteReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "voteId",
                        value = bilibili.dynamic.gateway.DynVoteReq::voteId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "votes",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "votes",
                        value = bilibili.dynamic.gateway.DynVoteReq::votes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.VoteStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.DynVoteReq::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicId",
                        value = bilibili.dynamic.gateway.DynVoteReq::dynamicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "share",
                        value = bilibili.dynamic.gateway.DynVoteReq::share
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicItem(
    val cardType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0),
    val itemType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0),
    val modules: List<bilibili.dynamic.gateway.Module> = emptyList(),
    val extend: bilibili.dynamic.gateway.Extend? = null,
    val hasFold: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynamicItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynamicItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynamicItem> {
        public val defaultInstance: bilibili.dynamic.gateway.DynamicItem by lazy { bilibili.dynamic.gateway.DynamicItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynamicItem = bilibili.dynamic.gateway.DynamicItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynamicItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynamicItem",
            messageClass = bilibili.dynamic.gateway.DynamicItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynamicType.Companion),
                        jsonName = "cardType",
                        value = bilibili.dynamic.gateway.DynamicItem::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynamicType.Companion),
                        jsonName = "itemType",
                        value = bilibili.dynamic.gateway.DynamicItem::itemType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "modules",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.Module>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Module.Companion)),
                        jsonName = "modules",
                        value = bilibili.dynamic.gateway.DynamicItem::modules
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extend",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Extend.Companion),
                        jsonName = "extend",
                        value = bilibili.dynamic.gateway.DynamicItem::extend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_fold",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hasFold",
                        value = bilibili.dynamic.gateway.DynamicItem::hasFold
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicList(
    val list: List<bilibili.dynamic.gateway.DynamicItem> = emptyList(),
    val updateNum: Long = 0L,
    val historyOffset: String = "",
    val updateBaseline: String = "",
    val hasMore: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.DynamicList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynamicList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.DynamicList> {
        public val defaultInstance: bilibili.dynamic.gateway.DynamicList by lazy { bilibili.dynamic.gateway.DynamicList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.DynamicList = bilibili.dynamic.gateway.DynamicList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.DynamicList> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.DynamicList",
            messageClass = bilibili.dynamic.gateway.DynamicList::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.DynamicItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.DynamicList::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_num",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "updateNum",
                        value = bilibili.dynamic.gateway.DynamicList::updateNum
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_offset",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "historyOffset",
                        value = bilibili.dynamic.gateway.DynamicList::historyOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "update_baseline",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "updateBaseline",
                        value = bilibili.dynamic.gateway.DynamicList::updateBaseline
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.gateway.DynamicList::hasMore
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoCommon(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    val poiType: Int = 0,
    val type: bilibili.dynamic.gateway.DynExtendType = bilibili.dynamic.gateway.DynExtendType.fromValue(0),
    val subModule: String = "",
    val actionText: String = "",
    val actionUrl: String = "",
    val rid: Long = 0L,
    val isShowLight: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoCommon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoCommon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoCommon> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoCommon by lazy { bilibili.dynamic.gateway.ExtInfoCommon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoCommon = bilibili.dynamic.gateway.ExtInfoCommon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoCommon> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoCommon",
            messageClass = bilibili.dynamic.gateway.ExtInfoCommon::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "poiType",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::poiType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynExtendType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_module",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subModule",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::subModule
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "actionText",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::actionText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action_url",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "actionUrl",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::actionUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_show_light",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isShowLight",
                        value = bilibili.dynamic.gateway.ExtInfoCommon::isShowLight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoGame(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoGame = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoGame> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoGame> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoGame by lazy { bilibili.dynamic.gateway.ExtInfoGame() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoGame = bilibili.dynamic.gateway.ExtInfoGame.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoGame> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoGame",
            messageClass = bilibili.dynamic.gateway.ExtInfoGame::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ExtInfoGame::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtInfoGame::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ExtInfoGame::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoHot(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoHot = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoHot> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoHot> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoHot by lazy { bilibili.dynamic.gateway.ExtInfoHot() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoHot = bilibili.dynamic.gateway.ExtInfoHot.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoHot> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoHot",
            messageClass = bilibili.dynamic.gateway.ExtInfoHot::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ExtInfoHot::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtInfoHot::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ExtInfoHot::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoLBS(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    val poiType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoLBS = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoLBS> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoLBS> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoLBS by lazy { bilibili.dynamic.gateway.ExtInfoLBS() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoLBS = bilibili.dynamic.gateway.ExtInfoLBS.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoLBS> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoLBS",
            messageClass = bilibili.dynamic.gateway.ExtInfoLBS::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ExtInfoLBS::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtInfoLBS::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ExtInfoLBS::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "poiType",
                        value = bilibili.dynamic.gateway.ExtInfoLBS::poiType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoOGV(
    val infoOgv: List<bilibili.dynamic.gateway.InfoOGV> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoOGV = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoOGV> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoOGV> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoOGV by lazy { bilibili.dynamic.gateway.ExtInfoOGV() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoOGV = bilibili.dynamic.gateway.ExtInfoOGV.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoOGV> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoOGV",
            messageClass = bilibili.dynamic.gateway.ExtInfoOGV::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "info_ogv",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.InfoOGV>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.InfoOGV.Companion)),
                        jsonName = "infoOgv",
                        value = bilibili.dynamic.gateway.ExtInfoOGV::infoOgv
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtInfoTopic(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtInfoTopic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoTopic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtInfoTopic> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtInfoTopic by lazy { bilibili.dynamic.gateway.ExtInfoTopic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtInfoTopic = bilibili.dynamic.gateway.ExtInfoTopic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtInfoTopic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtInfoTopic",
            messageClass = bilibili.dynamic.gateway.ExtInfoTopic::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ExtInfoTopic::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtInfoTopic::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ExtInfoTopic::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Extend(
    val dynIdStr: String = "",
    val businessId: String = "",
    val origDynIdStr: String = "",
    val origName: String = "",
    val origImgUrl: String = "",
    val origDesc: List<bilibili.dynamic.gateway.Description> = emptyList(),
    val desc: List<bilibili.dynamic.gateway.Description> = emptyList(),
    val origDynType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0),
    val shareType: String = "",
    val shareScene: String = "",
    val isFastShare: Boolean = false,
    val rType: Int = 0,
    val dynType: Long = 0L,
    val uid: Long = 0L,
    val cardUrl: String = "",
    val sourceContent: com.google.protobuf.Any? = null,
    val origFace: String = "",
    val reply: bilibili.dynamic.gateway.ExtendReply? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Extend = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Extend> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Extend> {
        public val defaultInstance: bilibili.dynamic.gateway.Extend by lazy { bilibili.dynamic.gateway.Extend() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Extend = bilibili.dynamic.gateway.Extend.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Extend> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Extend",
            messageClass = bilibili.dynamic.gateway.Extend::class,
            messageCompanion = this,
            fields = buildList(18) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id_str",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynIdStr",
                        value = bilibili.dynamic.gateway.Extend::dynIdStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "businessId",
                        value = bilibili.dynamic.gateway.Extend::businessId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_dyn_id_str",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origDynIdStr",
                        value = bilibili.dynamic.gateway.Extend::origDynIdStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origName",
                        value = bilibili.dynamic.gateway.Extend::origName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_img_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origImgUrl",
                        value = bilibili.dynamic.gateway.Extend::origImgUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.Description>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Description.Companion)),
                        jsonName = "origDesc",
                        value = bilibili.dynamic.gateway.Extend::origDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.Description>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Description.Companion)),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.Extend::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_dyn_type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynamicType.Companion),
                        jsonName = "origDynType",
                        value = bilibili.dynamic.gateway.Extend::origDynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareType",
                        value = bilibili.dynamic.gateway.Extend::shareType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_scene",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareScene",
                        value = bilibili.dynamic.gateway.Extend::shareScene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_fast_share",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFastShare",
                        value = bilibili.dynamic.gateway.Extend::isFastShare
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "r_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rType",
                        value = bilibili.dynamic.gateway.Extend::rType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.gateway.Extend::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.Extend::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_url",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardUrl",
                        value = bilibili.dynamic.gateway.Extend::cardUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_content",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "sourceContent",
                        value = bilibili.dynamic.gateway.Extend::sourceContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_face",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "origFace",
                        value = bilibili.dynamic.gateway.Extend::origFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtendReply.Companion),
                        jsonName = "reply",
                        value = bilibili.dynamic.gateway.Extend::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtendReply(
    val uri: String = "",
    val params: List<bilibili.dynamic.gateway.ExtendReplyParam> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtendReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtendReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtendReply> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtendReply by lazy { bilibili.dynamic.gateway.ExtendReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtendReply = bilibili.dynamic.gateway.ExtendReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtendReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtendReply",
            messageClass = bilibili.dynamic.gateway.ExtendReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ExtendReply::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "params",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ExtendReplyParam>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtendReplyParam.Companion)),
                        jsonName = "params",
                        value = bilibili.dynamic.gateway.ExtendReply::params
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ExtendReplyParam(
    val key: String = "",
    val value: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ExtendReplyParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtendReplyParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ExtendReplyParam> {
        public val defaultInstance: bilibili.dynamic.gateway.ExtendReplyParam by lazy { bilibili.dynamic.gateway.ExtendReplyParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ExtendReplyParam = bilibili.dynamic.gateway.ExtendReplyParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ExtendReplyParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ExtendReplyParam",
            messageClass = bilibili.dynamic.gateway.ExtendReplyParam::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "key",
                        value = bilibili.dynamic.gateway.ExtendReplyParam::key
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "value",
                        value = bilibili.dynamic.gateway.ExtendReplyParam::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FollowListItem(
    val seasonId: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val url: String = "",
    val newEp: bilibili.dynamic.gateway.NewEP? = null,
    val subTitle: String = "",
    val pos: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.FollowListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.FollowListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.FollowListItem> {
        public val defaultInstance: bilibili.dynamic.gateway.FollowListItem by lazy { bilibili.dynamic.gateway.FollowListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.FollowListItem = bilibili.dynamic.gateway.FollowListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.FollowListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.FollowListItem",
            messageClass = bilibili.dynamic.gateway.FollowListItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.dynamic.gateway.FollowListItem::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.FollowListItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.FollowListItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.FollowListItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_ep",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.NewEP.Companion),
                        jsonName = "newEp",
                        value = bilibili.dynamic.gateway.FollowListItem::newEp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.dynamic.gateway.FollowListItem::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pos",
                        value = bilibili.dynamic.gateway.FollowListItem::pos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GoodsItem(
    val cover: String = "",
    val schemaPackageName: String = "",
    val sourceType: Int = 0,
    val jumpUrl: String = "",
    val jumpDesc: String = "",
    val title: String = "",
    val brief: String = "",
    val price: String = "",
    val itemId: Long = 0L,
    val schemaUrl: String = "",
    val openWhiteList: List<String> = emptyList(),
    val userWebV2: Boolean = false,
    val adMark: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.GoodsItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.GoodsItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.GoodsItem> {
        public val defaultInstance: bilibili.dynamic.gateway.GoodsItem by lazy { bilibili.dynamic.gateway.GoodsItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.GoodsItem = bilibili.dynamic.gateway.GoodsItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.GoodsItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.GoodsItem",
            messageClass = bilibili.dynamic.gateway.GoodsItem::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.GoodsItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_package_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaPackageName",
                        value = bilibili.dynamic.gateway.GoodsItem::schemaPackageName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceType",
                        value = bilibili.dynamic.gateway.GoodsItem::sourceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.GoodsItem::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpDesc",
                        value = bilibili.dynamic.gateway.GoodsItem::jumpDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.GoodsItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "brief",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "brief",
                        value = bilibili.dynamic.gateway.GoodsItem::brief
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "price",
                        value = bilibili.dynamic.gateway.GoodsItem::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemId",
                        value = bilibili.dynamic.gateway.GoodsItem::itemId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaUrl",
                        value = bilibili.dynamic.gateway.GoodsItem::schemaUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_white_list",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "openWhiteList",
                        value = bilibili.dynamic.gateway.GoodsItem::openWhiteList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_web_v2",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "userWebV2",
                        value = bilibili.dynamic.gateway.GoodsItem::userWebV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_mark",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adMark",
                        value = bilibili.dynamic.gateway.GoodsItem::adMark
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HighlightText(
    val text: String = "",
    val textStyle: bilibili.dynamic.gateway.HighlightTextStyle = bilibili.dynamic.gateway.HighlightTextStyle.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.HighlightText = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.HighlightText> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.HighlightText> {
        public val defaultInstance: bilibili.dynamic.gateway.HighlightText by lazy { bilibili.dynamic.gateway.HighlightText() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.HighlightText = bilibili.dynamic.gateway.HighlightText.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.HighlightText> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.HighlightText",
            messageClass = bilibili.dynamic.gateway.HighlightText::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.HighlightText::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.HighlightTextStyle.Companion),
                        jsonName = "textStyle",
                        value = bilibili.dynamic.gateway.HighlightText::textStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class InfoOGV(
    val title: String = "",
    val uri: String = "",
    val icon: String = "",
    val subModule: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.InfoOGV = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.InfoOGV> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.InfoOGV> {
        public val defaultInstance: bilibili.dynamic.gateway.InfoOGV by lazy { bilibili.dynamic.gateway.InfoOGV() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.InfoOGV = bilibili.dynamic.gateway.InfoOGV.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.InfoOGV> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.InfoOGV",
            messageClass = bilibili.dynamic.gateway.InfoOGV::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.InfoOGV::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.InfoOGV::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.InfoOGV::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_module",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subModule",
                        value = bilibili.dynamic.gateway.InfoOGV::subModule
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class InteractionItem(
    val iconType: bilibili.dynamic.gateway.LocalIconType = bilibili.dynamic.gateway.LocalIconType.fromValue(0),
    val desc: List<bilibili.dynamic.gateway.Description> = emptyList(),
    val uri: String = "",
    val dynamicId: String = "",
    val commentMid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.InteractionItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.InteractionItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.InteractionItem> {
        public val defaultInstance: bilibili.dynamic.gateway.InteractionItem by lazy { bilibili.dynamic.gateway.InteractionItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.InteractionItem = bilibili.dynamic.gateway.InteractionItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.InteractionItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.InteractionItem",
            messageClass = bilibili.dynamic.gateway.InteractionItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LocalIconType.Companion),
                        jsonName = "iconType",
                        value = bilibili.dynamic.gateway.InteractionItem::iconType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.Description>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Description.Companion)),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.InteractionItem::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.InteractionItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicId",
                        value = bilibili.dynamic.gateway.InteractionItem::dynamicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comment_mid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "commentMid",
                        value = bilibili.dynamic.gateway.InteractionItem::commentMid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeAnimation(
    val begin: String = "",
    val proc: String = "",
    val end: String = "",
    val likeIconId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.LikeAnimation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeAnimation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.LikeAnimation> {
        public val defaultInstance: bilibili.dynamic.gateway.LikeAnimation by lazy { bilibili.dynamic.gateway.LikeAnimation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.LikeAnimation = bilibili.dynamic.gateway.LikeAnimation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeAnimation> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.LikeAnimation",
            messageClass = bilibili.dynamic.gateway.LikeAnimation::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "begin",
                        value = bilibili.dynamic.gateway.LikeAnimation::begin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "proc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "proc",
                        value = bilibili.dynamic.gateway.LikeAnimation::proc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "end",
                        value = bilibili.dynamic.gateway.LikeAnimation::end
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_icon_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "likeIconId",
                        value = bilibili.dynamic.gateway.LikeAnimation::likeIconId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeInfo(
    val animation: bilibili.dynamic.gateway.LikeAnimation? = null,
    val isLike: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.LikeInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.LikeInfo> {
        public val defaultInstance: bilibili.dynamic.gateway.LikeInfo by lazy { bilibili.dynamic.gateway.LikeInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.LikeInfo = bilibili.dynamic.gateway.LikeInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.LikeInfo",
            messageClass = bilibili.dynamic.gateway.LikeInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.LikeAnimation.Companion),
                        jsonName = "animation",
                        value = bilibili.dynamic.gateway.LikeInfo::animation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_like",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLike",
                        value = bilibili.dynamic.gateway.LikeInfo::isLike
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeUser(
    val uid: Long = 0L,
    val uname: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.LikeUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.LikeUser> {
        public val defaultInstance: bilibili.dynamic.gateway.LikeUser by lazy { bilibili.dynamic.gateway.LikeUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.LikeUser = bilibili.dynamic.gateway.LikeUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LikeUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.LikeUser",
            messageClass = bilibili.dynamic.gateway.LikeUser::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.LikeUser::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uname",
                        value = bilibili.dynamic.gateway.LikeUser::uname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.LikeUser::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveInfo(
    val isLiving: Int = 0,
    val uri: String = "",
    val liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.LiveInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LiveInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.LiveInfo> {
        public val defaultInstance: bilibili.dynamic.gateway.LiveInfo by lazy { bilibili.dynamic.gateway.LiveInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.LiveInfo = bilibili.dynamic.gateway.LiveInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.LiveInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.LiveInfo",
            messageClass = bilibili.dynamic.gateway.LiveInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_living",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isLiving",
                        value = bilibili.dynamic.gateway.LiveInfo::isLiving
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.LiveInfo::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LiveState.Companion),
                        jsonName = "liveState",
                        value = bilibili.dynamic.gateway.LiveInfo::liveState
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MatchTeam(
    val id: Long = 0L,
    val name: String = "",
    val cover: String = "",
    val color: String = "",
    val nightColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MatchTeam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MatchTeam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MatchTeam> {
        public val defaultInstance: bilibili.dynamic.gateway.MatchTeam by lazy { bilibili.dynamic.gateway.MatchTeam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MatchTeam = bilibili.dynamic.gateway.MatchTeam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MatchTeam> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MatchTeam",
            messageClass = bilibili.dynamic.gateway.MatchTeam::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MatchTeam::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.MatchTeam::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MatchTeam::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "color",
                        value = bilibili.dynamic.gateway.MatchTeam::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nightColor",
                        value = bilibili.dynamic.gateway.MatchTeam::nightColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynApplet(
    val id: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val subTitle: String = "",
    val cover: String = "",
    val icon: String = "",
    val label: String = "",
    val buttonTitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynApplet = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynApplet> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynApplet> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynApplet by lazy { bilibili.dynamic.gateway.MdlDynApplet() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynApplet = bilibili.dynamic.gateway.MdlDynApplet.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynApplet> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynApplet",
            messageClass = bilibili.dynamic.gateway.MdlDynApplet::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynApplet::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynApplet::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynApplet::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.dynamic.gateway.MdlDynApplet::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynApplet::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.MdlDynApplet::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.MdlDynApplet::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buttonTitle",
                        value = bilibili.dynamic.gateway.MdlDynApplet::buttonTitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynArchive(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val coverLeftText3: String = "",
    val avid: Long = 0L,
    val cid: Long = 0L,
    val mediaType: bilibili.dynamic.gateway.MediaType = bilibili.dynamic.gateway.MediaType.fromValue(0),
    val dimension: bilibili.dynamic.gateway.Dimension? = null,
    val badge: List<bilibili.dynamic.gateway.VideoBadge> = emptyList(),
    val canPlay: Boolean = false,
    val stype: bilibili.dynamic.gateway.VideoType = bilibili.dynamic.gateway.VideoType.fromValue(0),
    val isPGC: Boolean = false,
    val inlineURL: String = "",
    val episodeId: Long = 0L,
    val subType: Int = 0,
    val pgcSeasonId: Long = 0L,
    val playIcon: String = "",
    val duration: Long = 0L,
    val jumpUrl: String = "",
    val isPreview: Boolean = false,
    val badgeCategory: List<bilibili.dynamic.gateway.VideoBadge> = emptyList(),
    val isFeature: Boolean = false,
    val reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0),
    val bvid: String = "",
    val view: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynArchive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynArchive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynArchive> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynArchive by lazy { bilibili.dynamic.gateway.MdlDynArchive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynArchive = bilibili.dynamic.gateway.MdlDynArchive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynArchive> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynArchive",
            messageClass = bilibili.dynamic.gateway.MdlDynArchive::class,
            messageCompanion = this,
            fields = buildList(27) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynArchive::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynArchive::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynArchive::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.dynamic.gateway.MdlDynArchive::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.dynamic.gateway.MdlDynArchive::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_3",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText3",
                        value = bilibili.dynamic.gateway.MdlDynArchive::coverLeftText3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "avid",
                        value = bilibili.dynamic.gateway.MdlDynArchive::avid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.gateway.MdlDynArchive::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "media_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.MediaType.Companion),
                        jsonName = "mediaType",
                        value = bilibili.dynamic.gateway.MdlDynArchive::mediaType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.dynamic.gateway.MdlDynArchive::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.VideoBadge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion)),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynArchive::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "canPlay",
                        value = bilibili.dynamic.gateway.MdlDynArchive::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stype",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.VideoType.Companion),
                        jsonName = "stype",
                        value = bilibili.dynamic.gateway.MdlDynArchive::stype
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "isPGC",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPGC",
                        value = bilibili.dynamic.gateway.MdlDynArchive::isPGC
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inlineURL",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineURL",
                        value = bilibili.dynamic.gateway.MdlDynArchive::inlineURL
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "EpisodeId",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "EpisodeId",
                        value = bilibili.dynamic.gateway.MdlDynArchive::episodeId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "SubType",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "SubType",
                        value = bilibili.dynamic.gateway.MdlDynArchive::subType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "PgcSeasonId",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "PgcSeasonId",
                        value = bilibili.dynamic.gateway.MdlDynArchive::pgcSeasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.dynamic.gateway.MdlDynArchive::playIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.dynamic.gateway.MdlDynArchive::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.MdlDynArchive::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPreview",
                        value = bilibili.dynamic.gateway.MdlDynArchive::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_category",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.VideoBadge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion)),
                        jsonName = "badgeCategory",
                        value = bilibili.dynamic.gateway.MdlDynArchive::badgeCategory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_feature",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFeature",
                        value = bilibili.dynamic.gateway.MdlDynArchive::isFeature
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_type",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ReserveType.Companion),
                        jsonName = "reserveType",
                        value = bilibili.dynamic.gateway.MdlDynArchive::reserveType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.dynamic.gateway.MdlDynArchive::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.dynamic.gateway.MdlDynArchive::view
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynArticle(
    val id: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val desc: String = "",
    val covers: List<String> = emptyList(),
    val label: String = "",
    val templateID: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynArticle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynArticle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynArticle> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynArticle by lazy { bilibili.dynamic.gateway.MdlDynArticle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynArticle = bilibili.dynamic.gateway.MdlDynArticle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynArticle> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynArticle",
            messageClass = bilibili.dynamic.gateway.MdlDynArticle::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynArticle::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynArticle::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynArticle::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.MdlDynArticle::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "covers",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "covers",
                        value = bilibili.dynamic.gateway.MdlDynArticle::covers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.MdlDynArticle::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "templateID",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "templateID",
                        value = bilibili.dynamic.gateway.MdlDynArticle::templateID
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynCommon(
    val oid: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val desc: String = "",
    val cover: String = "",
    val label: String = "",
    val bizType: Int = 0,
    val sketchID: Long = 0L,
    val style: bilibili.dynamic.gateway.MdlDynCommonType = bilibili.dynamic.gateway.MdlDynCommonType.fromValue(0),
    val badge: List<bilibili.dynamic.gateway.VideoBadge> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynCommon = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCommon> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynCommon> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynCommon by lazy { bilibili.dynamic.gateway.MdlDynCommon() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynCommon = bilibili.dynamic.gateway.MdlDynCommon.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCommon> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynCommon",
            messageClass = bilibili.dynamic.gateway.MdlDynCommon::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.dynamic.gateway.MdlDynCommon::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynCommon::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynCommon::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.MdlDynCommon::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynCommon::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.MdlDynCommon::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bizType",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.dynamic.gateway.MdlDynCommon::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sketchID",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sketchID",
                        value = bilibili.dynamic.gateway.MdlDynCommon::sketchID
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.MdlDynCommonType.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.gateway.MdlDynCommon::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.VideoBadge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion)),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynCommon::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynCourBatch(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val text1: String = "",
    val text2: String = "",
    val badge: bilibili.dynamic.gateway.VideoBadge? = null,
    val playIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynCourBatch = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCourBatch> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynCourBatch> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynCourBatch by lazy { bilibili.dynamic.gateway.MdlDynCourBatch() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynCourBatch = bilibili.dynamic.gateway.MdlDynCourBatch.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCourBatch> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynCourBatch",
            messageClass = bilibili.dynamic.gateway.MdlDynCourBatch::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text1",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::text1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text2",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::text2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.dynamic.gateway.MdlDynCourBatch::playIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynCourSeason(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val text1: String = "",
    val desc: String = "",
    val badge: bilibili.dynamic.gateway.VideoBadge? = null,
    val playIcon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynCourSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCourSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynCourSeason> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynCourSeason by lazy { bilibili.dynamic.gateway.MdlDynCourSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynCourSeason = bilibili.dynamic.gateway.MdlDynCourSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynCourSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynCourSeason",
            messageClass = bilibili.dynamic.gateway.MdlDynCourSeason::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text1",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::text1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.dynamic.gateway.MdlDynCourSeason::playIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynDraw(
    val items: List<bilibili.dynamic.gateway.MdlDynDrawItem> = emptyList(),
    val uri: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynDraw = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDraw> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynDraw> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynDraw by lazy { bilibili.dynamic.gateway.MdlDynDraw() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynDraw = bilibili.dynamic.gateway.MdlDynDraw.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDraw> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynDraw",
            messageClass = bilibili.dynamic.gateway.MdlDynDraw::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.MdlDynDrawItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynDrawItem.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.gateway.MdlDynDraw::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynDraw::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynDraw::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynDrawItem(
    val src: String = "",
    val width: Long = 0L,
    val height: Long = 0L,
    val size: Float = 0.0F,
    val tags: List<bilibili.dynamic.gateway.MdlDynDrawTag> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynDrawItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynDrawItem> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynDrawItem by lazy { bilibili.dynamic.gateway.MdlDynDrawItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynDrawItem = bilibili.dynamic.gateway.MdlDynDrawItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynDrawItem",
            messageClass = bilibili.dynamic.gateway.MdlDynDrawItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "src",
                        value = bilibili.dynamic.gateway.MdlDynDrawItem::src
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "width",
                        value = bilibili.dynamic.gateway.MdlDynDrawItem::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "height",
                        value = bilibili.dynamic.gateway.MdlDynDrawItem::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "size",
                        value = bilibili.dynamic.gateway.MdlDynDrawItem::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.MdlDynDrawTag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynDrawTag.Companion)),
                        jsonName = "tags",
                        value = bilibili.dynamic.gateway.MdlDynDrawItem::tags
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynDrawTag(
    val type: bilibili.dynamic.gateway.MdlDynDrawTagType = bilibili.dynamic.gateway.MdlDynDrawTagType.fromValue(0),
    val item: bilibili.dynamic.gateway.MdlDynDrawTagItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynDrawTag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawTag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynDrawTag> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynDrawTag by lazy { bilibili.dynamic.gateway.MdlDynDrawTag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynDrawTag = bilibili.dynamic.gateway.MdlDynDrawTag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawTag> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynDrawTag",
            messageClass = bilibili.dynamic.gateway.MdlDynDrawTag::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.MdlDynDrawTagType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.MdlDynDrawTag::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynDrawTagItem.Companion),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.MdlDynDrawTag::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynDrawTagItem(
    val url: String = "",
    val text: String = "",
    val x: Long = 0L,
    val y: Long = 0L,
    val orientation: Int = 0,
    val source: Int = 0,
    val itemId: Long = 0L,
    val mid: Long = 0L,
    val tid: Long = 0L,
    val poi: String = "",
    val schemaUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynDrawTagItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawTagItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynDrawTagItem> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynDrawTagItem by lazy { bilibili.dynamic.gateway.MdlDynDrawTagItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynDrawTagItem = bilibili.dynamic.gateway.MdlDynDrawTagItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynDrawTagItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynDrawTagItem",
            messageClass = bilibili.dynamic.gateway.MdlDynDrawTagItem::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "x",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "x",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::x
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "y",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "y",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::y
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orientation",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "orientation",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::orientation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "source",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemId",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::itemId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tid",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::poi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_url",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaUrl",
                        value = bilibili.dynamic.gateway.MdlDynDrawTagItem::schemaUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynForward(
    val item: bilibili.dynamic.gateway.DynamicItem? = null,
    val rtype: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynForward = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynForward> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynForward> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynForward by lazy { bilibili.dynamic.gateway.MdlDynForward() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynForward = bilibili.dynamic.gateway.MdlDynForward.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynForward> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynForward",
            messageClass = bilibili.dynamic.gateway.MdlDynForward::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DynamicItem.Companion),
                        jsonName = "item",
                        value = bilibili.dynamic.gateway.MdlDynForward::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rtype",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rtype",
                        value = bilibili.dynamic.gateway.MdlDynForward::rtype
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynLive(
    val id: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val cover: String = "",
    val coverLabel: String = "",
    val coverLabel2: String = "",
    val liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0),
    val badge: bilibili.dynamic.gateway.VideoBadge? = null,
    val reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynLive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynLive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynLive> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynLive by lazy { bilibili.dynamic.gateway.MdlDynLive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynLive = bilibili.dynamic.gateway.MdlDynLive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynLive> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynLive",
            messageClass = bilibili.dynamic.gateway.MdlDynLive::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynLive::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynLive::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynLive::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynLive::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_label",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLabel",
                        value = bilibili.dynamic.gateway.MdlDynLive::coverLabel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_label2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLabel2",
                        value = bilibili.dynamic.gateway.MdlDynLive::coverLabel2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_state",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LiveState.Companion),
                        jsonName = "liveState",
                        value = bilibili.dynamic.gateway.MdlDynLive::liveState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynLive::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ReserveType.Companion),
                        jsonName = "reserveType",
                        value = bilibili.dynamic.gateway.MdlDynLive::reserveType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynLiveRcmd(
    val content: String = "",
    val reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynLiveRcmd = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynLiveRcmd> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynLiveRcmd> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynLiveRcmd by lazy { bilibili.dynamic.gateway.MdlDynLiveRcmd() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynLiveRcmd = bilibili.dynamic.gateway.MdlDynLiveRcmd.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynLiveRcmd> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynLiveRcmd",
            messageClass = bilibili.dynamic.gateway.MdlDynLiveRcmd::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.dynamic.gateway.MdlDynLiveRcmd::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ReserveType.Companion),
                        jsonName = "reserveType",
                        value = bilibili.dynamic.gateway.MdlDynLiveRcmd::reserveType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynMedialist(
    val id: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val subTitle: String = "",
    val cover: String = "",
    val coverType: Int = 0,
    val badge: bilibili.dynamic.gateway.VideoBadge? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynMedialist = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynMedialist> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynMedialist> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynMedialist by lazy { bilibili.dynamic.gateway.MdlDynMedialist() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynMedialist = bilibili.dynamic.gateway.MdlDynMedialist.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynMedialist> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynMedialist",
            messageClass = bilibili.dynamic.gateway.MdlDynMedialist::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coverType",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::coverType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynMedialist::badge
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynMusic(
    val id: Long = 0L,
    val uri: String = "",
    val upId: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val label1: String = "",
    val upper: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynMusic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynMusic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynMusic> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynMusic by lazy { bilibili.dynamic.gateway.MdlDynMusic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynMusic = bilibili.dynamic.gateway.MdlDynMusic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynMusic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynMusic",
            messageClass = bilibili.dynamic.gateway.MdlDynMusic::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynMusic::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynMusic::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.dynamic.gateway.MdlDynMusic::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynMusic::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynMusic::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label1",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label1",
                        value = bilibili.dynamic.gateway.MdlDynMusic::label1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upper",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upper",
                        value = bilibili.dynamic.gateway.MdlDynMusic::upper
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynPGC(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val coverLeftText3: String = "",
    val cid: Long = 0L,
    val seasonId: Long = 0L,
    val epid: Long = 0L,
    val aid: Long = 0L,
    val mediaType: bilibili.dynamic.gateway.MediaType = bilibili.dynamic.gateway.MediaType.fromValue(0),
    val subType: bilibili.dynamic.gateway.VideoSubType = bilibili.dynamic.gateway.VideoSubType.fromValue(0),
    val isPreview: Boolean = false,
    val dimension: bilibili.dynamic.gateway.Dimension? = null,
    val badge: List<bilibili.dynamic.gateway.VideoBadge> = emptyList(),
    val canPlay: Boolean = false,
    val season: bilibili.dynamic.gateway.PGCSeason? = null,
    val playIcon: String = "",
    val duration: Long = 0L,
    val jumpUrl: String = "",
    val badgeCategory: List<bilibili.dynamic.gateway.VideoBadge> = emptyList(),
    val isFeature: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynPGC = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynPGC> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynPGC> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynPGC by lazy { bilibili.dynamic.gateway.MdlDynPGC() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynPGC = bilibili.dynamic.gateway.MdlDynPGC.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynPGC> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynPGC",
            messageClass = bilibili.dynamic.gateway.MdlDynPGC::class,
            messageCompanion = this,
            fields = buildList(22) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynPGC::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynPGC::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynPGC::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.dynamic.gateway.MdlDynPGC::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.dynamic.gateway.MdlDynPGC::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_3",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText3",
                        value = bilibili.dynamic.gateway.MdlDynPGC::coverLeftText3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.gateway.MdlDynPGC::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.dynamic.gateway.MdlDynPGC::seasonId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epid",
                        value = bilibili.dynamic.gateway.MdlDynPGC::epid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.dynamic.gateway.MdlDynPGC::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "media_type",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.MediaType.Companion),
                        jsonName = "mediaType",
                        value = bilibili.dynamic.gateway.MdlDynPGC::mediaType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_type",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.VideoSubType.Companion),
                        jsonName = "subType",
                        value = bilibili.dynamic.gateway.MdlDynPGC::subType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isPreview",
                        value = bilibili.dynamic.gateway.MdlDynPGC::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.dynamic.gateway.MdlDynPGC::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.VideoBadge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion)),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynPGC::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "canPlay",
                        value = bilibili.dynamic.gateway.MdlDynPGC::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.PGCSeason.Companion),
                        jsonName = "season",
                        value = bilibili.dynamic.gateway.MdlDynPGC::season
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.dynamic.gateway.MdlDynPGC::playIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.dynamic.gateway.MdlDynPGC::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.MdlDynPGC::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_category",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.VideoBadge>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion)),
                        jsonName = "badgeCategory",
                        value = bilibili.dynamic.gateway.MdlDynPGC::badgeCategory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_feature",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFeature",
                        value = bilibili.dynamic.gateway.MdlDynPGC::isFeature
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynSubscription(
    val id: Long = 0L,
    val adId: Long = 0L,
    val uri: String = "",
    val title: String = "",
    val cover: String = "",
    val adTitle: String = "",
    val badge: bilibili.dynamic.gateway.VideoBadge? = null,
    val tips: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynSubscription = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynSubscription> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynSubscription> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynSubscription by lazy { bilibili.dynamic.gateway.MdlDynSubscription() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynSubscription = bilibili.dynamic.gateway.MdlDynSubscription.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynSubscription> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynSubscription",
            messageClass = bilibili.dynamic.gateway.MdlDynSubscription::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "adId",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::adId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adTitle",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::adTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VideoBadge.Companion),
                        jsonName = "badge",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tips",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tips",
                        value = bilibili.dynamic.gateway.MdlDynSubscription::tips
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynSubscriptionNew(
    val style: bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle = bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle.fromValue(0),
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class DynSubscription(dynSubscription: bilibili.dynamic.gateway.MdlDynSubscription) : Item<bilibili.dynamic.gateway.MdlDynSubscription>(dynSubscription)
        public class DynLiveRcmd(dynLiveRcmd: bilibili.dynamic.gateway.MdlDynLiveRcmd) : Item<bilibili.dynamic.gateway.MdlDynLiveRcmd>(dynLiveRcmd)
    }

    val dynSubscription: bilibili.dynamic.gateway.MdlDynSubscription?
        get() = (item as? Item.DynSubscription)?.value
    val dynLiveRcmd: bilibili.dynamic.gateway.MdlDynLiveRcmd?
        get() = (item as? Item.DynLiveRcmd)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynSubscriptionNew = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynSubscriptionNew> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynSubscriptionNew> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynSubscriptionNew by lazy { bilibili.dynamic.gateway.MdlDynSubscriptionNew() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynSubscriptionNew = bilibili.dynamic.gateway.MdlDynSubscriptionNew.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynSubscriptionNew> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynSubscriptionNew",
            messageClass = bilibili.dynamic.gateway.MdlDynSubscriptionNew::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle.Companion),
                        jsonName = "style",
                        value = bilibili.dynamic.gateway.MdlDynSubscriptionNew::style
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_subscription",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynSubscription.Companion),
                        oneofMember = true,
                        jsonName = "dynSubscription",
                        value = bilibili.dynamic.gateway.MdlDynSubscriptionNew::dynSubscription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_live_rcmd",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynLiveRcmd.Companion),
                        oneofMember = true,
                        jsonName = "dynLiveRcmd",
                        value = bilibili.dynamic.gateway.MdlDynSubscriptionNew::dynLiveRcmd
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MdlDynUGCSeason(
    val title: String = "",
    val cover: String = "",
    val uri: String = "",
    val coverLeftText1: String = "",
    val coverLeftText2: String = "",
    val coverLeftText3: String = "",
    val id: Long = 0L,
    val inlineURL: String = "",
    val canPlay: Boolean = false,
    val playIcon: String = "",
    val avid: Long = 0L,
    val cid: Long = 0L,
    val dimension: bilibili.dynamic.gateway.Dimension? = null,
    val duration: Long = 0L,
    val jumpUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MdlDynUGCSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynUGCSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MdlDynUGCSeason> {
        public val defaultInstance: bilibili.dynamic.gateway.MdlDynUGCSeason by lazy { bilibili.dynamic.gateway.MdlDynUGCSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MdlDynUGCSeason = bilibili.dynamic.gateway.MdlDynUGCSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MdlDynUGCSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MdlDynUGCSeason",
            messageClass = bilibili.dynamic.gateway.MdlDynUGCSeason::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText1",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::coverLeftText1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText2",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::coverLeftText2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover_left_text_3",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "coverLeftText3",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::coverLeftText3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inlineURL",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inlineURL",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::inlineURL
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_play",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "canPlay",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::canPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::playIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "avid",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::avid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dimension",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Dimension.Companion),
                        jsonName = "dimension",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::dimension
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.MdlDynUGCSeason::jumpUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MixUpListItem(
    val uid: Long = 0L,
    val specialAttention: Int = 0,
    val reddotState: Int = 0,
    val liveInfo: bilibili.dynamic.gateway.MixUpListLiveItem? = null,
    val name: String = "",
    val face: String = "",
    val official: bilibili.dynamic.gateway.OfficialVerify? = null,
    val vip: bilibili.dynamic.gateway.VipInfo? = null,
    val relation: bilibili.dynamic.gateway.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MixUpListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MixUpListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MixUpListItem> {
        public val defaultInstance: bilibili.dynamic.gateway.MixUpListItem by lazy { bilibili.dynamic.gateway.MixUpListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MixUpListItem = bilibili.dynamic.gateway.MixUpListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MixUpListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MixUpListItem",
            messageClass = bilibili.dynamic.gateway.MixUpListItem::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.MixUpListItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_attention",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "specialAttention",
                        value = bilibili.dynamic.gateway.MixUpListItem::specialAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reddot_state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reddotState",
                        value = bilibili.dynamic.gateway.MixUpListItem::reddotState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_info",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MixUpListLiveItem.Companion),
                        jsonName = "liveInfo",
                        value = bilibili.dynamic.gateway.MixUpListItem::liveInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.MixUpListItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.gateway.MixUpListItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.OfficialVerify.Companion),
                        jsonName = "official",
                        value = bilibili.dynamic.gateway.MixUpListItem::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.dynamic.gateway.MixUpListItem::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.dynamic.gateway.MixUpListItem::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MixUpListLiveItem(
    val status: Boolean = false,
    val roomId: Long = 0L,
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.MixUpListLiveItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MixUpListLiveItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.MixUpListLiveItem> {
        public val defaultInstance: bilibili.dynamic.gateway.MixUpListLiveItem by lazy { bilibili.dynamic.gateway.MixUpListLiveItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.MixUpListLiveItem = bilibili.dynamic.gateway.MixUpListLiveItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.MixUpListLiveItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.MixUpListLiveItem",
            messageClass = bilibili.dynamic.gateway.MixUpListLiveItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.MixUpListLiveItem::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.dynamic.gateway.MixUpListLiveItem::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.MixUpListLiveItem::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Module(
    val moduleType: bilibili.dynamic.gateway.DynModuleType = bilibili.dynamic.gateway.DynModuleType.fromValue(0),
    val moduleItem: ModuleItem<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class ModuleItem<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ModuleAuthor(moduleAuthor: bilibili.dynamic.gateway.ModuleAuthor) : ModuleItem<bilibili.dynamic.gateway.ModuleAuthor>(moduleAuthor)
        public class ModuleDispute(moduleDispute: bilibili.dynamic.gateway.ModuleDispute) : ModuleItem<bilibili.dynamic.gateway.ModuleDispute>(moduleDispute)
        public class ModuleDesc(moduleDesc: bilibili.dynamic.gateway.ModuleDesc) : ModuleItem<bilibili.dynamic.gateway.ModuleDesc>(moduleDesc)
        public class ModuleDynamic(moduleDynamic: bilibili.dynamic.gateway.ModuleDynamic) : ModuleItem<bilibili.dynamic.gateway.ModuleDynamic>(moduleDynamic)
        public class ModuleLikeUser(moduleLikeUser: bilibili.dynamic.gateway.ModuleLikeUser) : ModuleItem<bilibili.dynamic.gateway.ModuleLikeUser>(moduleLikeUser)
        public class ModuleExtend(moduleExtend: bilibili.dynamic.gateway.ModuleExtend) : ModuleItem<bilibili.dynamic.gateway.ModuleExtend>(moduleExtend)
        public class ModuleAdditional(moduleAdditional: bilibili.dynamic.gateway.ModuleAdditional) : ModuleItem<bilibili.dynamic.gateway.ModuleAdditional>(moduleAdditional)
        public class ModuleStat(moduleStat: bilibili.dynamic.gateway.ModuleStat) : ModuleItem<bilibili.dynamic.gateway.ModuleStat>(moduleStat)
        public class ModuleFold(moduleFold: bilibili.dynamic.gateway.ModuleFold) : ModuleItem<bilibili.dynamic.gateway.ModuleFold>(moduleFold)
        public class ModuleComment(moduleComment: bilibili.dynamic.gateway.ModuleComment) : ModuleItem<bilibili.dynamic.gateway.ModuleComment>(moduleComment)
        public class ModuleInteraction(moduleInteraction: bilibili.dynamic.gateway.ModuleInteraction) : ModuleItem<bilibili.dynamic.gateway.ModuleInteraction>(moduleInteraction)
        public class ModuleAuthorForward(moduleAuthorForward: bilibili.dynamic.gateway.ModuleAuthorForward) : ModuleItem<bilibili.dynamic.gateway.ModuleAuthorForward>(moduleAuthorForward)
        public class ModuleAd(moduleAd: bilibili.dynamic.gateway.ModuleAd) : ModuleItem<bilibili.dynamic.gateway.ModuleAd>(moduleAd)
        public class ModuleBanner(moduleBanner: bilibili.dynamic.gateway.ModuleBanner) : ModuleItem<bilibili.dynamic.gateway.ModuleBanner>(moduleBanner)
        public class ModuleItemNull(moduleItemNull: bilibili.dynamic.gateway.ModuleItemNull) : ModuleItem<bilibili.dynamic.gateway.ModuleItemNull>(moduleItemNull)
        public class ModuleShareInfo(moduleShareInfo: bilibili.dynamic.gateway.ModuleShareInfo) : ModuleItem<bilibili.dynamic.gateway.ModuleShareInfo>(moduleShareInfo)
        public class ModuleRecommend(moduleRecommend: bilibili.dynamic.gateway.ModuleRecommend) : ModuleItem<bilibili.dynamic.gateway.ModuleRecommend>(moduleRecommend)
        public class ModuleTop(moduleTop: bilibili.dynamic.gateway.ModuleTop) : ModuleItem<bilibili.dynamic.gateway.ModuleTop>(moduleTop)
        public class ModuleButtom(moduleButtom: bilibili.dynamic.gateway.ModuleButtom) : ModuleItem<bilibili.dynamic.gateway.ModuleButtom>(moduleButtom)
        public class ModuleStatForward(moduleStatForward: bilibili.dynamic.gateway.ModuleStat) : ModuleItem<bilibili.dynamic.gateway.ModuleStat>(moduleStatForward)
    }

    val moduleAuthor: bilibili.dynamic.gateway.ModuleAuthor?
        get() = (moduleItem as? ModuleItem.ModuleAuthor)?.value
    val moduleDispute: bilibili.dynamic.gateway.ModuleDispute?
        get() = (moduleItem as? ModuleItem.ModuleDispute)?.value
    val moduleDesc: bilibili.dynamic.gateway.ModuleDesc?
        get() = (moduleItem as? ModuleItem.ModuleDesc)?.value
    val moduleDynamic: bilibili.dynamic.gateway.ModuleDynamic?
        get() = (moduleItem as? ModuleItem.ModuleDynamic)?.value
    val moduleLikeUser: bilibili.dynamic.gateway.ModuleLikeUser?
        get() = (moduleItem as? ModuleItem.ModuleLikeUser)?.value
    val moduleExtend: bilibili.dynamic.gateway.ModuleExtend?
        get() = (moduleItem as? ModuleItem.ModuleExtend)?.value
    val moduleAdditional: bilibili.dynamic.gateway.ModuleAdditional?
        get() = (moduleItem as? ModuleItem.ModuleAdditional)?.value
    val moduleStat: bilibili.dynamic.gateway.ModuleStat?
        get() = (moduleItem as? ModuleItem.ModuleStat)?.value
    val moduleFold: bilibili.dynamic.gateway.ModuleFold?
        get() = (moduleItem as? ModuleItem.ModuleFold)?.value
    val moduleComment: bilibili.dynamic.gateway.ModuleComment?
        get() = (moduleItem as? ModuleItem.ModuleComment)?.value
    val moduleInteraction: bilibili.dynamic.gateway.ModuleInteraction?
        get() = (moduleItem as? ModuleItem.ModuleInteraction)?.value
    val moduleAuthorForward: bilibili.dynamic.gateway.ModuleAuthorForward?
        get() = (moduleItem as? ModuleItem.ModuleAuthorForward)?.value
    val moduleAd: bilibili.dynamic.gateway.ModuleAd?
        get() = (moduleItem as? ModuleItem.ModuleAd)?.value
    val moduleBanner: bilibili.dynamic.gateway.ModuleBanner?
        get() = (moduleItem as? ModuleItem.ModuleBanner)?.value
    val moduleItemNull: bilibili.dynamic.gateway.ModuleItemNull?
        get() = (moduleItem as? ModuleItem.ModuleItemNull)?.value
    val moduleShareInfo: bilibili.dynamic.gateway.ModuleShareInfo?
        get() = (moduleItem as? ModuleItem.ModuleShareInfo)?.value
    val moduleRecommend: bilibili.dynamic.gateway.ModuleRecommend?
        get() = (moduleItem as? ModuleItem.ModuleRecommend)?.value
    val moduleTop: bilibili.dynamic.gateway.ModuleTop?
        get() = (moduleItem as? ModuleItem.ModuleTop)?.value
    val moduleButtom: bilibili.dynamic.gateway.ModuleButtom?
        get() = (moduleItem as? ModuleItem.ModuleButtom)?.value
    val moduleStatForward: bilibili.dynamic.gateway.ModuleStat?
        get() = (moduleItem as? ModuleItem.ModuleStatForward)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Module = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Module> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Module> {
        public val defaultInstance: bilibili.dynamic.gateway.Module by lazy { bilibili.dynamic.gateway.Module() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Module = bilibili.dynamic.gateway.Module.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Module> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Module",
            messageClass = bilibili.dynamic.gateway.Module::class,
            messageCompanion = this,
            fields = buildList(21) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynModuleType.Companion),
                        jsonName = "moduleType",
                        value = bilibili.dynamic.gateway.Module::moduleType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_author",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAuthor.Companion),
                        oneofMember = true,
                        jsonName = "moduleAuthor",
                        value = bilibili.dynamic.gateway.Module::moduleAuthor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_dispute",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleDispute.Companion),
                        oneofMember = true,
                        jsonName = "moduleDispute",
                        value = bilibili.dynamic.gateway.Module::moduleDispute
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleDesc.Companion),
                        oneofMember = true,
                        jsonName = "moduleDesc",
                        value = bilibili.dynamic.gateway.Module::moduleDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_dynamic",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleDynamic.Companion),
                        oneofMember = true,
                        jsonName = "moduleDynamic",
                        value = bilibili.dynamic.gateway.Module::moduleDynamic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_likeUser",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleLikeUser.Companion),
                        oneofMember = true,
                        jsonName = "moduleLikeUser",
                        value = bilibili.dynamic.gateway.Module::moduleLikeUser
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_extend",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleExtend.Companion),
                        oneofMember = true,
                        jsonName = "moduleExtend",
                        value = bilibili.dynamic.gateway.Module::moduleExtend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_additional",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAdditional.Companion),
                        oneofMember = true,
                        jsonName = "moduleAdditional",
                        value = bilibili.dynamic.gateway.Module::moduleAdditional
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_stat",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleStat.Companion),
                        oneofMember = true,
                        jsonName = "moduleStat",
                        value = bilibili.dynamic.gateway.Module::moduleStat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_fold",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleFold.Companion),
                        oneofMember = true,
                        jsonName = "moduleFold",
                        value = bilibili.dynamic.gateway.Module::moduleFold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_comment",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleComment.Companion),
                        oneofMember = true,
                        jsonName = "moduleComment",
                        value = bilibili.dynamic.gateway.Module::moduleComment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_interaction",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleInteraction.Companion),
                        oneofMember = true,
                        jsonName = "moduleInteraction",
                        value = bilibili.dynamic.gateway.Module::moduleInteraction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_author_forward",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAuthorForward.Companion),
                        oneofMember = true,
                        jsonName = "moduleAuthorForward",
                        value = bilibili.dynamic.gateway.Module::moduleAuthorForward
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_ad",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAd.Companion),
                        oneofMember = true,
                        jsonName = "moduleAd",
                        value = bilibili.dynamic.gateway.Module::moduleAd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_banner",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleBanner.Companion),
                        oneofMember = true,
                        jsonName = "moduleBanner",
                        value = bilibili.dynamic.gateway.Module::moduleBanner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_item_null",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleItemNull.Companion),
                        oneofMember = true,
                        jsonName = "moduleItemNull",
                        value = bilibili.dynamic.gateway.Module::moduleItemNull
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_share_info",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleShareInfo.Companion),
                        oneofMember = true,
                        jsonName = "moduleShareInfo",
                        value = bilibili.dynamic.gateway.Module::moduleShareInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_recommend",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleRecommend.Companion),
                        oneofMember = true,
                        jsonName = "moduleRecommend",
                        value = bilibili.dynamic.gateway.Module::moduleRecommend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_top",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleTop.Companion),
                        oneofMember = true,
                        jsonName = "moduleTop",
                        value = bilibili.dynamic.gateway.Module::moduleTop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_buttom",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleButtom.Companion),
                        oneofMember = true,
                        jsonName = "moduleButtom",
                        value = bilibili.dynamic.gateway.Module::moduleButtom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_stat_forward",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleStat.Companion),
                        oneofMember = true,
                        jsonName = "moduleStatForward",
                        value = bilibili.dynamic.gateway.Module::moduleStatForward
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAd(
    val sourceContent: com.google.protobuf.Any? = null,
    val moduleAuthor: bilibili.dynamic.gateway.ModuleAuthor? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAd = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAd> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAd> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAd by lazy { bilibili.dynamic.gateway.ModuleAd() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAd = bilibili.dynamic.gateway.ModuleAd.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAd> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAd",
            messageClass = bilibili.dynamic.gateway.ModuleAd::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "sourceContent",
                        value = bilibili.dynamic.gateway.ModuleAd::sourceContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_author",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAuthor.Companion),
                        jsonName = "moduleAuthor",
                        value = bilibili.dynamic.gateway.ModuleAd::moduleAuthor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAdditional(
    val type: bilibili.dynamic.gateway.AdditionalType = bilibili.dynamic.gateway.AdditionalType.fromValue(0),
    val rid: Long = 0L,
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Pgc(pgc: bilibili.dynamic.gateway.AdditionalPGC) : Item<bilibili.dynamic.gateway.AdditionalPGC>(pgc)
        public class Goods(goods: bilibili.dynamic.gateway.AdditionGoods) : Item<bilibili.dynamic.gateway.AdditionGoods>(goods)
        public class Vote(vote: bilibili.dynamic.gateway.AdditionVote) : Item<bilibili.dynamic.gateway.AdditionVote>(vote)
        public class Common(common: bilibili.dynamic.gateway.AdditionCommon) : Item<bilibili.dynamic.gateway.AdditionCommon>(common)
        public class Esport(esport: bilibili.dynamic.gateway.AdditionEsport) : Item<bilibili.dynamic.gateway.AdditionEsport>(esport)
        public class Vote2(vote2: bilibili.dynamic.gateway.AdditionVote2) : Item<bilibili.dynamic.gateway.AdditionVote2>(vote2)
        public class Ugc(ugc: bilibili.dynamic.gateway.AdditionUgc) : Item<bilibili.dynamic.gateway.AdditionUgc>(ugc)
        public class Up(up: bilibili.dynamic.gateway.AdditionUP) : Item<bilibili.dynamic.gateway.AdditionUP>(up)
    }

    val pgc: bilibili.dynamic.gateway.AdditionalPGC?
        get() = (item as? Item.Pgc)?.value
    val goods: bilibili.dynamic.gateway.AdditionGoods?
        get() = (item as? Item.Goods)?.value
    val vote: bilibili.dynamic.gateway.AdditionVote?
        get() = (item as? Item.Vote)?.value
    val common: bilibili.dynamic.gateway.AdditionCommon?
        get() = (item as? Item.Common)?.value
    val esport: bilibili.dynamic.gateway.AdditionEsport?
        get() = (item as? Item.Esport)?.value
    val vote2: bilibili.dynamic.gateway.AdditionVote2?
        get() = (item as? Item.Vote2)?.value
    val ugc: bilibili.dynamic.gateway.AdditionUgc?
        get() = (item as? Item.Ugc)?.value
    val up: bilibili.dynamic.gateway.AdditionUP?
        get() = (item as? Item.Up)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAdditional = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAdditional> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAdditional> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAdditional by lazy { bilibili.dynamic.gateway.ModuleAdditional() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAdditional = bilibili.dynamic.gateway.ModuleAdditional.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAdditional> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAdditional",
            messageClass = bilibili.dynamic.gateway.ModuleAdditional::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.AdditionalType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ModuleAdditional::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pgc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalPGC.Companion),
                        oneofMember = true,
                        jsonName = "pgc",
                        value = bilibili.dynamic.gateway.ModuleAdditional::pgc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionGoods.Companion),
                        oneofMember = true,
                        jsonName = "goods",
                        value = bilibili.dynamic.gateway.ModuleAdditional::goods
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVote.Companion),
                        oneofMember = true,
                        jsonName = "vote",
                        value = bilibili.dynamic.gateway.ModuleAdditional::vote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "common",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionCommon.Companion),
                        oneofMember = true,
                        jsonName = "common",
                        value = bilibili.dynamic.gateway.ModuleAdditional::common
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "esport",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionEsport.Companion),
                        oneofMember = true,
                        jsonName = "esport",
                        value = bilibili.dynamic.gateway.ModuleAdditional::esport
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.dynamic.gateway.ModuleAdditional::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vote2",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionVote2.Companion),
                        oneofMember = true,
                        jsonName = "vote2",
                        value = bilibili.dynamic.gateway.ModuleAdditional::vote2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionUgc.Companion),
                        oneofMember = true,
                        jsonName = "ugc",
                        value = bilibili.dynamic.gateway.ModuleAdditional::ugc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionUP.Companion),
                        oneofMember = true,
                        jsonName = "up",
                        value = bilibili.dynamic.gateway.ModuleAdditional::up
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAuthor(
    val mid: Long = 0L,
    val ptimeLabelText: String = "",
    val author: bilibili.dynamic.gateway.UserInfo? = null,
    val decorateCard: bilibili.dynamic.gateway.DecorateCard? = null,
    val uri: String = "",
    val tpList: List<bilibili.dynamic.gateway.ThreePointItem> = emptyList(),
    val badgeType: bilibili.dynamic.gateway.ModuleAuthorBadgeType = bilibili.dynamic.gateway.ModuleAuthorBadgeType.fromValue(0),
    val badgeButton: bilibili.dynamic.gateway.ModuleAuthorBadgeButton? = null,
    val attend: Int = 0,
    val relation: bilibili.dynamic.gateway.Relation? = null,
    val weight: bilibili.dynamic.gateway.Weight? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAuthor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAuthor> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAuthor by lazy { bilibili.dynamic.gateway.ModuleAuthor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAuthor = bilibili.dynamic.gateway.ModuleAuthor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthor> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAuthor",
            messageClass = bilibili.dynamic.gateway.ModuleAuthor::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dynamic.gateway.ModuleAuthor::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ptime_label_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ptimeLabelText",
                        value = bilibili.dynamic.gateway.ModuleAuthor::ptimeLabelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UserInfo.Companion),
                        jsonName = "author",
                        value = bilibili.dynamic.gateway.ModuleAuthor::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "decorate_card",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.DecorateCard.Companion),
                        jsonName = "decorateCard",
                        value = bilibili.dynamic.gateway.ModuleAuthor::decorateCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ModuleAuthor::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tp_list",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ThreePointItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointItem.Companion)),
                        jsonName = "tpList",
                        value = bilibili.dynamic.gateway.ModuleAuthor::tpList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ModuleAuthorBadgeType.Companion),
                        jsonName = "badgeType",
                        value = bilibili.dynamic.gateway.ModuleAuthor::badgeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge_button",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAuthorBadgeButton.Companion),
                        jsonName = "badgeButton",
                        value = bilibili.dynamic.gateway.ModuleAuthor::badgeButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attend",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attend",
                        value = bilibili.dynamic.gateway.ModuleAuthor::attend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.dynamic.gateway.ModuleAuthor::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weight",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Weight.Companion),
                        jsonName = "weight",
                        value = bilibili.dynamic.gateway.ModuleAuthor::weight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAuthorBadgeButton(
    val icon: String = "",
    val title: String = "",
    val state: Int = 0,
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAuthorBadgeButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorBadgeButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAuthorBadgeButton> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAuthorBadgeButton by lazy { bilibili.dynamic.gateway.ModuleAuthorBadgeButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAuthorBadgeButton = bilibili.dynamic.gateway.ModuleAuthorBadgeButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorBadgeButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAuthorBadgeButton",
            messageClass = bilibili.dynamic.gateway.ModuleAuthorBadgeButton::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ModuleAuthorBadgeButton::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleAuthorBadgeButton::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.dynamic.gateway.ModuleAuthorBadgeButton::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.ModuleAuthorBadgeButton::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAuthorForward(
    val title: List<bilibili.dynamic.gateway.ModuleAuthorForwardTitle> = emptyList(),
    val url: String = "",
    val uid: Long = 0L,
    val ptimeLabelText: String = "",
    val showFollow: Boolean = false,
    val faceUrl: String = "",
    val relation: bilibili.dynamic.gateway.Relation? = null,
    val tpList: List<bilibili.dynamic.gateway.ThreePointItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAuthorForward = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorForward> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAuthorForward> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAuthorForward by lazy { bilibili.dynamic.gateway.ModuleAuthorForward() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAuthorForward = bilibili.dynamic.gateway.ModuleAuthorForward.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorForward> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAuthorForward",
            messageClass = bilibili.dynamic.gateway.ModuleAuthorForward::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ModuleAuthorForwardTitle>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleAuthorForwardTitle.Companion)),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ptime_label_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ptimeLabelText",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::ptimeLabelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_follow",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showFollow",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::showFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "faceUrl",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::faceUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tp_list",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ThreePointItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointItem.Companion)),
                        jsonName = "tpList",
                        value = bilibili.dynamic.gateway.ModuleAuthorForward::tpList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleAuthorForwardTitle(
    val text: String = "",
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleAuthorForwardTitle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorForwardTitle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleAuthorForwardTitle> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleAuthorForwardTitle by lazy { bilibili.dynamic.gateway.ModuleAuthorForwardTitle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleAuthorForwardTitle = bilibili.dynamic.gateway.ModuleAuthorForwardTitle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleAuthorForwardTitle> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleAuthorForwardTitle",
            messageClass = bilibili.dynamic.gateway.ModuleAuthorForwardTitle::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.ModuleAuthorForwardTitle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.ModuleAuthorForwardTitle::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleBanner(
    val title: String = "",
    val type: bilibili.dynamic.gateway.ModuleBannerType = bilibili.dynamic.gateway.ModuleBannerType.fromValue(0),
    val dislikeText: String = "",
    val dislikeIcon: String = "",
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class User(user: bilibili.dynamic.gateway.ModuleBannerUser) : Item<bilibili.dynamic.gateway.ModuleBannerUser>(user)
    }

    val user: bilibili.dynamic.gateway.ModuleBannerUser?
        get() = (item as? Item.User)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleBanner = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBanner> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleBanner> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleBanner by lazy { bilibili.dynamic.gateway.ModuleBanner() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleBanner = bilibili.dynamic.gateway.ModuleBanner.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBanner> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleBanner",
            messageClass = bilibili.dynamic.gateway.ModuleBanner::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleBanner::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ModuleBannerType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ModuleBanner::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleBannerUser.Companion),
                        oneofMember = true,
                        jsonName = "user",
                        value = bilibili.dynamic.gateway.ModuleBanner::user
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dislikeText",
                        value = bilibili.dynamic.gateway.ModuleBanner::dislikeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dislikeIcon",
                        value = bilibili.dynamic.gateway.ModuleBanner::dislikeIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleBannerUser(
    val list: List<bilibili.dynamic.gateway.ModuleBannerUserItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleBannerUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBannerUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleBannerUser> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleBannerUser by lazy { bilibili.dynamic.gateway.ModuleBannerUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleBannerUser = bilibili.dynamic.gateway.ModuleBannerUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBannerUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleBannerUser",
            messageClass = bilibili.dynamic.gateway.ModuleBannerUser::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ModuleBannerUserItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleBannerUserItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.ModuleBannerUser::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleBannerUserItem(
    val face: String = "",
    val name: String = "",
    val uid: Long = 0L,
    val liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0),
    val official: bilibili.dynamic.gateway.OfficialVerify? = null,
    val vip: bilibili.dynamic.gateway.VipInfo? = null,
    val label: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleBannerUserItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBannerUserItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleBannerUserItem> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleBannerUserItem by lazy { bilibili.dynamic.gateway.ModuleBannerUserItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleBannerUserItem = bilibili.dynamic.gateway.ModuleBannerUserItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleBannerUserItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleBannerUserItem",
            messageClass = bilibili.dynamic.gateway.ModuleBannerUserItem::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_state",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LiveState.Companion),
                        jsonName = "liveState",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::liveState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.OfficialVerify.Companion),
                        jsonName = "official",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ModuleBannerUserItem::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleButtom(
    val moduleStat: bilibili.dynamic.gateway.ModuleStat? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleButtom = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleButtom> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleButtom> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleButtom by lazy { bilibili.dynamic.gateway.ModuleButtom() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleButtom = bilibili.dynamic.gateway.ModuleButtom.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleButtom> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleButtom",
            messageClass = bilibili.dynamic.gateway.ModuleButtom::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_stat",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleStat.Companion),
                        jsonName = "moduleStat",
                        value = bilibili.dynamic.gateway.ModuleButtom::moduleStat
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleComment(
    val cmtShowItem: List<bilibili.dynamic.gateway.CmtShowItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleComment = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleComment> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleComment> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleComment by lazy { bilibili.dynamic.gateway.ModuleComment() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleComment = bilibili.dynamic.gateway.ModuleComment.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleComment> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleComment",
            messageClass = bilibili.dynamic.gateway.ModuleComment::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cmtShowItem",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.CmtShowItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.CmtShowItem.Companion)),
                        jsonName = "cmtShowItem",
                        value = bilibili.dynamic.gateway.ModuleComment::cmtShowItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleDesc(
    val desc: List<bilibili.dynamic.gateway.Description> = emptyList(),
    val jumpUri: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleDesc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDesc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleDesc> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleDesc by lazy { bilibili.dynamic.gateway.ModuleDesc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleDesc = bilibili.dynamic.gateway.ModuleDesc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDesc> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleDesc",
            messageClass = bilibili.dynamic.gateway.ModuleDesc::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.Description>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Description.Companion)),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.ModuleDesc::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUri",
                        value = bilibili.dynamic.gateway.ModuleDesc::jumpUri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.ModuleDesc::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleDescGoods(
    val sourceType: Int = 0,
    val jumpUrl: String = "",
    val schemaUrl: String = "",
    val itemId: Long = 0L,
    val openWhiteList: List<String> = emptyList(),
    val userWebV2: Boolean = false,
    val adMark: String = "",
    val schemaPackageName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleDescGoods = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDescGoods> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleDescGoods> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleDescGoods by lazy { bilibili.dynamic.gateway.ModuleDescGoods() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleDescGoods = bilibili.dynamic.gateway.ModuleDescGoods.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDescGoods> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleDescGoods",
            messageClass = bilibili.dynamic.gateway.ModuleDescGoods::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sourceType",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::sourceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaUrl",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::schemaUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemId",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::itemId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_white_list",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "openWhiteList",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::openWhiteList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_web_v2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "userWebV2",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::userWebV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_mark",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adMark",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::adMark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_package_name",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaPackageName",
                        value = bilibili.dynamic.gateway.ModuleDescGoods::schemaPackageName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleDispute(
    val title: String = "",
    val desc: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleDispute = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDispute> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleDispute> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleDispute by lazy { bilibili.dynamic.gateway.ModuleDispute() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleDispute = bilibili.dynamic.gateway.ModuleDispute.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDispute> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleDispute",
            messageClass = bilibili.dynamic.gateway.ModuleDispute::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleDispute::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.ModuleDispute::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ModuleDispute::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleDynamic(
    val type: bilibili.dynamic.gateway.ModuleDynamicType = bilibili.dynamic.gateway.ModuleDynamicType.fromValue(0),
    val moduleItem: ModuleItem<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class ModuleItem<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class DynArchive(dynArchive: bilibili.dynamic.gateway.MdlDynArchive) : ModuleItem<bilibili.dynamic.gateway.MdlDynArchive>(dynArchive)
        public class DynPgc(dynPgc: bilibili.dynamic.gateway.MdlDynPGC) : ModuleItem<bilibili.dynamic.gateway.MdlDynPGC>(dynPgc)
        public class DynCourSeason(dynCourSeason: bilibili.dynamic.gateway.MdlDynCourSeason) : ModuleItem<bilibili.dynamic.gateway.MdlDynCourSeason>(dynCourSeason)
        public class DynCourBatch(dynCourBatch: bilibili.dynamic.gateway.MdlDynCourBatch) : ModuleItem<bilibili.dynamic.gateway.MdlDynCourBatch>(dynCourBatch)
        public class DynForward(dynForward: bilibili.dynamic.gateway.MdlDynForward) : ModuleItem<bilibili.dynamic.gateway.MdlDynForward>(dynForward)
        public class DynDraw(dynDraw: bilibili.dynamic.gateway.MdlDynDraw) : ModuleItem<bilibili.dynamic.gateway.MdlDynDraw>(dynDraw)
        public class DynArticle(dynArticle: bilibili.dynamic.gateway.MdlDynArticle) : ModuleItem<bilibili.dynamic.gateway.MdlDynArticle>(dynArticle)
        public class DynMusic(dynMusic: bilibili.dynamic.gateway.MdlDynMusic) : ModuleItem<bilibili.dynamic.gateway.MdlDynMusic>(dynMusic)
        public class DynCommon(dynCommon: bilibili.dynamic.gateway.MdlDynCommon) : ModuleItem<bilibili.dynamic.gateway.MdlDynCommon>(dynCommon)
        public class DynCommonLive(dynCommonLive: bilibili.dynamic.gateway.MdlDynLive) : ModuleItem<bilibili.dynamic.gateway.MdlDynLive>(dynCommonLive)
        public class DynMedialist(dynMedialist: bilibili.dynamic.gateway.MdlDynMedialist) : ModuleItem<bilibili.dynamic.gateway.MdlDynMedialist>(dynMedialist)
        public class DynApplet(dynApplet: bilibili.dynamic.gateway.MdlDynApplet) : ModuleItem<bilibili.dynamic.gateway.MdlDynApplet>(dynApplet)
        public class DynSubscription(dynSubscription: bilibili.dynamic.gateway.MdlDynSubscription) : ModuleItem<bilibili.dynamic.gateway.MdlDynSubscription>(dynSubscription)
        public class DynLiveRcmd(dynLiveRcmd: bilibili.dynamic.gateway.MdlDynLiveRcmd) : ModuleItem<bilibili.dynamic.gateway.MdlDynLiveRcmd>(dynLiveRcmd)
        public class DynUgcSeason(dynUgcSeason: bilibili.dynamic.gateway.MdlDynUGCSeason) : ModuleItem<bilibili.dynamic.gateway.MdlDynUGCSeason>(dynUgcSeason)
        public class DynSubscriptionNew(dynSubscriptionNew: bilibili.dynamic.gateway.MdlDynSubscriptionNew) : ModuleItem<bilibili.dynamic.gateway.MdlDynSubscriptionNew>(dynSubscriptionNew)
    }

    val dynArchive: bilibili.dynamic.gateway.MdlDynArchive?
        get() = (moduleItem as? ModuleItem.DynArchive)?.value
    val dynPgc: bilibili.dynamic.gateway.MdlDynPGC?
        get() = (moduleItem as? ModuleItem.DynPgc)?.value
    val dynCourSeason: bilibili.dynamic.gateway.MdlDynCourSeason?
        get() = (moduleItem as? ModuleItem.DynCourSeason)?.value
    val dynCourBatch: bilibili.dynamic.gateway.MdlDynCourBatch?
        get() = (moduleItem as? ModuleItem.DynCourBatch)?.value
    val dynForward: bilibili.dynamic.gateway.MdlDynForward?
        get() = (moduleItem as? ModuleItem.DynForward)?.value
    val dynDraw: bilibili.dynamic.gateway.MdlDynDraw?
        get() = (moduleItem as? ModuleItem.DynDraw)?.value
    val dynArticle: bilibili.dynamic.gateway.MdlDynArticle?
        get() = (moduleItem as? ModuleItem.DynArticle)?.value
    val dynMusic: bilibili.dynamic.gateway.MdlDynMusic?
        get() = (moduleItem as? ModuleItem.DynMusic)?.value
    val dynCommon: bilibili.dynamic.gateway.MdlDynCommon?
        get() = (moduleItem as? ModuleItem.DynCommon)?.value
    val dynCommonLive: bilibili.dynamic.gateway.MdlDynLive?
        get() = (moduleItem as? ModuleItem.DynCommonLive)?.value
    val dynMedialist: bilibili.dynamic.gateway.MdlDynMedialist?
        get() = (moduleItem as? ModuleItem.DynMedialist)?.value
    val dynApplet: bilibili.dynamic.gateway.MdlDynApplet?
        get() = (moduleItem as? ModuleItem.DynApplet)?.value
    val dynSubscription: bilibili.dynamic.gateway.MdlDynSubscription?
        get() = (moduleItem as? ModuleItem.DynSubscription)?.value
    val dynLiveRcmd: bilibili.dynamic.gateway.MdlDynLiveRcmd?
        get() = (moduleItem as? ModuleItem.DynLiveRcmd)?.value
    val dynUgcSeason: bilibili.dynamic.gateway.MdlDynUGCSeason?
        get() = (moduleItem as? ModuleItem.DynUgcSeason)?.value
    val dynSubscriptionNew: bilibili.dynamic.gateway.MdlDynSubscriptionNew?
        get() = (moduleItem as? ModuleItem.DynSubscriptionNew)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleDynamic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDynamic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleDynamic> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleDynamic by lazy { bilibili.dynamic.gateway.ModuleDynamic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleDynamic = bilibili.dynamic.gateway.ModuleDynamic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleDynamic> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleDynamic",
            messageClass = bilibili.dynamic.gateway.ModuleDynamic::class,
            messageCompanion = this,
            fields = buildList(17) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ModuleDynamicType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ModuleDynamic::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_archive",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynArchive.Companion),
                        oneofMember = true,
                        jsonName = "dynArchive",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynArchive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_pgc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynPGC.Companion),
                        oneofMember = true,
                        jsonName = "dynPgc",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynPgc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_cour_season",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynCourSeason.Companion),
                        oneofMember = true,
                        jsonName = "dynCourSeason",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynCourSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_cour_batch",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynCourBatch.Companion),
                        oneofMember = true,
                        jsonName = "dynCourBatch",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynCourBatch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_forward",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynForward.Companion),
                        oneofMember = true,
                        jsonName = "dynForward",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynForward
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_draw",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynDraw.Companion),
                        oneofMember = true,
                        jsonName = "dynDraw",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynDraw
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_article",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynArticle.Companion),
                        oneofMember = true,
                        jsonName = "dynArticle",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynArticle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_music",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynMusic.Companion),
                        oneofMember = true,
                        jsonName = "dynMusic",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynMusic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_common",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynCommon.Companion),
                        oneofMember = true,
                        jsonName = "dynCommon",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynCommon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_common_live",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynLive.Companion),
                        oneofMember = true,
                        jsonName = "dynCommonLive",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynCommonLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_medialist",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynMedialist.Companion),
                        oneofMember = true,
                        jsonName = "dynMedialist",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynMedialist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_applet",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynApplet.Companion),
                        oneofMember = true,
                        jsonName = "dynApplet",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynApplet
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_subscription",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynSubscription.Companion),
                        oneofMember = true,
                        jsonName = "dynSubscription",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynSubscription
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_live_rcmd",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynLiveRcmd.Companion),
                        oneofMember = true,
                        jsonName = "dynLiveRcmd",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynLiveRcmd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_ugc_season",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynUGCSeason.Companion),
                        oneofMember = true,
                        jsonName = "dynUgcSeason",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynUgcSeason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_subscription_new",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.MdlDynSubscriptionNew.Companion),
                        oneofMember = true,
                        jsonName = "dynSubscriptionNew",
                        value = bilibili.dynamic.gateway.ModuleDynamic::dynSubscriptionNew
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleExtend(
    val extend: List<bilibili.dynamic.gateway.ModuleExtendItem> = emptyList(),
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleExtend = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleExtend> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleExtend> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleExtend by lazy { bilibili.dynamic.gateway.ModuleExtend() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleExtend = bilibili.dynamic.gateway.ModuleExtend.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleExtend> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleExtend",
            messageClass = bilibili.dynamic.gateway.ModuleExtend::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extend",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ModuleExtendItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ModuleExtendItem.Companion)),
                        jsonName = "extend",
                        value = bilibili.dynamic.gateway.ModuleExtend::extend
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ModuleExtend::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleExtendItem(
    val type: bilibili.dynamic.gateway.DynExtendType = bilibili.dynamic.gateway.DynExtendType.fromValue(0),
    val extend: Extend<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Extend<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ExtInfoTopic(extInfoTopic: bilibili.dynamic.gateway.ExtInfoTopic) : Extend<bilibili.dynamic.gateway.ExtInfoTopic>(extInfoTopic)
        public class ExtInfoLbs(extInfoLbs: bilibili.dynamic.gateway.ExtInfoLBS) : Extend<bilibili.dynamic.gateway.ExtInfoLBS>(extInfoLbs)
        public class ExtInfoHot(extInfoHot: bilibili.dynamic.gateway.ExtInfoHot) : Extend<bilibili.dynamic.gateway.ExtInfoHot>(extInfoHot)
        public class ExtInfoGame(extInfoGame: bilibili.dynamic.gateway.ExtInfoGame) : Extend<bilibili.dynamic.gateway.ExtInfoGame>(extInfoGame)
        public class ExtInfoCommon(extInfoCommon: bilibili.dynamic.gateway.ExtInfoCommon) : Extend<bilibili.dynamic.gateway.ExtInfoCommon>(extInfoCommon)
        public class ExtInfoOgv(extInfoOgv: bilibili.dynamic.gateway.ExtInfoOGV) : Extend<bilibili.dynamic.gateway.ExtInfoOGV>(extInfoOgv)
    }

    val extInfoTopic: bilibili.dynamic.gateway.ExtInfoTopic?
        get() = (extend as? Extend.ExtInfoTopic)?.value
    val extInfoLbs: bilibili.dynamic.gateway.ExtInfoLBS?
        get() = (extend as? Extend.ExtInfoLbs)?.value
    val extInfoHot: bilibili.dynamic.gateway.ExtInfoHot?
        get() = (extend as? Extend.ExtInfoHot)?.value
    val extInfoGame: bilibili.dynamic.gateway.ExtInfoGame?
        get() = (extend as? Extend.ExtInfoGame)?.value
    val extInfoCommon: bilibili.dynamic.gateway.ExtInfoCommon?
        get() = (extend as? Extend.ExtInfoCommon)?.value
    val extInfoOgv: bilibili.dynamic.gateway.ExtInfoOGV?
        get() = (extend as? Extend.ExtInfoOgv)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleExtendItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleExtendItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleExtendItem> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleExtendItem by lazy { bilibili.dynamic.gateway.ModuleExtendItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleExtendItem = bilibili.dynamic.gateway.ModuleExtendItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleExtendItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleExtendItem",
            messageClass = bilibili.dynamic.gateway.ModuleExtendItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.DynExtendType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_topic",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoTopic.Companion),
                        oneofMember = true,
                        jsonName = "extInfoTopic",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoTopic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_lbs",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoLBS.Companion),
                        oneofMember = true,
                        jsonName = "extInfoLbs",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoLbs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_hot",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoHot.Companion),
                        oneofMember = true,
                        jsonName = "extInfoHot",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoHot
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_game",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoGame.Companion),
                        oneofMember = true,
                        jsonName = "extInfoGame",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_common",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoCommon.Companion),
                        oneofMember = true,
                        jsonName = "extInfoCommon",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoCommon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ext_info_ogv",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ExtInfoOGV.Companion),
                        oneofMember = true,
                        jsonName = "extInfoOgv",
                        value = bilibili.dynamic.gateway.ModuleExtendItem::extInfoOgv
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleFold(
    val foldType: bilibili.dynamic.gateway.FoldType = bilibili.dynamic.gateway.FoldType.fromValue(0),
    val text: String = "",
    val foldIds: String = "",
    val foldUsers: List<bilibili.dynamic.gateway.UserInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleFold = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleFold> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleFold> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleFold by lazy { bilibili.dynamic.gateway.ModuleFold() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleFold = bilibili.dynamic.gateway.ModuleFold.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleFold> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleFold",
            messageClass = bilibili.dynamic.gateway.ModuleFold::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fold_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.FoldType.Companion),
                        jsonName = "foldType",
                        value = bilibili.dynamic.gateway.ModuleFold::foldType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.ModuleFold::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fold_ids",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "foldIds",
                        value = bilibili.dynamic.gateway.ModuleFold::foldIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fold_users",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.UserInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UserInfo.Companion)),
                        jsonName = "foldUsers",
                        value = bilibili.dynamic.gateway.ModuleFold::foldUsers
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleInteraction(
    val interactionItem: List<bilibili.dynamic.gateway.InteractionItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleInteraction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleInteraction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleInteraction> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleInteraction by lazy { bilibili.dynamic.gateway.ModuleInteraction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleInteraction = bilibili.dynamic.gateway.ModuleInteraction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleInteraction> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleInteraction",
            messageClass = bilibili.dynamic.gateway.ModuleInteraction::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interaction_item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.InteractionItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.InteractionItem.Companion)),
                        jsonName = "interactionItem",
                        value = bilibili.dynamic.gateway.ModuleInteraction::interactionItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleItemNull(
    val icon: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleItemNull = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleItemNull> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleItemNull> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleItemNull by lazy { bilibili.dynamic.gateway.ModuleItemNull() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleItemNull = bilibili.dynamic.gateway.ModuleItemNull.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleItemNull> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleItemNull",
            messageClass = bilibili.dynamic.gateway.ModuleItemNull::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ModuleItemNull::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.ModuleItemNull::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleLikeUser(
    val likeUsers: List<bilibili.dynamic.gateway.LikeUser> = emptyList(),
    val displayText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleLikeUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleLikeUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleLikeUser> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleLikeUser by lazy { bilibili.dynamic.gateway.ModuleLikeUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleLikeUser = bilibili.dynamic.gateway.ModuleLikeUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleLikeUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleLikeUser",
            messageClass = bilibili.dynamic.gateway.ModuleLikeUser::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_users",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.LikeUser>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.LikeUser.Companion)),
                        jsonName = "likeUsers",
                        value = bilibili.dynamic.gateway.ModuleLikeUser::likeUsers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayText",
                        value = bilibili.dynamic.gateway.ModuleLikeUser::displayText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleRecommend(
    val moduleTitle: String = "",
    val image: String = "",
    val tag: String = "",
    val title: String = "",
    val jumpUrl: String = "",
    val ad: List<com.google.protobuf.Any> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleRecommend = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleRecommend> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleRecommend> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleRecommend by lazy { bilibili.dynamic.gateway.ModuleRecommend() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleRecommend = bilibili.dynamic.gateway.ModuleRecommend.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleRecommend> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleRecommend",
            messageClass = bilibili.dynamic.gateway.ModuleRecommend::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "moduleTitle",
                        value = bilibili.dynamic.gateway.ModuleRecommend::moduleTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.dynamic.gateway.ModuleRecommend::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tag",
                        value = bilibili.dynamic.gateway.ModuleRecommend::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleRecommend::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.ModuleRecommend::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Repeated<com.google.protobuf.Any>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion)),
                        jsonName = "ad",
                        value = bilibili.dynamic.gateway.ModuleRecommend::ad
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleShareInfo(
    val title: String = "",
    val shareChannels: List<bilibili.dynamic.gateway.ShareChannel> = emptyList(),
    val shareOrigin: String = "",
    val oid: String = "",
    val sid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleShareInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleShareInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleShareInfo> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleShareInfo by lazy { bilibili.dynamic.gateway.ModuleShareInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleShareInfo = bilibili.dynamic.gateway.ModuleShareInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleShareInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleShareInfo",
            messageClass = bilibili.dynamic.gateway.ModuleShareInfo::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ModuleShareInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_channels",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ShareChannel>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ShareChannel.Companion)),
                        jsonName = "shareChannels",
                        value = bilibili.dynamic.gateway.ModuleShareInfo::shareChannels
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_origin",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareOrigin",
                        value = bilibili.dynamic.gateway.ModuleShareInfo::shareOrigin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "oid",
                        value = bilibili.dynamic.gateway.ModuleShareInfo::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sid",
                        value = bilibili.dynamic.gateway.ModuleShareInfo::sid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleStat(
    val repost: Long = 0L,
    val like: Long = 0L,
    val reply: Long = 0L,
    val likeInfo: bilibili.dynamic.gateway.LikeInfo? = null,
    val noComment: Boolean = false,
    val noForward: Boolean = false,
    val replyUrl: String = "",
    val noCommentText: String = "",
    val noForwardText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleStat> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleStat by lazy { bilibili.dynamic.gateway.ModuleStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleStat = bilibili.dynamic.gateway.ModuleStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleStat",
            messageClass = bilibili.dynamic.gateway.ModuleStat::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "repost",
                        value = bilibili.dynamic.gateway.ModuleStat::repost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "like",
                        value = bilibili.dynamic.gateway.ModuleStat::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reply",
                        value = bilibili.dynamic.gateway.ModuleStat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_info",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.LikeInfo.Companion),
                        jsonName = "likeInfo",
                        value = bilibili.dynamic.gateway.ModuleStat::likeInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_comment",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noComment",
                        value = bilibili.dynamic.gateway.ModuleStat::noComment
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_forward",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "noForward",
                        value = bilibili.dynamic.gateway.ModuleStat::noForward
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "replyUrl",
                        value = bilibili.dynamic.gateway.ModuleStat::replyUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_comment_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noCommentText",
                        value = bilibili.dynamic.gateway.ModuleStat::noCommentText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_forward_text",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noForwardText",
                        value = bilibili.dynamic.gateway.ModuleStat::noForwardText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ModuleTop(
    val tpList: List<bilibili.dynamic.gateway.ThreePointItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ModuleTop = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleTop> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ModuleTop> {
        public val defaultInstance: bilibili.dynamic.gateway.ModuleTop by lazy { bilibili.dynamic.gateway.ModuleTop() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ModuleTop = bilibili.dynamic.gateway.ModuleTop.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ModuleTop> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ModuleTop",
            messageClass = bilibili.dynamic.gateway.ModuleTop::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tp_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ThreePointItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointItem.Companion)),
                        jsonName = "tpList",
                        value = bilibili.dynamic.gateway.ModuleTop::tpList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Nameplate(
    val nid: Long = 0L,
    val name: String = "",
    val image: String = "",
    val imageSmall: String = "",
    val level: String = "",
    val condition: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Nameplate = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Nameplate> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Nameplate> {
        public val defaultInstance: bilibili.dynamic.gateway.Nameplate by lazy { bilibili.dynamic.gateway.Nameplate() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Nameplate = bilibili.dynamic.gateway.Nameplate.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Nameplate> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Nameplate",
            messageClass = bilibili.dynamic.gateway.Nameplate::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "nid",
                        value = bilibili.dynamic.gateway.Nameplate::nid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.Nameplate::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.dynamic.gateway.Nameplate::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_small",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageSmall",
                        value = bilibili.dynamic.gateway.Nameplate::imageSmall
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "level",
                        value = bilibili.dynamic.gateway.Nameplate::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "condition",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "condition",
                        value = bilibili.dynamic.gateway.Nameplate::condition
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NewEP(
    val id: Int = 0,
    val indexShow: String = "",
    val cover: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.NewEP = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NewEP> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.NewEP> {
        public val defaultInstance: bilibili.dynamic.gateway.NewEP by lazy { bilibili.dynamic.gateway.NewEP() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.NewEP = bilibili.dynamic.gateway.NewEP.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NewEP> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.NewEP",
            messageClass = bilibili.dynamic.gateway.NewEP::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.NewEP::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index_show",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "indexShow",
                        value = bilibili.dynamic.gateway.NewEP::indexShow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.dynamic.gateway.NewEP::cover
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
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.NoReply> {
        public val defaultInstance: bilibili.dynamic.gateway.NoReply by lazy { bilibili.dynamic.gateway.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.NoReply = bilibili.dynamic.gateway.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.NoReply",
            messageClass = bilibili.dynamic.gateway.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class NoReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.NoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.NoReq> {
        public val defaultInstance: bilibili.dynamic.gateway.NoReq by lazy { bilibili.dynamic.gateway.NoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.NoReq = bilibili.dynamic.gateway.NoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.NoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.NoReq",
            messageClass = bilibili.dynamic.gateway.NoReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class OfficialVerify(
    val type: Int = 0,
    val desc: String = "",
    val isAtten: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.OfficialVerify = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.OfficialVerify> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.OfficialVerify> {
        public val defaultInstance: bilibili.dynamic.gateway.OfficialVerify by lazy { bilibili.dynamic.gateway.OfficialVerify() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.OfficialVerify = bilibili.dynamic.gateway.OfficialVerify.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.OfficialVerify> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.OfficialVerify",
            messageClass = bilibili.dynamic.gateway.OfficialVerify::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.OfficialVerify::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.gateway.OfficialVerify::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_atten",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isAtten",
                        value = bilibili.dynamic.gateway.OfficialVerify::isAtten
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PGCSeason(
    val isFinish: Int = 0,
    val title: String = "",
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.PGCSeason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PGCSeason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.PGCSeason> {
        public val defaultInstance: bilibili.dynamic.gateway.PGCSeason by lazy { bilibili.dynamic.gateway.PGCSeason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.PGCSeason = bilibili.dynamic.gateway.PGCSeason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PGCSeason> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.PGCSeason",
            messageClass = bilibili.dynamic.gateway.PGCSeason::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_finish",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFinish",
                        value = bilibili.dynamic.gateway.PGCSeason::isFinish
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.PGCSeason::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.PGCSeason::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerArgs(
    val qn: Long = 0L,
    val fnver: Long = 0L,
    val fnval: Long = 0L,
    val forceHost: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.PlayerArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PlayerArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.PlayerArgs> {
        public val defaultInstance: bilibili.dynamic.gateway.PlayerArgs by lazy { bilibili.dynamic.gateway.PlayerArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.PlayerArgs = bilibili.dynamic.gateway.PlayerArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PlayerArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.PlayerArgs",
            messageClass = bilibili.dynamic.gateway.PlayerArgs::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.dynamic.gateway.PlayerArgs::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnver",
                        value = bilibili.dynamic.gateway.PlayerArgs::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnval",
                        value = bilibili.dynamic.gateway.PlayerArgs::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "forceHost",
                        value = bilibili.dynamic.gateway.PlayerArgs::forceHost
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayurlParam(
    val qn: Int = 0,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val forceHost: Int = 0,
    val fourk: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.PlayurlParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PlayurlParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.PlayurlParam> {
        public val defaultInstance: bilibili.dynamic.gateway.PlayurlParam by lazy { bilibili.dynamic.gateway.PlayurlParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.PlayurlParam = bilibili.dynamic.gateway.PlayurlParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.PlayurlParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.PlayurlParam",
            messageClass = bilibili.dynamic.gateway.PlayurlParam::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "qn",
                        value = bilibili.dynamic.gateway.PlayurlParam::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.dynamic.gateway.PlayurlParam::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.dynamic.gateway.PlayurlParam::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "force_host",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "forceHost",
                        value = bilibili.dynamic.gateway.PlayurlParam::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fourk",
                        value = bilibili.dynamic.gateway.PlayurlParam::fourk
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RcmdUPsParam(
    val dislikeTs: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.RcmdUPsParam = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.RcmdUPsParam> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.RcmdUPsParam> {
        public val defaultInstance: bilibili.dynamic.gateway.RcmdUPsParam by lazy { bilibili.dynamic.gateway.RcmdUPsParam() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.RcmdUPsParam = bilibili.dynamic.gateway.RcmdUPsParam.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.RcmdUPsParam> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.RcmdUPsParam",
            messageClass = bilibili.dynamic.gateway.RcmdUPsParam::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dislikeTs",
                        value = bilibili.dynamic.gateway.RcmdUPsParam::dislikeTs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relation(
    val status: bilibili.dynamic.gateway.RelationStatus = bilibili.dynamic.gateway.RelationStatus.fromValue(0),
    val isFollow: Int = 0,
    val isFollowed: Int = 0,
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Relation> {
        public val defaultInstance: bilibili.dynamic.gateway.Relation by lazy { bilibili.dynamic.gateway.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Relation = bilibili.dynamic.gateway.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Relation",
            messageClass = bilibili.dynamic.gateway.Relation::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.RelationStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.Relation::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollow",
                        value = bilibili.dynamic.gateway.Relation::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_followed",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollowed",
                        value = bilibili.dynamic.gateway.Relation::isFollowed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.Relation::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareChannel(
    val name: String = "",
    val image: String = "",
    val channel: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ShareChannel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ShareChannel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ShareChannel> {
        public val defaultInstance: bilibili.dynamic.gateway.ShareChannel by lazy { bilibili.dynamic.gateway.ShareChannel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ShareChannel = bilibili.dynamic.gateway.ShareChannel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ShareChannel> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ShareChannel",
            messageClass = bilibili.dynamic.gateway.ShareChannel::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.ShareChannel::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.dynamic.gateway.ShareChannel::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "channel",
                        value = bilibili.dynamic.gateway.ShareChannel::channel
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SortType(
    val sortType: Int = 0,
    val sortTypeName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.SortType = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.SortType> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.SortType> {
        public val defaultInstance: bilibili.dynamic.gateway.SortType by lazy { bilibili.dynamic.gateway.SortType() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.SortType = bilibili.dynamic.gateway.SortType.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.SortType> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.SortType",
            messageClass = bilibili.dynamic.gateway.SortType::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sortType",
                        value = bilibili.dynamic.gateway.SortType::sortType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_type_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sortTypeName",
                        value = bilibili.dynamic.gateway.SortType::sortTypeName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointAttention(
    val attentionIcon: String = "",
    val attentionText: String = "",
    val notAttentionIcon: String = "",
    val notAttentionText: String = "",
    val status: bilibili.dynamic.gateway.ThreePointAttentionStatus = bilibili.dynamic.gateway.ThreePointAttentionStatus.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointAttention = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointAttention> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointAttention> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointAttention by lazy { bilibili.dynamic.gateway.ThreePointAttention() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointAttention = bilibili.dynamic.gateway.ThreePointAttention.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointAttention> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointAttention",
            messageClass = bilibili.dynamic.gateway.ThreePointAttention::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "attentionIcon",
                        value = bilibili.dynamic.gateway.ThreePointAttention::attentionIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "attentionText",
                        value = bilibili.dynamic.gateway.ThreePointAttention::attentionText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "not_attention_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "notAttentionIcon",
                        value = bilibili.dynamic.gateway.ThreePointAttention::notAttentionIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "not_attention_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "notAttentionText",
                        value = bilibili.dynamic.gateway.ThreePointAttention::notAttentionText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ThreePointAttentionStatus.Companion),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.ThreePointAttention::status
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointAutoPlay(
    val openIcon: String = "",
    val openText: String = "",
    val closeIcon: String = "",
    val closeText: String = "",
    val openTextV2: String = "",
    val closeTextV2: String = "",
    val onlyIcon: String = "",
    val onlyText: String = "",
    val openIconV2: String = "",
    val closeIconV2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointAutoPlay = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointAutoPlay> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointAutoPlay> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointAutoPlay by lazy { bilibili.dynamic.gateway.ThreePointAutoPlay() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointAutoPlay = bilibili.dynamic.gateway.ThreePointAutoPlay.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointAutoPlay> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointAutoPlay",
            messageClass = bilibili.dynamic.gateway.ThreePointAutoPlay::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openIcon",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::openIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openText",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::openText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closeIcon",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::closeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closeText",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::closeText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_text_v2",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openTextV2",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::openTextV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_text_v2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closeTextV2",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::closeTextV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_icon",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlyIcon",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::onlyIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_text",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "onlyText",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::onlyText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "open_icon_v2",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "openIconV2",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::openIconV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_icon_v2",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "closeIconV2",
                        value = bilibili.dynamic.gateway.ThreePointAutoPlay::closeIconV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointDefault(
    val icon: String = "",
    val title: String = "",
    val uri: String = "",
    val id: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointDefault = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointDefault> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointDefault> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointDefault by lazy { bilibili.dynamic.gateway.ThreePointDefault() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointDefault = bilibili.dynamic.gateway.ThreePointDefault.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointDefault> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointDefault",
            messageClass = bilibili.dynamic.gateway.ThreePointDefault::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ThreePointDefault::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ThreePointDefault::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.ThreePointDefault::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.ThreePointDefault::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointDislike(
    val icon: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointDislike = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointDislike> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointDislike> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointDislike by lazy { bilibili.dynamic.gateway.ThreePointDislike() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointDislike = bilibili.dynamic.gateway.ThreePointDislike.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointDislike> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointDislike",
            messageClass = bilibili.dynamic.gateway.ThreePointDislike::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ThreePointDislike::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ThreePointDislike::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointFavorite(
    val icon: String = "",
    val title: String = "",
    val id: Long = 0L,
    val isFavourite: Boolean = false,
    val cancelIcon: String = "",
    val cancelTitle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointFavorite = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointFavorite> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointFavorite> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointFavorite by lazy { bilibili.dynamic.gateway.ThreePointFavorite() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointFavorite = bilibili.dynamic.gateway.ThreePointFavorite.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointFavorite> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointFavorite",
            messageClass = bilibili.dynamic.gateway.ThreePointFavorite::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_favourite",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isFavourite",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::isFavourite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cancel_icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cancelIcon",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::cancelIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cancel_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cancelTitle",
                        value = bilibili.dynamic.gateway.ThreePointFavorite::cancelTitle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointItem(
    val type: bilibili.dynamic.gateway.ThreePointType = bilibili.dynamic.gateway.ThreePointType.fromValue(0),
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Default(default: bilibili.dynamic.gateway.ThreePointDefault) : Item<bilibili.dynamic.gateway.ThreePointDefault>(default)
        public class AutoPlayer(autoPlayer: bilibili.dynamic.gateway.ThreePointAutoPlay) : Item<bilibili.dynamic.gateway.ThreePointAutoPlay>(autoPlayer)
        public class Share(share: bilibili.dynamic.gateway.ThreePointShare) : Item<bilibili.dynamic.gateway.ThreePointShare>(share)
        public class Attention(attention: bilibili.dynamic.gateway.ThreePointAttention) : Item<bilibili.dynamic.gateway.ThreePointAttention>(attention)
        public class Wait(wait: bilibili.dynamic.gateway.ThreePointWait) : Item<bilibili.dynamic.gateway.ThreePointWait>(wait)
        public class Dislike(dislike: bilibili.dynamic.gateway.ThreePointDislike) : Item<bilibili.dynamic.gateway.ThreePointDislike>(dislike)
        public class Favorite(favorite: bilibili.dynamic.gateway.ThreePointFavorite) : Item<bilibili.dynamic.gateway.ThreePointFavorite>(favorite)
    }

    val default: bilibili.dynamic.gateway.ThreePointDefault?
        get() = (item as? Item.Default)?.value
    val autoPlayer: bilibili.dynamic.gateway.ThreePointAutoPlay?
        get() = (item as? Item.AutoPlayer)?.value
    val share: bilibili.dynamic.gateway.ThreePointShare?
        get() = (item as? Item.Share)?.value
    val attention: bilibili.dynamic.gateway.ThreePointAttention?
        get() = (item as? Item.Attention)?.value
    val wait: bilibili.dynamic.gateway.ThreePointWait?
        get() = (item as? Item.Wait)?.value
    val dislike: bilibili.dynamic.gateway.ThreePointDislike?
        get() = (item as? Item.Dislike)?.value
    val favorite: bilibili.dynamic.gateway.ThreePointFavorite?
        get() = (item as? Item.Favorite)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointItem> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointItem by lazy { bilibili.dynamic.gateway.ThreePointItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointItem = bilibili.dynamic.gateway.ThreePointItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointItem",
            messageClass = bilibili.dynamic.gateway.ThreePointItem::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.ThreePointType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.ThreePointItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointDefault.Companion),
                        oneofMember = true,
                        jsonName = "default",
                        value = bilibili.dynamic.gateway.ThreePointItem::default
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "auto_player",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointAutoPlay.Companion),
                        oneofMember = true,
                        jsonName = "autoPlayer",
                        value = bilibili.dynamic.gateway.ThreePointItem::autoPlayer
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointShare.Companion),
                        oneofMember = true,
                        jsonName = "share",
                        value = bilibili.dynamic.gateway.ThreePointItem::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attention",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointAttention.Companion),
                        oneofMember = true,
                        jsonName = "attention",
                        value = bilibili.dynamic.gateway.ThreePointItem::attention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "wait",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointWait.Companion),
                        oneofMember = true,
                        jsonName = "wait",
                        value = bilibili.dynamic.gateway.ThreePointItem::wait
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointDislike.Companion),
                        oneofMember = true,
                        jsonName = "dislike",
                        value = bilibili.dynamic.gateway.ThreePointItem::dislike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favorite",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointFavorite.Companion),
                        oneofMember = true,
                        jsonName = "favorite",
                        value = bilibili.dynamic.gateway.ThreePointItem::favorite
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointShare(
    val icon: String = "",
    val title: String = "",
    val channel: List<bilibili.dynamic.gateway.ThreePointShareChannel> = emptyList(),
    val channelName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointShare = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointShare> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointShare> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointShare by lazy { bilibili.dynamic.gateway.ThreePointShare() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointShare = bilibili.dynamic.gateway.ThreePointShare.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointShare> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointShare",
            messageClass = bilibili.dynamic.gateway.ThreePointShare::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ThreePointShare::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ThreePointShare::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.ThreePointShareChannel>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.ThreePointShareChannel.Companion)),
                        jsonName = "channel",
                        value = bilibili.dynamic.gateway.ThreePointShare::channel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "channelName",
                        value = bilibili.dynamic.gateway.ThreePointShare::channelName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointShareChannel(
    val icon: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointShareChannel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointShareChannel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointShareChannel> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointShareChannel by lazy { bilibili.dynamic.gateway.ThreePointShareChannel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointShareChannel = bilibili.dynamic.gateway.ThreePointShareChannel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointShareChannel> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointShareChannel",
            messageClass = bilibili.dynamic.gateway.ThreePointShareChannel::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.ThreePointShareChannel::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.ThreePointShareChannel::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointWait(
    val additionIcon: String = "",
    val additionText: String = "",
    val noAdditionIcon: String = "",
    val noAdditionText: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.ThreePointWait = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointWait> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.ThreePointWait> {
        public val defaultInstance: bilibili.dynamic.gateway.ThreePointWait by lazy { bilibili.dynamic.gateway.ThreePointWait() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.ThreePointWait = bilibili.dynamic.gateway.ThreePointWait.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.ThreePointWait> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.ThreePointWait",
            messageClass = bilibili.dynamic.gateway.ThreePointWait::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "additionIcon",
                        value = bilibili.dynamic.gateway.ThreePointWait::additionIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "addition_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "additionText",
                        value = bilibili.dynamic.gateway.ThreePointWait::additionText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_addition_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noAdditionIcon",
                        value = bilibili.dynamic.gateway.ThreePointWait::noAdditionIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_addition_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "noAdditionText",
                        value = bilibili.dynamic.gateway.ThreePointWait::noAdditionText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.dynamic.gateway.ThreePointWait::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopicButton(
    val icon: String = "",
    val title: String = "",
    val jumpUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.TopicButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.TopicButton> {
        public val defaultInstance: bilibili.dynamic.gateway.TopicButton by lazy { bilibili.dynamic.gateway.TopicButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.TopicButton = bilibili.dynamic.gateway.TopicButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.TopicButton",
            messageClass = bilibili.dynamic.gateway.TopicButton::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.TopicButton::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.TopicButton::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUri",
                        value = bilibili.dynamic.gateway.TopicButton::jumpUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopicList(
    val title: String = "",
    val topicListItem: List<bilibili.dynamic.gateway.TopicListItem> = emptyList(),
    val actButton: bilibili.dynamic.gateway.TopicButton? = null,
    val moreButton: bilibili.dynamic.gateway.TopicButton? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.TopicList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.TopicList> {
        public val defaultInstance: bilibili.dynamic.gateway.TopicList by lazy { bilibili.dynamic.gateway.TopicList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.TopicList = bilibili.dynamic.gateway.TopicList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicList> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.TopicList",
            messageClass = bilibili.dynamic.gateway.TopicList::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.TopicList::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_list_item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.TopicListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.TopicListItem.Companion)),
                        jsonName = "topicListItem",
                        value = bilibili.dynamic.gateway.TopicList::topicListItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "act_button",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.TopicButton.Companion),
                        jsonName = "actButton",
                        value = bilibili.dynamic.gateway.TopicList::actButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.TopicButton.Companion),
                        jsonName = "moreButton",
                        value = bilibili.dynamic.gateway.TopicList::moreButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopicListItem(
    val icon: String = "",
    val iconTitle: String = "",
    val topicId: Long = 0L,
    val topicName: String = "",
    val url: String = "",
    val pos: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.TopicListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.TopicListItem> {
        public val defaultInstance: bilibili.dynamic.gateway.TopicListItem by lazy { bilibili.dynamic.gateway.TopicListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.TopicListItem = bilibili.dynamic.gateway.TopicListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.TopicListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.TopicListItem",
            messageClass = bilibili.dynamic.gateway.TopicListItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.TopicListItem::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconTitle",
                        value = bilibili.dynamic.gateway.TopicListItem::iconTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "topicId",
                        value = bilibili.dynamic.gateway.TopicListItem::topicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "topicName",
                        value = bilibili.dynamic.gateway.TopicListItem::topicName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dynamic.gateway.TopicListItem::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pos",
                        value = bilibili.dynamic.gateway.TopicListItem::pos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Unfollow(
    val title: String = "",
    val list: List<bilibili.dynamic.gateway.UnfollowUserItem> = emptyList(),
    val trackId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Unfollow = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Unfollow> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Unfollow> {
        public val defaultInstance: bilibili.dynamic.gateway.Unfollow by lazy { bilibili.dynamic.gateway.Unfollow() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Unfollow = bilibili.dynamic.gateway.Unfollow.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Unfollow> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Unfollow",
            messageClass = bilibili.dynamic.gateway.Unfollow::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.Unfollow::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.UnfollowUserItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UnfollowUserItem.Companion)),
                        jsonName = "list",
                        value = bilibili.dynamic.gateway.Unfollow::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "TrackId",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "TrackId",
                        value = bilibili.dynamic.gateway.Unfollow::trackId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UnfollowUserItem(
    val hasUpdate: Boolean = false,
    val face: String = "",
    val name: String = "",
    val uid: Long = 0L,
    val pos: Int = 0,
    val liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0),
    val official: bilibili.dynamic.gateway.OfficialVerify? = null,
    val vip: bilibili.dynamic.gateway.VipInfo? = null,
    val sign: String = "",
    val label: String = "",
    val button: bilibili.dynamic.gateway.AdditionalButton? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UnfollowUserItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UnfollowUserItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UnfollowUserItem> {
        public val defaultInstance: bilibili.dynamic.gateway.UnfollowUserItem by lazy { bilibili.dynamic.gateway.UnfollowUserItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UnfollowUserItem = bilibili.dynamic.gateway.UnfollowUserItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UnfollowUserItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UnfollowUserItem",
            messageClass = bilibili.dynamic.gateway.UnfollowUserItem::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_update",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasUpdate",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::hasUpdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pos",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::pos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_state",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LiveState.Companion),
                        jsonName = "liveState",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::liveState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.OfficialVerify.Companion),
                        jsonName = "official",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.AdditionalButton.Companion),
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.UnfollowUserItem::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpListItem(
    val hasUpdate: Boolean = false,
    val face: String = "",
    val name: String = "",
    val uid: Long = 0L,
    val pos: Long = 0L,
    val userItemType: bilibili.dynamic.gateway.UserItemType = bilibili.dynamic.gateway.UserItemType.fromValue(0),
    val displayStyleDay: bilibili.dynamic.gateway.UserItemStyle? = null,
    val displayStyleNight: bilibili.dynamic.gateway.UserItemStyle? = null,
    val styleId: Long = 0L,
    val liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0),
    val separator: Boolean = false,
    val uri: String = "",
    val isRecall: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UpListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UpListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UpListItem> {
        public val defaultInstance: bilibili.dynamic.gateway.UpListItem by lazy { bilibili.dynamic.gateway.UpListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UpListItem = bilibili.dynamic.gateway.UpListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UpListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UpListItem",
            messageClass = bilibili.dynamic.gateway.UpListItem::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_update",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasUpdate",
                        value = bilibili.dynamic.gateway.UpListItem::hasUpdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.gateway.UpListItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.UpListItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.gateway.UpListItem::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pos",
                        value = bilibili.dynamic.gateway.UpListItem::pos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_item_type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.UserItemType.Companion),
                        jsonName = "userItemType",
                        value = bilibili.dynamic.gateway.UpListItem::userItemType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_style_day",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UserItemStyle.Companion),
                        jsonName = "displayStyleDay",
                        value = bilibili.dynamic.gateway.UpListItem::displayStyleDay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_style_night",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UserItemStyle.Companion),
                        jsonName = "displayStyleNight",
                        value = bilibili.dynamic.gateway.UpListItem::displayStyleNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "style_id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "styleId",
                        value = bilibili.dynamic.gateway.UpListItem::styleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_state",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.LiveState.Companion),
                        jsonName = "liveState",
                        value = bilibili.dynamic.gateway.UpListItem::liveState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "separator",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "separator",
                        value = bilibili.dynamic.gateway.UpListItem::separator
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.UpListItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_recall",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isRecall",
                        value = bilibili.dynamic.gateway.UpListItem::isRecall
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpListMoreLabel(
    val title: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UpListMoreLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UpListMoreLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UpListMoreLabel> {
        public val defaultInstance: bilibili.dynamic.gateway.UpListMoreLabel by lazy { bilibili.dynamic.gateway.UpListMoreLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UpListMoreLabel = bilibili.dynamic.gateway.UpListMoreLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UpListMoreLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UpListMoreLabel",
            messageClass = bilibili.dynamic.gateway.UpListMoreLabel::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.UpListMoreLabel::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.UpListMoreLabel::uri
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
    val face: String = "",
    val official: bilibili.dynamic.gateway.OfficialVerify? = null,
    val vip: bilibili.dynamic.gateway.VipInfo? = null,
    val live: bilibili.dynamic.gateway.LiveInfo? = null,
    val uri: String = "",
    val pendant: bilibili.dynamic.gateway.UserPendant? = null,
    val nameplate: bilibili.dynamic.gateway.Nameplate? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UserInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UserInfo> {
        public val defaultInstance: bilibili.dynamic.gateway.UserInfo by lazy { bilibili.dynamic.gateway.UserInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UserInfo = bilibili.dynamic.gateway.UserInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UserInfo",
            messageClass = bilibili.dynamic.gateway.UserInfo::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dynamic.gateway.UserInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.UserInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.dynamic.gateway.UserInfo::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.OfficialVerify.Companion),
                        jsonName = "official",
                        value = bilibili.dynamic.gateway.UserInfo::official
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VipInfo.Companion),
                        jsonName = "vip",
                        value = bilibili.dynamic.gateway.UserInfo::vip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.LiveInfo.Companion),
                        jsonName = "live",
                        value = bilibili.dynamic.gateway.UserInfo::live
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.dynamic.gateway.UserInfo::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pendant",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.UserPendant.Companion),
                        jsonName = "pendant",
                        value = bilibili.dynamic.gateway.UserInfo::pendant
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nameplate",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.Nameplate.Companion),
                        jsonName = "nameplate",
                        value = bilibili.dynamic.gateway.UserInfo::nameplate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserItemStyle(
    val rectText: String = "",
    val rectTextColor: String = "",
    val rectIcon: String = "",
    val rectBgColor: String = "",
    val outerAnimation: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UserItemStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserItemStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UserItemStyle> {
        public val defaultInstance: bilibili.dynamic.gateway.UserItemStyle by lazy { bilibili.dynamic.gateway.UserItemStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UserItemStyle = bilibili.dynamic.gateway.UserItemStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserItemStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UserItemStyle",
            messageClass = bilibili.dynamic.gateway.UserItemStyle::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rect_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rectText",
                        value = bilibili.dynamic.gateway.UserItemStyle::rectText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rect_text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rectTextColor",
                        value = bilibili.dynamic.gateway.UserItemStyle::rectTextColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rect_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rectIcon",
                        value = bilibili.dynamic.gateway.UserItemStyle::rectIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rect_bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rectBgColor",
                        value = bilibili.dynamic.gateway.UserItemStyle::rectBgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "outer_animation",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "outerAnimation",
                        value = bilibili.dynamic.gateway.UserItemStyle::outerAnimation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserPendant(
    val pid: Long = 0L,
    val name: String = "",
    val image: String = "",
    val expire: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.UserPendant = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserPendant> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.UserPendant> {
        public val defaultInstance: bilibili.dynamic.gateway.UserPendant by lazy { bilibili.dynamic.gateway.UserPendant() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.UserPendant = bilibili.dynamic.gateway.UserPendant.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.UserPendant> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.UserPendant",
            messageClass = bilibili.dynamic.gateway.UserPendant::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.dynamic.gateway.UserPendant::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.gateway.UserPendant::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "image",
                        value = bilibili.dynamic.gateway.UserPendant::image
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expire",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "expire",
                        value = bilibili.dynamic.gateway.UserPendant::expire
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoBadge(
    val text: String = "",
    val textColor: String = "",
    val textColorNight: String = "",
    val bgColor: String = "",
    val bgColorNight: String = "",
    val borderColor: String = "",
    val borderColorNight: String = "",
    val bgStyle: Int = 0,
    val bgAlpha: Int = 0,
    val bgAlphaNight: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.VideoBadge = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VideoBadge> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.VideoBadge> {
        public val defaultInstance: bilibili.dynamic.gateway.VideoBadge by lazy { bilibili.dynamic.gateway.VideoBadge() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.VideoBadge = bilibili.dynamic.gateway.VideoBadge.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VideoBadge> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.VideoBadge",
            messageClass = bilibili.dynamic.gateway.VideoBadge::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.VideoBadge::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.dynamic.gateway.VideoBadge::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.dynamic.gateway.VideoBadge::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.dynamic.gateway.VideoBadge::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.dynamic.gateway.VideoBadge::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.dynamic.gateway.VideoBadge::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.dynamic.gateway.VideoBadge::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.dynamic.gateway.VideoBadge::bgStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_alpha",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgAlpha",
                        value = bilibili.dynamic.gateway.VideoBadge::bgAlpha
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_alpha_night",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgAlphaNight",
                        value = bilibili.dynamic.gateway.VideoBadge::bgAlphaNight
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
    val label: bilibili.dynamic.gateway.VipLabel? = null,
    val themeType: Int = 0,
    val avatarSubscript: Int = 0,
    val nicknameColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.VipInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VipInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.VipInfo> {
        public val defaultInstance: bilibili.dynamic.gateway.VipInfo by lazy { bilibili.dynamic.gateway.VipInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.VipInfo = bilibili.dynamic.gateway.VipInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VipInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.VipInfo",
            messageClass = bilibili.dynamic.gateway.VipInfo::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "Type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "Type",
                        value = bilibili.dynamic.gateway.VipInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.dynamic.gateway.VipInfo::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "due_date",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dueDate",
                        value = bilibili.dynamic.gateway.VipInfo::dueDate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.VipLabel.Companion),
                        jsonName = "label",
                        value = bilibili.dynamic.gateway.VipInfo::label
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "theme_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "themeType",
                        value = bilibili.dynamic.gateway.VipInfo::themeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar_subscript",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "avatarSubscript",
                        value = bilibili.dynamic.gateway.VipInfo::avatarSubscript
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nickname_color",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nicknameColor",
                        value = bilibili.dynamic.gateway.VipInfo::nicknameColor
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
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.VipLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VipLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.VipLabel> {
        public val defaultInstance: bilibili.dynamic.gateway.VipLabel by lazy { bilibili.dynamic.gateway.VipLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.VipLabel = bilibili.dynamic.gateway.VipLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.VipLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.VipLabel",
            messageClass = bilibili.dynamic.gateway.VipLabel::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "path",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "path",
                        value = bilibili.dynamic.gateway.VipLabel::path
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.dynamic.gateway.VipLabel::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_theme",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelTheme",
                        value = bilibili.dynamic.gateway.VipLabel::labelTheme
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Weight(
    val title: String = "",
    val items: List<bilibili.dynamic.gateway.WeightItem> = emptyList(),
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.Weight = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Weight> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.Weight> {
        public val defaultInstance: bilibili.dynamic.gateway.Weight by lazy { bilibili.dynamic.gateway.Weight() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.Weight = bilibili.dynamic.gateway.Weight.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.Weight> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.Weight",
            messageClass = bilibili.dynamic.gateway.Weight::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.Weight::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.gateway.WeightItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.WeightItem.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.gateway.Weight::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.dynamic.gateway.Weight::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WeightButton(
    val jumpUrl: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.WeightButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.WeightButton> {
        public val defaultInstance: bilibili.dynamic.gateway.WeightButton by lazy { bilibili.dynamic.gateway.WeightButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.WeightButton = bilibili.dynamic.gateway.WeightButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.WeightButton",
            messageClass = bilibili.dynamic.gateway.WeightButton::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.dynamic.gateway.WeightButton::jumpUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.WeightButton::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WeightDislike(
    val feedBackType: String = "",
    val title: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.WeightDislike = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightDislike> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.WeightDislike> {
        public val defaultInstance: bilibili.dynamic.gateway.WeightDislike by lazy { bilibili.dynamic.gateway.WeightDislike() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.WeightDislike = bilibili.dynamic.gateway.WeightDislike.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightDislike> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.WeightDislike",
            messageClass = bilibili.dynamic.gateway.WeightDislike::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feed_back_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "feedBackType",
                        value = bilibili.dynamic.gateway.WeightDislike::feedBackType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.gateway.WeightDislike::title
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WeightItem(
    val type: bilibili.dynamic.gateway.WeightType = bilibili.dynamic.gateway.WeightType.fromValue(0),
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Button(button: bilibili.dynamic.gateway.WeightButton) : Item<bilibili.dynamic.gateway.WeightButton>(button)
        public class Dislike(dislike: bilibili.dynamic.gateway.WeightDislike) : Item<bilibili.dynamic.gateway.WeightDislike>(dislike)
    }

    val button: bilibili.dynamic.gateway.WeightButton?
        get() = (item as? Item.Button)?.value
    val dislike: bilibili.dynamic.gateway.WeightDislike?
        get() = (item as? Item.Dislike)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.gateway.WeightItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.gateway.WeightItem> {
        public val defaultInstance: bilibili.dynamic.gateway.WeightItem by lazy { bilibili.dynamic.gateway.WeightItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.gateway.WeightItem = bilibili.dynamic.gateway.WeightItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.gateway.WeightItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.gateway.WeightItem",
            messageClass = bilibili.dynamic.gateway.WeightItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.gateway.WeightType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.gateway.WeightItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.WeightButton.Companion),
                        oneofMember = true,
                        jsonName = "button",
                        value = bilibili.dynamic.gateway.WeightItem::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.gateway.WeightDislike.Companion),
                        oneofMember = true,
                        jsonName = "dislike",
                        value = bilibili.dynamic.gateway.WeightItem::dislike
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdParam")
public fun AdParam?.orDefault(): bilibili.dynamic.gateway.AdParam = this ?: AdParam.defaultInstance

private fun AdParam.protoMergeImpl(plus: pbandk.Message?): AdParam = (plus as? AdParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdParam {
    var adExtra = ""
    var requestId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> adExtra = _fieldValue as String
            2 -> requestId = _fieldValue as String
        }
    }

    return AdParam(adExtra, requestId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionCommon")
public fun AdditionCommon?.orDefault(): bilibili.dynamic.gateway.AdditionCommon = this ?: AdditionCommon.defaultInstance

private fun AdditionCommon.protoMergeImpl(plus: pbandk.Message?): AdditionCommon = (plus as? AdditionCommon)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionCommon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionCommon {
    var headText = ""
    var title = ""
    var imageUrl = ""
    var descText1 = ""
    var descText2 = ""
    var url = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null
    var headIcon = ""
    var style: bilibili.dynamic.gateway.ImageStyle = bilibili.dynamic.gateway.ImageStyle.fromValue(0)
    var type = ""
    var cardType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> headText = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> imageUrl = _fieldValue as String
            4 -> descText1 = _fieldValue as String
            5 -> descText2 = _fieldValue as String
            6 -> url = _fieldValue as String
            7 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
            8 -> headIcon = _fieldValue as String
            9 -> style = _fieldValue as bilibili.dynamic.gateway.ImageStyle
            10 -> type = _fieldValue as String
            11 -> cardType = _fieldValue as String
        }
    }

    return AdditionCommon(headText, title, imageUrl, descText1,
        descText2, url, button, headIcon,
        style, type, cardType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionEsport")
public fun AdditionEsport?.orDefault(): bilibili.dynamic.gateway.AdditionEsport = this ?: AdditionEsport.defaultInstance

private fun AdditionEsport.protoMergeImpl(plus: pbandk.Message?): AdditionEsport = (plus as? AdditionEsport)?.let {
    it.copy(
        item = when {
            item is AdditionEsport.Item.AdditionEsportMoba && plus.item is AdditionEsport.Item.AdditionEsportMoba ->
                AdditionEsport.Item.AdditionEsportMoba(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionEsport.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionEsport {
    var style: bilibili.dynamic.gateway.EspaceStyle = bilibili.dynamic.gateway.EspaceStyle.fromValue(0)
    var type = ""
    var cardType = ""
    var item: AdditionEsport.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> style = _fieldValue as bilibili.dynamic.gateway.EspaceStyle
            2 -> item = AdditionEsport.Item.AdditionEsportMoba(_fieldValue as bilibili.dynamic.gateway.AdditionEsportMoba)
            3 -> type = _fieldValue as String
            4 -> cardType = _fieldValue as String
        }
    }

    return AdditionEsport(style, type, cardType, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionEsportMoba")
public fun AdditionEsportMoba?.orDefault(): bilibili.dynamic.gateway.AdditionEsportMoba = this ?: AdditionEsportMoba.defaultInstance

private fun AdditionEsportMoba.protoMergeImpl(plus: pbandk.Message?): AdditionEsportMoba = (plus as? AdditionEsportMoba)?.let {
    it.copy(
        matchTeam = matchTeam + plus.matchTeam,
        additionEsportMobaStatus = additionEsportMobaStatus?.plus(plus.additionEsportMobaStatus) ?: plus.additionEsportMobaStatus,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionEsportMoba.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionEsportMoba {
    var headText = ""
    var title = ""
    var matchTeam: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.MatchTeam>? = null
    var additionEsportMobaStatus: bilibili.dynamic.gateway.AdditionEsportMobaStatus? = null
    var uri = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null
    var subTitle = ""
    var type = ""
    var cardType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> headText = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> matchTeam = (matchTeam ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.MatchTeam> }
            4 -> additionEsportMobaStatus = _fieldValue as bilibili.dynamic.gateway.AdditionEsportMobaStatus
            5 -> uri = _fieldValue as String
            6 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
            7 -> subTitle = _fieldValue as String
            10 -> type = _fieldValue as String
            11 -> cardType = _fieldValue as String
        }
    }

    return AdditionEsportMoba(headText, title, pbandk.ListWithSize.Builder.fixed(matchTeam), additionEsportMobaStatus,
        uri, button, subTitle, type,
        cardType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionEsportMobaStatus")
public fun AdditionEsportMobaStatus?.orDefault(): bilibili.dynamic.gateway.AdditionEsportMobaStatus = this ?: AdditionEsportMobaStatus.defaultInstance

private fun AdditionEsportMobaStatus.protoMergeImpl(plus: pbandk.Message?): AdditionEsportMobaStatus = (plus as? AdditionEsportMobaStatus)?.let {
    it.copy(
        additionEsportMobaStatusDesc = additionEsportMobaStatusDesc + plus.additionEsportMobaStatusDesc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionEsportMobaStatus.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionEsportMobaStatus {
    var additionEsportMobaStatusDesc: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc>? = null
    var title = ""
    var status = 0
    var color = ""
    var nightColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> additionEsportMobaStatusDesc = (additionEsportMobaStatusDesc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc> }
            2 -> title = _fieldValue as String
            3 -> status = _fieldValue as Int
            4 -> color = _fieldValue as String
            5 -> nightColor = _fieldValue as String
        }
    }

    return AdditionEsportMobaStatus(pbandk.ListWithSize.Builder.fixed(additionEsportMobaStatusDesc), title, status, color,
        nightColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionEsportMobaStatusDesc")
public fun AdditionEsportMobaStatusDesc?.orDefault(): bilibili.dynamic.gateway.AdditionEsportMobaStatusDesc = this ?: AdditionEsportMobaStatusDesc.defaultInstance

private fun AdditionEsportMobaStatusDesc.protoMergeImpl(plus: pbandk.Message?): AdditionEsportMobaStatusDesc = (plus as? AdditionEsportMobaStatusDesc)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionEsportMobaStatusDesc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionEsportMobaStatusDesc {
    var title = ""
    var color = ""
    var nightColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> color = _fieldValue as String
            3 -> nightColor = _fieldValue as String
        }
    }

    return AdditionEsportMobaStatusDesc(title, color, nightColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionGoods")
public fun AdditionGoods?.orDefault(): bilibili.dynamic.gateway.AdditionGoods = this ?: AdditionGoods.defaultInstance

private fun AdditionGoods.protoMergeImpl(plus: pbandk.Message?): AdditionGoods = (plus as? AdditionGoods)?.let {
    it.copy(
        goodsItems = goodsItems + plus.goodsItems,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionGoods.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionGoods {
    var rcmdDesc = ""
    var goodsItems: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.GoodsItem>? = null
    var cardType = ""
    var icon = ""
    var uri = ""
    var sourceType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rcmdDesc = _fieldValue as String
            2 -> goodsItems = (goodsItems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.GoodsItem> }
            3 -> cardType = _fieldValue as String
            4 -> icon = _fieldValue as String
            5 -> uri = _fieldValue as String
            6 -> sourceType = _fieldValue as Int
        }
    }

    return AdditionGoods(rcmdDesc, pbandk.ListWithSize.Builder.fixed(goodsItems), cardType, icon,
        uri, sourceType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionUP")
public fun AdditionUP?.orDefault(): bilibili.dynamic.gateway.AdditionUP = this ?: AdditionUP.defaultInstance

private fun AdditionUP.protoMergeImpl(plus: pbandk.Message?): AdditionUP = (plus as? AdditionUP)?.let {
    it.copy(
        descText1 = descText1?.plus(plus.descText1) ?: plus.descText1,
        button = button?.plus(plus.button) ?: plus.button,
        actSkin = actSkin?.plus(plus.actSkin) ?: plus.actSkin,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionUP.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionUP {
    var title = ""
    var descText1: bilibili.dynamic.gateway.HighlightText? = null
    var descText2 = ""
    var url = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null
    var cardType = ""
    var reserveTotal = 0L
    var actSkin: bilibili.dynamic.gateway.AdditionalActSkin? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> descText1 = _fieldValue as bilibili.dynamic.gateway.HighlightText
            3 -> descText2 = _fieldValue as String
            4 -> url = _fieldValue as String
            5 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
            6 -> cardType = _fieldValue as String
            7 -> reserveTotal = _fieldValue as Long
            8 -> actSkin = _fieldValue as bilibili.dynamic.gateway.AdditionalActSkin
        }
    }

    return AdditionUP(title, descText1, descText2, url,
        button, cardType, reserveTotal, actSkin, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionUgc")
public fun AdditionUgc?.orDefault(): bilibili.dynamic.gateway.AdditionUgc = this ?: AdditionUgc.defaultInstance

private fun AdditionUgc.protoMergeImpl(plus: pbandk.Message?): AdditionUgc = (plus as? AdditionUgc)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionUgc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionUgc {
    var headText = ""
    var title = ""
    var cover = ""
    var descText1 = ""
    var descText2 = ""
    var uri = ""
    var duration = ""
    var lineFeed = false
    var cardType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> headText = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> descText1 = _fieldValue as String
            5 -> descText2 = _fieldValue as String
            6 -> uri = _fieldValue as String
            7 -> duration = _fieldValue as String
            8 -> lineFeed = _fieldValue as Boolean
            9 -> cardType = _fieldValue as String
        }
    }

    return AdditionUgc(headText, title, cover, descText1,
        descText2, uri, duration, lineFeed,
        cardType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVote")
public fun AdditionVote?.orDefault(): bilibili.dynamic.gateway.AdditionVote = this ?: AdditionVote.defaultInstance

private fun AdditionVote.protoMergeImpl(plus: pbandk.Message?): AdditionVote = (plus as? AdditionVote)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVote.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVote {
    var imageUrl = ""
    var title = ""
    var text1 = ""
    var buttonText = ""
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> imageUrl = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> text1 = _fieldValue as String
            4 -> buttonText = _fieldValue as String
            5 -> url = _fieldValue as String
        }
    }

    return AdditionVote(imageUrl, title, text1, buttonText,
        url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVote2")
public fun AdditionVote2?.orDefault(): bilibili.dynamic.gateway.AdditionVote2 = this ?: AdditionVote2.defaultInstance

private fun AdditionVote2.protoMergeImpl(plus: pbandk.Message?): AdditionVote2 = (plus as? AdditionVote2)?.let {
    it.copy(
        item = when {
            item is AdditionVote2.Item.AdditionVoteWord && plus.item is AdditionVote2.Item.AdditionVoteWord ->
                AdditionVote2.Item.AdditionVoteWord(item.value + plus.item.value)
            item is AdditionVote2.Item.AdditionVotePic && plus.item is AdditionVote2.Item.AdditionVotePic ->
                AdditionVote2.Item.AdditionVotePic(item.value + plus.item.value)
            item is AdditionVote2.Item.AdditionVoteDefaule && plus.item is AdditionVote2.Item.AdditionVoteDefaule ->
                AdditionVote2.Item.AdditionVoteDefaule(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVote2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVote2 {
    var additionVoteType: bilibili.dynamic.gateway.AdditionVoteType = bilibili.dynamic.gateway.AdditionVoteType.fromValue(0)
    var voteId = 0L
    var title = ""
    var label = ""
    var deadline = 0L
    var openText = ""
    var closeText = ""
    var votedText = ""
    var state: bilibili.dynamic.gateway.AdditionVoteState = bilibili.dynamic.gateway.AdditionVoteState.fromValue(0)
    var bizType = 0
    var total = 0L
    var cardType = ""
    var tips = ""
    var uri = ""
    var isVoted = false
    var choiceCnt = 0
    var defauleSelectShare = false
    var item: AdditionVote2.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> additionVoteType = _fieldValue as bilibili.dynamic.gateway.AdditionVoteType
            2 -> voteId = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> label = _fieldValue as String
            5 -> deadline = _fieldValue as Long
            6 -> openText = _fieldValue as String
            7 -> closeText = _fieldValue as String
            8 -> votedText = _fieldValue as String
            9 -> state = _fieldValue as bilibili.dynamic.gateway.AdditionVoteState
            10 -> item = AdditionVote2.Item.AdditionVoteWord(_fieldValue as bilibili.dynamic.gateway.AdditionVoteWord)
            11 -> item = AdditionVote2.Item.AdditionVotePic(_fieldValue as bilibili.dynamic.gateway.AdditionVotePic)
            12 -> item = AdditionVote2.Item.AdditionVoteDefaule(_fieldValue as bilibili.dynamic.gateway.AdditionVoteDefaule)
            13 -> bizType = _fieldValue as Int
            14 -> total = _fieldValue as Long
            15 -> cardType = _fieldValue as String
            16 -> tips = _fieldValue as String
            17 -> uri = _fieldValue as String
            18 -> isVoted = _fieldValue as Boolean
            19 -> choiceCnt = _fieldValue as Int
            20 -> defauleSelectShare = _fieldValue as Boolean
        }
    }

    return AdditionVote2(additionVoteType, voteId, title, label,
        deadline, openText, closeText, votedText,
        state, bizType, total, cardType,
        tips, uri, isVoted, choiceCnt,
        defauleSelectShare, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVoteDefaule")
public fun AdditionVoteDefaule?.orDefault(): bilibili.dynamic.gateway.AdditionVoteDefaule = this ?: AdditionVoteDefaule.defaultInstance

private fun AdditionVoteDefaule.protoMergeImpl(plus: pbandk.Message?): AdditionVoteDefaule = (plus as? AdditionVoteDefaule)?.let {
    it.copy(
        cover = cover + plus.cover,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVoteDefaule.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVoteDefaule {
    var cover: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = (cover ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return AdditionVoteDefaule(pbandk.ListWithSize.Builder.fixed(cover), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVotePic")
public fun AdditionVotePic?.orDefault(): bilibili.dynamic.gateway.AdditionVotePic = this ?: AdditionVotePic.defaultInstance

private fun AdditionVotePic.protoMergeImpl(plus: pbandk.Message?): AdditionVotePic = (plus as? AdditionVotePic)?.let {
    it.copy(
        item = item + plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVotePic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVotePic {
    var item: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.AdditionVotePicItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = (item ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.AdditionVotePicItem> }
        }
    }

    return AdditionVotePic(pbandk.ListWithSize.Builder.fixed(item), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVotePicItem")
public fun AdditionVotePicItem?.orDefault(): bilibili.dynamic.gateway.AdditionVotePicItem = this ?: AdditionVotePicItem.defaultInstance

private fun AdditionVotePicItem.protoMergeImpl(plus: pbandk.Message?): AdditionVotePicItem = (plus as? AdditionVotePicItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVotePicItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVotePicItem {
    var optIdx = 0
    var cover = ""
    var isVote = false
    var total = 0
    var persent = 0.0
    var title = ""
    var isMaxOption = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> optIdx = _fieldValue as Int
            2 -> cover = _fieldValue as String
            3 -> isVote = _fieldValue as Boolean
            4 -> total = _fieldValue as Int
            5 -> persent = _fieldValue as Double
            6 -> title = _fieldValue as String
            7 -> isMaxOption = _fieldValue as Boolean
        }
    }

    return AdditionVotePicItem(optIdx, cover, isVote, total,
        persent, title, isMaxOption, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVoteWord")
public fun AdditionVoteWord?.orDefault(): bilibili.dynamic.gateway.AdditionVoteWord = this ?: AdditionVoteWord.defaultInstance

private fun AdditionVoteWord.protoMergeImpl(plus: pbandk.Message?): AdditionVoteWord = (plus as? AdditionVoteWord)?.let {
    it.copy(
        item = item + plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVoteWord.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVoteWord {
    var item: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.AdditionVoteWordItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = (item ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.AdditionVoteWordItem> }
        }
    }

    return AdditionVoteWord(pbandk.ListWithSize.Builder.fixed(item), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionVoteWordItem")
public fun AdditionVoteWordItem?.orDefault(): bilibili.dynamic.gateway.AdditionVoteWordItem = this ?: AdditionVoteWordItem.defaultInstance

private fun AdditionVoteWordItem.protoMergeImpl(plus: pbandk.Message?): AdditionVoteWordItem = (plus as? AdditionVoteWordItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionVoteWordItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionVoteWordItem {
    var optIdx = 0
    var title = ""
    var isVote = false
    var total = 0
    var persent = 0.0
    var isMaxOption = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> optIdx = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> isVote = _fieldValue as Boolean
            4 -> total = _fieldValue as Int
            5 -> persent = _fieldValue as Double
            6 -> isMaxOption = _fieldValue as Boolean
        }
    }

    return AdditionVoteWordItem(optIdx, title, isVote, total,
        persent, isMaxOption, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionalActSkin")
public fun AdditionalActSkin?.orDefault(): bilibili.dynamic.gateway.AdditionalActSkin = this ?: AdditionalActSkin.defaultInstance

private fun AdditionalActSkin.protoMergeImpl(plus: pbandk.Message?): AdditionalActSkin = (plus as? AdditionalActSkin)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionalActSkin.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionalActSkin {
    var svga = ""
    var lastImage = ""
    var playTimes = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> svga = _fieldValue as String
            2 -> lastImage = _fieldValue as String
            3 -> playTimes = _fieldValue as Long
        }
    }

    return AdditionalActSkin(svga, lastImage, playTimes, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionalButton")
public fun AdditionalButton?.orDefault(): bilibili.dynamic.gateway.AdditionalButton = this ?: AdditionalButton.defaultInstance

private fun AdditionalButton.protoMergeImpl(plus: pbandk.Message?): AdditionalButton = (plus as? AdditionalButton)?.let {
    it.copy(
        jumpStyle = jumpStyle?.plus(plus.jumpStyle) ?: plus.jumpStyle,
        uncheck = uncheck?.plus(plus.uncheck) ?: plus.uncheck,
        check = check?.plus(plus.check) ?: plus.check,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionalButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionalButton {
    var type: bilibili.dynamic.gateway.AddButtonType = bilibili.dynamic.gateway.AddButtonType.fromValue(0)
    var jumpStyle: bilibili.dynamic.gateway.AdditionalButtonStyle? = null
    var jumpUrl = ""
    var uncheck: bilibili.dynamic.gateway.AdditionalButtonStyle? = null
    var check: bilibili.dynamic.gateway.AdditionalButtonStyle? = null
    var status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0)
    var clickType: bilibili.dynamic.gateway.AdditionalButtonClickType = bilibili.dynamic.gateway.AdditionalButtonClickType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.AddButtonType
            2 -> jumpStyle = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStyle
            3 -> jumpUrl = _fieldValue as String
            4 -> uncheck = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStyle
            5 -> check = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStyle
            6 -> status = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStatus
            7 -> clickType = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonClickType
        }
    }

    return AdditionalButton(type, jumpStyle, jumpUrl, uncheck,
        check, status, clickType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionalButtonInteractive")
public fun AdditionalButtonInteractive?.orDefault(): bilibili.dynamic.gateway.AdditionalButtonInteractive = this ?: AdditionalButtonInteractive.defaultInstance

private fun AdditionalButtonInteractive.protoMergeImpl(plus: pbandk.Message?): AdditionalButtonInteractive = (plus as? AdditionalButtonInteractive)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionalButtonInteractive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionalButtonInteractive {
    var popups = ""
    var confirm = ""
    var cancel = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> popups = _fieldValue as String
            2 -> confirm = _fieldValue as String
            3 -> cancel = _fieldValue as String
            4 -> desc = _fieldValue as String
        }
    }

    return AdditionalButtonInteractive(popups, confirm, cancel, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionalButtonStyle")
public fun AdditionalButtonStyle?.orDefault(): bilibili.dynamic.gateway.AdditionalButtonStyle = this ?: AdditionalButtonStyle.defaultInstance

private fun AdditionalButtonStyle.protoMergeImpl(plus: pbandk.Message?): AdditionalButtonStyle = (plus as? AdditionalButtonStyle)?.let {
    it.copy(
        interactive = interactive?.plus(plus.interactive) ?: plus.interactive,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionalButtonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionalButtonStyle {
    var icon = ""
    var text = ""
    var interactive: bilibili.dynamic.gateway.AdditionalButtonInteractive? = null
    var bgStyle: bilibili.dynamic.gateway.AddButtonBgStyle = bilibili.dynamic.gateway.AddButtonBgStyle.fromValue(0)
    var toast = ""
    var disable: bilibili.dynamic.gateway.DisableState = bilibili.dynamic.gateway.DisableState.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> interactive = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonInteractive
            4 -> bgStyle = _fieldValue as bilibili.dynamic.gateway.AddButtonBgStyle
            5 -> toast = _fieldValue as String
            6 -> disable = _fieldValue as bilibili.dynamic.gateway.DisableState
        }
    }

    return AdditionalButtonStyle(icon, text, interactive, bgStyle,
        toast, disable, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdditionalPGC")
public fun AdditionalPGC?.orDefault(): bilibili.dynamic.gateway.AdditionalPGC = this ?: AdditionalPGC.defaultInstance

private fun AdditionalPGC.protoMergeImpl(plus: pbandk.Message?): AdditionalPGC = (plus as? AdditionalPGC)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdditionalPGC.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdditionalPGC {
    var headText = ""
    var title = ""
    var imageUrl = ""
    var descText1 = ""
    var descText2 = ""
    var url = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null
    var headIcon = ""
    var style: bilibili.dynamic.gateway.ImageStyle = bilibili.dynamic.gateway.ImageStyle.fromValue(0)
    var type = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> headText = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> imageUrl = _fieldValue as String
            4 -> descText1 = _fieldValue as String
            5 -> descText2 = _fieldValue as String
            6 -> url = _fieldValue as String
            7 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
            8 -> headIcon = _fieldValue as String
            9 -> style = _fieldValue as bilibili.dynamic.gateway.ImageStyle
            10 -> type = _fieldValue as String
        }
    }

    return AdditionalPGC(headText, title, imageUrl, descText1,
        descText2, url, button, headIcon,
        style, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardVideoDynList")
public fun CardVideoDynList?.orDefault(): bilibili.dynamic.gateway.CardVideoDynList = this ?: CardVideoDynList.defaultInstance

private fun CardVideoDynList.protoMergeImpl(plus: pbandk.Message?): CardVideoDynList = (plus as? CardVideoDynList)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardVideoDynList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardVideoDynList {
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.DynamicItem>? = null
    var updateNum = 0L
    var historyOffset = ""
    var updateBaseline = ""
    var hasMore = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.DynamicItem> }
            2 -> updateNum = _fieldValue as Long
            3 -> historyOffset = _fieldValue as String
            4 -> updateBaseline = _fieldValue as String
            5 -> hasMore = _fieldValue as Boolean
        }
    }

    return CardVideoDynList(pbandk.ListWithSize.Builder.fixed(list), updateNum, historyOffset, updateBaseline,
        hasMore, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardVideoFollowList")
public fun CardVideoFollowList?.orDefault(): bilibili.dynamic.gateway.CardVideoFollowList = this ?: CardVideoFollowList.defaultInstance

private fun CardVideoFollowList.protoMergeImpl(plus: pbandk.Message?): CardVideoFollowList = (plus as? CardVideoFollowList)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardVideoFollowList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardVideoFollowList {
    var viewAllLink = ""
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.FollowListItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> viewAllLink = _fieldValue as String
            2 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.FollowListItem> }
        }
    }

    return CardVideoFollowList(viewAllLink, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardVideoUpList")
public fun CardVideoUpList?.orDefault(): bilibili.dynamic.gateway.CardVideoUpList = this ?: CardVideoUpList.defaultInstance

private fun CardVideoUpList.protoMergeImpl(plus: pbandk.Message?): CardVideoUpList = (plus as? CardVideoUpList)?.let {
    it.copy(
        list = list + plus.list,
        moreLabel = moreLabel?.plus(plus.moreLabel) ?: plus.moreLabel,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardVideoUpList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardVideoUpList {
    var title = ""
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.UpListItem>? = null
    var footprint = ""
    var showLiveNum = 0
    var moreLabel: bilibili.dynamic.gateway.UpListMoreLabel? = null
    var titleSwitch = 0
    var showMoreLabel = false
    var showInPersonal = false
    var showMoreButton = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.UpListItem> }
            3 -> footprint = _fieldValue as String
            4 -> showLiveNum = _fieldValue as Int
            5 -> moreLabel = _fieldValue as bilibili.dynamic.gateway.UpListMoreLabel
            6 -> titleSwitch = _fieldValue as Int
            7 -> showMoreLabel = _fieldValue as Boolean
            8 -> showInPersonal = _fieldValue as Boolean
            9 -> showMoreButton = _fieldValue as Boolean
        }
    }

    return CardVideoUpList(title, pbandk.ListWithSize.Builder.fixed(list), footprint, showLiveNum,
        moreLabel, titleSwitch, showMoreLabel, showInPersonal,
        showMoreButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCmtShowItem")
public fun CmtShowItem?.orDefault(): bilibili.dynamic.gateway.CmtShowItem = this ?: CmtShowItem.defaultInstance

private fun CmtShowItem.protoMergeImpl(plus: pbandk.Message?): CmtShowItem = (plus as? CmtShowItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CmtShowItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CmtShowItem {
    var uid = 0L
    var uname = ""
    var uri = ""
    var comment = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> uname = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> comment = _fieldValue as String
        }
    }

    return CmtShowItem(uid, uname, uri, comment, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDecoCardFan")
public fun DecoCardFan?.orDefault(): bilibili.dynamic.gateway.DecoCardFan = this ?: DecoCardFan.defaultInstance

private fun DecoCardFan.protoMergeImpl(plus: pbandk.Message?): DecoCardFan = (plus as? DecoCardFan)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DecoCardFan.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DecoCardFan {
    var isFan = 0
    var number = 0
    var numberStr = ""
    var color = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isFan = _fieldValue as Int
            2 -> number = _fieldValue as Int
            3 -> numberStr = _fieldValue as String
            4 -> color = _fieldValue as String
        }
    }

    return DecoCardFan(isFan, number, numberStr, color, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDecorateCard")
public fun DecorateCard?.orDefault(): bilibili.dynamic.gateway.DecorateCard = this ?: DecorateCard.defaultInstance

private fun DecorateCard.protoMergeImpl(plus: pbandk.Message?): DecorateCard = (plus as? DecorateCard)?.let {
    it.copy(
        fan = fan?.plus(plus.fan) ?: plus.fan,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DecorateCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DecorateCard {
    var id = 0L
    var cardUrl = ""
    var jumpUrl = ""
    var fan: bilibili.dynamic.gateway.DecoCardFan? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> cardUrl = _fieldValue as String
            3 -> jumpUrl = _fieldValue as String
            4 -> fan = _fieldValue as bilibili.dynamic.gateway.DecoCardFan
        }
    }

    return DecorateCard(id, cardUrl, jumpUrl, fan, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDescription")
public fun Description?.orDefault(): bilibili.dynamic.gateway.Description = this ?: Description.defaultInstance

private fun Description.protoMergeImpl(plus: pbandk.Message?): Description = (plus as? Description)?.let {
    it.copy(
        goods = goods?.plus(plus.goods) ?: plus.goods,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Description.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Description {
    var text = ""
    var type: bilibili.dynamic.gateway.DescType = bilibili.dynamic.gateway.DescType.fromValue(0)
    var uri = ""
    var emojiType: bilibili.dynamic.gateway.EmojiType = bilibili.dynamic.gateway.EmojiType.fromValue(0)
    var goodsType = ""
    var iconUrl = ""
    var iconName = ""
    var rid = ""
    var goods: bilibili.dynamic.gateway.ModuleDescGoods? = null
    var origText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> type = _fieldValue as bilibili.dynamic.gateway.DescType
            3 -> uri = _fieldValue as String
            4 -> emojiType = _fieldValue as bilibili.dynamic.gateway.EmojiType
            5 -> goodsType = _fieldValue as String
            6 -> iconUrl = _fieldValue as String
            7 -> iconName = _fieldValue as String
            8 -> rid = _fieldValue as String
            9 -> goods = _fieldValue as bilibili.dynamic.gateway.ModuleDescGoods
            10 -> origText = _fieldValue as String
        }
    }

    return Description(text, type, uri, emojiType,
        goodsType, iconUrl, iconName, rid,
        goods, origText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDimension")
public fun Dimension?.orDefault(): bilibili.dynamic.gateway.Dimension = this ?: Dimension.defaultInstance

private fun Dimension.protoMergeImpl(plus: pbandk.Message?): Dimension = (plus as? Dimension)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dimension.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dimension {
    var height = 0L
    var width = 0L
    var rotate = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> height = _fieldValue as Long
            2 -> width = _fieldValue as Long
            3 -> rotate = _fieldValue as Long
        }
    }

    return Dimension(height, width, rotate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAdditionCommonFollowReply")
public fun DynAdditionCommonFollowReply?.orDefault(): bilibili.dynamic.gateway.DynAdditionCommonFollowReply = this ?: DynAdditionCommonFollowReply.defaultInstance

private fun DynAdditionCommonFollowReply.protoMergeImpl(plus: pbandk.Message?): DynAdditionCommonFollowReply = (plus as? DynAdditionCommonFollowReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAdditionCommonFollowReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAdditionCommonFollowReply {
    var status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStatus
        }
    }

    return DynAdditionCommonFollowReply(status, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAdditionCommonFollowReq")
public fun DynAdditionCommonFollowReq?.orDefault(): bilibili.dynamic.gateway.DynAdditionCommonFollowReq = this ?: DynAdditionCommonFollowReq.defaultInstance

private fun DynAdditionCommonFollowReq.protoMergeImpl(plus: pbandk.Message?): DynAdditionCommonFollowReq = (plus as? DynAdditionCommonFollowReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAdditionCommonFollowReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAdditionCommonFollowReq {
    var status: bilibili.dynamic.gateway.AdditionalButtonStatus = bilibili.dynamic.gateway.AdditionalButtonStatus.fromValue(0)
    var dynId = ""
    var cardType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as bilibili.dynamic.gateway.AdditionalButtonStatus
            2 -> dynId = _fieldValue as String
            3 -> cardType = _fieldValue as String
        }
    }

    return DynAdditionCommonFollowReq(status, dynId, cardType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAllPersonalReply")
public fun DynAllPersonalReply?.orDefault(): bilibili.dynamic.gateway.DynAllPersonalReply = this ?: DynAllPersonalReply.defaultInstance

private fun DynAllPersonalReply.protoMergeImpl(plus: pbandk.Message?): DynAllPersonalReply = (plus as? DynAllPersonalReply)?.let {
    it.copy(
        list = list + plus.list,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAllPersonalReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAllPersonalReply {
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.DynamicItem>? = null
    var offset = ""
    var hasMore = false
    var readOffset = ""
    var relation: bilibili.dynamic.gateway.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.DynamicItem> }
            2 -> offset = _fieldValue as String
            3 -> hasMore = _fieldValue as Boolean
            4 -> readOffset = _fieldValue as String
            5 -> relation = _fieldValue as bilibili.dynamic.gateway.Relation
        }
    }

    return DynAllPersonalReply(pbandk.ListWithSize.Builder.fixed(list), offset, hasMore, readOffset,
        relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAllPersonalReq")
public fun DynAllPersonalReq?.orDefault(): bilibili.dynamic.gateway.DynAllPersonalReq = this ?: DynAllPersonalReq.defaultInstance

private fun DynAllPersonalReq.protoMergeImpl(plus: pbandk.Message?): DynAllPersonalReq = (plus as? DynAllPersonalReq)?.let {
    it.copy(
        playurlParam = playurlParam?.plus(plus.playurlParam) ?: plus.playurlParam,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAllPersonalReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAllPersonalReq {
    var hostUid = 0L
    var offset = ""
    var page = 0
    var isPreload = 0
    var playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null
    var localTime = 0
    var footprint = ""
    var from = ""
    var playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hostUid = _fieldValue as Long
            2 -> offset = _fieldValue as String
            3 -> page = _fieldValue as Int
            4 -> isPreload = _fieldValue as Int
            5 -> playurlParam = _fieldValue as bilibili.dynamic.gateway.PlayurlParam
            6 -> localTime = _fieldValue as Int
            7 -> footprint = _fieldValue as String
            8 -> from = _fieldValue as String
            9 -> playerArgs = _fieldValue as bilibili.dynamic.gateway.PlayerArgs
        }
    }

    return DynAllPersonalReq(hostUid, offset, page, isPreload,
        playurlParam, localTime, footprint, from,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAllReply")
public fun DynAllReply?.orDefault(): bilibili.dynamic.gateway.DynAllReply = this ?: DynAllReply.defaultInstance

private fun DynAllReply.protoMergeImpl(plus: pbandk.Message?): DynAllReply = (plus as? DynAllReply)?.let {
    it.copy(
        dynamicList = dynamicList?.plus(plus.dynamicList) ?: plus.dynamicList,
        upList = upList?.plus(plus.upList) ?: plus.upList,
        topicList = topicList?.plus(plus.topicList) ?: plus.topicList,
        unfollow = unfollow?.plus(plus.unfollow) ?: plus.unfollow,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAllReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAllReply {
    var dynamicList: bilibili.dynamic.gateway.DynamicList? = null
    var upList: bilibili.dynamic.gateway.CardVideoUpList? = null
    var topicList: bilibili.dynamic.gateway.TopicList? = null
    var unfollow: bilibili.dynamic.gateway.Unfollow? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamicList = _fieldValue as bilibili.dynamic.gateway.DynamicList
            2 -> upList = _fieldValue as bilibili.dynamic.gateway.CardVideoUpList
            3 -> topicList = _fieldValue as bilibili.dynamic.gateway.TopicList
            4 -> unfollow = _fieldValue as bilibili.dynamic.gateway.Unfollow
        }
    }

    return DynAllReply(dynamicList, upList, topicList, unfollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAllReq")
public fun DynAllReq?.orDefault(): bilibili.dynamic.gateway.DynAllReq = this ?: DynAllReq.defaultInstance

private fun DynAllReq.protoMergeImpl(plus: pbandk.Message?): DynAllReq = (plus as? DynAllReq)?.let {
    it.copy(
        playurlParam = playurlParam?.plus(plus.playurlParam) ?: plus.playurlParam,
        rcmdUpsParam = rcmdUpsParam?.plus(plus.rcmdUpsParam) ?: plus.rcmdUpsParam,
        adParam = adParam?.plus(plus.adParam) ?: plus.adParam,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAllReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAllReq {
    var updateBaseline = ""
    var offset = ""
    var page = 0
    var refreshType: bilibili.dynamic.gateway.Refresh = bilibili.dynamic.gateway.Refresh.fromValue(0)
    var playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null
    var assistBaseline = ""
    var localTime = 0
    var rcmdUpsParam: bilibili.dynamic.gateway.RcmdUPsParam? = null
    var adParam: bilibili.dynamic.gateway.AdParam? = null
    var coldStart = 0
    var from = ""
    var playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> updateBaseline = _fieldValue as String
            2 -> offset = _fieldValue as String
            3 -> page = _fieldValue as Int
            4 -> refreshType = _fieldValue as bilibili.dynamic.gateway.Refresh
            5 -> playurlParam = _fieldValue as bilibili.dynamic.gateway.PlayurlParam
            6 -> assistBaseline = _fieldValue as String
            7 -> localTime = _fieldValue as Int
            8 -> rcmdUpsParam = _fieldValue as bilibili.dynamic.gateway.RcmdUPsParam
            9 -> adParam = _fieldValue as bilibili.dynamic.gateway.AdParam
            10 -> coldStart = _fieldValue as Int
            11 -> from = _fieldValue as String
            12 -> playerArgs = _fieldValue as bilibili.dynamic.gateway.PlayerArgs
        }
    }

    return DynAllReq(updateBaseline, offset, page, refreshType,
        playurlParam, assistBaseline, localTime, rcmdUpsParam,
        adParam, coldStart, from, playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynAllUpdOffsetReq")
public fun DynAllUpdOffsetReq?.orDefault(): bilibili.dynamic.gateway.DynAllUpdOffsetReq = this ?: DynAllUpdOffsetReq.defaultInstance

private fun DynAllUpdOffsetReq.protoMergeImpl(plus: pbandk.Message?): DynAllUpdOffsetReq = (plus as? DynAllUpdOffsetReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynAllUpdOffsetReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynAllUpdOffsetReq {
    var hostUid = 0L
    var readOffset = ""
    var footprint = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hostUid = _fieldValue as Long
            2 -> readOffset = _fieldValue as String
            3 -> footprint = _fieldValue as String
        }
    }

    return DynAllUpdOffsetReq(hostUid, readOffset, footprint, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynDetailReply")
public fun DynDetailReply?.orDefault(): bilibili.dynamic.gateway.DynDetailReply = this ?: DynDetailReply.defaultInstance

private fun DynDetailReply.protoMergeImpl(plus: pbandk.Message?): DynDetailReply = (plus as? DynDetailReply)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynDetailReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynDetailReply {
    var item: bilibili.dynamic.gateway.DynamicItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.dynamic.gateway.DynamicItem
        }
    }

    return DynDetailReply(item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynDetailsReq")
public fun DynDetailsReq?.orDefault(): bilibili.dynamic.gateway.DynDetailsReq = this ?: DynDetailsReq.defaultInstance

private fun DynDetailsReq.protoMergeImpl(plus: pbandk.Message?): DynDetailsReq = (plus as? DynDetailsReq)?.let {
    it.copy(
        playurlParam = playurlParam?.plus(plus.playurlParam) ?: plus.playurlParam,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynDetailsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynDetailsReq {
    var dynamicIds = ""
    var playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null
    var localTime = 0
    var playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamicIds = _fieldValue as String
            2 -> playurlParam = _fieldValue as bilibili.dynamic.gateway.PlayurlParam
            3 -> localTime = _fieldValue as Int
            4 -> playerArgs = _fieldValue as bilibili.dynamic.gateway.PlayerArgs
        }
    }

    return DynDetailsReq(dynamicIds, playurlParam, localTime, playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynFakeCardReply")
public fun DynFakeCardReply?.orDefault(): bilibili.dynamic.gateway.DynFakeCardReply = this ?: DynFakeCardReply.defaultInstance

private fun DynFakeCardReply.protoMergeImpl(plus: pbandk.Message?): DynFakeCardReply = (plus as? DynFakeCardReply)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynFakeCardReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynFakeCardReply {
    var item: bilibili.dynamic.gateway.DynamicItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.dynamic.gateway.DynamicItem
        }
    }

    return DynFakeCardReply(item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynFakeCardReq")
public fun DynFakeCardReq?.orDefault(): bilibili.dynamic.gateway.DynFakeCardReq = this ?: DynFakeCardReq.defaultInstance

private fun DynFakeCardReq.protoMergeImpl(plus: pbandk.Message?): DynFakeCardReq = (plus as? DynFakeCardReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynFakeCardReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynFakeCardReq {
    var content = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
        }
    }

    return DynFakeCardReq(content, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynMixUpListViewMoreReply")
public fun DynMixUpListViewMoreReply?.orDefault(): bilibili.dynamic.gateway.DynMixUpListViewMoreReply = this ?: DynMixUpListViewMoreReply.defaultInstance

private fun DynMixUpListViewMoreReply.protoMergeImpl(plus: pbandk.Message?): DynMixUpListViewMoreReply = (plus as? DynMixUpListViewMoreReply)?.let {
    it.copy(
        items = items + plus.items,
        sortTypes = sortTypes + plus.sortTypes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynMixUpListViewMoreReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynMixUpListViewMoreReply {
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.MixUpListItem>? = null
    var searchDefaultText = ""
    var sortTypes: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.SortType>? = null
    var showMoreSortTypes = false
    var defaultSortType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.MixUpListItem> }
            2 -> searchDefaultText = _fieldValue as String
            3 -> sortTypes = (sortTypes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.SortType> }
            4 -> showMoreSortTypes = _fieldValue as Boolean
            5 -> defaultSortType = _fieldValue as Int
        }
    }

    return DynMixUpListViewMoreReply(pbandk.ListWithSize.Builder.fixed(items), searchDefaultText, pbandk.ListWithSize.Builder.fixed(sortTypes), showMoreSortTypes,
        defaultSortType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynMixUpListViewMoreReq")
public fun DynMixUpListViewMoreReq?.orDefault(): bilibili.dynamic.gateway.DynMixUpListViewMoreReq = this ?: DynMixUpListViewMoreReq.defaultInstance

private fun DynMixUpListViewMoreReq.protoMergeImpl(plus: pbandk.Message?): DynMixUpListViewMoreReq = (plus as? DynMixUpListViewMoreReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynMixUpListViewMoreReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynMixUpListViewMoreReq {
    var sortType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sortType = _fieldValue as Int
        }
    }

    return DynMixUpListViewMoreReq(sortType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynRcmdUpExchangeReply")
public fun DynRcmdUpExchangeReply?.orDefault(): bilibili.dynamic.gateway.DynRcmdUpExchangeReply = this ?: DynRcmdUpExchangeReply.defaultInstance

private fun DynRcmdUpExchangeReply.protoMergeImpl(plus: pbandk.Message?): DynRcmdUpExchangeReply = (plus as? DynRcmdUpExchangeReply)?.let {
    it.copy(
        unfollow = unfollow?.plus(plus.unfollow) ?: plus.unfollow,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynRcmdUpExchangeReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynRcmdUpExchangeReply {
    var unfollow: bilibili.dynamic.gateway.Unfollow? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unfollow = _fieldValue as bilibili.dynamic.gateway.Unfollow
        }
    }

    return DynRcmdUpExchangeReply(unfollow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynRcmdUpExchangeReq")
public fun DynRcmdUpExchangeReq?.orDefault(): bilibili.dynamic.gateway.DynRcmdUpExchangeReq = this ?: DynRcmdUpExchangeReq.defaultInstance

private fun DynRcmdUpExchangeReq.protoMergeImpl(plus: pbandk.Message?): DynRcmdUpExchangeReq = (plus as? DynRcmdUpExchangeReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynRcmdUpExchangeReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynRcmdUpExchangeReq {
    var uid = 0L
    var dislikeTs = 0L
    var from = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> dislikeTs = _fieldValue as Long
            3 -> from = _fieldValue as String
        }
    }

    return DynRcmdUpExchangeReq(uid, dislikeTs, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynThumbReq")
public fun DynThumbReq?.orDefault(): bilibili.dynamic.gateway.DynThumbReq = this ?: DynThumbReq.defaultInstance

private fun DynThumbReq.protoMergeImpl(plus: pbandk.Message?): DynThumbReq = (plus as? DynThumbReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynThumbReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynThumbReq {
    var uid = 0L
    var dynId = ""
    var dynType = 0L
    var rid = ""
    var type: bilibili.dynamic.gateway.ThumbType = bilibili.dynamic.gateway.ThumbType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> dynId = _fieldValue as String
            3 -> dynType = _fieldValue as Long
            4 -> rid = _fieldValue as String
            5 -> type = _fieldValue as bilibili.dynamic.gateway.ThumbType
        }
    }

    return DynThumbReq(uid, dynId, dynType, rid,
        type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoPersonalReply")
public fun DynVideoPersonalReply?.orDefault(): bilibili.dynamic.gateway.DynVideoPersonalReply = this ?: DynVideoPersonalReply.defaultInstance

private fun DynVideoPersonalReply.protoMergeImpl(plus: pbandk.Message?): DynVideoPersonalReply = (plus as? DynVideoPersonalReply)?.let {
    it.copy(
        list = list + plus.list,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoPersonalReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoPersonalReply {
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.DynamicItem>? = null
    var offset = ""
    var hasMore = false
    var readOffset = ""
    var relation: bilibili.dynamic.gateway.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.DynamicItem> }
            2 -> offset = _fieldValue as String
            3 -> hasMore = _fieldValue as Boolean
            4 -> readOffset = _fieldValue as String
            5 -> relation = _fieldValue as bilibili.dynamic.gateway.Relation
        }
    }

    return DynVideoPersonalReply(pbandk.ListWithSize.Builder.fixed(list), offset, hasMore, readOffset,
        relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoPersonalReq")
public fun DynVideoPersonalReq?.orDefault(): bilibili.dynamic.gateway.DynVideoPersonalReq = this ?: DynVideoPersonalReq.defaultInstance

private fun DynVideoPersonalReq.protoMergeImpl(plus: pbandk.Message?): DynVideoPersonalReq = (plus as? DynVideoPersonalReq)?.let {
    it.copy(
        playurlParam = playurlParam?.plus(plus.playurlParam) ?: plus.playurlParam,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoPersonalReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoPersonalReq {
    var hostUid = 0L
    var offset = ""
    var page = 0
    var isPreload = 0
    var playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null
    var localTime = 0
    var footprint = ""
    var from = ""
    var playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hostUid = _fieldValue as Long
            2 -> offset = _fieldValue as String
            3 -> page = _fieldValue as Int
            4 -> isPreload = _fieldValue as Int
            5 -> playurlParam = _fieldValue as bilibili.dynamic.gateway.PlayurlParam
            6 -> localTime = _fieldValue as Int
            7 -> footprint = _fieldValue as String
            8 -> from = _fieldValue as String
            9 -> playerArgs = _fieldValue as bilibili.dynamic.gateway.PlayerArgs
        }
    }

    return DynVideoPersonalReq(hostUid, offset, page, isPreload,
        playurlParam, localTime, footprint, from,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoReply")
public fun DynVideoReply?.orDefault(): bilibili.dynamic.gateway.DynVideoReply = this ?: DynVideoReply.defaultInstance

private fun DynVideoReply.protoMergeImpl(plus: pbandk.Message?): DynVideoReply = (plus as? DynVideoReply)?.let {
    it.copy(
        dynamicList = dynamicList?.plus(plus.dynamicList) ?: plus.dynamicList,
        videoUpList = videoUpList?.plus(plus.videoUpList) ?: plus.videoUpList,
        videoFollowList = videoFollowList?.plus(plus.videoFollowList) ?: plus.videoFollowList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoReply {
    var dynamicList: bilibili.dynamic.gateway.CardVideoDynList? = null
    var videoUpList: bilibili.dynamic.gateway.CardVideoUpList? = null
    var videoFollowList: bilibili.dynamic.gateway.CardVideoFollowList? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamicList = _fieldValue as bilibili.dynamic.gateway.CardVideoDynList
            2 -> videoUpList = _fieldValue as bilibili.dynamic.gateway.CardVideoUpList
            3 -> videoFollowList = _fieldValue as bilibili.dynamic.gateway.CardVideoFollowList
        }
    }

    return DynVideoReply(dynamicList, videoUpList, videoFollowList, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoReq")
public fun DynVideoReq?.orDefault(): bilibili.dynamic.gateway.DynVideoReq = this ?: DynVideoReq.defaultInstance

private fun DynVideoReq.protoMergeImpl(plus: pbandk.Message?): DynVideoReq = (plus as? DynVideoReq)?.let {
    it.copy(
        playurlParam = playurlParam?.plus(plus.playurlParam) ?: plus.playurlParam,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoReq {
    var updateBaseline = ""
    var offset = ""
    var page = 0
    var refreshType: bilibili.dynamic.gateway.Refresh = bilibili.dynamic.gateway.Refresh.fromValue(0)
    var playurlParam: bilibili.dynamic.gateway.PlayurlParam? = null
    var assistBaseline = ""
    var localTime = 0
    var from = ""
    var playerArgs: bilibili.dynamic.gateway.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> updateBaseline = _fieldValue as String
            2 -> offset = _fieldValue as String
            3 -> page = _fieldValue as Int
            4 -> refreshType = _fieldValue as bilibili.dynamic.gateway.Refresh
            5 -> playurlParam = _fieldValue as bilibili.dynamic.gateway.PlayurlParam
            6 -> assistBaseline = _fieldValue as String
            7 -> localTime = _fieldValue as Int
            8 -> from = _fieldValue as String
            9 -> playerArgs = _fieldValue as bilibili.dynamic.gateway.PlayerArgs
        }
    }

    return DynVideoReq(updateBaseline, offset, page, refreshType,
        playurlParam, assistBaseline, localTime, from,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVideoUpdOffsetReq")
public fun DynVideoUpdOffsetReq?.orDefault(): bilibili.dynamic.gateway.DynVideoUpdOffsetReq = this ?: DynVideoUpdOffsetReq.defaultInstance

private fun DynVideoUpdOffsetReq.protoMergeImpl(plus: pbandk.Message?): DynVideoUpdOffsetReq = (plus as? DynVideoUpdOffsetReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVideoUpdOffsetReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVideoUpdOffsetReq {
    var hostUid = 0L
    var readOffset = ""
    var footprint = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hostUid = _fieldValue as Long
            2 -> readOffset = _fieldValue as String
            3 -> footprint = _fieldValue as String
        }
    }

    return DynVideoUpdOffsetReq(hostUid, readOffset, footprint, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVoteReply")
public fun DynVoteReply?.orDefault(): bilibili.dynamic.gateway.DynVoteReply = this ?: DynVoteReply.defaultInstance

private fun DynVoteReply.protoMergeImpl(plus: pbandk.Message?): DynVoteReply = (plus as? DynVoteReply)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVoteReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVoteReply {
    var item: bilibili.dynamic.gateway.AdditionVote2? = null
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.dynamic.gateway.AdditionVote2
            2 -> toast = _fieldValue as String
        }
    }

    return DynVoteReply(item, toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynVoteReq")
public fun DynVoteReq?.orDefault(): bilibili.dynamic.gateway.DynVoteReq = this ?: DynVoteReq.defaultInstance

private fun DynVoteReq.protoMergeImpl(plus: pbandk.Message?): DynVoteReq = (plus as? DynVoteReq)?.let {
    it.copy(
        votes = votes + plus.votes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynVoteReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynVoteReq {
    var voteId = 0L
    var votes: pbandk.ListWithSize.Builder<Long>? = null
    var status: bilibili.dynamic.gateway.VoteStatus = bilibili.dynamic.gateway.VoteStatus.fromValue(0)
    var dynamicId = ""
    var share = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> voteId = _fieldValue as Long
            2 -> votes = (votes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            3 -> status = _fieldValue as bilibili.dynamic.gateway.VoteStatus
            4 -> dynamicId = _fieldValue as String
            5 -> share = _fieldValue as Boolean
        }
    }

    return DynVoteReq(voteId, pbandk.ListWithSize.Builder.fixed(votes), status, dynamicId,
        share, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicItem")
public fun DynamicItem?.orDefault(): bilibili.dynamic.gateway.DynamicItem = this ?: DynamicItem.defaultInstance

private fun DynamicItem.protoMergeImpl(plus: pbandk.Message?): DynamicItem = (plus as? DynamicItem)?.let {
    it.copy(
        modules = modules + plus.modules,
        extend = extend?.plus(plus.extend) ?: plus.extend,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicItem {
    var cardType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0)
    var itemType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0)
    var modules: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.Module>? = null
    var extend: bilibili.dynamic.gateway.Extend? = null
    var hasFold = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardType = _fieldValue as bilibili.dynamic.gateway.DynamicType
            2 -> itemType = _fieldValue as bilibili.dynamic.gateway.DynamicType
            3 -> modules = (modules ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.Module> }
            4 -> extend = _fieldValue as bilibili.dynamic.gateway.Extend
            5 -> hasFold = _fieldValue as Int
        }
    }

    return DynamicItem(cardType, itemType, pbandk.ListWithSize.Builder.fixed(modules), extend,
        hasFold, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicList")
public fun DynamicList?.orDefault(): bilibili.dynamic.gateway.DynamicList = this ?: DynamicList.defaultInstance

private fun DynamicList.protoMergeImpl(plus: pbandk.Message?): DynamicList = (plus as? DynamicList)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicList {
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.DynamicItem>? = null
    var updateNum = 0L
    var historyOffset = ""
    var updateBaseline = ""
    var hasMore = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.DynamicItem> }
            2 -> updateNum = _fieldValue as Long
            3 -> historyOffset = _fieldValue as String
            4 -> updateBaseline = _fieldValue as String
            5 -> hasMore = _fieldValue as Boolean
        }
    }

    return DynamicList(pbandk.ListWithSize.Builder.fixed(list), updateNum, historyOffset, updateBaseline,
        hasMore, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoCommon")
public fun ExtInfoCommon?.orDefault(): bilibili.dynamic.gateway.ExtInfoCommon = this ?: ExtInfoCommon.defaultInstance

private fun ExtInfoCommon.protoMergeImpl(plus: pbandk.Message?): ExtInfoCommon = (plus as? ExtInfoCommon)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoCommon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoCommon {
    var title = ""
    var uri = ""
    var icon = ""
    var poiType = 0
    var type: bilibili.dynamic.gateway.DynExtendType = bilibili.dynamic.gateway.DynExtendType.fromValue(0)
    var subModule = ""
    var actionText = ""
    var actionUrl = ""
    var rid = 0L
    var isShowLight = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> poiType = _fieldValue as Int
            5 -> type = _fieldValue as bilibili.dynamic.gateway.DynExtendType
            6 -> subModule = _fieldValue as String
            7 -> actionText = _fieldValue as String
            8 -> actionUrl = _fieldValue as String
            9 -> rid = _fieldValue as Long
            10 -> isShowLight = _fieldValue as Boolean
        }
    }

    return ExtInfoCommon(title, uri, icon, poiType,
        type, subModule, actionText, actionUrl,
        rid, isShowLight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoGame")
public fun ExtInfoGame?.orDefault(): bilibili.dynamic.gateway.ExtInfoGame = this ?: ExtInfoGame.defaultInstance

private fun ExtInfoGame.protoMergeImpl(plus: pbandk.Message?): ExtInfoGame = (plus as? ExtInfoGame)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoGame.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoGame {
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

    return ExtInfoGame(title, uri, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoHot")
public fun ExtInfoHot?.orDefault(): bilibili.dynamic.gateway.ExtInfoHot = this ?: ExtInfoHot.defaultInstance

private fun ExtInfoHot.protoMergeImpl(plus: pbandk.Message?): ExtInfoHot = (plus as? ExtInfoHot)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoHot.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoHot {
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

    return ExtInfoHot(title, uri, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoLBS")
public fun ExtInfoLBS?.orDefault(): bilibili.dynamic.gateway.ExtInfoLBS = this ?: ExtInfoLBS.defaultInstance

private fun ExtInfoLBS.protoMergeImpl(plus: pbandk.Message?): ExtInfoLBS = (plus as? ExtInfoLBS)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoLBS.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoLBS {
    var title = ""
    var uri = ""
    var icon = ""
    var poiType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> poiType = _fieldValue as Int
        }
    }

    return ExtInfoLBS(title, uri, icon, poiType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoOGV")
public fun ExtInfoOGV?.orDefault(): bilibili.dynamic.gateway.ExtInfoOGV = this ?: ExtInfoOGV.defaultInstance

private fun ExtInfoOGV.protoMergeImpl(plus: pbandk.Message?): ExtInfoOGV = (plus as? ExtInfoOGV)?.let {
    it.copy(
        infoOgv = infoOgv + plus.infoOgv,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoOGV.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoOGV {
    var infoOgv: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.InfoOGV>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> infoOgv = (infoOgv ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.InfoOGV> }
        }
    }

    return ExtInfoOGV(pbandk.ListWithSize.Builder.fixed(infoOgv), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtInfoTopic")
public fun ExtInfoTopic?.orDefault(): bilibili.dynamic.gateway.ExtInfoTopic = this ?: ExtInfoTopic.defaultInstance

private fun ExtInfoTopic.protoMergeImpl(plus: pbandk.Message?): ExtInfoTopic = (plus as? ExtInfoTopic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtInfoTopic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtInfoTopic {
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

    return ExtInfoTopic(title, uri, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtend")
public fun Extend?.orDefault(): bilibili.dynamic.gateway.Extend = this ?: Extend.defaultInstance

private fun Extend.protoMergeImpl(plus: pbandk.Message?): Extend = (plus as? Extend)?.let {
    it.copy(
        origDesc = origDesc + plus.origDesc,
        desc = desc + plus.desc,
        sourceContent = sourceContent?.plus(plus.sourceContent) ?: plus.sourceContent,
        reply = reply?.plus(plus.reply) ?: plus.reply,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Extend.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Extend {
    var dynIdStr = ""
    var businessId = ""
    var origDynIdStr = ""
    var origName = ""
    var origImgUrl = ""
    var origDesc: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.Description>? = null
    var desc: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.Description>? = null
    var origDynType: bilibili.dynamic.gateway.DynamicType = bilibili.dynamic.gateway.DynamicType.fromValue(0)
    var shareType = ""
    var shareScene = ""
    var isFastShare = false
    var rType = 0
    var dynType = 0L
    var uid = 0L
    var cardUrl = ""
    var sourceContent: com.google.protobuf.Any? = null
    var origFace = ""
    var reply: bilibili.dynamic.gateway.ExtendReply? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynIdStr = _fieldValue as String
            2 -> businessId = _fieldValue as String
            3 -> origDynIdStr = _fieldValue as String
            4 -> origName = _fieldValue as String
            5 -> origImgUrl = _fieldValue as String
            6 -> origDesc = (origDesc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.Description> }
            7 -> desc = (desc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.Description> }
            8 -> origDynType = _fieldValue as bilibili.dynamic.gateway.DynamicType
            9 -> shareType = _fieldValue as String
            10 -> shareScene = _fieldValue as String
            11 -> isFastShare = _fieldValue as Boolean
            12 -> rType = _fieldValue as Int
            13 -> dynType = _fieldValue as Long
            14 -> uid = _fieldValue as Long
            15 -> cardUrl = _fieldValue as String
            16 -> sourceContent = _fieldValue as com.google.protobuf.Any
            17 -> origFace = _fieldValue as String
            18 -> reply = _fieldValue as bilibili.dynamic.gateway.ExtendReply
        }
    }

    return Extend(dynIdStr, businessId, origDynIdStr, origName,
        origImgUrl, pbandk.ListWithSize.Builder.fixed(origDesc), pbandk.ListWithSize.Builder.fixed(desc), origDynType,
        shareType, shareScene, isFastShare, rType,
        dynType, uid, cardUrl, sourceContent,
        origFace, reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtendReply")
public fun ExtendReply?.orDefault(): bilibili.dynamic.gateway.ExtendReply = this ?: ExtendReply.defaultInstance

private fun ExtendReply.protoMergeImpl(plus: pbandk.Message?): ExtendReply = (plus as? ExtendReply)?.let {
    it.copy(
        params = params + plus.params,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtendReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtendReply {
    var uri = ""
    var params: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ExtendReplyParam>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uri = _fieldValue as String
            2 -> params = (params ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ExtendReplyParam> }
        }
    }

    return ExtendReply(uri, pbandk.ListWithSize.Builder.fixed(params), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForExtendReplyParam")
public fun ExtendReplyParam?.orDefault(): bilibili.dynamic.gateway.ExtendReplyParam = this ?: ExtendReplyParam.defaultInstance

private fun ExtendReplyParam.protoMergeImpl(plus: pbandk.Message?): ExtendReplyParam = (plus as? ExtendReplyParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ExtendReplyParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ExtendReplyParam {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return ExtendReplyParam(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFollowListItem")
public fun FollowListItem?.orDefault(): bilibili.dynamic.gateway.FollowListItem = this ?: FollowListItem.defaultInstance

private fun FollowListItem.protoMergeImpl(plus: pbandk.Message?): FollowListItem = (plus as? FollowListItem)?.let {
    it.copy(
        newEp = newEp?.plus(plus.newEp) ?: plus.newEp,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FollowListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FollowListItem {
    var seasonId = 0L
    var title = ""
    var cover = ""
    var url = ""
    var newEp: bilibili.dynamic.gateway.NewEP? = null
    var subTitle = ""
    var pos = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> seasonId = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> url = _fieldValue as String
            5 -> newEp = _fieldValue as bilibili.dynamic.gateway.NewEP
            6 -> subTitle = _fieldValue as String
            7 -> pos = _fieldValue as Long
        }
    }

    return FollowListItem(seasonId, title, cover, url,
        newEp, subTitle, pos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsItem")
public fun GoodsItem?.orDefault(): bilibili.dynamic.gateway.GoodsItem = this ?: GoodsItem.defaultInstance

private fun GoodsItem.protoMergeImpl(plus: pbandk.Message?): GoodsItem = (plus as? GoodsItem)?.let {
    it.copy(
        openWhiteList = openWhiteList + plus.openWhiteList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsItem {
    var cover = ""
    var schemaPackageName = ""
    var sourceType = 0
    var jumpUrl = ""
    var jumpDesc = ""
    var title = ""
    var brief = ""
    var price = ""
    var itemId = 0L
    var schemaUrl = ""
    var openWhiteList: pbandk.ListWithSize.Builder<String>? = null
    var userWebV2 = false
    var adMark = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> schemaPackageName = _fieldValue as String
            3 -> sourceType = _fieldValue as Int
            4 -> jumpUrl = _fieldValue as String
            5 -> jumpDesc = _fieldValue as String
            6 -> title = _fieldValue as String
            7 -> brief = _fieldValue as String
            8 -> price = _fieldValue as String
            9 -> itemId = _fieldValue as Long
            10 -> schemaUrl = _fieldValue as String
            11 -> openWhiteList = (openWhiteList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            12 -> userWebV2 = _fieldValue as Boolean
            13 -> adMark = _fieldValue as String
        }
    }

    return GoodsItem(cover, schemaPackageName, sourceType, jumpUrl,
        jumpDesc, title, brief, price,
        itemId, schemaUrl, pbandk.ListWithSize.Builder.fixed(openWhiteList), userWebV2,
        adMark, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHighlightText")
public fun HighlightText?.orDefault(): bilibili.dynamic.gateway.HighlightText = this ?: HighlightText.defaultInstance

private fun HighlightText.protoMergeImpl(plus: pbandk.Message?): HighlightText = (plus as? HighlightText)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HighlightText.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HighlightText {
    var text = ""
    var textStyle: bilibili.dynamic.gateway.HighlightTextStyle = bilibili.dynamic.gateway.HighlightTextStyle.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textStyle = _fieldValue as bilibili.dynamic.gateway.HighlightTextStyle
        }
    }

    return HighlightText(text, textStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInfoOGV")
public fun InfoOGV?.orDefault(): bilibili.dynamic.gateway.InfoOGV = this ?: InfoOGV.defaultInstance

private fun InfoOGV.protoMergeImpl(plus: pbandk.Message?): InfoOGV = (plus as? InfoOGV)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun InfoOGV.Companion.decodeWithImpl(u: pbandk.MessageDecoder): InfoOGV {
    var title = ""
    var uri = ""
    var icon = ""
    var subModule = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
            3 -> icon = _fieldValue as String
            4 -> subModule = _fieldValue as String
        }
    }

    return InfoOGV(title, uri, icon, subModule, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInteractionItem")
public fun InteractionItem?.orDefault(): bilibili.dynamic.gateway.InteractionItem = this ?: InteractionItem.defaultInstance

private fun InteractionItem.protoMergeImpl(plus: pbandk.Message?): InteractionItem = (plus as? InteractionItem)?.let {
    it.copy(
        desc = desc + plus.desc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun InteractionItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): InteractionItem {
    var iconType: bilibili.dynamic.gateway.LocalIconType = bilibili.dynamic.gateway.LocalIconType.fromValue(0)
    var desc: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.Description>? = null
    var uri = ""
    var dynamicId = ""
    var commentMid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconType = _fieldValue as bilibili.dynamic.gateway.LocalIconType
            2 -> desc = (desc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.Description> }
            3 -> uri = _fieldValue as String
            4 -> dynamicId = _fieldValue as String
            6 -> commentMid = _fieldValue as Long
        }
    }

    return InteractionItem(iconType, pbandk.ListWithSize.Builder.fixed(desc), uri, dynamicId,
        commentMid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeAnimation")
public fun LikeAnimation?.orDefault(): bilibili.dynamic.gateway.LikeAnimation = this ?: LikeAnimation.defaultInstance

private fun LikeAnimation.protoMergeImpl(plus: pbandk.Message?): LikeAnimation = (plus as? LikeAnimation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeAnimation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeAnimation {
    var begin = ""
    var proc = ""
    var end = ""
    var likeIconId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> begin = _fieldValue as String
            2 -> proc = _fieldValue as String
            3 -> end = _fieldValue as String
            4 -> likeIconId = _fieldValue as Long
        }
    }

    return LikeAnimation(begin, proc, end, likeIconId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeInfo")
public fun LikeInfo?.orDefault(): bilibili.dynamic.gateway.LikeInfo = this ?: LikeInfo.defaultInstance

private fun LikeInfo.protoMergeImpl(plus: pbandk.Message?): LikeInfo = (plus as? LikeInfo)?.let {
    it.copy(
        animation = animation?.plus(plus.animation) ?: plus.animation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeInfo {
    var animation: bilibili.dynamic.gateway.LikeAnimation? = null
    var isLike = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> animation = _fieldValue as bilibili.dynamic.gateway.LikeAnimation
            2 -> isLike = _fieldValue as Boolean
        }
    }

    return LikeInfo(animation, isLike, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeUser")
public fun LikeUser?.orDefault(): bilibili.dynamic.gateway.LikeUser = this ?: LikeUser.defaultInstance

private fun LikeUser.protoMergeImpl(plus: pbandk.Message?): LikeUser = (plus as? LikeUser)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeUser {
    var uid = 0L
    var uname = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> uname = _fieldValue as String
            3 -> uri = _fieldValue as String
        }
    }

    return LikeUser(uid, uname, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveInfo")
public fun LiveInfo?.orDefault(): bilibili.dynamic.gateway.LiveInfo = this ?: LiveInfo.defaultInstance

private fun LiveInfo.protoMergeImpl(plus: pbandk.Message?): LiveInfo = (plus as? LiveInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveInfo {
    var isLiving = 0
    var uri = ""
    var liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isLiving = _fieldValue as Int
            2 -> uri = _fieldValue as String
            3 -> liveState = _fieldValue as bilibili.dynamic.gateway.LiveState
        }
    }

    return LiveInfo(isLiving, uri, liveState, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMatchTeam")
public fun MatchTeam?.orDefault(): bilibili.dynamic.gateway.MatchTeam = this ?: MatchTeam.defaultInstance

private fun MatchTeam.protoMergeImpl(plus: pbandk.Message?): MatchTeam = (plus as? MatchTeam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MatchTeam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MatchTeam {
    var id = 0L
    var name = ""
    var cover = ""
    var color = ""
    var nightColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> color = _fieldValue as String
            5 -> nightColor = _fieldValue as String
        }
    }

    return MatchTeam(id, name, cover, color,
        nightColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynApplet")
public fun MdlDynApplet?.orDefault(): bilibili.dynamic.gateway.MdlDynApplet = this ?: MdlDynApplet.defaultInstance

private fun MdlDynApplet.protoMergeImpl(plus: pbandk.Message?): MdlDynApplet = (plus as? MdlDynApplet)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynApplet.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynApplet {
    var id = 0L
    var uri = ""
    var title = ""
    var subTitle = ""
    var cover = ""
    var icon = ""
    var label = ""
    var buttonTitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uri = _fieldValue as String
            4 -> title = _fieldValue as String
            5 -> subTitle = _fieldValue as String
            6 -> cover = _fieldValue as String
            7 -> icon = _fieldValue as String
            8 -> label = _fieldValue as String
            9 -> buttonTitle = _fieldValue as String
        }
    }

    return MdlDynApplet(id, uri, title, subTitle,
        cover, icon, label, buttonTitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynArchive")
public fun MdlDynArchive?.orDefault(): bilibili.dynamic.gateway.MdlDynArchive = this ?: MdlDynArchive.defaultInstance

private fun MdlDynArchive.protoMergeImpl(plus: pbandk.Message?): MdlDynArchive = (plus as? MdlDynArchive)?.let {
    it.copy(
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        badge = badge + plus.badge,
        badgeCategory = badgeCategory + plus.badgeCategory,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynArchive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynArchive {
    var title = ""
    var cover = ""
    var uri = ""
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var coverLeftText3 = ""
    var avid = 0L
    var cid = 0L
    var mediaType: bilibili.dynamic.gateway.MediaType = bilibili.dynamic.gateway.MediaType.fromValue(0)
    var dimension: bilibili.dynamic.gateway.Dimension? = null
    var badge: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.VideoBadge>? = null
    var canPlay = false
    var stype: bilibili.dynamic.gateway.VideoType = bilibili.dynamic.gateway.VideoType.fromValue(0)
    var isPGC = false
    var inlineURL = ""
    var episodeId = 0L
    var subType = 0
    var pgcSeasonId = 0L
    var playIcon = ""
    var duration = 0L
    var jumpUrl = ""
    var isPreview = false
    var badgeCategory: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.VideoBadge>? = null
    var isFeature = false
    var reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0)
    var bvid = ""
    var view = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> coverLeftText1 = _fieldValue as String
            5 -> coverLeftText2 = _fieldValue as String
            6 -> coverLeftText3 = _fieldValue as String
            7 -> avid = _fieldValue as Long
            8 -> cid = _fieldValue as Long
            9 -> mediaType = _fieldValue as bilibili.dynamic.gateway.MediaType
            10 -> dimension = _fieldValue as bilibili.dynamic.gateway.Dimension
            11 -> badge = (badge ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.VideoBadge> }
            12 -> canPlay = _fieldValue as Boolean
            13 -> stype = _fieldValue as bilibili.dynamic.gateway.VideoType
            14 -> isPGC = _fieldValue as Boolean
            15 -> inlineURL = _fieldValue as String
            16 -> episodeId = _fieldValue as Long
            17 -> subType = _fieldValue as Int
            18 -> pgcSeasonId = _fieldValue as Long
            19 -> playIcon = _fieldValue as String
            20 -> duration = _fieldValue as Long
            21 -> jumpUrl = _fieldValue as String
            22 -> isPreview = _fieldValue as Boolean
            23 -> badgeCategory = (badgeCategory ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.VideoBadge> }
            24 -> isFeature = _fieldValue as Boolean
            25 -> reserveType = _fieldValue as bilibili.dynamic.gateway.ReserveType
            26 -> bvid = _fieldValue as String
            27 -> view = _fieldValue as Int
        }
    }

    return MdlDynArchive(title, cover, uri, coverLeftText1,
        coverLeftText2, coverLeftText3, avid, cid,
        mediaType, dimension, pbandk.ListWithSize.Builder.fixed(badge), canPlay,
        stype, isPGC, inlineURL, episodeId,
        subType, pgcSeasonId, playIcon, duration,
        jumpUrl, isPreview, pbandk.ListWithSize.Builder.fixed(badgeCategory), isFeature,
        reserveType, bvid, view, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynArticle")
public fun MdlDynArticle?.orDefault(): bilibili.dynamic.gateway.MdlDynArticle = this ?: MdlDynArticle.defaultInstance

private fun MdlDynArticle.protoMergeImpl(plus: pbandk.Message?): MdlDynArticle = (plus as? MdlDynArticle)?.let {
    it.copy(
        covers = covers + plus.covers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynArticle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynArticle {
    var id = 0L
    var uri = ""
    var title = ""
    var desc = ""
    var covers: pbandk.ListWithSize.Builder<String>? = null
    var label = ""
    var templateID = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uri = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> desc = _fieldValue as String
            5 -> covers = (covers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            6 -> label = _fieldValue as String
            7 -> templateID = _fieldValue as Int
        }
    }

    return MdlDynArticle(id, uri, title, desc,
        pbandk.ListWithSize.Builder.fixed(covers), label, templateID, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynCommon")
public fun MdlDynCommon?.orDefault(): bilibili.dynamic.gateway.MdlDynCommon = this ?: MdlDynCommon.defaultInstance

private fun MdlDynCommon.protoMergeImpl(plus: pbandk.Message?): MdlDynCommon = (plus as? MdlDynCommon)?.let {
    it.copy(
        badge = badge + plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynCommon.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynCommon {
    var oid = 0L
    var uri = ""
    var title = ""
    var desc = ""
    var cover = ""
    var label = ""
    var bizType = 0
    var sketchID = 0L
    var style: bilibili.dynamic.gateway.MdlDynCommonType = bilibili.dynamic.gateway.MdlDynCommonType.fromValue(0)
    var badge: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.VideoBadge>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> uri = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> desc = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> label = _fieldValue as String
            7 -> bizType = _fieldValue as Int
            8 -> sketchID = _fieldValue as Long
            9 -> style = _fieldValue as bilibili.dynamic.gateway.MdlDynCommonType
            10 -> badge = (badge ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.VideoBadge> }
        }
    }

    return MdlDynCommon(oid, uri, title, desc,
        cover, label, bizType, sketchID,
        style, pbandk.ListWithSize.Builder.fixed(badge), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynCourBatch")
public fun MdlDynCourBatch?.orDefault(): bilibili.dynamic.gateway.MdlDynCourBatch = this ?: MdlDynCourBatch.defaultInstance

private fun MdlDynCourBatch.protoMergeImpl(plus: pbandk.Message?): MdlDynCourBatch = (plus as? MdlDynCourBatch)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynCourBatch.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynCourBatch {
    var title = ""
    var cover = ""
    var uri = ""
    var text1 = ""
    var text2 = ""
    var badge: bilibili.dynamic.gateway.VideoBadge? = null
    var playIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> text1 = _fieldValue as String
            5 -> text2 = _fieldValue as String
            6 -> badge = _fieldValue as bilibili.dynamic.gateway.VideoBadge
            7 -> playIcon = _fieldValue as String
        }
    }

    return MdlDynCourBatch(title, cover, uri, text1,
        text2, badge, playIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynCourSeason")
public fun MdlDynCourSeason?.orDefault(): bilibili.dynamic.gateway.MdlDynCourSeason = this ?: MdlDynCourSeason.defaultInstance

private fun MdlDynCourSeason.protoMergeImpl(plus: pbandk.Message?): MdlDynCourSeason = (plus as? MdlDynCourSeason)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynCourSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynCourSeason {
    var title = ""
    var cover = ""
    var uri = ""
    var text1 = ""
    var desc = ""
    var badge: bilibili.dynamic.gateway.VideoBadge? = null
    var playIcon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> text1 = _fieldValue as String
            5 -> desc = _fieldValue as String
            6 -> badge = _fieldValue as bilibili.dynamic.gateway.VideoBadge
            7 -> playIcon = _fieldValue as String
        }
    }

    return MdlDynCourSeason(title, cover, uri, text1,
        desc, badge, playIcon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynDraw")
public fun MdlDynDraw?.orDefault(): bilibili.dynamic.gateway.MdlDynDraw = this ?: MdlDynDraw.defaultInstance

private fun MdlDynDraw.protoMergeImpl(plus: pbandk.Message?): MdlDynDraw = (plus as? MdlDynDraw)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynDraw.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynDraw {
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.MdlDynDrawItem>? = null
    var uri = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.MdlDynDrawItem> }
            2 -> uri = _fieldValue as String
            3 -> id = _fieldValue as Long
        }
    }

    return MdlDynDraw(pbandk.ListWithSize.Builder.fixed(items), uri, id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynDrawItem")
public fun MdlDynDrawItem?.orDefault(): bilibili.dynamic.gateway.MdlDynDrawItem = this ?: MdlDynDrawItem.defaultInstance

private fun MdlDynDrawItem.protoMergeImpl(plus: pbandk.Message?): MdlDynDrawItem = (plus as? MdlDynDrawItem)?.let {
    it.copy(
        tags = tags + plus.tags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynDrawItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynDrawItem {
    var src = ""
    var width = 0L
    var height = 0L
    var size = 0.0F
    var tags: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.MdlDynDrawTag>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> src = _fieldValue as String
            2 -> width = _fieldValue as Long
            3 -> height = _fieldValue as Long
            4 -> size = _fieldValue as Float
            5 -> tags = (tags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.MdlDynDrawTag> }
        }
    }

    return MdlDynDrawItem(src, width, height, size,
        pbandk.ListWithSize.Builder.fixed(tags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynDrawTag")
public fun MdlDynDrawTag?.orDefault(): bilibili.dynamic.gateway.MdlDynDrawTag = this ?: MdlDynDrawTag.defaultInstance

private fun MdlDynDrawTag.protoMergeImpl(plus: pbandk.Message?): MdlDynDrawTag = (plus as? MdlDynDrawTag)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynDrawTag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynDrawTag {
    var type: bilibili.dynamic.gateway.MdlDynDrawTagType = bilibili.dynamic.gateway.MdlDynDrawTagType.fromValue(0)
    var item: bilibili.dynamic.gateway.MdlDynDrawTagItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.MdlDynDrawTagType
            2 -> item = _fieldValue as bilibili.dynamic.gateway.MdlDynDrawTagItem
        }
    }

    return MdlDynDrawTag(type, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynDrawTagItem")
public fun MdlDynDrawTagItem?.orDefault(): bilibili.dynamic.gateway.MdlDynDrawTagItem = this ?: MdlDynDrawTagItem.defaultInstance

private fun MdlDynDrawTagItem.protoMergeImpl(plus: pbandk.Message?): MdlDynDrawTagItem = (plus as? MdlDynDrawTagItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynDrawTagItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynDrawTagItem {
    var url = ""
    var text = ""
    var x = 0L
    var y = 0L
    var orientation = 0
    var source = 0
    var itemId = 0L
    var mid = 0L
    var tid = 0L
    var poi = ""
    var schemaUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> x = _fieldValue as Long
            4 -> y = _fieldValue as Long
            5 -> orientation = _fieldValue as Int
            6 -> source = _fieldValue as Int
            7 -> itemId = _fieldValue as Long
            8 -> mid = _fieldValue as Long
            9 -> tid = _fieldValue as Long
            10 -> poi = _fieldValue as String
            11 -> schemaUrl = _fieldValue as String
        }
    }

    return MdlDynDrawTagItem(url, text, x, y,
        orientation, source, itemId, mid,
        tid, poi, schemaUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynForward")
public fun MdlDynForward?.orDefault(): bilibili.dynamic.gateway.MdlDynForward = this ?: MdlDynForward.defaultInstance

private fun MdlDynForward.protoMergeImpl(plus: pbandk.Message?): MdlDynForward = (plus as? MdlDynForward)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynForward.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynForward {
    var item: bilibili.dynamic.gateway.DynamicItem? = null
    var rtype = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.dynamic.gateway.DynamicItem
            2 -> rtype = _fieldValue as Int
        }
    }

    return MdlDynForward(item, rtype, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynLive")
public fun MdlDynLive?.orDefault(): bilibili.dynamic.gateway.MdlDynLive = this ?: MdlDynLive.defaultInstance

private fun MdlDynLive.protoMergeImpl(plus: pbandk.Message?): MdlDynLive = (plus as? MdlDynLive)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynLive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynLive {
    var id = 0L
    var uri = ""
    var title = ""
    var cover = ""
    var coverLabel = ""
    var coverLabel2 = ""
    var liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0)
    var badge: bilibili.dynamic.gateway.VideoBadge? = null
    var reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uri = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> cover = _fieldValue as String
            5 -> coverLabel = _fieldValue as String
            6 -> coverLabel2 = _fieldValue as String
            7 -> liveState = _fieldValue as bilibili.dynamic.gateway.LiveState
            8 -> badge = _fieldValue as bilibili.dynamic.gateway.VideoBadge
            9 -> reserveType = _fieldValue as bilibili.dynamic.gateway.ReserveType
        }
    }

    return MdlDynLive(id, uri, title, cover,
        coverLabel, coverLabel2, liveState, badge,
        reserveType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynLiveRcmd")
public fun MdlDynLiveRcmd?.orDefault(): bilibili.dynamic.gateway.MdlDynLiveRcmd = this ?: MdlDynLiveRcmd.defaultInstance

private fun MdlDynLiveRcmd.protoMergeImpl(plus: pbandk.Message?): MdlDynLiveRcmd = (plus as? MdlDynLiveRcmd)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynLiveRcmd.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynLiveRcmd {
    var content = ""
    var reserveType: bilibili.dynamic.gateway.ReserveType = bilibili.dynamic.gateway.ReserveType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as String
            2 -> reserveType = _fieldValue as bilibili.dynamic.gateway.ReserveType
        }
    }

    return MdlDynLiveRcmd(content, reserveType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynMedialist")
public fun MdlDynMedialist?.orDefault(): bilibili.dynamic.gateway.MdlDynMedialist = this ?: MdlDynMedialist.defaultInstance

private fun MdlDynMedialist.protoMergeImpl(plus: pbandk.Message?): MdlDynMedialist = (plus as? MdlDynMedialist)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynMedialist.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynMedialist {
    var id = 0L
    var uri = ""
    var title = ""
    var subTitle = ""
    var cover = ""
    var coverType = 0
    var badge: bilibili.dynamic.gateway.VideoBadge? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uri = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> subTitle = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> coverType = _fieldValue as Int
            7 -> badge = _fieldValue as bilibili.dynamic.gateway.VideoBadge
        }
    }

    return MdlDynMedialist(id, uri, title, subTitle,
        cover, coverType, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynMusic")
public fun MdlDynMusic?.orDefault(): bilibili.dynamic.gateway.MdlDynMusic = this ?: MdlDynMusic.defaultInstance

private fun MdlDynMusic.protoMergeImpl(plus: pbandk.Message?): MdlDynMusic = (plus as? MdlDynMusic)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynMusic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynMusic {
    var id = 0L
    var uri = ""
    var upId = 0L
    var title = ""
    var cover = ""
    var label1 = ""
    var upper = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uri = _fieldValue as String
            3 -> upId = _fieldValue as Long
            4 -> title = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> label1 = _fieldValue as String
            7 -> upper = _fieldValue as String
        }
    }

    return MdlDynMusic(id, uri, upId, title,
        cover, label1, upper, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynPGC")
public fun MdlDynPGC?.orDefault(): bilibili.dynamic.gateway.MdlDynPGC = this ?: MdlDynPGC.defaultInstance

private fun MdlDynPGC.protoMergeImpl(plus: pbandk.Message?): MdlDynPGC = (plus as? MdlDynPGC)?.let {
    it.copy(
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        badge = badge + plus.badge,
        season = season?.plus(plus.season) ?: plus.season,
        badgeCategory = badgeCategory + plus.badgeCategory,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynPGC.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynPGC {
    var title = ""
    var cover = ""
    var uri = ""
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var coverLeftText3 = ""
    var cid = 0L
    var seasonId = 0L
    var epid = 0L
    var aid = 0L
    var mediaType: bilibili.dynamic.gateway.MediaType = bilibili.dynamic.gateway.MediaType.fromValue(0)
    var subType: bilibili.dynamic.gateway.VideoSubType = bilibili.dynamic.gateway.VideoSubType.fromValue(0)
    var isPreview = false
    var dimension: bilibili.dynamic.gateway.Dimension? = null
    var badge: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.VideoBadge>? = null
    var canPlay = false
    var season: bilibili.dynamic.gateway.PGCSeason? = null
    var playIcon = ""
    var duration = 0L
    var jumpUrl = ""
    var badgeCategory: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.VideoBadge>? = null
    var isFeature = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> coverLeftText1 = _fieldValue as String
            5 -> coverLeftText2 = _fieldValue as String
            6 -> coverLeftText3 = _fieldValue as String
            7 -> cid = _fieldValue as Long
            8 -> seasonId = _fieldValue as Long
            9 -> epid = _fieldValue as Long
            10 -> aid = _fieldValue as Long
            11 -> mediaType = _fieldValue as bilibili.dynamic.gateway.MediaType
            12 -> subType = _fieldValue as bilibili.dynamic.gateway.VideoSubType
            13 -> isPreview = _fieldValue as Boolean
            14 -> dimension = _fieldValue as bilibili.dynamic.gateway.Dimension
            15 -> badge = (badge ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.VideoBadge> }
            16 -> canPlay = _fieldValue as Boolean
            17 -> season = _fieldValue as bilibili.dynamic.gateway.PGCSeason
            18 -> playIcon = _fieldValue as String
            19 -> duration = _fieldValue as Long
            20 -> jumpUrl = _fieldValue as String
            21 -> badgeCategory = (badgeCategory ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.VideoBadge> }
            22 -> isFeature = _fieldValue as Boolean
        }
    }

    return MdlDynPGC(title, cover, uri, coverLeftText1,
        coverLeftText2, coverLeftText3, cid, seasonId,
        epid, aid, mediaType, subType,
        isPreview, dimension, pbandk.ListWithSize.Builder.fixed(badge), canPlay,
        season, playIcon, duration, jumpUrl,
        pbandk.ListWithSize.Builder.fixed(badgeCategory), isFeature, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynSubscription")
public fun MdlDynSubscription?.orDefault(): bilibili.dynamic.gateway.MdlDynSubscription = this ?: MdlDynSubscription.defaultInstance

private fun MdlDynSubscription.protoMergeImpl(plus: pbandk.Message?): MdlDynSubscription = (plus as? MdlDynSubscription)?.let {
    it.copy(
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynSubscription.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynSubscription {
    var id = 0L
    var adId = 0L
    var uri = ""
    var title = ""
    var cover = ""
    var adTitle = ""
    var badge: bilibili.dynamic.gateway.VideoBadge? = null
    var tips = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> adId = _fieldValue as Long
            3 -> uri = _fieldValue as String
            4 -> title = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> adTitle = _fieldValue as String
            7 -> badge = _fieldValue as bilibili.dynamic.gateway.VideoBadge
            8 -> tips = _fieldValue as String
        }
    }

    return MdlDynSubscription(id, adId, uri, title,
        cover, adTitle, badge, tips, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynSubscriptionNew")
public fun MdlDynSubscriptionNew?.orDefault(): bilibili.dynamic.gateway.MdlDynSubscriptionNew = this ?: MdlDynSubscriptionNew.defaultInstance

private fun MdlDynSubscriptionNew.protoMergeImpl(plus: pbandk.Message?): MdlDynSubscriptionNew = (plus as? MdlDynSubscriptionNew)?.let {
    it.copy(
        item = when {
            item is MdlDynSubscriptionNew.Item.DynSubscription && plus.item is MdlDynSubscriptionNew.Item.DynSubscription ->
                MdlDynSubscriptionNew.Item.DynSubscription(item.value + plus.item.value)
            item is MdlDynSubscriptionNew.Item.DynLiveRcmd && plus.item is MdlDynSubscriptionNew.Item.DynLiveRcmd ->
                MdlDynSubscriptionNew.Item.DynLiveRcmd(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynSubscriptionNew.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynSubscriptionNew {
    var style: bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle = bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle.fromValue(0)
    var item: MdlDynSubscriptionNew.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> style = _fieldValue as bilibili.dynamic.gateway.MdlDynSubscriptionNewStyle
            2 -> item = MdlDynSubscriptionNew.Item.DynSubscription(_fieldValue as bilibili.dynamic.gateway.MdlDynSubscription)
            3 -> item = MdlDynSubscriptionNew.Item.DynLiveRcmd(_fieldValue as bilibili.dynamic.gateway.MdlDynLiveRcmd)
        }
    }

    return MdlDynSubscriptionNew(style, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMdlDynUGCSeason")
public fun MdlDynUGCSeason?.orDefault(): bilibili.dynamic.gateway.MdlDynUGCSeason = this ?: MdlDynUGCSeason.defaultInstance

private fun MdlDynUGCSeason.protoMergeImpl(plus: pbandk.Message?): MdlDynUGCSeason = (plus as? MdlDynUGCSeason)?.let {
    it.copy(
        dimension = dimension?.plus(plus.dimension) ?: plus.dimension,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MdlDynUGCSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MdlDynUGCSeason {
    var title = ""
    var cover = ""
    var uri = ""
    var coverLeftText1 = ""
    var coverLeftText2 = ""
    var coverLeftText3 = ""
    var id = 0L
    var inlineURL = ""
    var canPlay = false
    var playIcon = ""
    var avid = 0L
    var cid = 0L
    var dimension: bilibili.dynamic.gateway.Dimension? = null
    var duration = 0L
    var jumpUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> coverLeftText1 = _fieldValue as String
            5 -> coverLeftText2 = _fieldValue as String
            6 -> coverLeftText3 = _fieldValue as String
            7 -> id = _fieldValue as Long
            8 -> inlineURL = _fieldValue as String
            9 -> canPlay = _fieldValue as Boolean
            10 -> playIcon = _fieldValue as String
            11 -> avid = _fieldValue as Long
            12 -> cid = _fieldValue as Long
            13 -> dimension = _fieldValue as bilibili.dynamic.gateway.Dimension
            14 -> duration = _fieldValue as Long
            15 -> jumpUrl = _fieldValue as String
        }
    }

    return MdlDynUGCSeason(title, cover, uri, coverLeftText1,
        coverLeftText2, coverLeftText3, id, inlineURL,
        canPlay, playIcon, avid, cid,
        dimension, duration, jumpUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMixUpListItem")
public fun MixUpListItem?.orDefault(): bilibili.dynamic.gateway.MixUpListItem = this ?: MixUpListItem.defaultInstance

private fun MixUpListItem.protoMergeImpl(plus: pbandk.Message?): MixUpListItem = (plus as? MixUpListItem)?.let {
    it.copy(
        liveInfo = liveInfo?.plus(plus.liveInfo) ?: plus.liveInfo,
        official = official?.plus(plus.official) ?: plus.official,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MixUpListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MixUpListItem {
    var uid = 0L
    var specialAttention = 0
    var reddotState = 0
    var liveInfo: bilibili.dynamic.gateway.MixUpListLiveItem? = null
    var name = ""
    var face = ""
    var official: bilibili.dynamic.gateway.OfficialVerify? = null
    var vip: bilibili.dynamic.gateway.VipInfo? = null
    var relation: bilibili.dynamic.gateway.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> specialAttention = _fieldValue as Int
            3 -> reddotState = _fieldValue as Int
            4 -> liveInfo = _fieldValue as bilibili.dynamic.gateway.MixUpListLiveItem
            5 -> name = _fieldValue as String
            6 -> face = _fieldValue as String
            7 -> official = _fieldValue as bilibili.dynamic.gateway.OfficialVerify
            8 -> vip = _fieldValue as bilibili.dynamic.gateway.VipInfo
            9 -> relation = _fieldValue as bilibili.dynamic.gateway.Relation
        }
    }

    return MixUpListItem(uid, specialAttention, reddotState, liveInfo,
        name, face, official, vip,
        relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMixUpListLiveItem")
public fun MixUpListLiveItem?.orDefault(): bilibili.dynamic.gateway.MixUpListLiveItem = this ?: MixUpListLiveItem.defaultInstance

private fun MixUpListLiveItem.protoMergeImpl(plus: pbandk.Message?): MixUpListLiveItem = (plus as? MixUpListLiveItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MixUpListLiveItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MixUpListLiveItem {
    var status = false
    var roomId = 0L
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Boolean
            2 -> roomId = _fieldValue as Long
            3 -> uri = _fieldValue as String
        }
    }

    return MixUpListLiveItem(status, roomId, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModule")
public fun Module?.orDefault(): bilibili.dynamic.gateway.Module = this ?: Module.defaultInstance

private fun Module.protoMergeImpl(plus: pbandk.Message?): Module = (plus as? Module)?.let {
    it.copy(
        moduleItem = when {
            moduleItem is Module.ModuleItem.ModuleAuthor && plus.moduleItem is Module.ModuleItem.ModuleAuthor ->
                Module.ModuleItem.ModuleAuthor(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleDispute && plus.moduleItem is Module.ModuleItem.ModuleDispute ->
                Module.ModuleItem.ModuleDispute(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleDesc && plus.moduleItem is Module.ModuleItem.ModuleDesc ->
                Module.ModuleItem.ModuleDesc(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleDynamic && plus.moduleItem is Module.ModuleItem.ModuleDynamic ->
                Module.ModuleItem.ModuleDynamic(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleLikeUser && plus.moduleItem is Module.ModuleItem.ModuleLikeUser ->
                Module.ModuleItem.ModuleLikeUser(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleExtend && plus.moduleItem is Module.ModuleItem.ModuleExtend ->
                Module.ModuleItem.ModuleExtend(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleAdditional && plus.moduleItem is Module.ModuleItem.ModuleAdditional ->
                Module.ModuleItem.ModuleAdditional(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleStat && plus.moduleItem is Module.ModuleItem.ModuleStat ->
                Module.ModuleItem.ModuleStat(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleFold && plus.moduleItem is Module.ModuleItem.ModuleFold ->
                Module.ModuleItem.ModuleFold(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleComment && plus.moduleItem is Module.ModuleItem.ModuleComment ->
                Module.ModuleItem.ModuleComment(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleInteraction && plus.moduleItem is Module.ModuleItem.ModuleInteraction ->
                Module.ModuleItem.ModuleInteraction(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleAuthorForward && plus.moduleItem is Module.ModuleItem.ModuleAuthorForward ->
                Module.ModuleItem.ModuleAuthorForward(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleAd && plus.moduleItem is Module.ModuleItem.ModuleAd ->
                Module.ModuleItem.ModuleAd(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleBanner && plus.moduleItem is Module.ModuleItem.ModuleBanner ->
                Module.ModuleItem.ModuleBanner(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleItemNull && plus.moduleItem is Module.ModuleItem.ModuleItemNull ->
                Module.ModuleItem.ModuleItemNull(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleShareInfo && plus.moduleItem is Module.ModuleItem.ModuleShareInfo ->
                Module.ModuleItem.ModuleShareInfo(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleRecommend && plus.moduleItem is Module.ModuleItem.ModuleRecommend ->
                Module.ModuleItem.ModuleRecommend(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleTop && plus.moduleItem is Module.ModuleItem.ModuleTop ->
                Module.ModuleItem.ModuleTop(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleButtom && plus.moduleItem is Module.ModuleItem.ModuleButtom ->
                Module.ModuleItem.ModuleButtom(moduleItem.value + plus.moduleItem.value)
            moduleItem is Module.ModuleItem.ModuleStatForward && plus.moduleItem is Module.ModuleItem.ModuleStatForward ->
                Module.ModuleItem.ModuleStatForward(moduleItem.value + plus.moduleItem.value)
            else ->
                plus.moduleItem ?: moduleItem
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Module.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Module {
    var moduleType: bilibili.dynamic.gateway.DynModuleType = bilibili.dynamic.gateway.DynModuleType.fromValue(0)
    var moduleItem: Module.ModuleItem<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> moduleType = _fieldValue as bilibili.dynamic.gateway.DynModuleType
            2 -> moduleItem = Module.ModuleItem.ModuleAuthor(_fieldValue as bilibili.dynamic.gateway.ModuleAuthor)
            3 -> moduleItem = Module.ModuleItem.ModuleDispute(_fieldValue as bilibili.dynamic.gateway.ModuleDispute)
            4 -> moduleItem = Module.ModuleItem.ModuleDesc(_fieldValue as bilibili.dynamic.gateway.ModuleDesc)
            5 -> moduleItem = Module.ModuleItem.ModuleDynamic(_fieldValue as bilibili.dynamic.gateway.ModuleDynamic)
            6 -> moduleItem = Module.ModuleItem.ModuleLikeUser(_fieldValue as bilibili.dynamic.gateway.ModuleLikeUser)
            7 -> moduleItem = Module.ModuleItem.ModuleExtend(_fieldValue as bilibili.dynamic.gateway.ModuleExtend)
            8 -> moduleItem = Module.ModuleItem.ModuleAdditional(_fieldValue as bilibili.dynamic.gateway.ModuleAdditional)
            9 -> moduleItem = Module.ModuleItem.ModuleStat(_fieldValue as bilibili.dynamic.gateway.ModuleStat)
            10 -> moduleItem = Module.ModuleItem.ModuleFold(_fieldValue as bilibili.dynamic.gateway.ModuleFold)
            11 -> moduleItem = Module.ModuleItem.ModuleComment(_fieldValue as bilibili.dynamic.gateway.ModuleComment)
            12 -> moduleItem = Module.ModuleItem.ModuleInteraction(_fieldValue as bilibili.dynamic.gateway.ModuleInteraction)
            13 -> moduleItem = Module.ModuleItem.ModuleAuthorForward(_fieldValue as bilibili.dynamic.gateway.ModuleAuthorForward)
            14 -> moduleItem = Module.ModuleItem.ModuleAd(_fieldValue as bilibili.dynamic.gateway.ModuleAd)
            15 -> moduleItem = Module.ModuleItem.ModuleBanner(_fieldValue as bilibili.dynamic.gateway.ModuleBanner)
            16 -> moduleItem = Module.ModuleItem.ModuleItemNull(_fieldValue as bilibili.dynamic.gateway.ModuleItemNull)
            17 -> moduleItem = Module.ModuleItem.ModuleShareInfo(_fieldValue as bilibili.dynamic.gateway.ModuleShareInfo)
            18 -> moduleItem = Module.ModuleItem.ModuleRecommend(_fieldValue as bilibili.dynamic.gateway.ModuleRecommend)
            19 -> moduleItem = Module.ModuleItem.ModuleTop(_fieldValue as bilibili.dynamic.gateway.ModuleTop)
            20 -> moduleItem = Module.ModuleItem.ModuleButtom(_fieldValue as bilibili.dynamic.gateway.ModuleButtom)
            21 -> moduleItem = Module.ModuleItem.ModuleStatForward(_fieldValue as bilibili.dynamic.gateway.ModuleStat)
        }
    }

    return Module(moduleType, moduleItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAd")
public fun ModuleAd?.orDefault(): bilibili.dynamic.gateway.ModuleAd = this ?: ModuleAd.defaultInstance

private fun ModuleAd.protoMergeImpl(plus: pbandk.Message?): ModuleAd = (plus as? ModuleAd)?.let {
    it.copy(
        sourceContent = sourceContent?.plus(plus.sourceContent) ?: plus.sourceContent,
        moduleAuthor = moduleAuthor?.plus(plus.moduleAuthor) ?: plus.moduleAuthor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAd.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAd {
    var sourceContent: com.google.protobuf.Any? = null
    var moduleAuthor: bilibili.dynamic.gateway.ModuleAuthor? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sourceContent = _fieldValue as com.google.protobuf.Any
            2 -> moduleAuthor = _fieldValue as bilibili.dynamic.gateway.ModuleAuthor
        }
    }

    return ModuleAd(sourceContent, moduleAuthor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAdditional")
public fun ModuleAdditional?.orDefault(): bilibili.dynamic.gateway.ModuleAdditional = this ?: ModuleAdditional.defaultInstance

private fun ModuleAdditional.protoMergeImpl(plus: pbandk.Message?): ModuleAdditional = (plus as? ModuleAdditional)?.let {
    it.copy(
        item = when {
            item is ModuleAdditional.Item.Pgc && plus.item is ModuleAdditional.Item.Pgc ->
                ModuleAdditional.Item.Pgc(item.value + plus.item.value)
            item is ModuleAdditional.Item.Goods && plus.item is ModuleAdditional.Item.Goods ->
                ModuleAdditional.Item.Goods(item.value + plus.item.value)
            item is ModuleAdditional.Item.Vote && plus.item is ModuleAdditional.Item.Vote ->
                ModuleAdditional.Item.Vote(item.value + plus.item.value)
            item is ModuleAdditional.Item.Common && plus.item is ModuleAdditional.Item.Common ->
                ModuleAdditional.Item.Common(item.value + plus.item.value)
            item is ModuleAdditional.Item.Esport && plus.item is ModuleAdditional.Item.Esport ->
                ModuleAdditional.Item.Esport(item.value + plus.item.value)
            item is ModuleAdditional.Item.Vote2 && plus.item is ModuleAdditional.Item.Vote2 ->
                ModuleAdditional.Item.Vote2(item.value + plus.item.value)
            item is ModuleAdditional.Item.Ugc && plus.item is ModuleAdditional.Item.Ugc ->
                ModuleAdditional.Item.Ugc(item.value + plus.item.value)
            item is ModuleAdditional.Item.Up && plus.item is ModuleAdditional.Item.Up ->
                ModuleAdditional.Item.Up(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAdditional.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAdditional {
    var type: bilibili.dynamic.gateway.AdditionalType = bilibili.dynamic.gateway.AdditionalType.fromValue(0)
    var rid = 0L
    var item: ModuleAdditional.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.AdditionalType
            2 -> item = ModuleAdditional.Item.Pgc(_fieldValue as bilibili.dynamic.gateway.AdditionalPGC)
            3 -> item = ModuleAdditional.Item.Goods(_fieldValue as bilibili.dynamic.gateway.AdditionGoods)
            4 -> item = ModuleAdditional.Item.Vote(_fieldValue as bilibili.dynamic.gateway.AdditionVote)
            5 -> item = ModuleAdditional.Item.Common(_fieldValue as bilibili.dynamic.gateway.AdditionCommon)
            6 -> item = ModuleAdditional.Item.Esport(_fieldValue as bilibili.dynamic.gateway.AdditionEsport)
            7 -> rid = _fieldValue as Long
            8 -> item = ModuleAdditional.Item.Vote2(_fieldValue as bilibili.dynamic.gateway.AdditionVote2)
            9 -> item = ModuleAdditional.Item.Ugc(_fieldValue as bilibili.dynamic.gateway.AdditionUgc)
            10 -> item = ModuleAdditional.Item.Up(_fieldValue as bilibili.dynamic.gateway.AdditionUP)
        }
    }

    return ModuleAdditional(type, rid, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAuthor")
public fun ModuleAuthor?.orDefault(): bilibili.dynamic.gateway.ModuleAuthor = this ?: ModuleAuthor.defaultInstance

private fun ModuleAuthor.protoMergeImpl(plus: pbandk.Message?): ModuleAuthor = (plus as? ModuleAuthor)?.let {
    it.copy(
        author = author?.plus(plus.author) ?: plus.author,
        decorateCard = decorateCard?.plus(plus.decorateCard) ?: plus.decorateCard,
        tpList = tpList + plus.tpList,
        badgeButton = badgeButton?.plus(plus.badgeButton) ?: plus.badgeButton,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        weight = weight?.plus(plus.weight) ?: plus.weight,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAuthor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAuthor {
    var mid = 0L
    var ptimeLabelText = ""
    var author: bilibili.dynamic.gateway.UserInfo? = null
    var decorateCard: bilibili.dynamic.gateway.DecorateCard? = null
    var uri = ""
    var tpList: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ThreePointItem>? = null
    var badgeType: bilibili.dynamic.gateway.ModuleAuthorBadgeType = bilibili.dynamic.gateway.ModuleAuthorBadgeType.fromValue(0)
    var badgeButton: bilibili.dynamic.gateway.ModuleAuthorBadgeButton? = null
    var attend = 0
    var relation: bilibili.dynamic.gateway.Relation? = null
    var weight: bilibili.dynamic.gateway.Weight? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> ptimeLabelText = _fieldValue as String
            3 -> author = _fieldValue as bilibili.dynamic.gateway.UserInfo
            4 -> decorateCard = _fieldValue as bilibili.dynamic.gateway.DecorateCard
            5 -> uri = _fieldValue as String
            6 -> tpList = (tpList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ThreePointItem> }
            7 -> badgeType = _fieldValue as bilibili.dynamic.gateway.ModuleAuthorBadgeType
            8 -> badgeButton = _fieldValue as bilibili.dynamic.gateway.ModuleAuthorBadgeButton
            9 -> attend = _fieldValue as Int
            10 -> relation = _fieldValue as bilibili.dynamic.gateway.Relation
            11 -> weight = _fieldValue as bilibili.dynamic.gateway.Weight
        }
    }

    return ModuleAuthor(mid, ptimeLabelText, author, decorateCard,
        uri, pbandk.ListWithSize.Builder.fixed(tpList), badgeType, badgeButton,
        attend, relation, weight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAuthorBadgeButton")
public fun ModuleAuthorBadgeButton?.orDefault(): bilibili.dynamic.gateway.ModuleAuthorBadgeButton = this ?: ModuleAuthorBadgeButton.defaultInstance

private fun ModuleAuthorBadgeButton.protoMergeImpl(plus: pbandk.Message?): ModuleAuthorBadgeButton = (plus as? ModuleAuthorBadgeButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAuthorBadgeButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAuthorBadgeButton {
    var icon = ""
    var title = ""
    var state = 0
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> state = _fieldValue as Int
            4 -> id = _fieldValue as Long
        }
    }

    return ModuleAuthorBadgeButton(icon, title, state, id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAuthorForward")
public fun ModuleAuthorForward?.orDefault(): bilibili.dynamic.gateway.ModuleAuthorForward = this ?: ModuleAuthorForward.defaultInstance

private fun ModuleAuthorForward.protoMergeImpl(plus: pbandk.Message?): ModuleAuthorForward = (plus as? ModuleAuthorForward)?.let {
    it.copy(
        title = title + plus.title,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        tpList = tpList + plus.tpList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAuthorForward.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAuthorForward {
    var title: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ModuleAuthorForwardTitle>? = null
    var url = ""
    var uid = 0L
    var ptimeLabelText = ""
    var showFollow = false
    var faceUrl = ""
    var relation: bilibili.dynamic.gateway.Relation? = null
    var tpList: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ThreePointItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = (title ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ModuleAuthorForwardTitle> }
            2 -> url = _fieldValue as String
            3 -> uid = _fieldValue as Long
            4 -> ptimeLabelText = _fieldValue as String
            5 -> showFollow = _fieldValue as Boolean
            6 -> faceUrl = _fieldValue as String
            7 -> relation = _fieldValue as bilibili.dynamic.gateway.Relation
            8 -> tpList = (tpList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ThreePointItem> }
        }
    }

    return ModuleAuthorForward(pbandk.ListWithSize.Builder.fixed(title), url, uid, ptimeLabelText,
        showFollow, faceUrl, relation, pbandk.ListWithSize.Builder.fixed(tpList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleAuthorForwardTitle")
public fun ModuleAuthorForwardTitle?.orDefault(): bilibili.dynamic.gateway.ModuleAuthorForwardTitle = this ?: ModuleAuthorForwardTitle.defaultInstance

private fun ModuleAuthorForwardTitle.protoMergeImpl(plus: pbandk.Message?): ModuleAuthorForwardTitle = (plus as? ModuleAuthorForwardTitle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleAuthorForwardTitle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleAuthorForwardTitle {
    var text = ""
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> url = _fieldValue as String
        }
    }

    return ModuleAuthorForwardTitle(text, url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleBanner")
public fun ModuleBanner?.orDefault(): bilibili.dynamic.gateway.ModuleBanner = this ?: ModuleBanner.defaultInstance

private fun ModuleBanner.protoMergeImpl(plus: pbandk.Message?): ModuleBanner = (plus as? ModuleBanner)?.let {
    it.copy(
        item = when {
            item is ModuleBanner.Item.User && plus.item is ModuleBanner.Item.User ->
                ModuleBanner.Item.User(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleBanner.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleBanner {
    var title = ""
    var type: bilibili.dynamic.gateway.ModuleBannerType = bilibili.dynamic.gateway.ModuleBannerType.fromValue(0)
    var dislikeText = ""
    var dislikeIcon = ""
    var item: ModuleBanner.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> type = _fieldValue as bilibili.dynamic.gateway.ModuleBannerType
            3 -> item = ModuleBanner.Item.User(_fieldValue as bilibili.dynamic.gateway.ModuleBannerUser)
            4 -> dislikeText = _fieldValue as String
            5 -> dislikeIcon = _fieldValue as String
        }
    }

    return ModuleBanner(title, type, dislikeText, dislikeIcon,
        item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleBannerUser")
public fun ModuleBannerUser?.orDefault(): bilibili.dynamic.gateway.ModuleBannerUser = this ?: ModuleBannerUser.defaultInstance

private fun ModuleBannerUser.protoMergeImpl(plus: pbandk.Message?): ModuleBannerUser = (plus as? ModuleBannerUser)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleBannerUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleBannerUser {
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ModuleBannerUserItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ModuleBannerUserItem> }
        }
    }

    return ModuleBannerUser(pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleBannerUserItem")
public fun ModuleBannerUserItem?.orDefault(): bilibili.dynamic.gateway.ModuleBannerUserItem = this ?: ModuleBannerUserItem.defaultInstance

private fun ModuleBannerUserItem.protoMergeImpl(plus: pbandk.Message?): ModuleBannerUserItem = (plus as? ModuleBannerUserItem)?.let {
    it.copy(
        official = official?.plus(plus.official) ?: plus.official,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleBannerUserItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleBannerUserItem {
    var face = ""
    var name = ""
    var uid = 0L
    var liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0)
    var official: bilibili.dynamic.gateway.OfficialVerify? = null
    var vip: bilibili.dynamic.gateway.VipInfo? = null
    var label = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> face = _fieldValue as String
            2 -> name = _fieldValue as String
            3 -> uid = _fieldValue as Long
            4 -> liveState = _fieldValue as bilibili.dynamic.gateway.LiveState
            5 -> official = _fieldValue as bilibili.dynamic.gateway.OfficialVerify
            6 -> vip = _fieldValue as bilibili.dynamic.gateway.VipInfo
            7 -> label = _fieldValue as String
            8 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
            9 -> uri = _fieldValue as String
        }
    }

    return ModuleBannerUserItem(face, name, uid, liveState,
        official, vip, label, button,
        uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleButtom")
public fun ModuleButtom?.orDefault(): bilibili.dynamic.gateway.ModuleButtom = this ?: ModuleButtom.defaultInstance

private fun ModuleButtom.protoMergeImpl(plus: pbandk.Message?): ModuleButtom = (plus as? ModuleButtom)?.let {
    it.copy(
        moduleStat = moduleStat?.plus(plus.moduleStat) ?: plus.moduleStat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleButtom.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleButtom {
    var moduleStat: bilibili.dynamic.gateway.ModuleStat? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> moduleStat = _fieldValue as bilibili.dynamic.gateway.ModuleStat
        }
    }

    return ModuleButtom(moduleStat, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleComment")
public fun ModuleComment?.orDefault(): bilibili.dynamic.gateway.ModuleComment = this ?: ModuleComment.defaultInstance

private fun ModuleComment.protoMergeImpl(plus: pbandk.Message?): ModuleComment = (plus as? ModuleComment)?.let {
    it.copy(
        cmtShowItem = cmtShowItem + plus.cmtShowItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleComment.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleComment {
    var cmtShowItem: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.CmtShowItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cmtShowItem = (cmtShowItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.CmtShowItem> }
        }
    }

    return ModuleComment(pbandk.ListWithSize.Builder.fixed(cmtShowItem), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleDesc")
public fun ModuleDesc?.orDefault(): bilibili.dynamic.gateway.ModuleDesc = this ?: ModuleDesc.defaultInstance

private fun ModuleDesc.protoMergeImpl(plus: pbandk.Message?): ModuleDesc = (plus as? ModuleDesc)?.let {
    it.copy(
        desc = desc + plus.desc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleDesc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleDesc {
    var desc: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.Description>? = null
    var jumpUri = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> desc = (desc ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.Description> }
            2 -> jumpUri = _fieldValue as String
            3 -> text = _fieldValue as String
        }
    }

    return ModuleDesc(pbandk.ListWithSize.Builder.fixed(desc), jumpUri, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleDescGoods")
public fun ModuleDescGoods?.orDefault(): bilibili.dynamic.gateway.ModuleDescGoods = this ?: ModuleDescGoods.defaultInstance

private fun ModuleDescGoods.protoMergeImpl(plus: pbandk.Message?): ModuleDescGoods = (plus as? ModuleDescGoods)?.let {
    it.copy(
        openWhiteList = openWhiteList + plus.openWhiteList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleDescGoods.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleDescGoods {
    var sourceType = 0
    var jumpUrl = ""
    var schemaUrl = ""
    var itemId = 0L
    var openWhiteList: pbandk.ListWithSize.Builder<String>? = null
    var userWebV2 = false
    var adMark = ""
    var schemaPackageName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sourceType = _fieldValue as Int
            2 -> jumpUrl = _fieldValue as String
            3 -> schemaUrl = _fieldValue as String
            4 -> itemId = _fieldValue as Long
            5 -> openWhiteList = (openWhiteList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            6 -> userWebV2 = _fieldValue as Boolean
            7 -> adMark = _fieldValue as String
            8 -> schemaPackageName = _fieldValue as String
        }
    }

    return ModuleDescGoods(sourceType, jumpUrl, schemaUrl, itemId,
        pbandk.ListWithSize.Builder.fixed(openWhiteList), userWebV2, adMark, schemaPackageName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleDispute")
public fun ModuleDispute?.orDefault(): bilibili.dynamic.gateway.ModuleDispute = this ?: ModuleDispute.defaultInstance

private fun ModuleDispute.protoMergeImpl(plus: pbandk.Message?): ModuleDispute = (plus as? ModuleDispute)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleDispute.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleDispute {
    var title = ""
    var desc = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
            3 -> uri = _fieldValue as String
        }
    }

    return ModuleDispute(title, desc, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleDynamic")
public fun ModuleDynamic?.orDefault(): bilibili.dynamic.gateway.ModuleDynamic = this ?: ModuleDynamic.defaultInstance

private fun ModuleDynamic.protoMergeImpl(plus: pbandk.Message?): ModuleDynamic = (plus as? ModuleDynamic)?.let {
    it.copy(
        moduleItem = when {
            moduleItem is ModuleDynamic.ModuleItem.DynArchive && plus.moduleItem is ModuleDynamic.ModuleItem.DynArchive ->
                ModuleDynamic.ModuleItem.DynArchive(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynPgc && plus.moduleItem is ModuleDynamic.ModuleItem.DynPgc ->
                ModuleDynamic.ModuleItem.DynPgc(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynCourSeason && plus.moduleItem is ModuleDynamic.ModuleItem.DynCourSeason ->
                ModuleDynamic.ModuleItem.DynCourSeason(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynCourBatch && plus.moduleItem is ModuleDynamic.ModuleItem.DynCourBatch ->
                ModuleDynamic.ModuleItem.DynCourBatch(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynForward && plus.moduleItem is ModuleDynamic.ModuleItem.DynForward ->
                ModuleDynamic.ModuleItem.DynForward(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynDraw && plus.moduleItem is ModuleDynamic.ModuleItem.DynDraw ->
                ModuleDynamic.ModuleItem.DynDraw(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynArticle && plus.moduleItem is ModuleDynamic.ModuleItem.DynArticle ->
                ModuleDynamic.ModuleItem.DynArticle(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynMusic && plus.moduleItem is ModuleDynamic.ModuleItem.DynMusic ->
                ModuleDynamic.ModuleItem.DynMusic(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynCommon && plus.moduleItem is ModuleDynamic.ModuleItem.DynCommon ->
                ModuleDynamic.ModuleItem.DynCommon(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynCommonLive && plus.moduleItem is ModuleDynamic.ModuleItem.DynCommonLive ->
                ModuleDynamic.ModuleItem.DynCommonLive(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynMedialist && plus.moduleItem is ModuleDynamic.ModuleItem.DynMedialist ->
                ModuleDynamic.ModuleItem.DynMedialist(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynApplet && plus.moduleItem is ModuleDynamic.ModuleItem.DynApplet ->
                ModuleDynamic.ModuleItem.DynApplet(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynSubscription && plus.moduleItem is ModuleDynamic.ModuleItem.DynSubscription ->
                ModuleDynamic.ModuleItem.DynSubscription(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynLiveRcmd && plus.moduleItem is ModuleDynamic.ModuleItem.DynLiveRcmd ->
                ModuleDynamic.ModuleItem.DynLiveRcmd(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynUgcSeason && plus.moduleItem is ModuleDynamic.ModuleItem.DynUgcSeason ->
                ModuleDynamic.ModuleItem.DynUgcSeason(moduleItem.value + plus.moduleItem.value)
            moduleItem is ModuleDynamic.ModuleItem.DynSubscriptionNew && plus.moduleItem is ModuleDynamic.ModuleItem.DynSubscriptionNew ->
                ModuleDynamic.ModuleItem.DynSubscriptionNew(moduleItem.value + plus.moduleItem.value)
            else ->
                plus.moduleItem ?: moduleItem
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleDynamic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleDynamic {
    var type: bilibili.dynamic.gateway.ModuleDynamicType = bilibili.dynamic.gateway.ModuleDynamicType.fromValue(0)
    var moduleItem: ModuleDynamic.ModuleItem<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.ModuleDynamicType
            2 -> moduleItem = ModuleDynamic.ModuleItem.DynArchive(_fieldValue as bilibili.dynamic.gateway.MdlDynArchive)
            3 -> moduleItem = ModuleDynamic.ModuleItem.DynPgc(_fieldValue as bilibili.dynamic.gateway.MdlDynPGC)
            4 -> moduleItem = ModuleDynamic.ModuleItem.DynCourSeason(_fieldValue as bilibili.dynamic.gateway.MdlDynCourSeason)
            5 -> moduleItem = ModuleDynamic.ModuleItem.DynCourBatch(_fieldValue as bilibili.dynamic.gateway.MdlDynCourBatch)
            6 -> moduleItem = ModuleDynamic.ModuleItem.DynForward(_fieldValue as bilibili.dynamic.gateway.MdlDynForward)
            7 -> moduleItem = ModuleDynamic.ModuleItem.DynDraw(_fieldValue as bilibili.dynamic.gateway.MdlDynDraw)
            8 -> moduleItem = ModuleDynamic.ModuleItem.DynArticle(_fieldValue as bilibili.dynamic.gateway.MdlDynArticle)
            9 -> moduleItem = ModuleDynamic.ModuleItem.DynMusic(_fieldValue as bilibili.dynamic.gateway.MdlDynMusic)
            10 -> moduleItem = ModuleDynamic.ModuleItem.DynCommon(_fieldValue as bilibili.dynamic.gateway.MdlDynCommon)
            11 -> moduleItem = ModuleDynamic.ModuleItem.DynCommonLive(_fieldValue as bilibili.dynamic.gateway.MdlDynLive)
            12 -> moduleItem = ModuleDynamic.ModuleItem.DynMedialist(_fieldValue as bilibili.dynamic.gateway.MdlDynMedialist)
            13 -> moduleItem = ModuleDynamic.ModuleItem.DynApplet(_fieldValue as bilibili.dynamic.gateway.MdlDynApplet)
            14 -> moduleItem = ModuleDynamic.ModuleItem.DynSubscription(_fieldValue as bilibili.dynamic.gateway.MdlDynSubscription)
            15 -> moduleItem = ModuleDynamic.ModuleItem.DynLiveRcmd(_fieldValue as bilibili.dynamic.gateway.MdlDynLiveRcmd)
            16 -> moduleItem = ModuleDynamic.ModuleItem.DynUgcSeason(_fieldValue as bilibili.dynamic.gateway.MdlDynUGCSeason)
            17 -> moduleItem = ModuleDynamic.ModuleItem.DynSubscriptionNew(_fieldValue as bilibili.dynamic.gateway.MdlDynSubscriptionNew)
        }
    }

    return ModuleDynamic(type, moduleItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleExtend")
public fun ModuleExtend?.orDefault(): bilibili.dynamic.gateway.ModuleExtend = this ?: ModuleExtend.defaultInstance

private fun ModuleExtend.protoMergeImpl(plus: pbandk.Message?): ModuleExtend = (plus as? ModuleExtend)?.let {
    it.copy(
        extend = extend + plus.extend,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleExtend.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleExtend {
    var extend: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ModuleExtendItem>? = null
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> extend = (extend ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ModuleExtendItem> }
            2 -> uri = _fieldValue as String
        }
    }

    return ModuleExtend(pbandk.ListWithSize.Builder.fixed(extend), uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleExtendItem")
public fun ModuleExtendItem?.orDefault(): bilibili.dynamic.gateway.ModuleExtendItem = this ?: ModuleExtendItem.defaultInstance

private fun ModuleExtendItem.protoMergeImpl(plus: pbandk.Message?): ModuleExtendItem = (plus as? ModuleExtendItem)?.let {
    it.copy(
        extend = when {
            extend is ModuleExtendItem.Extend.ExtInfoTopic && plus.extend is ModuleExtendItem.Extend.ExtInfoTopic ->
                ModuleExtendItem.Extend.ExtInfoTopic(extend.value + plus.extend.value)
            extend is ModuleExtendItem.Extend.ExtInfoLbs && plus.extend is ModuleExtendItem.Extend.ExtInfoLbs ->
                ModuleExtendItem.Extend.ExtInfoLbs(extend.value + plus.extend.value)
            extend is ModuleExtendItem.Extend.ExtInfoHot && plus.extend is ModuleExtendItem.Extend.ExtInfoHot ->
                ModuleExtendItem.Extend.ExtInfoHot(extend.value + plus.extend.value)
            extend is ModuleExtendItem.Extend.ExtInfoGame && plus.extend is ModuleExtendItem.Extend.ExtInfoGame ->
                ModuleExtendItem.Extend.ExtInfoGame(extend.value + plus.extend.value)
            extend is ModuleExtendItem.Extend.ExtInfoCommon && plus.extend is ModuleExtendItem.Extend.ExtInfoCommon ->
                ModuleExtendItem.Extend.ExtInfoCommon(extend.value + plus.extend.value)
            extend is ModuleExtendItem.Extend.ExtInfoOgv && plus.extend is ModuleExtendItem.Extend.ExtInfoOgv ->
                ModuleExtendItem.Extend.ExtInfoOgv(extend.value + plus.extend.value)
            else ->
                plus.extend ?: extend
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleExtendItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleExtendItem {
    var type: bilibili.dynamic.gateway.DynExtendType = bilibili.dynamic.gateway.DynExtendType.fromValue(0)
    var extend: ModuleExtendItem.Extend<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.DynExtendType
            2 -> extend = ModuleExtendItem.Extend.ExtInfoTopic(_fieldValue as bilibili.dynamic.gateway.ExtInfoTopic)
            3 -> extend = ModuleExtendItem.Extend.ExtInfoLbs(_fieldValue as bilibili.dynamic.gateway.ExtInfoLBS)
            4 -> extend = ModuleExtendItem.Extend.ExtInfoHot(_fieldValue as bilibili.dynamic.gateway.ExtInfoHot)
            5 -> extend = ModuleExtendItem.Extend.ExtInfoGame(_fieldValue as bilibili.dynamic.gateway.ExtInfoGame)
            6 -> extend = ModuleExtendItem.Extend.ExtInfoCommon(_fieldValue as bilibili.dynamic.gateway.ExtInfoCommon)
            7 -> extend = ModuleExtendItem.Extend.ExtInfoOgv(_fieldValue as bilibili.dynamic.gateway.ExtInfoOGV)
        }
    }

    return ModuleExtendItem(type, extend, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleFold")
public fun ModuleFold?.orDefault(): bilibili.dynamic.gateway.ModuleFold = this ?: ModuleFold.defaultInstance

private fun ModuleFold.protoMergeImpl(plus: pbandk.Message?): ModuleFold = (plus as? ModuleFold)?.let {
    it.copy(
        foldUsers = foldUsers + plus.foldUsers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleFold.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleFold {
    var foldType: bilibili.dynamic.gateway.FoldType = bilibili.dynamic.gateway.FoldType.fromValue(0)
    var text = ""
    var foldIds = ""
    var foldUsers: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.UserInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> foldType = _fieldValue as bilibili.dynamic.gateway.FoldType
            2 -> text = _fieldValue as String
            3 -> foldIds = _fieldValue as String
            4 -> foldUsers = (foldUsers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.UserInfo> }
        }
    }

    return ModuleFold(foldType, text, foldIds, pbandk.ListWithSize.Builder.fixed(foldUsers), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleInteraction")
public fun ModuleInteraction?.orDefault(): bilibili.dynamic.gateway.ModuleInteraction = this ?: ModuleInteraction.defaultInstance

private fun ModuleInteraction.protoMergeImpl(plus: pbandk.Message?): ModuleInteraction = (plus as? ModuleInteraction)?.let {
    it.copy(
        interactionItem = interactionItem + plus.interactionItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleInteraction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleInteraction {
    var interactionItem: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.InteractionItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> interactionItem = (interactionItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.InteractionItem> }
        }
    }

    return ModuleInteraction(pbandk.ListWithSize.Builder.fixed(interactionItem), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleItemNull")
public fun ModuleItemNull?.orDefault(): bilibili.dynamic.gateway.ModuleItemNull = this ?: ModuleItemNull.defaultInstance

private fun ModuleItemNull.protoMergeImpl(plus: pbandk.Message?): ModuleItemNull = (plus as? ModuleItemNull)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleItemNull.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleItemNull {
    var icon = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> text = _fieldValue as String
        }
    }

    return ModuleItemNull(icon, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleLikeUser")
public fun ModuleLikeUser?.orDefault(): bilibili.dynamic.gateway.ModuleLikeUser = this ?: ModuleLikeUser.defaultInstance

private fun ModuleLikeUser.protoMergeImpl(plus: pbandk.Message?): ModuleLikeUser = (plus as? ModuleLikeUser)?.let {
    it.copy(
        likeUsers = likeUsers + plus.likeUsers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleLikeUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleLikeUser {
    var likeUsers: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.LikeUser>? = null
    var displayText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> likeUsers = (likeUsers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.LikeUser> }
            2 -> displayText = _fieldValue as String
        }
    }

    return ModuleLikeUser(pbandk.ListWithSize.Builder.fixed(likeUsers), displayText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleRecommend")
public fun ModuleRecommend?.orDefault(): bilibili.dynamic.gateway.ModuleRecommend = this ?: ModuleRecommend.defaultInstance

private fun ModuleRecommend.protoMergeImpl(plus: pbandk.Message?): ModuleRecommend = (plus as? ModuleRecommend)?.let {
    it.copy(
        ad = ad + plus.ad,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleRecommend.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleRecommend {
    var moduleTitle = ""
    var image = ""
    var tag = ""
    var title = ""
    var jumpUrl = ""
    var ad: pbandk.ListWithSize.Builder<com.google.protobuf.Any>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> moduleTitle = _fieldValue as String
            2 -> image = _fieldValue as String
            3 -> tag = _fieldValue as String
            4 -> title = _fieldValue as String
            5 -> jumpUrl = _fieldValue as String
            6 -> ad = (ad ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<com.google.protobuf.Any> }
        }
    }

    return ModuleRecommend(moduleTitle, image, tag, title,
        jumpUrl, pbandk.ListWithSize.Builder.fixed(ad), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleShareInfo")
public fun ModuleShareInfo?.orDefault(): bilibili.dynamic.gateway.ModuleShareInfo = this ?: ModuleShareInfo.defaultInstance

private fun ModuleShareInfo.protoMergeImpl(plus: pbandk.Message?): ModuleShareInfo = (plus as? ModuleShareInfo)?.let {
    it.copy(
        shareChannels = shareChannels + plus.shareChannels,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleShareInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleShareInfo {
    var title = ""
    var shareChannels: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ShareChannel>? = null
    var shareOrigin = ""
    var oid = ""
    var sid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> shareChannels = (shareChannels ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ShareChannel> }
            3 -> shareOrigin = _fieldValue as String
            4 -> oid = _fieldValue as String
            5 -> sid = _fieldValue as String
        }
    }

    return ModuleShareInfo(title, pbandk.ListWithSize.Builder.fixed(shareChannels), shareOrigin, oid,
        sid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleStat")
public fun ModuleStat?.orDefault(): bilibili.dynamic.gateway.ModuleStat = this ?: ModuleStat.defaultInstance

private fun ModuleStat.protoMergeImpl(plus: pbandk.Message?): ModuleStat = (plus as? ModuleStat)?.let {
    it.copy(
        likeInfo = likeInfo?.plus(plus.likeInfo) ?: plus.likeInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleStat {
    var repost = 0L
    var like = 0L
    var reply = 0L
    var likeInfo: bilibili.dynamic.gateway.LikeInfo? = null
    var noComment = false
    var noForward = false
    var replyUrl = ""
    var noCommentText = ""
    var noForwardText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> repost = _fieldValue as Long
            2 -> like = _fieldValue as Long
            3 -> reply = _fieldValue as Long
            4 -> likeInfo = _fieldValue as bilibili.dynamic.gateway.LikeInfo
            5 -> noComment = _fieldValue as Boolean
            6 -> noForward = _fieldValue as Boolean
            7 -> replyUrl = _fieldValue as String
            8 -> noCommentText = _fieldValue as String
            9 -> noForwardText = _fieldValue as String
        }
    }

    return ModuleStat(repost, like, reply, likeInfo,
        noComment, noForward, replyUrl, noCommentText,
        noForwardText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForModuleTop")
public fun ModuleTop?.orDefault(): bilibili.dynamic.gateway.ModuleTop = this ?: ModuleTop.defaultInstance

private fun ModuleTop.protoMergeImpl(plus: pbandk.Message?): ModuleTop = (plus as? ModuleTop)?.let {
    it.copy(
        tpList = tpList + plus.tpList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ModuleTop.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ModuleTop {
    var tpList: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ThreePointItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tpList = (tpList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ThreePointItem> }
        }
    }

    return ModuleTop(pbandk.ListWithSize.Builder.fixed(tpList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNameplate")
public fun Nameplate?.orDefault(): bilibili.dynamic.gateway.Nameplate = this ?: Nameplate.defaultInstance

private fun Nameplate.protoMergeImpl(plus: pbandk.Message?): Nameplate = (plus as? Nameplate)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Nameplate.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Nameplate {
    var nid = 0L
    var name = ""
    var image = ""
    var imageSmall = ""
    var level = ""
    var condition = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> image = _fieldValue as String
            4 -> imageSmall = _fieldValue as String
            5 -> level = _fieldValue as String
            6 -> condition = _fieldValue as String
        }
    }

    return Nameplate(nid, name, image, imageSmall,
        level, condition, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNewEP")
public fun NewEP?.orDefault(): bilibili.dynamic.gateway.NewEP = this ?: NewEP.defaultInstance

private fun NewEP.protoMergeImpl(plus: pbandk.Message?): NewEP = (plus as? NewEP)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NewEP.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NewEP {
    var id = 0
    var indexShow = ""
    var cover = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> indexShow = _fieldValue as String
            3 -> cover = _fieldValue as String
        }
    }

    return NewEP(id, indexShow, cover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.dynamic.gateway.NoReply = this ?: NoReply.defaultInstance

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
@pbandk.JsName("orDefaultForNoReq")
public fun NoReq?.orDefault(): bilibili.dynamic.gateway.NoReq = this ?: NoReq.defaultInstance

private fun NoReq.protoMergeImpl(plus: pbandk.Message?): NoReq = (plus as? NoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NoReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return NoReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialVerify")
public fun OfficialVerify?.orDefault(): bilibili.dynamic.gateway.OfficialVerify = this ?: OfficialVerify.defaultInstance

private fun OfficialVerify.protoMergeImpl(plus: pbandk.Message?): OfficialVerify = (plus as? OfficialVerify)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OfficialVerify.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OfficialVerify {
    var type = 0
    var desc = ""
    var isAtten = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> desc = _fieldValue as String
            3 -> isAtten = _fieldValue as Int
        }
    }

    return OfficialVerify(type, desc, isAtten, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPGCSeason")
public fun PGCSeason?.orDefault(): bilibili.dynamic.gateway.PGCSeason = this ?: PGCSeason.defaultInstance

private fun PGCSeason.protoMergeImpl(plus: pbandk.Message?): PGCSeason = (plus as? PGCSeason)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PGCSeason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PGCSeason {
    var isFinish = 0
    var title = ""
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isFinish = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> type = _fieldValue as Int
        }
    }

    return PGCSeason(isFinish, title, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerArgs")
public fun PlayerArgs?.orDefault(): bilibili.dynamic.gateway.PlayerArgs = this ?: PlayerArgs.defaultInstance

private fun PlayerArgs.protoMergeImpl(plus: pbandk.Message?): PlayerArgs = (plus as? PlayerArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerArgs {
    var qn = 0L
    var fnver = 0L
    var fnval = 0L
    var forceHost = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qn = _fieldValue as Long
            2 -> fnver = _fieldValue as Long
            3 -> fnval = _fieldValue as Long
            4 -> forceHost = _fieldValue as Long
        }
    }

    return PlayerArgs(qn, fnver, fnval, forceHost, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayurlParam")
public fun PlayurlParam?.orDefault(): bilibili.dynamic.gateway.PlayurlParam = this ?: PlayurlParam.defaultInstance

private fun PlayurlParam.protoMergeImpl(plus: pbandk.Message?): PlayurlParam = (plus as? PlayurlParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayurlParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayurlParam {
    var qn = 0
    var fnver = 0
    var fnval = 0
    var forceHost = 0
    var fourk = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qn = _fieldValue as Int
            2 -> fnver = _fieldValue as Int
            3 -> fnval = _fieldValue as Int
            4 -> forceHost = _fieldValue as Int
            5 -> fourk = _fieldValue as Int
        }
    }

    return PlayurlParam(qn, fnver, fnval, forceHost,
        fourk, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRcmdUPsParam")
public fun RcmdUPsParam?.orDefault(): bilibili.dynamic.gateway.RcmdUPsParam = this ?: RcmdUPsParam.defaultInstance

private fun RcmdUPsParam.protoMergeImpl(plus: pbandk.Message?): RcmdUPsParam = (plus as? RcmdUPsParam)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RcmdUPsParam.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RcmdUPsParam {
    var dislikeTs = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dislikeTs = _fieldValue as Long
        }
    }

    return RcmdUPsParam(dislikeTs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.dynamic.gateway.Relation = this ?: Relation.defaultInstance

private fun Relation.protoMergeImpl(plus: pbandk.Message?): Relation = (plus as? Relation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relation {
    var status: bilibili.dynamic.gateway.RelationStatus = bilibili.dynamic.gateway.RelationStatus.fromValue(0)
    var isFollow = 0
    var isFollowed = 0
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as bilibili.dynamic.gateway.RelationStatus
            2 -> isFollow = _fieldValue as Int
            3 -> isFollowed = _fieldValue as Int
            4 -> title = _fieldValue as String
        }
    }

    return Relation(status, isFollow, isFollowed, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareChannel")
public fun ShareChannel?.orDefault(): bilibili.dynamic.gateway.ShareChannel = this ?: ShareChannel.defaultInstance

private fun ShareChannel.protoMergeImpl(plus: pbandk.Message?): ShareChannel = (plus as? ShareChannel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareChannel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareChannel {
    var name = ""
    var image = ""
    var channel = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> image = _fieldValue as String
            3 -> channel = _fieldValue as String
        }
    }

    return ShareChannel(name, image, channel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSortType")
public fun SortType?.orDefault(): bilibili.dynamic.gateway.SortType = this ?: SortType.defaultInstance

private fun SortType.protoMergeImpl(plus: pbandk.Message?): SortType = (plus as? SortType)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SortType.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SortType {
    var sortType = 0
    var sortTypeName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sortType = _fieldValue as Int
            2 -> sortTypeName = _fieldValue as String
        }
    }

    return SortType(sortType, sortTypeName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointAttention")
public fun ThreePointAttention?.orDefault(): bilibili.dynamic.gateway.ThreePointAttention = this ?: ThreePointAttention.defaultInstance

private fun ThreePointAttention.protoMergeImpl(plus: pbandk.Message?): ThreePointAttention = (plus as? ThreePointAttention)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointAttention.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointAttention {
    var attentionIcon = ""
    var attentionText = ""
    var notAttentionIcon = ""
    var notAttentionText = ""
    var status: bilibili.dynamic.gateway.ThreePointAttentionStatus = bilibili.dynamic.gateway.ThreePointAttentionStatus.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> attentionIcon = _fieldValue as String
            2 -> attentionText = _fieldValue as String
            3 -> notAttentionIcon = _fieldValue as String
            4 -> notAttentionText = _fieldValue as String
            5 -> status = _fieldValue as bilibili.dynamic.gateway.ThreePointAttentionStatus
        }
    }

    return ThreePointAttention(attentionIcon, attentionText, notAttentionIcon, notAttentionText,
        status, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointAutoPlay")
public fun ThreePointAutoPlay?.orDefault(): bilibili.dynamic.gateway.ThreePointAutoPlay = this ?: ThreePointAutoPlay.defaultInstance

private fun ThreePointAutoPlay.protoMergeImpl(plus: pbandk.Message?): ThreePointAutoPlay = (plus as? ThreePointAutoPlay)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointAutoPlay.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointAutoPlay {
    var openIcon = ""
    var openText = ""
    var closeIcon = ""
    var closeText = ""
    var openTextV2 = ""
    var closeTextV2 = ""
    var onlyIcon = ""
    var onlyText = ""
    var openIconV2 = ""
    var closeIconV2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> openIcon = _fieldValue as String
            2 -> openText = _fieldValue as String
            3 -> closeIcon = _fieldValue as String
            4 -> closeText = _fieldValue as String
            5 -> openTextV2 = _fieldValue as String
            6 -> closeTextV2 = _fieldValue as String
            7 -> onlyIcon = _fieldValue as String
            8 -> onlyText = _fieldValue as String
            9 -> openIconV2 = _fieldValue as String
            10 -> closeIconV2 = _fieldValue as String
        }
    }

    return ThreePointAutoPlay(openIcon, openText, closeIcon, closeText,
        openTextV2, closeTextV2, onlyIcon, onlyText,
        openIconV2, closeIconV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointDefault")
public fun ThreePointDefault?.orDefault(): bilibili.dynamic.gateway.ThreePointDefault = this ?: ThreePointDefault.defaultInstance

private fun ThreePointDefault.protoMergeImpl(plus: pbandk.Message?): ThreePointDefault = (plus as? ThreePointDefault)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointDefault.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointDefault {
    var icon = ""
    var title = ""
    var uri = ""
    var id = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> id = _fieldValue as String
        }
    }

    return ThreePointDefault(icon, title, uri, id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointDislike")
public fun ThreePointDislike?.orDefault(): bilibili.dynamic.gateway.ThreePointDislike = this ?: ThreePointDislike.defaultInstance

private fun ThreePointDislike.protoMergeImpl(plus: pbandk.Message?): ThreePointDislike = (plus as? ThreePointDislike)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointDislike.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointDislike {
    var icon = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
        }
    }

    return ThreePointDislike(icon, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointFavorite")
public fun ThreePointFavorite?.orDefault(): bilibili.dynamic.gateway.ThreePointFavorite = this ?: ThreePointFavorite.defaultInstance

private fun ThreePointFavorite.protoMergeImpl(plus: pbandk.Message?): ThreePointFavorite = (plus as? ThreePointFavorite)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointFavorite.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointFavorite {
    var icon = ""
    var title = ""
    var id = 0L
    var isFavourite = false
    var cancelIcon = ""
    var cancelTitle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> id = _fieldValue as Long
            4 -> isFavourite = _fieldValue as Boolean
            5 -> cancelIcon = _fieldValue as String
            6 -> cancelTitle = _fieldValue as String
        }
    }

    return ThreePointFavorite(icon, title, id, isFavourite,
        cancelIcon, cancelTitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointItem")
public fun ThreePointItem?.orDefault(): bilibili.dynamic.gateway.ThreePointItem = this ?: ThreePointItem.defaultInstance

private fun ThreePointItem.protoMergeImpl(plus: pbandk.Message?): ThreePointItem = (plus as? ThreePointItem)?.let {
    it.copy(
        item = when {
            item is ThreePointItem.Item.Default && plus.item is ThreePointItem.Item.Default ->
                ThreePointItem.Item.Default(item.value + plus.item.value)
            item is ThreePointItem.Item.AutoPlayer && plus.item is ThreePointItem.Item.AutoPlayer ->
                ThreePointItem.Item.AutoPlayer(item.value + plus.item.value)
            item is ThreePointItem.Item.Share && plus.item is ThreePointItem.Item.Share ->
                ThreePointItem.Item.Share(item.value + plus.item.value)
            item is ThreePointItem.Item.Attention && plus.item is ThreePointItem.Item.Attention ->
                ThreePointItem.Item.Attention(item.value + plus.item.value)
            item is ThreePointItem.Item.Wait && plus.item is ThreePointItem.Item.Wait ->
                ThreePointItem.Item.Wait(item.value + plus.item.value)
            item is ThreePointItem.Item.Dislike && plus.item is ThreePointItem.Item.Dislike ->
                ThreePointItem.Item.Dislike(item.value + plus.item.value)
            item is ThreePointItem.Item.Favorite && plus.item is ThreePointItem.Item.Favorite ->
                ThreePointItem.Item.Favorite(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointItem {
    var type: bilibili.dynamic.gateway.ThreePointType = bilibili.dynamic.gateway.ThreePointType.fromValue(0)
    var item: ThreePointItem.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.ThreePointType
            2 -> item = ThreePointItem.Item.Default(_fieldValue as bilibili.dynamic.gateway.ThreePointDefault)
            3 -> item = ThreePointItem.Item.AutoPlayer(_fieldValue as bilibili.dynamic.gateway.ThreePointAutoPlay)
            4 -> item = ThreePointItem.Item.Share(_fieldValue as bilibili.dynamic.gateway.ThreePointShare)
            5 -> item = ThreePointItem.Item.Attention(_fieldValue as bilibili.dynamic.gateway.ThreePointAttention)
            6 -> item = ThreePointItem.Item.Wait(_fieldValue as bilibili.dynamic.gateway.ThreePointWait)
            7 -> item = ThreePointItem.Item.Dislike(_fieldValue as bilibili.dynamic.gateway.ThreePointDislike)
            8 -> item = ThreePointItem.Item.Favorite(_fieldValue as bilibili.dynamic.gateway.ThreePointFavorite)
        }
    }

    return ThreePointItem(type, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointShare")
public fun ThreePointShare?.orDefault(): bilibili.dynamic.gateway.ThreePointShare = this ?: ThreePointShare.defaultInstance

private fun ThreePointShare.protoMergeImpl(plus: pbandk.Message?): ThreePointShare = (plus as? ThreePointShare)?.let {
    it.copy(
        channel = channel + plus.channel,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointShare.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointShare {
    var icon = ""
    var title = ""
    var channel: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.ThreePointShareChannel>? = null
    var channelName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> channel = (channel ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.ThreePointShareChannel> }
            4 -> channelName = _fieldValue as String
        }
    }

    return ThreePointShare(icon, title, pbandk.ListWithSize.Builder.fixed(channel), channelName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointShareChannel")
public fun ThreePointShareChannel?.orDefault(): bilibili.dynamic.gateway.ThreePointShareChannel = this ?: ThreePointShareChannel.defaultInstance

private fun ThreePointShareChannel.protoMergeImpl(plus: pbandk.Message?): ThreePointShareChannel = (plus as? ThreePointShareChannel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointShareChannel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointShareChannel {
    var icon = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
        }
    }

    return ThreePointShareChannel(icon, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointWait")
public fun ThreePointWait?.orDefault(): bilibili.dynamic.gateway.ThreePointWait = this ?: ThreePointWait.defaultInstance

private fun ThreePointWait.protoMergeImpl(plus: pbandk.Message?): ThreePointWait = (plus as? ThreePointWait)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointWait.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointWait {
    var additionIcon = ""
    var additionText = ""
    var noAdditionIcon = ""
    var noAdditionText = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> additionIcon = _fieldValue as String
            2 -> additionText = _fieldValue as String
            3 -> noAdditionIcon = _fieldValue as String
            4 -> noAdditionText = _fieldValue as String
            5 -> id = _fieldValue as Long
        }
    }

    return ThreePointWait(additionIcon, additionText, noAdditionIcon, noAdditionText,
        id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopicButton")
public fun TopicButton?.orDefault(): bilibili.dynamic.gateway.TopicButton = this ?: TopicButton.defaultInstance

private fun TopicButton.protoMergeImpl(plus: pbandk.Message?): TopicButton = (plus as? TopicButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopicButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopicButton {
    var icon = ""
    var title = ""
    var jumpUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> title = _fieldValue as String
            3 -> jumpUri = _fieldValue as String
        }
    }

    return TopicButton(icon, title, jumpUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopicList")
public fun TopicList?.orDefault(): bilibili.dynamic.gateway.TopicList = this ?: TopicList.defaultInstance

private fun TopicList.protoMergeImpl(plus: pbandk.Message?): TopicList = (plus as? TopicList)?.let {
    it.copy(
        topicListItem = topicListItem + plus.topicListItem,
        actButton = actButton?.plus(plus.actButton) ?: plus.actButton,
        moreButton = moreButton?.plus(plus.moreButton) ?: plus.moreButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopicList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopicList {
    var title = ""
    var topicListItem: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.TopicListItem>? = null
    var actButton: bilibili.dynamic.gateway.TopicButton? = null
    var moreButton: bilibili.dynamic.gateway.TopicButton? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> topicListItem = (topicListItem ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.TopicListItem> }
            3 -> actButton = _fieldValue as bilibili.dynamic.gateway.TopicButton
            4 -> moreButton = _fieldValue as bilibili.dynamic.gateway.TopicButton
        }
    }

    return TopicList(title, pbandk.ListWithSize.Builder.fixed(topicListItem), actButton, moreButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopicListItem")
public fun TopicListItem?.orDefault(): bilibili.dynamic.gateway.TopicListItem = this ?: TopicListItem.defaultInstance

private fun TopicListItem.protoMergeImpl(plus: pbandk.Message?): TopicListItem = (plus as? TopicListItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopicListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopicListItem {
    var icon = ""
    var iconTitle = ""
    var topicId = 0L
    var topicName = ""
    var url = ""
    var pos = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> iconTitle = _fieldValue as String
            3 -> topicId = _fieldValue as Long
            4 -> topicName = _fieldValue as String
            5 -> url = _fieldValue as String
            6 -> pos = _fieldValue as Long
        }
    }

    return TopicListItem(icon, iconTitle, topicId, topicName,
        url, pos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUnfollow")
public fun Unfollow?.orDefault(): bilibili.dynamic.gateway.Unfollow = this ?: Unfollow.defaultInstance

private fun Unfollow.protoMergeImpl(plus: pbandk.Message?): Unfollow = (plus as? Unfollow)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Unfollow.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Unfollow {
    var title = ""
    var list: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.UnfollowUserItem>? = null
    var trackId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.UnfollowUserItem> }
            3 -> trackId = _fieldValue as String
        }
    }

    return Unfollow(title, pbandk.ListWithSize.Builder.fixed(list), trackId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUnfollowUserItem")
public fun UnfollowUserItem?.orDefault(): bilibili.dynamic.gateway.UnfollowUserItem = this ?: UnfollowUserItem.defaultInstance

private fun UnfollowUserItem.protoMergeImpl(plus: pbandk.Message?): UnfollowUserItem = (plus as? UnfollowUserItem)?.let {
    it.copy(
        official = official?.plus(plus.official) ?: plus.official,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UnfollowUserItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UnfollowUserItem {
    var hasUpdate = false
    var face = ""
    var name = ""
    var uid = 0L
    var pos = 0
    var liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0)
    var official: bilibili.dynamic.gateway.OfficialVerify? = null
    var vip: bilibili.dynamic.gateway.VipInfo? = null
    var sign = ""
    var label = ""
    var button: bilibili.dynamic.gateway.AdditionalButton? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasUpdate = _fieldValue as Boolean
            2 -> face = _fieldValue as String
            3 -> name = _fieldValue as String
            4 -> uid = _fieldValue as Long
            5 -> pos = _fieldValue as Int
            6 -> liveState = _fieldValue as bilibili.dynamic.gateway.LiveState
            7 -> official = _fieldValue as bilibili.dynamic.gateway.OfficialVerify
            8 -> vip = _fieldValue as bilibili.dynamic.gateway.VipInfo
            9 -> sign = _fieldValue as String
            10 -> label = _fieldValue as String
            11 -> button = _fieldValue as bilibili.dynamic.gateway.AdditionalButton
        }
    }

    return UnfollowUserItem(hasUpdate, face, name, uid,
        pos, liveState, official, vip,
        sign, label, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpListItem")
public fun UpListItem?.orDefault(): bilibili.dynamic.gateway.UpListItem = this ?: UpListItem.defaultInstance

private fun UpListItem.protoMergeImpl(plus: pbandk.Message?): UpListItem = (plus as? UpListItem)?.let {
    it.copy(
        displayStyleDay = displayStyleDay?.plus(plus.displayStyleDay) ?: plus.displayStyleDay,
        displayStyleNight = displayStyleNight?.plus(plus.displayStyleNight) ?: plus.displayStyleNight,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpListItem {
    var hasUpdate = false
    var face = ""
    var name = ""
    var uid = 0L
    var pos = 0L
    var userItemType: bilibili.dynamic.gateway.UserItemType = bilibili.dynamic.gateway.UserItemType.fromValue(0)
    var displayStyleDay: bilibili.dynamic.gateway.UserItemStyle? = null
    var displayStyleNight: bilibili.dynamic.gateway.UserItemStyle? = null
    var styleId = 0L
    var liveState: bilibili.dynamic.gateway.LiveState = bilibili.dynamic.gateway.LiveState.fromValue(0)
    var separator = false
    var uri = ""
    var isRecall = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasUpdate = _fieldValue as Boolean
            2 -> face = _fieldValue as String
            3 -> name = _fieldValue as String
            4 -> uid = _fieldValue as Long
            5 -> pos = _fieldValue as Long
            6 -> userItemType = _fieldValue as bilibili.dynamic.gateway.UserItemType
            7 -> displayStyleDay = _fieldValue as bilibili.dynamic.gateway.UserItemStyle
            8 -> displayStyleNight = _fieldValue as bilibili.dynamic.gateway.UserItemStyle
            9 -> styleId = _fieldValue as Long
            10 -> liveState = _fieldValue as bilibili.dynamic.gateway.LiveState
            11 -> separator = _fieldValue as Boolean
            12 -> uri = _fieldValue as String
            13 -> isRecall = _fieldValue as Boolean
        }
    }

    return UpListItem(hasUpdate, face, name, uid,
        pos, userItemType, displayStyleDay, displayStyleNight,
        styleId, liveState, separator, uri,
        isRecall, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpListMoreLabel")
public fun UpListMoreLabel?.orDefault(): bilibili.dynamic.gateway.UpListMoreLabel = this ?: UpListMoreLabel.defaultInstance

private fun UpListMoreLabel.protoMergeImpl(plus: pbandk.Message?): UpListMoreLabel = (plus as? UpListMoreLabel)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpListMoreLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpListMoreLabel {
    var title = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return UpListMoreLabel(title, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserInfo")
public fun UserInfo?.orDefault(): bilibili.dynamic.gateway.UserInfo = this ?: UserInfo.defaultInstance

private fun UserInfo.protoMergeImpl(plus: pbandk.Message?): UserInfo = (plus as? UserInfo)?.let {
    it.copy(
        official = official?.plus(plus.official) ?: plus.official,
        vip = vip?.plus(plus.vip) ?: plus.vip,
        live = live?.plus(plus.live) ?: plus.live,
        pendant = pendant?.plus(plus.pendant) ?: plus.pendant,
        nameplate = nameplate?.plus(plus.nameplate) ?: plus.nameplate,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserInfo {
    var mid = 0L
    var name = ""
    var face = ""
    var official: bilibili.dynamic.gateway.OfficialVerify? = null
    var vip: bilibili.dynamic.gateway.VipInfo? = null
    var live: bilibili.dynamic.gateway.LiveInfo? = null
    var uri = ""
    var pendant: bilibili.dynamic.gateway.UserPendant? = null
    var nameplate: bilibili.dynamic.gateway.Nameplate? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> official = _fieldValue as bilibili.dynamic.gateway.OfficialVerify
            5 -> vip = _fieldValue as bilibili.dynamic.gateway.VipInfo
            6 -> live = _fieldValue as bilibili.dynamic.gateway.LiveInfo
            7 -> uri = _fieldValue as String
            8 -> pendant = _fieldValue as bilibili.dynamic.gateway.UserPendant
            9 -> nameplate = _fieldValue as bilibili.dynamic.gateway.Nameplate
        }
    }

    return UserInfo(mid, name, face, official,
        vip, live, uri, pendant,
        nameplate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserItemStyle")
public fun UserItemStyle?.orDefault(): bilibili.dynamic.gateway.UserItemStyle = this ?: UserItemStyle.defaultInstance

private fun UserItemStyle.protoMergeImpl(plus: pbandk.Message?): UserItemStyle = (plus as? UserItemStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserItemStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserItemStyle {
    var rectText = ""
    var rectTextColor = ""
    var rectIcon = ""
    var rectBgColor = ""
    var outerAnimation = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> rectText = _fieldValue as String
            2 -> rectTextColor = _fieldValue as String
            3 -> rectIcon = _fieldValue as String
            4 -> rectBgColor = _fieldValue as String
            5 -> outerAnimation = _fieldValue as String
        }
    }

    return UserItemStyle(rectText, rectTextColor, rectIcon, rectBgColor,
        outerAnimation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserPendant")
public fun UserPendant?.orDefault(): bilibili.dynamic.gateway.UserPendant = this ?: UserPendant.defaultInstance

private fun UserPendant.protoMergeImpl(plus: pbandk.Message?): UserPendant = (plus as? UserPendant)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserPendant.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserPendant {
    var pid = 0L
    var name = ""
    var image = ""
    var expire = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> image = _fieldValue as String
            4 -> expire = _fieldValue as Long
        }
    }

    return UserPendant(pid, name, image, expire, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoBadge")
public fun VideoBadge?.orDefault(): bilibili.dynamic.gateway.VideoBadge = this ?: VideoBadge.defaultInstance

private fun VideoBadge.protoMergeImpl(plus: pbandk.Message?): VideoBadge = (plus as? VideoBadge)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoBadge.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoBadge {
    var text = ""
    var textColor = ""
    var textColorNight = ""
    var bgColor = ""
    var bgColorNight = ""
    var borderColor = ""
    var borderColorNight = ""
    var bgStyle = 0
    var bgAlpha = 0
    var bgAlphaNight = 0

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
            9 -> bgAlpha = _fieldValue as Int
            10 -> bgAlphaNight = _fieldValue as Int
        }
    }

    return VideoBadge(text, textColor, textColorNight, bgColor,
        bgColorNight, borderColor, borderColorNight, bgStyle,
        bgAlpha, bgAlphaNight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipInfo")
public fun VipInfo?.orDefault(): bilibili.dynamic.gateway.VipInfo = this ?: VipInfo.defaultInstance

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
    var label: bilibili.dynamic.gateway.VipLabel? = null
    var themeType = 0
    var avatarSubscript = 0
    var nicknameColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> status = _fieldValue as Int
            3 -> dueDate = _fieldValue as Long
            4 -> label = _fieldValue as bilibili.dynamic.gateway.VipLabel
            5 -> themeType = _fieldValue as Int
            6 -> avatarSubscript = _fieldValue as Int
            7 -> nicknameColor = _fieldValue as String
        }
    }

    return VipInfo(type, status, dueDate, label,
        themeType, avatarSubscript, nicknameColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVipLabel")
public fun VipLabel?.orDefault(): bilibili.dynamic.gateway.VipLabel = this ?: VipLabel.defaultInstance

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

@pbandk.Export
@pbandk.JsName("orDefaultForWeight")
public fun Weight?.orDefault(): bilibili.dynamic.gateway.Weight = this ?: Weight.defaultInstance

private fun Weight.protoMergeImpl(plus: pbandk.Message?): Weight = (plus as? Weight)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Weight.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Weight {
    var title = ""
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.gateway.WeightItem>? = null
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.gateway.WeightItem> }
            3 -> icon = _fieldValue as String
        }
    }

    return Weight(title, pbandk.ListWithSize.Builder.fixed(items), icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWeightButton")
public fun WeightButton?.orDefault(): bilibili.dynamic.gateway.WeightButton = this ?: WeightButton.defaultInstance

private fun WeightButton.protoMergeImpl(plus: pbandk.Message?): WeightButton = (plus as? WeightButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WeightButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WeightButton {
    var jumpUrl = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> jumpUrl = _fieldValue as String
            2 -> title = _fieldValue as String
        }
    }

    return WeightButton(jumpUrl, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWeightDislike")
public fun WeightDislike?.orDefault(): bilibili.dynamic.gateway.WeightDislike = this ?: WeightDislike.defaultInstance

private fun WeightDislike.protoMergeImpl(plus: pbandk.Message?): WeightDislike = (plus as? WeightDislike)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WeightDislike.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WeightDislike {
    var feedBackType = ""
    var title = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> feedBackType = _fieldValue as String
            2 -> title = _fieldValue as String
        }
    }

    return WeightDislike(feedBackType, title, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWeightItem")
public fun WeightItem?.orDefault(): bilibili.dynamic.gateway.WeightItem = this ?: WeightItem.defaultInstance

private fun WeightItem.protoMergeImpl(plus: pbandk.Message?): WeightItem = (plus as? WeightItem)?.let {
    it.copy(
        item = when {
            item is WeightItem.Item.Button && plus.item is WeightItem.Item.Button ->
                WeightItem.Item.Button(item.value + plus.item.value)
            item is WeightItem.Item.Dislike && plus.item is WeightItem.Item.Dislike ->
                WeightItem.Item.Dislike(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WeightItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WeightItem {
    var type: bilibili.dynamic.gateway.WeightType = bilibili.dynamic.gateway.WeightType.fromValue(0)
    var item: WeightItem.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.gateway.WeightType
            2 -> item = WeightItem.Item.Button(_fieldValue as bilibili.dynamic.gateway.WeightButton)
            3 -> item = WeightItem.Item.Dislike(_fieldValue as bilibili.dynamic.gateway.WeightDislike)
        }
    }

    return WeightItem(type, item, unknownFields)
}
