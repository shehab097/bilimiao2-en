@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.polymer.app.govern.v1

@pbandk.Export
public sealed class AntiHarassmentLimit(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.govern.v1.AntiHarassmentLimit && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "AntiHarassmentLimit.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT_LIMIT : AntiHarassmentLimit(0, "DefaultLimit")
    public object FOLLOW_LIMIT : AntiHarassmentLimit(1, "FollowLimit")
    public object RE_FOLLOW_LIMIT : AntiHarassmentLimit(2, "ReFollowLimit")
    public object TWO_WAY_FOLLOW : AntiHarassmentLimit(3, "TwoWayFollow")
    public object ALL_LIMIT : AntiHarassmentLimit(4, "AllLimit")
    public class UNRECOGNIZED(value: Int) : AntiHarassmentLimit(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.govern.v1.AntiHarassmentLimit> {
        public val values: List<bilibili.polymer.app.govern.v1.AntiHarassmentLimit> by lazy { listOf(DEFAULT_LIMIT, FOLLOW_LIMIT, RE_FOLLOW_LIMIT, TWO_WAY_FOLLOW, ALL_LIMIT) }
        override fun fromValue(value: Int): bilibili.polymer.app.govern.v1.AntiHarassmentLimit = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.govern.v1.AntiHarassmentLimit = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No AntiHarassmentLimit with name: $name")
    }
}

@pbandk.Export
public sealed class BizType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.polymer.app.govern.v1.BizType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "BizType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INVALID_BIZ_TYPE : BizType(0, "InvalidBizType")
    public object IM : BizType(1, "Im")
    public object DM : BizType(2, "Dm")
    public object REPLY : BizType(3, "Reply")
    public object REPLY_ME : BizType(4, "ReplyMe")
    public object LIKE_ME : BizType(5, "LikeMe")
    public object AT_ME : BizType(6, "AtMe")
    public class UNRECOGNIZED(value: Int) : BizType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.polymer.app.govern.v1.BizType> {
        public val values: List<bilibili.polymer.app.govern.v1.BizType> by lazy { listOf(INVALID_BIZ_TYPE, IM, DM, REPLY, REPLY_ME, LIKE_ME, AT_ME) }
        override fun fromValue(value: Int): bilibili.polymer.app.govern.v1.BizType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.polymer.app.govern.v1.BizType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No BizType with name: $name")
    }
}

@pbandk.Export
public data class AntiHarassmentInfo(
    val limit: Int = 0,
    val followTimeLimitSecond: Int = 0,
    val expireTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.AntiHarassmentInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.AntiHarassmentInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.AntiHarassmentInfo> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.AntiHarassmentInfo by lazy { bilibili.polymer.app.govern.v1.AntiHarassmentInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.AntiHarassmentInfo = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.AntiHarassmentInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.AntiHarassmentInfo",
            messageClass = bilibili.polymer.app.govern.v1.AntiHarassmentInfo::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "limit",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentInfo::limit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_time_limit_second",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "followTimeLimitSecond",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentInfo::followTimeLimitSecond
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expire_time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "expireTime",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentInfo::expireTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AntiHarassmentSetting(
    val mid: Long = 0L,
    val autoLimit: Boolean = false,
    val im: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val reply: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val dm: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val replyMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val likeMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val atMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null,
    val autoLimitExpireTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.AntiHarassmentSetting = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.AntiHarassmentSetting> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.AntiHarassmentSetting> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.AntiHarassmentSetting by lazy { bilibili.polymer.app.govern.v1.AntiHarassmentSetting() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.AntiHarassmentSetting = bilibili.polymer.app.govern.v1.AntiHarassmentSetting.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.AntiHarassmentSetting> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.AntiHarassmentSetting",
            messageClass = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "auto_limit",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "autoLimit",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::autoLimit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "im",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "im",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::im
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "reply",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "dm",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::dm
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply_me",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "replyMe",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::replyMe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_me",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "likeMe",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::likeMe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "at_me",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentInfo.Companion),
                        jsonName = "atMe",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::atMe
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "auto_limit_expire_time",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "autoLimitExpireTime",
                        value = bilibili.polymer.app.govern.v1.AntiHarassmentSetting::autoLimitExpireTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LoadAntiHarassmentSettingsReq(
    val bizType: Int = 0,
    val recvMid: Long = 0L,
    val sendMid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq by lazy { bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq",
            messageClass = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recv_mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "recvMid",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq::recvMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "send_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sendMid",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq::sendMid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LoadAntiHarassmentSettingsRsp(
    val antiHarassmentRet: Boolean = false,
    val antiHarassmentSetting: bilibili.polymer.app.govern.v1.AntiHarassmentSetting? = null,
    val showWindow: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp by lazy { bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp",
            messageClass = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "anti_harassment_ret",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "antiHarassmentRet",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp::antiHarassmentRet
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "anti_harassment_setting",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentSetting.Companion),
                        jsonName = "antiHarassmentSetting",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp::antiHarassmentSetting
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_window",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showWindow",
                        value = bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp::showWindow
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StoreAntiHarassmentSettingsReq(
    val bizType: Int = 0,
    val mid: Long = 0L,
    val antiHarassmentSetting: bilibili.polymer.app.govern.v1.AntiHarassmentSetting? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq by lazy { bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq",
            messageClass = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizType",
                        value = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq::bizType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "anti_harassment_setting",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.polymer.app.govern.v1.AntiHarassmentSetting.Companion),
                        jsonName = "antiHarassmentSetting",
                        value = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq::antiHarassmentSetting
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class StoreAntiHarassmentSettingsRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp> {
        public val defaultInstance: bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp by lazy { bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp",
            messageClass = bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAntiHarassmentInfo")
public fun AntiHarassmentInfo?.orDefault(): bilibili.polymer.app.govern.v1.AntiHarassmentInfo = this ?: AntiHarassmentInfo.defaultInstance

private fun AntiHarassmentInfo.protoMergeImpl(plus: pbandk.Message?): AntiHarassmentInfo = (plus as? AntiHarassmentInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AntiHarassmentInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AntiHarassmentInfo {
    var limit = 0
    var followTimeLimitSecond = 0
    var expireTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> limit = _fieldValue as Int
            2 -> followTimeLimitSecond = _fieldValue as Int
            3 -> expireTime = _fieldValue as Long
        }
    }

    return AntiHarassmentInfo(limit, followTimeLimitSecond, expireTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAntiHarassmentSetting")
public fun AntiHarassmentSetting?.orDefault(): bilibili.polymer.app.govern.v1.AntiHarassmentSetting = this ?: AntiHarassmentSetting.defaultInstance

private fun AntiHarassmentSetting.protoMergeImpl(plus: pbandk.Message?): AntiHarassmentSetting = (plus as? AntiHarassmentSetting)?.let {
    it.copy(
        im = im?.plus(plus.im) ?: plus.im,
        reply = reply?.plus(plus.reply) ?: plus.reply,
        dm = dm?.plus(plus.dm) ?: plus.dm,
        replyMe = replyMe?.plus(plus.replyMe) ?: plus.replyMe,
        likeMe = likeMe?.plus(plus.likeMe) ?: plus.likeMe,
        atMe = atMe?.plus(plus.atMe) ?: plus.atMe,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AntiHarassmentSetting.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AntiHarassmentSetting {
    var mid = 0L
    var autoLimit = false
    var im: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var reply: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var dm: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var replyMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var likeMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var atMe: bilibili.polymer.app.govern.v1.AntiHarassmentInfo? = null
    var autoLimitExpireTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> autoLimit = _fieldValue as Boolean
            3 -> im = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            4 -> reply = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            5 -> dm = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            6 -> replyMe = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            7 -> likeMe = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            8 -> atMe = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentInfo
            9 -> autoLimitExpireTime = _fieldValue as Long
        }
    }

    return AntiHarassmentSetting(mid, autoLimit, im, reply,
        dm, replyMe, likeMe, atMe,
        autoLimitExpireTime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLoadAntiHarassmentSettingsReq")
public fun LoadAntiHarassmentSettingsReq?.orDefault(): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq = this ?: LoadAntiHarassmentSettingsReq.defaultInstance

private fun LoadAntiHarassmentSettingsReq.protoMergeImpl(plus: pbandk.Message?): LoadAntiHarassmentSettingsReq = (plus as? LoadAntiHarassmentSettingsReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LoadAntiHarassmentSettingsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LoadAntiHarassmentSettingsReq {
    var bizType = 0
    var recvMid = 0L
    var sendMid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizType = _fieldValue as Int
            2 -> recvMid = _fieldValue as Long
            3 -> sendMid = _fieldValue as Long
        }
    }

    return LoadAntiHarassmentSettingsReq(bizType, recvMid, sendMid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLoadAntiHarassmentSettingsRsp")
public fun LoadAntiHarassmentSettingsRsp?.orDefault(): bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp = this ?: LoadAntiHarassmentSettingsRsp.defaultInstance

private fun LoadAntiHarassmentSettingsRsp.protoMergeImpl(plus: pbandk.Message?): LoadAntiHarassmentSettingsRsp = (plus as? LoadAntiHarassmentSettingsRsp)?.let {
    it.copy(
        antiHarassmentSetting = antiHarassmentSetting?.plus(plus.antiHarassmentSetting) ?: plus.antiHarassmentSetting,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LoadAntiHarassmentSettingsRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LoadAntiHarassmentSettingsRsp {
    var antiHarassmentRet = false
    var antiHarassmentSetting: bilibili.polymer.app.govern.v1.AntiHarassmentSetting? = null
    var showWindow = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> antiHarassmentRet = _fieldValue as Boolean
            2 -> antiHarassmentSetting = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentSetting
            3 -> showWindow = _fieldValue as Int
        }
    }

    return LoadAntiHarassmentSettingsRsp(antiHarassmentRet, antiHarassmentSetting, showWindow, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStoreAntiHarassmentSettingsReq")
public fun StoreAntiHarassmentSettingsReq?.orDefault(): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq = this ?: StoreAntiHarassmentSettingsReq.defaultInstance

private fun StoreAntiHarassmentSettingsReq.protoMergeImpl(plus: pbandk.Message?): StoreAntiHarassmentSettingsReq = (plus as? StoreAntiHarassmentSettingsReq)?.let {
    it.copy(
        antiHarassmentSetting = antiHarassmentSetting?.plus(plus.antiHarassmentSetting) ?: plus.antiHarassmentSetting,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StoreAntiHarassmentSettingsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StoreAntiHarassmentSettingsReq {
    var bizType = 0
    var mid = 0L
    var antiHarassmentSetting: bilibili.polymer.app.govern.v1.AntiHarassmentSetting? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizType = _fieldValue as Int
            2 -> mid = _fieldValue as Long
            3 -> antiHarassmentSetting = _fieldValue as bilibili.polymer.app.govern.v1.AntiHarassmentSetting
        }
    }

    return StoreAntiHarassmentSettingsReq(bizType, mid, antiHarassmentSetting, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStoreAntiHarassmentSettingsRsp")
public fun StoreAntiHarassmentSettingsRsp?.orDefault(): bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp = this ?: StoreAntiHarassmentSettingsRsp.defaultInstance

private fun StoreAntiHarassmentSettingsRsp.protoMergeImpl(plus: pbandk.Message?): StoreAntiHarassmentSettingsRsp = (plus as? StoreAntiHarassmentSettingsRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun StoreAntiHarassmentSettingsRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): StoreAntiHarassmentSettingsRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return StoreAntiHarassmentSettingsRsp(unknownFields)
}
