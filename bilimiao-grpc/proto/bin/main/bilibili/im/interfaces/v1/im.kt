@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.im.interfaces.v1

@pbandk.Export
public sealed class ENUMFOLD(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.interfaces.v1.ENUMFOLD && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ENUMFOLD.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object FOLD_NO : ENUMFOLD(0, "FOLD_NO")
    public object FOLD_YES : ENUMFOLD(1, "FOLD_YES")
    public object FOLD_UNKNOWN : ENUMFOLD(2, "FOLD_UNKNOWN")
    public class UNRECOGNIZED(value: Int) : ENUMFOLD(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.interfaces.v1.ENUMFOLD> {
        public val values: List<bilibili.im.interfaces.v1.ENUMFOLD> by lazy { listOf(FOLD_NO, FOLD_YES, FOLD_UNKNOWN) }
        override fun fromValue(value: Int): bilibili.im.interfaces.v1.ENUMFOLD = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.interfaces.v1.ENUMFOLD = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ENUMFOLD with name: $name")
    }
}

@pbandk.Export
public sealed class ENUMUNREADTYPE(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.interfaces.v1.ENUMUNREADTYPE && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ENUMUNREADTYPE.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNREAD_TYPE_ALL : ENUMUNREADTYPE(0, "UNREAD_TYPE_ALL")
    public object UNREAD_TYPE_FOLLOW : ENUMUNREADTYPE(1, "UNREAD_TYPE_FOLLOW")
    public object UNREAD_TYPE_UNFOLLOW : ENUMUNREADTYPE(2, "UNREAD_TYPE_UNFOLLOW")
    public object UNREAD_TYPE_DUSTBIN : ENUMUNREADTYPE(3, "UNREAD_TYPE_DUSTBIN")
    public class UNRECOGNIZED(value: Int) : ENUMUNREADTYPE(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.interfaces.v1.ENUMUNREADTYPE> {
        public val values: List<bilibili.im.interfaces.v1.ENUMUNREADTYPE> by lazy { listOf(UNREAD_TYPE_ALL, UNREAD_TYPE_FOLLOW, UNREAD_TYPE_UNFOLLOW, UNREAD_TYPE_DUSTBIN) }
        override fun fromValue(value: Int): bilibili.im.interfaces.v1.ENUMUNREADTYPE = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.interfaces.v1.ENUMUNREADTYPE = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ENUMUNREADTYPE with name: $name")
    }
}

@pbandk.Export
public sealed class SESSIONTYPE(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.interfaces.v1.SESSIONTYPE && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SESSIONTYPE.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : SESSIONTYPE(0, "UNKNOWN")
    public object UN_FOLD_SESSION : SESSIONTYPE(1, "UN_FOLD_SESSION")
    public object UN_FOLLOW_SINGLE_SESSION : SESSIONTYPE(2, "UN_FOLLOW_SINGLE_SESSION")
    public object MY_GROUP_SESSION : SESSIONTYPE(3, "MY_GROUP_SESSION")
    public object ALL_SESSION : SESSIONTYPE(4, "ALL_SESSION")
    public object DUSTBIN_SESSION : SESSIONTYPE(5, "DUSTBIN_SESSION")
    public class UNRECOGNIZED(value: Int) : SESSIONTYPE(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.interfaces.v1.SESSIONTYPE> {
        public val values: List<bilibili.im.interfaces.v1.SESSIONTYPE> by lazy { listOf(UNKNOWN, UN_FOLD_SESSION, UN_FOLLOW_SINGLE_SESSION, MY_GROUP_SESSION, ALL_SESSION, DUSTBIN_SESSION) }
        override fun fromValue(value: Int): bilibili.im.interfaces.v1.SESSIONTYPE = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.interfaces.v1.SESSIONTYPE = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SESSIONTYPE with name: $name")
    }
}

@pbandk.Export
public data class DummyReq(
    val idl: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.DummyReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.DummyReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.DummyReq> {
        public val defaultInstance: bilibili.im.interfaces.v1.DummyReq by lazy { bilibili.im.interfaces.v1.DummyReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.DummyReq = bilibili.im.interfaces.v1.DummyReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.DummyReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.DummyReq",
            messageClass = bilibili.im.interfaces.v1.DummyReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idl",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "idl",
                        value = bilibili.im.interfaces.v1.DummyReq::idl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DummyRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.DummyRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.DummyRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.DummyRsp> {
        public val defaultInstance: bilibili.im.interfaces.v1.DummyRsp by lazy { bilibili.im.interfaces.v1.DummyRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.DummyRsp = bilibili.im.interfaces.v1.DummyRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.DummyRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.DummyRsp",
            messageClass = bilibili.im.interfaces.v1.DummyRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class EmotionInfo(
    val text: String = "",
    val url: String = "",
    val size: Int = 0,
    val gifUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.EmotionInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.EmotionInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.EmotionInfo> {
        public val defaultInstance: bilibili.im.interfaces.v1.EmotionInfo by lazy { bilibili.im.interfaces.v1.EmotionInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.EmotionInfo = bilibili.im.interfaces.v1.EmotionInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.EmotionInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.EmotionInfo",
            messageClass = bilibili.im.interfaces.v1.EmotionInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.im.interfaces.v1.EmotionInfo::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.im.interfaces.v1.EmotionInfo::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.EmotionInfo::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gif_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "gifUrl",
                        value = bilibili.im.interfaces.v1.EmotionInfo::gifUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MsgDetail(
    val msgKey: Long = 0L,
    val seqno: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.MsgDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.MsgDetail> {
        public val defaultInstance: bilibili.im.interfaces.v1.MsgDetail by lazy { bilibili.im.interfaces.v1.MsgDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.MsgDetail = bilibili.im.interfaces.v1.MsgDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.MsgDetail",
            messageClass = bilibili.im.interfaces.v1.MsgDetail::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "msgKey",
                        value = bilibili.im.interfaces.v1.MsgDetail::msgKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "seqno",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seqno",
                        value = bilibili.im.interfaces.v1.MsgDetail::seqno
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MsgFeedUnreadRsp(
    val unread: Map<String, Long> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.MsgFeedUnreadRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgFeedUnreadRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.MsgFeedUnreadRsp> {
        public val defaultInstance: bilibili.im.interfaces.v1.MsgFeedUnreadRsp by lazy { bilibili.im.interfaces.v1.MsgFeedUnreadRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.MsgFeedUnreadRsp = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgFeedUnreadRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.MsgFeedUnreadRsp",
            messageClass = bilibili.im.interfaces.v1.MsgFeedUnreadRsp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "unread",
                        value = bilibili.im.interfaces.v1.MsgFeedUnreadRsp::unread
                    )
                )
            }
        )
    }

    public data class UnreadEntry(
        override val key: String = "",
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry> {
            public val defaultInstance: bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry by lazy { bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.im.interface.v1.MsgFeedUnreadRsp.UnreadEntry",
                messageClass = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ReqAckAssisMsg(
    val ackSeqno: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqAckAssisMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqAckAssisMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqAckAssisMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqAckAssisMsg by lazy { bilibili.im.interfaces.v1.ReqAckAssisMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqAckAssisMsg = bilibili.im.interfaces.v1.ReqAckAssisMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqAckAssisMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqAckAssisMsg",
            messageClass = bilibili.im.interfaces.v1.ReqAckAssisMsg::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ack_seqno",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "ackSeqno",
                        value = bilibili.im.interfaces.v1.ReqAckAssisMsg::ackSeqno
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqAckSessions(
    val beginTs: Long = 0L,
    val endTs: Int = 0,
    val size: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqAckSessions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqAckSessions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqAckSessions> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqAckSessions by lazy { bilibili.im.interfaces.v1.ReqAckSessions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqAckSessions = bilibili.im.interfaces.v1.ReqAckSessions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqAckSessions> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqAckSessions",
            messageClass = bilibili.im.interfaces.v1.ReqAckSessions::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "beginTs",
                        value = bilibili.im.interfaces.v1.ReqAckSessions::beginTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_ts",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "endTs",
                        value = bilibili.im.interfaces.v1.ReqAckSessions::endTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqAckSessions::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqBatRmSess(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqBatRmSess = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqBatRmSess> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqBatRmSess> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqBatRmSess by lazy { bilibili.im.interfaces.v1.ReqBatRmSess() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqBatRmSess = bilibili.im.interfaces.v1.ReqBatRmSess.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqBatRmSess> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqBatRmSess",
            messageClass = bilibili.im.interfaces.v1.ReqBatRmSess::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class ReqCloseClearUnreadUI(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqCloseClearUnreadUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqCloseClearUnreadUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqCloseClearUnreadUI> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqCloseClearUnreadUI by lazy { bilibili.im.interfaces.v1.ReqCloseClearUnreadUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqCloseClearUnreadUI = bilibili.im.interfaces.v1.ReqCloseClearUnreadUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqCloseClearUnreadUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqCloseClearUnreadUI",
            messageClass = bilibili.im.interfaces.v1.ReqCloseClearUnreadUI::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class ReqGetMsg(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val msgDetail: List<bilibili.im.interfaces.v1.MsgDetail> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqGetMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqGetMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqGetMsg by lazy { bilibili.im.interfaces.v1.ReqGetMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqGetMsg = bilibili.im.interfaces.v1.ReqGetMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqGetMsg",
            messageClass = bilibili.im.interfaces.v1.ReqGetMsg::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqGetMsg::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqGetMsg::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_detail",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.MsgDetail>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.MsgDetail.Companion)),
                        jsonName = "msgDetail",
                        value = bilibili.im.interfaces.v1.ReqGetMsg::msgDetail
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqGetSessions(
    val beginTs: Long = 0L,
    val endTs: Long = 0L,
    val size: Int = 0,
    val sessionType: Int = 0,
    val unfollowFold: Int = 0,
    val groupFold: Int = 0,
    val sortRule: Int = 0,
    val teenagerMode: Int = 0,
    val lessonsMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqGetSessions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetSessions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqGetSessions> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqGetSessions by lazy { bilibili.im.interfaces.v1.ReqGetSessions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqGetSessions = bilibili.im.interfaces.v1.ReqGetSessions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetSessions> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqGetSessions",
            messageClass = bilibili.im.interfaces.v1.ReqGetSessions::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "beginTs",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::beginTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_ts",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "endTs",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::endTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow_fold",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "unfollowFold",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::unfollowFold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_fold",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "groupFold",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::groupFold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_rule",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sortRule",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::sortRule
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenager_mode",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "teenagerMode",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::teenagerMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lessons_mode",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "lessonsMode",
                        value = bilibili.im.interfaces.v1.ReqGetSessions::lessonsMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqGetSpecificSessions(
    val talkerSessions: List<bilibili.im.interfaces.v1.SimpleSession> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqGetSpecificSessions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetSpecificSessions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqGetSpecificSessions> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqGetSpecificSessions by lazy { bilibili.im.interfaces.v1.ReqGetSpecificSessions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqGetSpecificSessions = bilibili.im.interfaces.v1.ReqGetSpecificSessions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGetSpecificSessions> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqGetSpecificSessions",
            messageClass = bilibili.im.interfaces.v1.ReqGetSpecificSessions::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_sessions",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.SimpleSession>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.SimpleSession.Companion)),
                        jsonName = "talkerSessions",
                        value = bilibili.im.interfaces.v1.ReqGetSpecificSessions::talkerSessions
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqGroupAssisMsg(
    val clientSeqno: Long = 0L,
    val size: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqGroupAssisMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGroupAssisMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqGroupAssisMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqGroupAssisMsg by lazy { bilibili.im.interfaces.v1.ReqGroupAssisMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqGroupAssisMsg = bilibili.im.interfaces.v1.ReqGroupAssisMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqGroupAssisMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqGroupAssisMsg",
            messageClass = bilibili.im.interfaces.v1.ReqGroupAssisMsg::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "client_seqno",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "clientSeqno",
                        value = bilibili.im.interfaces.v1.ReqGroupAssisMsg::clientSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqGroupAssisMsg::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqLiveInfo(
    val uid: Long = 0L,
    val talkerId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqLiveInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqLiveInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqLiveInfo> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqLiveInfo by lazy { bilibili.im.interfaces.v1.ReqLiveInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqLiveInfo = bilibili.im.interfaces.v1.ReqLiveInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqLiveInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqLiveInfo",
            messageClass = bilibili.im.interfaces.v1.ReqLiveInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.v1.ReqLiveInfo::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqLiveInfo::talkerId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqNewSessions(
    val beginTs: Long = 0L,
    val size: Int = 0,
    val teenagerMode: Int = 0,
    val lessonsMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqNewSessions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqNewSessions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqNewSessions> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqNewSessions by lazy { bilibili.im.interfaces.v1.ReqNewSessions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqNewSessions = bilibili.im.interfaces.v1.ReqNewSessions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqNewSessions> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqNewSessions",
            messageClass = bilibili.im.interfaces.v1.ReqNewSessions::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "beginTs",
                        value = bilibili.im.interfaces.v1.ReqNewSessions::beginTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqNewSessions::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenager_mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "teenagerMode",
                        value = bilibili.im.interfaces.v1.ReqNewSessions::teenagerMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lessons_mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "lessonsMode",
                        value = bilibili.im.interfaces.v1.ReqNewSessions::lessonsMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqRelationSync(
    val clientRelationOplogSeqno: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqRelationSync = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqRelationSync> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqRelationSync> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqRelationSync by lazy { bilibili.im.interfaces.v1.ReqRelationSync() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqRelationSync = bilibili.im.interfaces.v1.ReqRelationSync.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqRelationSync> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqRelationSync",
            messageClass = bilibili.im.interfaces.v1.ReqRelationSync::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "client_relation_oplog_seqno",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "clientRelationOplogSeqno",
                        value = bilibili.im.interfaces.v1.ReqRelationSync::clientRelationOplogSeqno
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqRemoveSession(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqRemoveSession = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqRemoveSession> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqRemoveSession> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqRemoveSession by lazy { bilibili.im.interfaces.v1.ReqRemoveSession() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqRemoveSession = bilibili.im.interfaces.v1.ReqRemoveSession.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqRemoveSession> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqRemoveSession",
            messageClass = bilibili.im.interfaces.v1.ReqRemoveSession::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqRemoveSession::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqRemoveSession::sessionType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSendMsg(
    val msg: bilibili.im.type.Msg? = null,
    val cookie: String = "",
    val cookie2: String = "",
    val errorCode: Int = 0,
    val devId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSendMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSendMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSendMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSendMsg by lazy { bilibili.im.interfaces.v1.ReqSendMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSendMsg = bilibili.im.interfaces.v1.ReqSendMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSendMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSendMsg",
            messageClass = bilibili.im.interfaces.v1.ReqSendMsg::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.Msg.Companion),
                        jsonName = "msg",
                        value = bilibili.im.interfaces.v1.ReqSendMsg::msg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cookie",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cookie",
                        value = bilibili.im.interfaces.v1.ReqSendMsg::cookie
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cookie2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cookie2",
                        value = bilibili.im.interfaces.v1.ReqSendMsg::cookie2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "error_code",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "errorCode",
                        value = bilibili.im.interfaces.v1.ReqSendMsg::errorCode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dev_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "devId",
                        value = bilibili.im.interfaces.v1.ReqSendMsg::devId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSessionDetail(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val uid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSessionDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSessionDetail> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSessionDetail by lazy { bilibili.im.interfaces.v1.ReqSessionDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSessionDetail = bilibili.im.interfaces.v1.ReqSessionDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSessionDetail",
            messageClass = bilibili.im.interfaces.v1.ReqSessionDetail::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqSessionDetail::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqSessionDetail::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.v1.ReqSessionDetail::uid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSessionDetails(
    val sessIds: List<bilibili.im.interfaces.v1.ReqSessionDetail> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSessionDetails = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionDetails> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSessionDetails> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSessionDetails by lazy { bilibili.im.interfaces.v1.ReqSessionDetails() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSessionDetails = bilibili.im.interfaces.v1.ReqSessionDetails.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionDetails> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSessionDetails",
            messageClass = bilibili.im.interfaces.v1.ReqSessionDetails::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sess_ids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.ReqSessionDetail>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.ReqSessionDetail.Companion)),
                        jsonName = "sessIds",
                        value = bilibili.im.interfaces.v1.ReqSessionDetails::sessIds
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSessionMsg(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val endSeqno: Long = 0L,
    val beginSeqno: Long = 0L,
    val size: Int = 0,
    val order: Int = 0,
    val devId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSessionMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSessionMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSessionMsg by lazy { bilibili.im.interfaces.v1.ReqSessionMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSessionMsg = bilibili.im.interfaces.v1.ReqSessionMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSessionMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSessionMsg",
            messageClass = bilibili.im.interfaces.v1.ReqSessionMsg::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_seqno",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "endSeqno",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::endSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_seqno",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "beginSeqno",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::beginSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "order",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dev_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "devId",
                        value = bilibili.im.interfaces.v1.ReqSessionMsg::devId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSetTop(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val opType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSetTop = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSetTop> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSetTop> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSetTop by lazy { bilibili.im.interfaces.v1.ReqSetTop() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSetTop = bilibili.im.interfaces.v1.ReqSetTop.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSetTop> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSetTop",
            messageClass = bilibili.im.interfaces.v1.ReqSetTop::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqSetTop::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqSetTop::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "op_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "opType",
                        value = bilibili.im.interfaces.v1.ReqSetTop::opType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqShareList(
    val size: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqShareList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqShareList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqShareList> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqShareList by lazy { bilibili.im.interfaces.v1.ReqShareList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqShareList = bilibili.im.interfaces.v1.ReqShareList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqShareList> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqShareList",
            messageClass = bilibili.im.interfaces.v1.ReqShareList::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "size",
                        value = bilibili.im.interfaces.v1.ReqShareList::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqShowClearUnreadUI(
    val unreadType: Int = 0,
    val showUnfollowList: Int = 0,
    val showDustbin: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqShowClearUnreadUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqShowClearUnreadUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqShowClearUnreadUI> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqShowClearUnreadUI by lazy { bilibili.im.interfaces.v1.ReqShowClearUnreadUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqShowClearUnreadUI = bilibili.im.interfaces.v1.ReqShowClearUnreadUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqShowClearUnreadUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqShowClearUnreadUI",
            messageClass = bilibili.im.interfaces.v1.ReqShowClearUnreadUI::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "unreadType",
                        value = bilibili.im.interfaces.v1.ReqShowClearUnreadUI::unreadType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_unfollow_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showUnfollowList",
                        value = bilibili.im.interfaces.v1.ReqShowClearUnreadUI::showUnfollowList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_dustbin",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showDustbin",
                        value = bilibili.im.interfaces.v1.ReqShowClearUnreadUI::showDustbin
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSingleUnread(
    val unreadType: Int = 0,
    val showUnfollowList: Int = 0,
    val uid: Long = 0L,
    val showDustbin: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSingleUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSingleUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSingleUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSingleUnread by lazy { bilibili.im.interfaces.v1.ReqSingleUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSingleUnread = bilibili.im.interfaces.v1.ReqSingleUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSingleUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSingleUnread",
            messageClass = bilibili.im.interfaces.v1.ReqSingleUnread::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "unreadType",
                        value = bilibili.im.interfaces.v1.ReqSingleUnread::unreadType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_unfollow_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showUnfollowList",
                        value = bilibili.im.interfaces.v1.ReqSingleUnread::showUnfollowList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.v1.ReqSingleUnread::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_dustbin",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showDustbin",
                        value = bilibili.im.interfaces.v1.ReqSingleUnread::showDustbin
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSpecificSingleUnread(
    val talkerSessions: List<bilibili.im.interfaces.v1.SimpleSession> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSpecificSingleUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSpecificSingleUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSpecificSingleUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSpecificSingleUnread by lazy { bilibili.im.interfaces.v1.ReqSpecificSingleUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSpecificSingleUnread = bilibili.im.interfaces.v1.ReqSpecificSingleUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSpecificSingleUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSpecificSingleUnread",
            messageClass = bilibili.im.interfaces.v1.ReqSpecificSingleUnread::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_sessions",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.SimpleSession>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.SimpleSession.Companion)),
                        jsonName = "talkerSessions",
                        value = bilibili.im.interfaces.v1.ReqSpecificSingleUnread::talkerSessions
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqSyncAck(
    val clientSeqno: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqSyncAck = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSyncAck> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqSyncAck> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqSyncAck by lazy { bilibili.im.interfaces.v1.ReqSyncAck() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqSyncAck = bilibili.im.interfaces.v1.ReqSyncAck.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqSyncAck> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqSyncAck",
            messageClass = bilibili.im.interfaces.v1.ReqSyncAck::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "client_seqno",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "clientSeqno",
                        value = bilibili.im.interfaces.v1.ReqSyncAck::clientSeqno
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqTotalUnread(
    val unreadType: Int = 0,
    val showUnfollowList: Int = 0,
    val uid: Long = 0L,
    val showDustbin: Int = 0,
    val singleunreadOn: Int = 0,
    val msgfeedOn: Int = 0,
    val sysupOn: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqTotalUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqTotalUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqTotalUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqTotalUnread by lazy { bilibili.im.interfaces.v1.ReqTotalUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqTotalUnread = bilibili.im.interfaces.v1.ReqTotalUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqTotalUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqTotalUnread",
            messageClass = bilibili.im.interfaces.v1.ReqTotalUnread::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "unreadType",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::unreadType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_unfollow_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showUnfollowList",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::showUnfollowList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_dustbin",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "showDustbin",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::showDustbin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "singleunread_on",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "singleunreadOn",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::singleunreadOn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msgfeed_on",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "msgfeedOn",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::msgfeedOn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sysup_on",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sysupOn",
                        value = bilibili.im.interfaces.v1.ReqTotalUnread::sysupOn
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqUpdateAck(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val ackSeqno: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqUpdateAck = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateAck> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqUpdateAck> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqUpdateAck by lazy { bilibili.im.interfaces.v1.ReqUpdateAck() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqUpdateAck = bilibili.im.interfaces.v1.ReqUpdateAck.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateAck> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqUpdateAck",
            messageClass = bilibili.im.interfaces.v1.ReqUpdateAck::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqUpdateAck::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.ReqUpdateAck::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ack_seqno",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "ackSeqno",
                        value = bilibili.im.interfaces.v1.ReqUpdateAck::ackSeqno
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqUpdateIntercept(
    val uid: Long = 0L,
    val talkerId: Long = 0L,
    val status: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqUpdateIntercept = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateIntercept> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqUpdateIntercept> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqUpdateIntercept by lazy { bilibili.im.interfaces.v1.ReqUpdateIntercept() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqUpdateIntercept = bilibili.im.interfaces.v1.ReqUpdateIntercept.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateIntercept> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqUpdateIntercept",
            messageClass = bilibili.im.interfaces.v1.ReqUpdateIntercept::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.v1.ReqUpdateIntercept::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ReqUpdateIntercept::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.im.interfaces.v1.ReqUpdateIntercept::status
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqUpdateTotalUnread(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ReqUpdateTotalUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateTotalUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ReqUpdateTotalUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.ReqUpdateTotalUnread by lazy { bilibili.im.interfaces.v1.ReqUpdateTotalUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ReqUpdateTotalUnread = bilibili.im.interfaces.v1.ReqUpdateTotalUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ReqUpdateTotalUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ReqUpdateTotalUnread",
            messageClass = bilibili.im.interfaces.v1.ReqUpdateTotalUnread::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class RspCloseClearUnreadUI(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspCloseClearUnreadUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspCloseClearUnreadUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspCloseClearUnreadUI> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspCloseClearUnreadUI by lazy { bilibili.im.interfaces.v1.RspCloseClearUnreadUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspCloseClearUnreadUI = bilibili.im.interfaces.v1.RspCloseClearUnreadUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspCloseClearUnreadUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspCloseClearUnreadUI",
            messageClass = bilibili.im.interfaces.v1.RspCloseClearUnreadUI::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class RspGetMsg(
    val msg: List<bilibili.im.type.Msg> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspGetMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspGetMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspGetMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspGetMsg by lazy { bilibili.im.interfaces.v1.RspGetMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspGetMsg = bilibili.im.interfaces.v1.RspGetMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspGetMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspGetMsg",
            messageClass = bilibili.im.interfaces.v1.RspGetMsg::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.Msg>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.Msg.Companion)),
                        jsonName = "msg",
                        value = bilibili.im.interfaces.v1.RspGetMsg::msg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspLiveInfo(
    val liveStatus: Long = 0L,
    val jumpUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspLiveInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspLiveInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspLiveInfo> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspLiveInfo by lazy { bilibili.im.interfaces.v1.RspLiveInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspLiveInfo = bilibili.im.interfaces.v1.RspLiveInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspLiveInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspLiveInfo",
            messageClass = bilibili.im.interfaces.v1.RspLiveInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "liveStatus",
                        value = bilibili.im.interfaces.v1.RspLiveInfo::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpUrl",
                        value = bilibili.im.interfaces.v1.RspLiveInfo::jumpUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspMyGroupUnread(
    val unreadCount: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspMyGroupUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspMyGroupUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspMyGroupUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspMyGroupUnread by lazy { bilibili.im.interfaces.v1.RspMyGroupUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspMyGroupUnread = bilibili.im.interfaces.v1.RspMyGroupUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspMyGroupUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspMyGroupUnread",
            messageClass = bilibili.im.interfaces.v1.RspMyGroupUnread::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread_count",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "unreadCount",
                        value = bilibili.im.interfaces.v1.RspMyGroupUnread::unreadCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspRelationSync(
    val full: Int = 0,
    val relationLogs: List<bilibili.im.type.RelationLog> = emptyList(),
    val friendList: List<bilibili.im.type.FriendRelation> = emptyList(),
    val serverRelationOplogSeqno: Long = 0L,
    val groupList: List<bilibili.im.type.GroupRelation> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspRelationSync = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspRelationSync> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspRelationSync> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspRelationSync by lazy { bilibili.im.interfaces.v1.RspRelationSync() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspRelationSync = bilibili.im.interfaces.v1.RspRelationSync.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspRelationSync> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspRelationSync",
            messageClass = bilibili.im.interfaces.v1.RspRelationSync::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "full",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "full",
                        value = bilibili.im.interfaces.v1.RspRelationSync::full
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation_logs",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.RelationLog>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.RelationLog.Companion)),
                        jsonName = "relationLogs",
                        value = bilibili.im.interfaces.v1.RspRelationSync::relationLogs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "friend_list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.FriendRelation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.FriendRelation.Companion)),
                        jsonName = "friendList",
                        value = bilibili.im.interfaces.v1.RspRelationSync::friendList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "server_relation_oplog_seqno",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "serverRelationOplogSeqno",
                        value = bilibili.im.interfaces.v1.RspRelationSync::serverRelationOplogSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_list",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.GroupRelation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.GroupRelation.Companion)),
                        jsonName = "groupList",
                        value = bilibili.im.interfaces.v1.RspRelationSync::groupList
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSendMsg(
    val msgKey: Long = 0L,
    val eInfos: List<bilibili.im.interfaces.v1.EmotionInfo> = emptyList(),
    val msgContent: String = "",
    val keyHitInfos: bilibili.im.type.KeyHitInfos? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSendMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSendMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSendMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSendMsg by lazy { bilibili.im.interfaces.v1.RspSendMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSendMsg = bilibili.im.interfaces.v1.RspSendMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSendMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSendMsg",
            messageClass = bilibili.im.interfaces.v1.RspSendMsg::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_key",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "msgKey",
                        value = bilibili.im.interfaces.v1.RspSendMsg::msgKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "e_infos",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.EmotionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.EmotionInfo.Companion)),
                        jsonName = "eInfos",
                        value = bilibili.im.interfaces.v1.RspSendMsg::eInfos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "msgContent",
                        value = bilibili.im.interfaces.v1.RspSendMsg::msgContent
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key_hit_infos",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.KeyHitInfos.Companion),
                        jsonName = "keyHitInfos",
                        value = bilibili.im.interfaces.v1.RspSendMsg::keyHitInfos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSessionDetails(
    val sessInfos: List<bilibili.im.type.SessionInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSessionDetails = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessionDetails> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSessionDetails> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSessionDetails by lazy { bilibili.im.interfaces.v1.RspSessionDetails() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSessionDetails = bilibili.im.interfaces.v1.RspSessionDetails.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessionDetails> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSessionDetails",
            messageClass = bilibili.im.interfaces.v1.RspSessionDetails::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sess_infos",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.SessionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.SessionInfo.Companion)),
                        jsonName = "sessInfos",
                        value = bilibili.im.interfaces.v1.RspSessionDetails::sessInfos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSessionMsg(
    val messages: List<bilibili.im.type.Msg> = emptyList(),
    val hasMore: Int = 0,
    val minSeqno: Long = 0L,
    val maxSeqno: Long = 0L,
    val eInfos: List<bilibili.im.interfaces.v1.EmotionInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSessionMsg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessionMsg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSessionMsg> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSessionMsg by lazy { bilibili.im.interfaces.v1.RspSessionMsg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSessionMsg = bilibili.im.interfaces.v1.RspSessionMsg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessionMsg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSessionMsg",
            messageClass = bilibili.im.interfaces.v1.RspSessionMsg::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "messages",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.Msg>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.Msg.Companion)),
                        jsonName = "messages",
                        value = bilibili.im.interfaces.v1.RspSessionMsg::messages
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "hasMore",
                        value = bilibili.im.interfaces.v1.RspSessionMsg::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min_seqno",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "minSeqno",
                        value = bilibili.im.interfaces.v1.RspSessionMsg::minSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_seqno",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "maxSeqno",
                        value = bilibili.im.interfaces.v1.RspSessionMsg::maxSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "e_infos",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.EmotionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.EmotionInfo.Companion)),
                        jsonName = "eInfos",
                        value = bilibili.im.interfaces.v1.RspSessionMsg::eInfos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSessions(
    val sessionList: List<bilibili.im.type.SessionInfo> = emptyList(),
    val hasMore: Int = 0,
    val antiDisturbCleaning: Boolean = false,
    val isAddressListEmpty: Int = 0,
    val systemMsg: Map<Int, Long> = emptyMap(),
    val showLevel: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSessions = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessions> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSessions> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSessions by lazy { bilibili.im.interfaces.v1.RspSessions() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSessions = bilibili.im.interfaces.v1.RspSessions.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessions> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSessions",
            messageClass = bilibili.im.interfaces.v1.RspSessions::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.SessionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.SessionInfo.Companion)),
                        jsonName = "sessionList",
                        value = bilibili.im.interfaces.v1.RspSessions::sessionList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "hasMore",
                        value = bilibili.im.interfaces.v1.RspSessions::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "anti_disturb_cleaning",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "antiDisturbCleaning",
                        value = bilibili.im.interfaces.v1.RspSessions::antiDisturbCleaning
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_address_list_empty",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isAddressListEmpty",
                        value = bilibili.im.interfaces.v1.RspSessions::isAddressListEmpty
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "system_msg",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Map<Int, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "systemMsg",
                        value = bilibili.im.interfaces.v1.RspSessions::systemMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_level",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showLevel",
                        value = bilibili.im.interfaces.v1.RspSessions::showLevel
                    )
                )
            }
        )
    }

    public data class SystemMsgEntry(
        override val key: Int = 0,
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry> {
            public val defaultInstance: bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry by lazy { bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry = bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.im.interface.v1.RspSessions.SystemMsgEntry",
                messageClass = bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class RspShareList(
    val sessionList: List<bilibili.im.interfaces.v1.ShareSessionInfo> = emptyList(),
    val isAddressListEmpty: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspShareList = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspShareList> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspShareList> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspShareList by lazy { bilibili.im.interfaces.v1.RspShareList() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspShareList = bilibili.im.interfaces.v1.RspShareList.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspShareList> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspShareList",
            messageClass = bilibili.im.interfaces.v1.RspShareList::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.v1.ShareSessionInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.ShareSessionInfo.Companion)),
                        jsonName = "sessionList",
                        value = bilibili.im.interfaces.v1.RspShareList::sessionList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "IsAddressListEmpty",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "IsAddressListEmpty",
                        value = bilibili.im.interfaces.v1.RspShareList::isAddressListEmpty
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspShowClearUnreadUI(
    val display: Boolean = false,
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspShowClearUnreadUI = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspShowClearUnreadUI> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspShowClearUnreadUI> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspShowClearUnreadUI by lazy { bilibili.im.interfaces.v1.RspShowClearUnreadUI() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspShowClearUnreadUI = bilibili.im.interfaces.v1.RspShowClearUnreadUI.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspShowClearUnreadUI> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspShowClearUnreadUI",
            messageClass = bilibili.im.interfaces.v1.RspShowClearUnreadUI::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "display",
                        value = bilibili.im.interfaces.v1.RspShowClearUnreadUI::display
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.im.interfaces.v1.RspShowClearUnreadUI::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSingleUnread(
    val unfollowUnread: Long = 0L,
    val followUnread: Long = 0L,
    val unfollowPushMsg: Int = 0,
    val dustbinPushMsg: Int = 0,
    val dustbinUnread: Long = 0L,
    val bizMsgUnfollowUnread: Long = 0L,
    val bizMsgFollowUnread: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSingleUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSingleUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSingleUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSingleUnread by lazy { bilibili.im.interfaces.v1.RspSingleUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSingleUnread = bilibili.im.interfaces.v1.RspSingleUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSingleUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSingleUnread",
            messageClass = bilibili.im.interfaces.v1.RspSingleUnread::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow_unread",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "unfollowUnread",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::unfollowUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_unread",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "followUnread",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::followUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow_push_msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "unfollowPushMsg",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::unfollowPushMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dustbin_push_msg",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dustbinPushMsg",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::dustbinPushMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dustbin_unread",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dustbinUnread",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::dustbinUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_msg_unfollow_unread",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizMsgUnfollowUnread",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::bizMsgUnfollowUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_msg_follow_unread",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizMsgFollowUnread",
                        value = bilibili.im.interfaces.v1.RspSingleUnread::bizMsgFollowUnread
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspSpecificSingleUnread(
    val talkerUnreadCnt: Map<Long, Long> = emptyMap(),
    val allUnreadCnt: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSpecificSingleUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSpecificSingleUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSpecificSingleUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSpecificSingleUnread by lazy { bilibili.im.interfaces.v1.RspSpecificSingleUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSpecificSingleUnread = bilibili.im.interfaces.v1.RspSpecificSingleUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSpecificSingleUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSpecificSingleUnread",
            messageClass = bilibili.im.interfaces.v1.RspSpecificSingleUnread::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talkerUnreadCnt",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<Long, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.UInt64(), valueType = pbandk.FieldDescriptor.Type.Primitive.UInt64()),
                        jsonName = "talkerUnreadCnt",
                        value = bilibili.im.interfaces.v1.RspSpecificSingleUnread::talkerUnreadCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allUnreadCnt",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "allUnreadCnt",
                        value = bilibili.im.interfaces.v1.RspSpecificSingleUnread::allUnreadCnt
                    )
                )
            }
        )
    }

    public data class TalkerUnreadCntEntry(
        override val key: Long = 0L,
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Long, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry> {
            public val defaultInstance: bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry by lazy { bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry = bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.im.interface.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry",
                messageClass = bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                            jsonName = "key",
                            value = bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                            jsonName = "value",
                            value = bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class RspSyncAck(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspSyncAck = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSyncAck> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspSyncAck> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspSyncAck by lazy { bilibili.im.interfaces.v1.RspSyncAck() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspSyncAck = bilibili.im.interfaces.v1.RspSyncAck.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspSyncAck> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspSyncAck",
            messageClass = bilibili.im.interfaces.v1.RspSyncAck::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class RspTotalUnread(
    val sessionSingleUnread: bilibili.im.interfaces.v1.SessionSingleUnreadRsp? = null,
    val msgFeedUnread: bilibili.im.interfaces.v1.MsgFeedUnreadRsp? = null,
    val sysMsgInterfaceLastMsg: bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp? = null,
    val totalUnread: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspTotalUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspTotalUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspTotalUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspTotalUnread by lazy { bilibili.im.interfaces.v1.RspTotalUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspTotalUnread = bilibili.im.interfaces.v1.RspTotalUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspTotalUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspTotalUnread",
            messageClass = bilibili.im.interfaces.v1.RspTotalUnread::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_single_unread",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.SessionSingleUnreadRsp.Companion),
                        jsonName = "sessionSingleUnread",
                        value = bilibili.im.interfaces.v1.RspTotalUnread::sessionSingleUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_feed_unread",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.MsgFeedUnreadRsp.Companion),
                        jsonName = "msgFeedUnread",
                        value = bilibili.im.interfaces.v1.RspTotalUnread::msgFeedUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sys_msg_interface_last_msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp.Companion),
                        jsonName = "sysMsgInterfaceLastMsg",
                        value = bilibili.im.interfaces.v1.RspTotalUnread::sysMsgInterfaceLastMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_unread",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "totalUnread",
                        value = bilibili.im.interfaces.v1.RspTotalUnread::totalUnread
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspUpdateTotalUnread(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.RspUpdateTotalUnread = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspUpdateTotalUnread> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.RspUpdateTotalUnread> {
        public val defaultInstance: bilibili.im.interfaces.v1.RspUpdateTotalUnread by lazy { bilibili.im.interfaces.v1.RspUpdateTotalUnread() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.RspUpdateTotalUnread = bilibili.im.interfaces.v1.RspUpdateTotalUnread.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.RspUpdateTotalUnread> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.RspUpdateTotalUnread",
            messageClass = bilibili.im.interfaces.v1.RspUpdateTotalUnread::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class SessionSingleUnreadRsp(
    val unfollowUnread: Long = 0L,
    val followUnread: Long = 0L,
    val unfollowPushMsg: Int = 0,
    val dustbinPushMsg: Int = 0,
    val dustbinUnread: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.SessionSingleUnreadRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SessionSingleUnreadRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.SessionSingleUnreadRsp> {
        public val defaultInstance: bilibili.im.interfaces.v1.SessionSingleUnreadRsp by lazy { bilibili.im.interfaces.v1.SessionSingleUnreadRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.SessionSingleUnreadRsp = bilibili.im.interfaces.v1.SessionSingleUnreadRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SessionSingleUnreadRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.SessionSingleUnreadRsp",
            messageClass = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow_unread",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "unfollowUnread",
                        value = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::unfollowUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "follow_unread",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "followUnread",
                        value = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::followUnread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unfollow_push_msg",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "unfollowPushMsg",
                        value = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::unfollowPushMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dustbin_push_msg",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "dustbinPushMsg",
                        value = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::dustbinPushMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dustbin_unread",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dustbinUnread",
                        value = bilibili.im.interfaces.v1.SessionSingleUnreadRsp::dustbinUnread
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ShareSessionInfo(
    val talkerId: Long = 0L,
    val talkerUname: String = "",
    val talkerIcon: String = "",
    val officialType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.ShareSessionInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ShareSessionInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.ShareSessionInfo> {
        public val defaultInstance: bilibili.im.interfaces.v1.ShareSessionInfo by lazy { bilibili.im.interfaces.v1.ShareSessionInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.ShareSessionInfo = bilibili.im.interfaces.v1.ShareSessionInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.ShareSessionInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.ShareSessionInfo",
            messageClass = bilibili.im.interfaces.v1.ShareSessionInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.ShareSessionInfo::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_uname",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "talkerUname",
                        value = bilibili.im.interfaces.v1.ShareSessionInfo::talkerUname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "talkerIcon",
                        value = bilibili.im.interfaces.v1.ShareSessionInfo::talkerIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialType",
                        value = bilibili.im.interfaces.v1.ShareSessionInfo::officialType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SimpleSession(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.SimpleSession = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SimpleSession> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.SimpleSession> {
        public val defaultInstance: bilibili.im.interfaces.v1.SimpleSession by lazy { bilibili.im.interfaces.v1.SimpleSession() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.SimpleSession = bilibili.im.interfaces.v1.SimpleSession.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SimpleSession> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.SimpleSession",
            messageClass = bilibili.im.interfaces.v1.SimpleSession::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.interfaces.v1.SimpleSession::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.interfaces.v1.SimpleSession::sessionType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SysMsgInterfaceLastMsgRsp(
    val unread: Int = 0,
    val title: String = "",
    val time: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp> {
        public val defaultInstance: bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp by lazy { bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.v1.SysMsgInterfaceLastMsgRsp",
            messageClass = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "unread",
                        value = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp::unread
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "time",
                        value = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp::time
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForDummyReq")
public fun DummyReq?.orDefault(): bilibili.im.interfaces.v1.DummyReq = this ?: DummyReq.defaultInstance

private fun DummyReq.protoMergeImpl(plus: pbandk.Message?): DummyReq = (plus as? DummyReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DummyReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DummyReq {
    var idl = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> idl = _fieldValue as Int
        }
    }

    return DummyReq(idl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDummyRsp")
public fun DummyRsp?.orDefault(): bilibili.im.interfaces.v1.DummyRsp = this ?: DummyRsp.defaultInstance

private fun DummyRsp.protoMergeImpl(plus: pbandk.Message?): DummyRsp = (plus as? DummyRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DummyRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DummyRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return DummyRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEmotionInfo")
public fun EmotionInfo?.orDefault(): bilibili.im.interfaces.v1.EmotionInfo = this ?: EmotionInfo.defaultInstance

private fun EmotionInfo.protoMergeImpl(plus: pbandk.Message?): EmotionInfo = (plus as? EmotionInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EmotionInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EmotionInfo {
    var text = ""
    var url = ""
    var size = 0
    var gifUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> size = _fieldValue as Int
            4 -> gifUrl = _fieldValue as String
        }
    }

    return EmotionInfo(text, url, size, gifUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMsgDetail")
public fun MsgDetail?.orDefault(): bilibili.im.interfaces.v1.MsgDetail = this ?: MsgDetail.defaultInstance

private fun MsgDetail.protoMergeImpl(plus: pbandk.Message?): MsgDetail = (plus as? MsgDetail)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MsgDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MsgDetail {
    var msgKey = 0L
    var seqno = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> msgKey = _fieldValue as Long
            2 -> seqno = _fieldValue as Long
        }
    }

    return MsgDetail(msgKey, seqno, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMsgFeedUnreadRsp")
public fun MsgFeedUnreadRsp?.orDefault(): bilibili.im.interfaces.v1.MsgFeedUnreadRsp = this ?: MsgFeedUnreadRsp.defaultInstance

private fun MsgFeedUnreadRsp.protoMergeImpl(plus: pbandk.Message?): MsgFeedUnreadRsp = (plus as? MsgFeedUnreadRsp)?.let {
    it.copy(
        unread = unread + plus.unread,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MsgFeedUnreadRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MsgFeedUnreadRsp {
    var unread: pbandk.MessageMap.Builder<String, Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unread = (unread ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Long>> }
        }
    }

    return MsgFeedUnreadRsp(pbandk.MessageMap.Builder.fixed(unread), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMsgFeedUnreadRspUnreadEntry")
public fun MsgFeedUnreadRsp.UnreadEntry?.orDefault(): bilibili.im.interfaces.v1.MsgFeedUnreadRsp.UnreadEntry = this ?: MsgFeedUnreadRsp.UnreadEntry.defaultInstance

private fun MsgFeedUnreadRsp.UnreadEntry.protoMergeImpl(plus: pbandk.Message?): MsgFeedUnreadRsp.UnreadEntry = (plus as? MsgFeedUnreadRsp.UnreadEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MsgFeedUnreadRsp.UnreadEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MsgFeedUnreadRsp.UnreadEntry {
    var key = ""
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Long
        }
    }

    return MsgFeedUnreadRsp.UnreadEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqAckAssisMsg")
public fun ReqAckAssisMsg?.orDefault(): bilibili.im.interfaces.v1.ReqAckAssisMsg = this ?: ReqAckAssisMsg.defaultInstance

private fun ReqAckAssisMsg.protoMergeImpl(plus: pbandk.Message?): ReqAckAssisMsg = (plus as? ReqAckAssisMsg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqAckAssisMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqAckAssisMsg {
    var ackSeqno = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ackSeqno = _fieldValue as Long
        }
    }

    return ReqAckAssisMsg(ackSeqno, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqAckSessions")
public fun ReqAckSessions?.orDefault(): bilibili.im.interfaces.v1.ReqAckSessions = this ?: ReqAckSessions.defaultInstance

private fun ReqAckSessions.protoMergeImpl(plus: pbandk.Message?): ReqAckSessions = (plus as? ReqAckSessions)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqAckSessions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqAckSessions {
    var beginTs = 0L
    var endTs = 0
    var size = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> beginTs = _fieldValue as Long
            2 -> endTs = _fieldValue as Int
            3 -> size = _fieldValue as Int
        }
    }

    return ReqAckSessions(beginTs, endTs, size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqBatRmSess")
public fun ReqBatRmSess?.orDefault(): bilibili.im.interfaces.v1.ReqBatRmSess = this ?: ReqBatRmSess.defaultInstance

private fun ReqBatRmSess.protoMergeImpl(plus: pbandk.Message?): ReqBatRmSess = (plus as? ReqBatRmSess)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqBatRmSess.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqBatRmSess {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ReqBatRmSess(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqCloseClearUnreadUI")
public fun ReqCloseClearUnreadUI?.orDefault(): bilibili.im.interfaces.v1.ReqCloseClearUnreadUI = this ?: ReqCloseClearUnreadUI.defaultInstance

private fun ReqCloseClearUnreadUI.protoMergeImpl(plus: pbandk.Message?): ReqCloseClearUnreadUI = (plus as? ReqCloseClearUnreadUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqCloseClearUnreadUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqCloseClearUnreadUI {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ReqCloseClearUnreadUI(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqGetMsg")
public fun ReqGetMsg?.orDefault(): bilibili.im.interfaces.v1.ReqGetMsg = this ?: ReqGetMsg.defaultInstance

private fun ReqGetMsg.protoMergeImpl(plus: pbandk.Message?): ReqGetMsg = (plus as? ReqGetMsg)?.let {
    it.copy(
        msgDetail = msgDetail + plus.msgDetail,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqGetMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqGetMsg {
    var talkerId = 0L
    var sessionType = 0
    var msgDetail: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.MsgDetail>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> msgDetail = (msgDetail ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.MsgDetail> }
        }
    }

    return ReqGetMsg(talkerId, sessionType, pbandk.ListWithSize.Builder.fixed(msgDetail), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqGetSessions")
public fun ReqGetSessions?.orDefault(): bilibili.im.interfaces.v1.ReqGetSessions = this ?: ReqGetSessions.defaultInstance

private fun ReqGetSessions.protoMergeImpl(plus: pbandk.Message?): ReqGetSessions = (plus as? ReqGetSessions)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqGetSessions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqGetSessions {
    var beginTs = 0L
    var endTs = 0L
    var size = 0
    var sessionType = 0
    var unfollowFold = 0
    var groupFold = 0
    var sortRule = 0
    var teenagerMode = 0
    var lessonsMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> beginTs = _fieldValue as Long
            2 -> endTs = _fieldValue as Long
            3 -> size = _fieldValue as Int
            4 -> sessionType = _fieldValue as Int
            5 -> unfollowFold = _fieldValue as Int
            6 -> groupFold = _fieldValue as Int
            7 -> sortRule = _fieldValue as Int
            8 -> teenagerMode = _fieldValue as Int
            9 -> lessonsMode = _fieldValue as Int
        }
    }

    return ReqGetSessions(beginTs, endTs, size, sessionType,
        unfollowFold, groupFold, sortRule, teenagerMode,
        lessonsMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqGetSpecificSessions")
public fun ReqGetSpecificSessions?.orDefault(): bilibili.im.interfaces.v1.ReqGetSpecificSessions = this ?: ReqGetSpecificSessions.defaultInstance

private fun ReqGetSpecificSessions.protoMergeImpl(plus: pbandk.Message?): ReqGetSpecificSessions = (plus as? ReqGetSpecificSessions)?.let {
    it.copy(
        talkerSessions = talkerSessions + plus.talkerSessions,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqGetSpecificSessions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqGetSpecificSessions {
    var talkerSessions: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.SimpleSession>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerSessions = (talkerSessions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.SimpleSession> }
        }
    }

    return ReqGetSpecificSessions(pbandk.ListWithSize.Builder.fixed(talkerSessions), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqGroupAssisMsg")
public fun ReqGroupAssisMsg?.orDefault(): bilibili.im.interfaces.v1.ReqGroupAssisMsg = this ?: ReqGroupAssisMsg.defaultInstance

private fun ReqGroupAssisMsg.protoMergeImpl(plus: pbandk.Message?): ReqGroupAssisMsg = (plus as? ReqGroupAssisMsg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqGroupAssisMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqGroupAssisMsg {
    var clientSeqno = 0L
    var size = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> clientSeqno = _fieldValue as Long
            2 -> size = _fieldValue as Int
        }
    }

    return ReqGroupAssisMsg(clientSeqno, size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqLiveInfo")
public fun ReqLiveInfo?.orDefault(): bilibili.im.interfaces.v1.ReqLiveInfo = this ?: ReqLiveInfo.defaultInstance

private fun ReqLiveInfo.protoMergeImpl(plus: pbandk.Message?): ReqLiveInfo = (plus as? ReqLiveInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqLiveInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqLiveInfo {
    var uid = 0L
    var talkerId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> talkerId = _fieldValue as Long
        }
    }

    return ReqLiveInfo(uid, talkerId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqNewSessions")
public fun ReqNewSessions?.orDefault(): bilibili.im.interfaces.v1.ReqNewSessions = this ?: ReqNewSessions.defaultInstance

private fun ReqNewSessions.protoMergeImpl(plus: pbandk.Message?): ReqNewSessions = (plus as? ReqNewSessions)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqNewSessions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqNewSessions {
    var beginTs = 0L
    var size = 0
    var teenagerMode = 0
    var lessonsMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> beginTs = _fieldValue as Long
            2 -> size = _fieldValue as Int
            3 -> teenagerMode = _fieldValue as Int
            4 -> lessonsMode = _fieldValue as Int
        }
    }

    return ReqNewSessions(beginTs, size, teenagerMode, lessonsMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqRelationSync")
public fun ReqRelationSync?.orDefault(): bilibili.im.interfaces.v1.ReqRelationSync = this ?: ReqRelationSync.defaultInstance

private fun ReqRelationSync.protoMergeImpl(plus: pbandk.Message?): ReqRelationSync = (plus as? ReqRelationSync)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqRelationSync.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqRelationSync {
    var clientRelationOplogSeqno = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> clientRelationOplogSeqno = _fieldValue as Long
        }
    }

    return ReqRelationSync(clientRelationOplogSeqno, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqRemoveSession")
public fun ReqRemoveSession?.orDefault(): bilibili.im.interfaces.v1.ReqRemoveSession = this ?: ReqRemoveSession.defaultInstance

private fun ReqRemoveSession.protoMergeImpl(plus: pbandk.Message?): ReqRemoveSession = (plus as? ReqRemoveSession)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqRemoveSession.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqRemoveSession {
    var talkerId = 0L
    var sessionType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
        }
    }

    return ReqRemoveSession(talkerId, sessionType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSendMsg")
public fun ReqSendMsg?.orDefault(): bilibili.im.interfaces.v1.ReqSendMsg = this ?: ReqSendMsg.defaultInstance

private fun ReqSendMsg.protoMergeImpl(plus: pbandk.Message?): ReqSendMsg = (plus as? ReqSendMsg)?.let {
    it.copy(
        msg = msg?.plus(plus.msg) ?: plus.msg,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSendMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSendMsg {
    var msg: bilibili.im.type.Msg? = null
    var cookie = ""
    var cookie2 = ""
    var errorCode = 0
    var devId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> msg = _fieldValue as bilibili.im.type.Msg
            2 -> cookie = _fieldValue as String
            3 -> cookie2 = _fieldValue as String
            4 -> errorCode = _fieldValue as Int
            5 -> devId = _fieldValue as String
        }
    }

    return ReqSendMsg(msg, cookie, cookie2, errorCode,
        devId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSessionDetail")
public fun ReqSessionDetail?.orDefault(): bilibili.im.interfaces.v1.ReqSessionDetail = this ?: ReqSessionDetail.defaultInstance

private fun ReqSessionDetail.protoMergeImpl(plus: pbandk.Message?): ReqSessionDetail = (plus as? ReqSessionDetail)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSessionDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSessionDetail {
    var talkerId = 0L
    var sessionType = 0
    var uid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> uid = _fieldValue as Long
        }
    }

    return ReqSessionDetail(talkerId, sessionType, uid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSessionDetails")
public fun ReqSessionDetails?.orDefault(): bilibili.im.interfaces.v1.ReqSessionDetails = this ?: ReqSessionDetails.defaultInstance

private fun ReqSessionDetails.protoMergeImpl(plus: pbandk.Message?): ReqSessionDetails = (plus as? ReqSessionDetails)?.let {
    it.copy(
        sessIds = sessIds + plus.sessIds,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSessionDetails.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSessionDetails {
    var sessIds: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.ReqSessionDetail>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessIds = (sessIds ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.ReqSessionDetail> }
        }
    }

    return ReqSessionDetails(pbandk.ListWithSize.Builder.fixed(sessIds), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSessionMsg")
public fun ReqSessionMsg?.orDefault(): bilibili.im.interfaces.v1.ReqSessionMsg = this ?: ReqSessionMsg.defaultInstance

private fun ReqSessionMsg.protoMergeImpl(plus: pbandk.Message?): ReqSessionMsg = (plus as? ReqSessionMsg)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSessionMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSessionMsg {
    var talkerId = 0L
    var sessionType = 0
    var endSeqno = 0L
    var beginSeqno = 0L
    var size = 0
    var order = 0
    var devId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> endSeqno = _fieldValue as Long
            4 -> beginSeqno = _fieldValue as Long
            5 -> size = _fieldValue as Int
            6 -> order = _fieldValue as Int
            7 -> devId = _fieldValue as String
        }
    }

    return ReqSessionMsg(talkerId, sessionType, endSeqno, beginSeqno,
        size, order, devId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSetTop")
public fun ReqSetTop?.orDefault(): bilibili.im.interfaces.v1.ReqSetTop = this ?: ReqSetTop.defaultInstance

private fun ReqSetTop.protoMergeImpl(plus: pbandk.Message?): ReqSetTop = (plus as? ReqSetTop)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSetTop.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSetTop {
    var talkerId = 0L
    var sessionType = 0
    var opType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> opType = _fieldValue as Int
        }
    }

    return ReqSetTop(talkerId, sessionType, opType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqShareList")
public fun ReqShareList?.orDefault(): bilibili.im.interfaces.v1.ReqShareList = this ?: ReqShareList.defaultInstance

private fun ReqShareList.protoMergeImpl(plus: pbandk.Message?): ReqShareList = (plus as? ReqShareList)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqShareList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqShareList {
    var size = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> size = _fieldValue as Int
        }
    }

    return ReqShareList(size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqShowClearUnreadUI")
public fun ReqShowClearUnreadUI?.orDefault(): bilibili.im.interfaces.v1.ReqShowClearUnreadUI = this ?: ReqShowClearUnreadUI.defaultInstance

private fun ReqShowClearUnreadUI.protoMergeImpl(plus: pbandk.Message?): ReqShowClearUnreadUI = (plus as? ReqShowClearUnreadUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqShowClearUnreadUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqShowClearUnreadUI {
    var unreadType = 0
    var showUnfollowList = 0
    var showDustbin = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unreadType = _fieldValue as Int
            2 -> showUnfollowList = _fieldValue as Int
            4 -> showDustbin = _fieldValue as Int
        }
    }

    return ReqShowClearUnreadUI(unreadType, showUnfollowList, showDustbin, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSingleUnread")
public fun ReqSingleUnread?.orDefault(): bilibili.im.interfaces.v1.ReqSingleUnread = this ?: ReqSingleUnread.defaultInstance

private fun ReqSingleUnread.protoMergeImpl(plus: pbandk.Message?): ReqSingleUnread = (plus as? ReqSingleUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSingleUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSingleUnread {
    var unreadType = 0
    var showUnfollowList = 0
    var uid = 0L
    var showDustbin = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unreadType = _fieldValue as Int
            2 -> showUnfollowList = _fieldValue as Int
            3 -> uid = _fieldValue as Long
            4 -> showDustbin = _fieldValue as Int
        }
    }

    return ReqSingleUnread(unreadType, showUnfollowList, uid, showDustbin, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSpecificSingleUnread")
public fun ReqSpecificSingleUnread?.orDefault(): bilibili.im.interfaces.v1.ReqSpecificSingleUnread = this ?: ReqSpecificSingleUnread.defaultInstance

private fun ReqSpecificSingleUnread.protoMergeImpl(plus: pbandk.Message?): ReqSpecificSingleUnread = (plus as? ReqSpecificSingleUnread)?.let {
    it.copy(
        talkerSessions = talkerSessions + plus.talkerSessions,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSpecificSingleUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSpecificSingleUnread {
    var talkerSessions: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.SimpleSession>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerSessions = (talkerSessions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.SimpleSession> }
        }
    }

    return ReqSpecificSingleUnread(pbandk.ListWithSize.Builder.fixed(talkerSessions), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqSyncAck")
public fun ReqSyncAck?.orDefault(): bilibili.im.interfaces.v1.ReqSyncAck = this ?: ReqSyncAck.defaultInstance

private fun ReqSyncAck.protoMergeImpl(plus: pbandk.Message?): ReqSyncAck = (plus as? ReqSyncAck)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqSyncAck.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqSyncAck {
    var clientSeqno = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> clientSeqno = _fieldValue as Long
        }
    }

    return ReqSyncAck(clientSeqno, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqTotalUnread")
public fun ReqTotalUnread?.orDefault(): bilibili.im.interfaces.v1.ReqTotalUnread = this ?: ReqTotalUnread.defaultInstance

private fun ReqTotalUnread.protoMergeImpl(plus: pbandk.Message?): ReqTotalUnread = (plus as? ReqTotalUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqTotalUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqTotalUnread {
    var unreadType = 0
    var showUnfollowList = 0
    var uid = 0L
    var showDustbin = 0
    var singleunreadOn = 0
    var msgfeedOn = 0
    var sysupOn = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unreadType = _fieldValue as Int
            2 -> showUnfollowList = _fieldValue as Int
            3 -> uid = _fieldValue as Long
            4 -> showDustbin = _fieldValue as Int
            5 -> singleunreadOn = _fieldValue as Int
            6 -> msgfeedOn = _fieldValue as Int
            7 -> sysupOn = _fieldValue as Int
        }
    }

    return ReqTotalUnread(unreadType, showUnfollowList, uid, showDustbin,
        singleunreadOn, msgfeedOn, sysupOn, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqUpdateAck")
public fun ReqUpdateAck?.orDefault(): bilibili.im.interfaces.v1.ReqUpdateAck = this ?: ReqUpdateAck.defaultInstance

private fun ReqUpdateAck.protoMergeImpl(plus: pbandk.Message?): ReqUpdateAck = (plus as? ReqUpdateAck)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqUpdateAck.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqUpdateAck {
    var talkerId = 0L
    var sessionType = 0
    var ackSeqno = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> ackSeqno = _fieldValue as Long
        }
    }

    return ReqUpdateAck(talkerId, sessionType, ackSeqno, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqUpdateIntercept")
public fun ReqUpdateIntercept?.orDefault(): bilibili.im.interfaces.v1.ReqUpdateIntercept = this ?: ReqUpdateIntercept.defaultInstance

private fun ReqUpdateIntercept.protoMergeImpl(plus: pbandk.Message?): ReqUpdateIntercept = (plus as? ReqUpdateIntercept)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqUpdateIntercept.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqUpdateIntercept {
    var uid = 0L
    var talkerId = 0L
    var status = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> talkerId = _fieldValue as Long
            3 -> status = _fieldValue as Int
        }
    }

    return ReqUpdateIntercept(uid, talkerId, status, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqUpdateTotalUnread")
public fun ReqUpdateTotalUnread?.orDefault(): bilibili.im.interfaces.v1.ReqUpdateTotalUnread = this ?: ReqUpdateTotalUnread.defaultInstance

private fun ReqUpdateTotalUnread.protoMergeImpl(plus: pbandk.Message?): ReqUpdateTotalUnread = (plus as? ReqUpdateTotalUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqUpdateTotalUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqUpdateTotalUnread {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ReqUpdateTotalUnread(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspCloseClearUnreadUI")
public fun RspCloseClearUnreadUI?.orDefault(): bilibili.im.interfaces.v1.RspCloseClearUnreadUI = this ?: RspCloseClearUnreadUI.defaultInstance

private fun RspCloseClearUnreadUI.protoMergeImpl(plus: pbandk.Message?): RspCloseClearUnreadUI = (plus as? RspCloseClearUnreadUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspCloseClearUnreadUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspCloseClearUnreadUI {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return RspCloseClearUnreadUI(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspGetMsg")
public fun RspGetMsg?.orDefault(): bilibili.im.interfaces.v1.RspGetMsg = this ?: RspGetMsg.defaultInstance

private fun RspGetMsg.protoMergeImpl(plus: pbandk.Message?): RspGetMsg = (plus as? RspGetMsg)?.let {
    it.copy(
        msg = msg + plus.msg,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspGetMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspGetMsg {
    var msg: pbandk.ListWithSize.Builder<bilibili.im.type.Msg>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> msg = (msg ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.Msg> }
        }
    }

    return RspGetMsg(pbandk.ListWithSize.Builder.fixed(msg), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspLiveInfo")
public fun RspLiveInfo?.orDefault(): bilibili.im.interfaces.v1.RspLiveInfo = this ?: RspLiveInfo.defaultInstance

private fun RspLiveInfo.protoMergeImpl(plus: pbandk.Message?): RspLiveInfo = (plus as? RspLiveInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspLiveInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspLiveInfo {
    var liveStatus = 0L
    var jumpUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> liveStatus = _fieldValue as Long
            2 -> jumpUrl = _fieldValue as String
        }
    }

    return RspLiveInfo(liveStatus, jumpUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspMyGroupUnread")
public fun RspMyGroupUnread?.orDefault(): bilibili.im.interfaces.v1.RspMyGroupUnread = this ?: RspMyGroupUnread.defaultInstance

private fun RspMyGroupUnread.protoMergeImpl(plus: pbandk.Message?): RspMyGroupUnread = (plus as? RspMyGroupUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspMyGroupUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspMyGroupUnread {
    var unreadCount = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unreadCount = _fieldValue as Int
        }
    }

    return RspMyGroupUnread(unreadCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspRelationSync")
public fun RspRelationSync?.orDefault(): bilibili.im.interfaces.v1.RspRelationSync = this ?: RspRelationSync.defaultInstance

private fun RspRelationSync.protoMergeImpl(plus: pbandk.Message?): RspRelationSync = (plus as? RspRelationSync)?.let {
    it.copy(
        relationLogs = relationLogs + plus.relationLogs,
        friendList = friendList + plus.friendList,
        groupList = groupList + plus.groupList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspRelationSync.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspRelationSync {
    var full = 0
    var relationLogs: pbandk.ListWithSize.Builder<bilibili.im.type.RelationLog>? = null
    var friendList: pbandk.ListWithSize.Builder<bilibili.im.type.FriendRelation>? = null
    var serverRelationOplogSeqno = 0L
    var groupList: pbandk.ListWithSize.Builder<bilibili.im.type.GroupRelation>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> full = _fieldValue as Int
            2 -> relationLogs = (relationLogs ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.RelationLog> }
            3 -> friendList = (friendList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.FriendRelation> }
            4 -> serverRelationOplogSeqno = _fieldValue as Long
            5 -> groupList = (groupList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.GroupRelation> }
        }
    }

    return RspRelationSync(full, pbandk.ListWithSize.Builder.fixed(relationLogs), pbandk.ListWithSize.Builder.fixed(friendList), serverRelationOplogSeqno,
        pbandk.ListWithSize.Builder.fixed(groupList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSendMsg")
public fun RspSendMsg?.orDefault(): bilibili.im.interfaces.v1.RspSendMsg = this ?: RspSendMsg.defaultInstance

private fun RspSendMsg.protoMergeImpl(plus: pbandk.Message?): RspSendMsg = (plus as? RspSendMsg)?.let {
    it.copy(
        eInfos = eInfos + plus.eInfos,
        keyHitInfos = keyHitInfos?.plus(plus.keyHitInfos) ?: plus.keyHitInfos,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSendMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSendMsg {
    var msgKey = 0L
    var eInfos: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.EmotionInfo>? = null
    var msgContent = ""
    var keyHitInfos: bilibili.im.type.KeyHitInfos? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> msgKey = _fieldValue as Long
            2 -> eInfos = (eInfos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.EmotionInfo> }
            3 -> msgContent = _fieldValue as String
            4 -> keyHitInfos = _fieldValue as bilibili.im.type.KeyHitInfos
        }
    }

    return RspSendMsg(msgKey, pbandk.ListWithSize.Builder.fixed(eInfos), msgContent, keyHitInfos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSessionDetails")
public fun RspSessionDetails?.orDefault(): bilibili.im.interfaces.v1.RspSessionDetails = this ?: RspSessionDetails.defaultInstance

private fun RspSessionDetails.protoMergeImpl(plus: pbandk.Message?): RspSessionDetails = (plus as? RspSessionDetails)?.let {
    it.copy(
        sessInfos = sessInfos + plus.sessInfos,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSessionDetails.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSessionDetails {
    var sessInfos: pbandk.ListWithSize.Builder<bilibili.im.type.SessionInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessInfos = (sessInfos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.SessionInfo> }
        }
    }

    return RspSessionDetails(pbandk.ListWithSize.Builder.fixed(sessInfos), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSessionMsg")
public fun RspSessionMsg?.orDefault(): bilibili.im.interfaces.v1.RspSessionMsg = this ?: RspSessionMsg.defaultInstance

private fun RspSessionMsg.protoMergeImpl(plus: pbandk.Message?): RspSessionMsg = (plus as? RspSessionMsg)?.let {
    it.copy(
        messages = messages + plus.messages,
        eInfos = eInfos + plus.eInfos,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSessionMsg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSessionMsg {
    var messages: pbandk.ListWithSize.Builder<bilibili.im.type.Msg>? = null
    var hasMore = 0
    var minSeqno = 0L
    var maxSeqno = 0L
    var eInfos: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.EmotionInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> messages = (messages ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.Msg> }
            2 -> hasMore = _fieldValue as Int
            3 -> minSeqno = _fieldValue as Long
            4 -> maxSeqno = _fieldValue as Long
            5 -> eInfos = (eInfos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.EmotionInfo> }
        }
    }

    return RspSessionMsg(pbandk.ListWithSize.Builder.fixed(messages), hasMore, minSeqno, maxSeqno,
        pbandk.ListWithSize.Builder.fixed(eInfos), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSessions")
public fun RspSessions?.orDefault(): bilibili.im.interfaces.v1.RspSessions = this ?: RspSessions.defaultInstance

private fun RspSessions.protoMergeImpl(plus: pbandk.Message?): RspSessions = (plus as? RspSessions)?.let {
    it.copy(
        sessionList = sessionList + plus.sessionList,
        systemMsg = systemMsg + plus.systemMsg,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSessions.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSessions {
    var sessionList: pbandk.ListWithSize.Builder<bilibili.im.type.SessionInfo>? = null
    var hasMore = 0
    var antiDisturbCleaning = false
    var isAddressListEmpty = 0
    var systemMsg: pbandk.MessageMap.Builder<Int, Long>? = null
    var showLevel = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessionList = (sessionList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.SessionInfo> }
            2 -> hasMore = _fieldValue as Int
            3 -> antiDisturbCleaning = _fieldValue as Boolean
            4 -> isAddressListEmpty = _fieldValue as Int
            5 -> systemMsg = (systemMsg ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, Long>> }
            6 -> showLevel = _fieldValue as Boolean
        }
    }

    return RspSessions(pbandk.ListWithSize.Builder.fixed(sessionList), hasMore, antiDisturbCleaning, isAddressListEmpty,
        pbandk.MessageMap.Builder.fixed(systemMsg), showLevel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSessionsSystemMsgEntry")
public fun RspSessions.SystemMsgEntry?.orDefault(): bilibili.im.interfaces.v1.RspSessions.SystemMsgEntry = this ?: RspSessions.SystemMsgEntry.defaultInstance

private fun RspSessions.SystemMsgEntry.protoMergeImpl(plus: pbandk.Message?): RspSessions.SystemMsgEntry = (plus as? RspSessions.SystemMsgEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSessions.SystemMsgEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSessions.SystemMsgEntry {
    var key = 0
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as Long
        }
    }

    return RspSessions.SystemMsgEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspShareList")
public fun RspShareList?.orDefault(): bilibili.im.interfaces.v1.RspShareList = this ?: RspShareList.defaultInstance

private fun RspShareList.protoMergeImpl(plus: pbandk.Message?): RspShareList = (plus as? RspShareList)?.let {
    it.copy(
        sessionList = sessionList + plus.sessionList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspShareList.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspShareList {
    var sessionList: pbandk.ListWithSize.Builder<bilibili.im.interfaces.v1.ShareSessionInfo>? = null
    var isAddressListEmpty = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessionList = (sessionList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.v1.ShareSessionInfo> }
            2 -> isAddressListEmpty = _fieldValue as Int
        }
    }

    return RspShareList(pbandk.ListWithSize.Builder.fixed(sessionList), isAddressListEmpty, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspShowClearUnreadUI")
public fun RspShowClearUnreadUI?.orDefault(): bilibili.im.interfaces.v1.RspShowClearUnreadUI = this ?: RspShowClearUnreadUI.defaultInstance

private fun RspShowClearUnreadUI.protoMergeImpl(plus: pbandk.Message?): RspShowClearUnreadUI = (plus as? RspShowClearUnreadUI)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspShowClearUnreadUI.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspShowClearUnreadUI {
    var display = false
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> display = _fieldValue as Boolean
            2 -> text = _fieldValue as String
        }
    }

    return RspShowClearUnreadUI(display, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSingleUnread")
public fun RspSingleUnread?.orDefault(): bilibili.im.interfaces.v1.RspSingleUnread = this ?: RspSingleUnread.defaultInstance

private fun RspSingleUnread.protoMergeImpl(plus: pbandk.Message?): RspSingleUnread = (plus as? RspSingleUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSingleUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSingleUnread {
    var unfollowUnread = 0L
    var followUnread = 0L
    var unfollowPushMsg = 0
    var dustbinPushMsg = 0
    var dustbinUnread = 0L
    var bizMsgUnfollowUnread = 0L
    var bizMsgFollowUnread = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unfollowUnread = _fieldValue as Long
            2 -> followUnread = _fieldValue as Long
            3 -> unfollowPushMsg = _fieldValue as Int
            4 -> dustbinPushMsg = _fieldValue as Int
            5 -> dustbinUnread = _fieldValue as Long
            6 -> bizMsgUnfollowUnread = _fieldValue as Long
            7 -> bizMsgFollowUnread = _fieldValue as Long
        }
    }

    return RspSingleUnread(unfollowUnread, followUnread, unfollowPushMsg, dustbinPushMsg,
        dustbinUnread, bizMsgUnfollowUnread, bizMsgFollowUnread, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSpecificSingleUnread")
public fun RspSpecificSingleUnread?.orDefault(): bilibili.im.interfaces.v1.RspSpecificSingleUnread = this ?: RspSpecificSingleUnread.defaultInstance

private fun RspSpecificSingleUnread.protoMergeImpl(plus: pbandk.Message?): RspSpecificSingleUnread = (plus as? RspSpecificSingleUnread)?.let {
    it.copy(
        talkerUnreadCnt = talkerUnreadCnt + plus.talkerUnreadCnt,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSpecificSingleUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSpecificSingleUnread {
    var talkerUnreadCnt: pbandk.MessageMap.Builder<Long, Long>? = null
    var allUnreadCnt = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerUnreadCnt = (talkerUnreadCnt ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Long, Long>> }
            2 -> allUnreadCnt = _fieldValue as Long
        }
    }

    return RspSpecificSingleUnread(pbandk.MessageMap.Builder.fixed(talkerUnreadCnt), allUnreadCnt, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSpecificSingleUnreadTalkerUnreadCntEntry")
public fun RspSpecificSingleUnread.TalkerUnreadCntEntry?.orDefault(): bilibili.im.interfaces.v1.RspSpecificSingleUnread.TalkerUnreadCntEntry = this ?: RspSpecificSingleUnread.TalkerUnreadCntEntry.defaultInstance

private fun RspSpecificSingleUnread.TalkerUnreadCntEntry.protoMergeImpl(plus: pbandk.Message?): RspSpecificSingleUnread.TalkerUnreadCntEntry = (plus as? RspSpecificSingleUnread.TalkerUnreadCntEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSpecificSingleUnread.TalkerUnreadCntEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSpecificSingleUnread.TalkerUnreadCntEntry {
    var key = 0L
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Long
            2 -> value = _fieldValue as Long
        }
    }

    return RspSpecificSingleUnread.TalkerUnreadCntEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspSyncAck")
public fun RspSyncAck?.orDefault(): bilibili.im.interfaces.v1.RspSyncAck = this ?: RspSyncAck.defaultInstance

private fun RspSyncAck.protoMergeImpl(plus: pbandk.Message?): RspSyncAck = (plus as? RspSyncAck)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspSyncAck.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspSyncAck {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return RspSyncAck(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspTotalUnread")
public fun RspTotalUnread?.orDefault(): bilibili.im.interfaces.v1.RspTotalUnread = this ?: RspTotalUnread.defaultInstance

private fun RspTotalUnread.protoMergeImpl(plus: pbandk.Message?): RspTotalUnread = (plus as? RspTotalUnread)?.let {
    it.copy(
        sessionSingleUnread = sessionSingleUnread?.plus(plus.sessionSingleUnread) ?: plus.sessionSingleUnread,
        msgFeedUnread = msgFeedUnread?.plus(plus.msgFeedUnread) ?: plus.msgFeedUnread,
        sysMsgInterfaceLastMsg = sysMsgInterfaceLastMsg?.plus(plus.sysMsgInterfaceLastMsg) ?: plus.sysMsgInterfaceLastMsg,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspTotalUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspTotalUnread {
    var sessionSingleUnread: bilibili.im.interfaces.v1.SessionSingleUnreadRsp? = null
    var msgFeedUnread: bilibili.im.interfaces.v1.MsgFeedUnreadRsp? = null
    var sysMsgInterfaceLastMsg: bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp? = null
    var totalUnread = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sessionSingleUnread = _fieldValue as bilibili.im.interfaces.v1.SessionSingleUnreadRsp
            2 -> msgFeedUnread = _fieldValue as bilibili.im.interfaces.v1.MsgFeedUnreadRsp
            3 -> sysMsgInterfaceLastMsg = _fieldValue as bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp
            4 -> totalUnread = _fieldValue as Int
        }
    }

    return RspTotalUnread(sessionSingleUnread, msgFeedUnread, sysMsgInterfaceLastMsg, totalUnread, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspUpdateTotalUnread")
public fun RspUpdateTotalUnread?.orDefault(): bilibili.im.interfaces.v1.RspUpdateTotalUnread = this ?: RspUpdateTotalUnread.defaultInstance

private fun RspUpdateTotalUnread.protoMergeImpl(plus: pbandk.Message?): RspUpdateTotalUnread = (plus as? RspUpdateTotalUnread)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspUpdateTotalUnread.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspUpdateTotalUnread {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return RspUpdateTotalUnread(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSessionSingleUnreadRsp")
public fun SessionSingleUnreadRsp?.orDefault(): bilibili.im.interfaces.v1.SessionSingleUnreadRsp = this ?: SessionSingleUnreadRsp.defaultInstance

private fun SessionSingleUnreadRsp.protoMergeImpl(plus: pbandk.Message?): SessionSingleUnreadRsp = (plus as? SessionSingleUnreadRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SessionSingleUnreadRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SessionSingleUnreadRsp {
    var unfollowUnread = 0L
    var followUnread = 0L
    var unfollowPushMsg = 0
    var dustbinPushMsg = 0
    var dustbinUnread = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unfollowUnread = _fieldValue as Long
            2 -> followUnread = _fieldValue as Long
            3 -> unfollowPushMsg = _fieldValue as Int
            4 -> dustbinPushMsg = _fieldValue as Int
            5 -> dustbinUnread = _fieldValue as Long
        }
    }

    return SessionSingleUnreadRsp(unfollowUnread, followUnread, unfollowPushMsg, dustbinPushMsg,
        dustbinUnread, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForShareSessionInfo")
public fun ShareSessionInfo?.orDefault(): bilibili.im.interfaces.v1.ShareSessionInfo = this ?: ShareSessionInfo.defaultInstance

private fun ShareSessionInfo.protoMergeImpl(plus: pbandk.Message?): ShareSessionInfo = (plus as? ShareSessionInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShareSessionInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShareSessionInfo {
    var talkerId = 0L
    var talkerUname = ""
    var talkerIcon = ""
    var officialType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> talkerUname = _fieldValue as String
            3 -> talkerIcon = _fieldValue as String
            4 -> officialType = _fieldValue as Int
        }
    }

    return ShareSessionInfo(talkerId, talkerUname, talkerIcon, officialType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSimpleSession")
public fun SimpleSession?.orDefault(): bilibili.im.interfaces.v1.SimpleSession = this ?: SimpleSession.defaultInstance

private fun SimpleSession.protoMergeImpl(plus: pbandk.Message?): SimpleSession = (plus as? SimpleSession)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SimpleSession.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SimpleSession {
    var talkerId = 0L
    var sessionType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
        }
    }

    return SimpleSession(talkerId, sessionType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSysMsgInterfaceLastMsgRsp")
public fun SysMsgInterfaceLastMsgRsp?.orDefault(): bilibili.im.interfaces.v1.SysMsgInterfaceLastMsgRsp = this ?: SysMsgInterfaceLastMsgRsp.defaultInstance

private fun SysMsgInterfaceLastMsgRsp.protoMergeImpl(plus: pbandk.Message?): SysMsgInterfaceLastMsgRsp = (plus as? SysMsgInterfaceLastMsgRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SysMsgInterfaceLastMsgRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SysMsgInterfaceLastMsgRsp {
    var unread = 0
    var title = ""
    var time = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> unread = _fieldValue as Int
            2 -> title = _fieldValue as String
            3 -> time = _fieldValue as String
            4 -> id = _fieldValue as Long
        }
    }

    return SysMsgInterfaceLastMsgRsp(unread, title, time, id, unknownFields)
}
