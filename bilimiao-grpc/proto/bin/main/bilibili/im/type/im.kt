@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.im.type

@pbandk.Export
public sealed class CmdId(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.CmdId && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CmdId.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INVALID : CmdId(0, "EN_CMD_ID_INVALID")
    public object SEND_MSG : CmdId(200001, "EN_CMD_ID_SEND_MSG")
    public object SYNC_MSG : CmdId(500001, "EN_CMD_ID_SYNC_MSG")
    public object SYNC_RELATION : CmdId(500002, "EN_CMD_ID_SYNC_RELATION")
    public object SYNC_ACK : CmdId(500003, "EN_CMD_ID_SYNC_ACK")
    public object SYNC_FETCH_SESSION_MSGS : CmdId(500006, "EN_CMD_ID_SYNC_FETCH_SESSION_MSGS")
    public object SESSION_SVR_GET_SESSIONS : CmdId(1000001, "EN_CMD_ID_SESSION_SVR_GET_SESSIONS")
    public object SESSION_SVR_NEW_SESSIONS : CmdId(1000002, "EN_CMD_ID_SESSION_SVR_NEW_SESSIONS")
    public object SESSION_SVR_ACK_SESSIONS : CmdId(1000003, "EN_CMD_ID_SESSION_SVR_ACK_SESSIONS")
    public object SESSION_SVR_UPDATE_ACK : CmdId(1000004, "EN_CMD_ID_SESSION_SVR_UPDATE_ACK")
    public object SESSION_SVR_SET_TOP : CmdId(1000005, "EN_CMD_ID_SESSION_SVR_SET_TOP")
    public object SESSION_SVR_REMOVE_SESSION : CmdId(1000007, "EN_CMD_ID_SESSION_SVR_REMOVE_SESSION")
    public object SESSION_SVR_SINGLE_UNREAD : CmdId(1000008, "EN_CMD_ID_SESSION_SVR_SINGLE_UNREAD")
    public object SESSION_SVR_MY_GROUP_UNREAD : CmdId(1000009, "EN_CMD_ID_SESSION_SVR_MY_GROUP_UNREAD")
    public object SESSION_SVR_UPDATE_UNFLW_READ : CmdId(1000010, "EN_CMD_ID_SESSION_SVR_UPDATE_UNFLW_READ")
    public object SESSION_SVR_GROUP_ASSIS_MSG : CmdId(1000011, "EN_CMD_ID_SESSION_SVR_GROUP_ASSIS_MSG")
    public object SESSION_SVR_ACK_ASSIS_MSG : CmdId(1000012, "EN_CMD_ID_SESSION_SVR_ACK_ASSIS_MSG")
    public object SESSION_SVR_SESSION_DETAIL : CmdId(1000015, "EN_CMD_ID_SESSION_SVR_SESSION_DETAIL")
    public object SESSION_SVR_BATCH_SESS_DETAIL : CmdId(1000016, "EN_CMD_ID_SESSION_SVR_BATCH_SESS_DETAIL")
    public object SESSION_SVR_BATCH_RM_SESSIONS : CmdId(1000017, "EN_CMD_ID_SESSION_SVR_BATCH_RM_SESSIONS")
    public class UNRECOGNIZED(value: Int) : CmdId(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.CmdId> {
        public val values: List<bilibili.im.type.CmdId> by lazy { listOf(INVALID, SEND_MSG, SYNC_MSG, SYNC_RELATION, SYNC_ACK, SYNC_FETCH_SESSION_MSGS, SESSION_SVR_GET_SESSIONS, SESSION_SVR_NEW_SESSIONS, SESSION_SVR_ACK_SESSIONS, SESSION_SVR_UPDATE_ACK, SESSION_SVR_SET_TOP, SESSION_SVR_REMOVE_SESSION, SESSION_SVR_SINGLE_UNREAD, SESSION_SVR_MY_GROUP_UNREAD, SESSION_SVR_UPDATE_UNFLW_READ, SESSION_SVR_GROUP_ASSIS_MSG, SESSION_SVR_ACK_ASSIS_MSG, SESSION_SVR_SESSION_DETAIL, SESSION_SVR_BATCH_SESS_DETAIL, SESSION_SVR_BATCH_RM_SESSIONS) }
        override fun fromValue(value: Int): bilibili.im.type.CmdId = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.CmdId = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CmdId with name: $name")
    }
}

@pbandk.Export
public sealed class ENUMBIZMSGTYPE(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.ENUMBIZMSGTYPE && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ENUMBIZMSGTYPE.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object BIZ_MSG_TYPE_NORMAL : ENUMBIZMSGTYPE(0, "BIZ_MSG_TYPE_NORMAL")
    public object BIZ_MSG_TYPE_CARD_VIDEO : ENUMBIZMSGTYPE(1, "BIZ_MSG_TYPE_CARD_VIDEO")
    public class UNRECOGNIZED(value: Int) : ENUMBIZMSGTYPE(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.ENUMBIZMSGTYPE> {
        public val values: List<bilibili.im.type.ENUMBIZMSGTYPE> by lazy { listOf(BIZ_MSG_TYPE_NORMAL, BIZ_MSG_TYPE_CARD_VIDEO) }
        override fun fromValue(value: Int): bilibili.im.type.ENUMBIZMSGTYPE = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.ENUMBIZMSGTYPE = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ENUMBIZMSGTYPE with name: $name")
    }
}

@pbandk.Export
public sealed class MsgSource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.MsgSource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MsgSource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKONW : MsgSource(0, "EN_MSG_SOURCE_UNKONW")
    public object IOS : MsgSource(1, "EN_MSG_SOURCE_IOS")
    public object ANDRIOD : MsgSource(2, "EN_MSG_SOURCE_ANDRIOD")
    public object H5 : MsgSource(3, "EN_MSG_SOURCE_H5")
    public object PC : MsgSource(4, "EN_MSG_SOURCE_PC")
    public object BACKSTAGE : MsgSource(5, "EN_MSG_SOURCE_BACKSTAGE")
    public object BIZ : MsgSource(6, "EN_MSG_SOURCE_BIZ")
    public object WEB : MsgSource(7, "EN_MSG_SOURCE_WEB")
    public object AUTOREPLY_BY_FOLLOWED : MsgSource(8, "EN_MSG_SOURCE_AUTOREPLY_BY_FOLLOWED")
    public object AUTOREPLY_BY_RECEIVE_MSG : MsgSource(9, "EN_MSG_SOURCE_AUTOREPLY_BY_RECEIVE_MSG")
    public object AUTOREPLY_BY_KEYWORDS : MsgSource(10, "EN_MSG_SOURCE_AUTOREPLY_BY_KEYWORDS")
    public object AUTOREPLY_BY_VOYAGE : MsgSource(11, "EN_MSG_SOURCE_AUTOREPLY_BY_VOYAGE")
    public object VC_ATTACH_MSG : MsgSource(12, "EN_MSG_SOURCE_VC_ATTACH_MSG")
    public class UNRECOGNIZED(value: Int) : MsgSource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.MsgSource> {
        public val values: List<bilibili.im.type.MsgSource> by lazy { listOf(UNKONW, IOS, ANDRIOD, H5, PC, BACKSTAGE, BIZ, WEB, AUTOREPLY_BY_FOLLOWED, AUTOREPLY_BY_RECEIVE_MSG, AUTOREPLY_BY_KEYWORDS, AUTOREPLY_BY_VOYAGE, VC_ATTACH_MSG) }
        override fun fromValue(value: Int): bilibili.im.type.MsgSource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.MsgSource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MsgSource with name: $name")
    }
}

@pbandk.Export
public sealed class MsgType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.MsgType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "MsgType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object EN_INVALID_MSG_TYPE : MsgType(0, "EN_INVALID_MSG_TYPE")
    public object TEXT : MsgType(1, "EN_MSG_TYPE_TEXT")
    public object PIC : MsgType(2, "EN_MSG_TYPE_PIC")
    public object AUDIO : MsgType(3, "EN_MSG_TYPE_AUDIO")
    public object SHARE : MsgType(4, "EN_MSG_TYPE_SHARE")
    public object DRAW_BACK : MsgType(5, "EN_MSG_TYPE_DRAW_BACK")
    public object CUSTOM_FACE : MsgType(6, "EN_MSG_TYPE_CUSTOM_FACE")
    public object SHARE_V2 : MsgType(7, "EN_MSG_TYPE_SHARE_V2")
    public object SYS_CANCEL : MsgType(8, "EN_MSG_TYPE_SYS_CANCEL")
    public object MINI_PROGRAM : MsgType(9, "EN_MSG_TYPE_MINI_PROGRAM")
    public object NOTIFY_MSG : MsgType(10, "EN_MSG_TYPE_NOTIFY_MSG")
    public object VIDEO_CARD : MsgType(11, "EN_MSG_TYPE_VIDEO_CARD")
    public object ARTICLE_CARD : MsgType(12, "EN_MSG_TYPE_ARTICLE_CARD")
    public object PICTURE_CARD : MsgType(13, "EN_MSG_TYPE_PICTURE_CARD")
    public object COMMON_SHARE_CARD : MsgType(14, "EN_MSG_TYPE_COMMON_SHARE_CARD")
    public object BIZ_MSG_TYPE : MsgType(50, "EN_MSG_TYPE_BIZ_MSG_TYPE")
    public object MODIFY_MSG_TYPE : MsgType(51, "EN_MSG_TYPE_MODIFY_MSG_TYPE")
    public object GROUP_MEMBER_CHANGED : MsgType(101, "EN_MSG_TYPE_GROUP_MEMBER_CHANGED")
    public object GROUP_STATUS_CHANGED : MsgType(102, "EN_MSG_TYPE_GROUP_STATUS_CHANGED")
    public object GROUP_DYNAMIC_CHANGED : MsgType(103, "EN_MSG_TYPE_GROUP_DYNAMIC_CHANGED")
    public object GROUP_LIST_CHANGED : MsgType(104, "EN_MSG_TYPE_GROUP_LIST_CHANGED")
    public object FRIEND_LIST_CHANGED : MsgType(105, "EM_MSG_TYPE_FRIEND_LIST_CHANGED")
    public object GROUP_DETAIL_CHANGED : MsgType(106, "EN_MSG_TYPE_GROUP_DETAIL_CHANGED")
    public object GROUP_MEMBER_ROLE_CHANGED : MsgType(107, "EN_MSG_TYPE_GROUP_MEMBER_ROLE_CHANGED")
    public object NOTICE_WATCH_LIST : MsgType(108, "EN_MSG_TYPE_NOTICE_WATCH_LIST")
    public object NOTIFY_NEW_REPLY_RECIEVED : MsgType(109, "EN_MSG_TYPE_NOTIFY_NEW_REPLY_RECIEVED")
    public object NOTIFY_NEW_AT_RECIEVED : MsgType(110, "EN_MSG_TYPE_NOTIFY_NEW_AT_RECIEVED")
    public object NOTIFY_NEW_PRAISE_RECIEVED : MsgType(111, "EN_MSG_TYPE_NOTIFY_NEW_PRAISE_RECIEVED")
    public object NOTIFY_NEW_UP_RECIEVED : MsgType(112, "EN_MSG_TYPE_NOTIFY_NEW_UP_RECIEVED")
    public object NOTIFY_NEW_REPLY_RECIEVED_V2 : MsgType(113, "EN_MSG_TYPE_NOTIFY_NEW_REPLY_RECIEVED_V2")
    public object NOTIFY_NEW_AT_RECIEVED_V2 : MsgType(114, "EN_MSG_TYPE_NOTIFY_NEW_AT_RECIEVED_V2")
    public object NOTIFY_NEW_PRAISE_RECIEVED_V2 : MsgType(115, "EN_MSG_TYPE_NOTIFY_NEW_PRAISE_RECIEVED_V2")
    public object GROUP_DETAIL_CHANGED_MULTI : MsgType(116, "EN_MSG_TYPE_GROUP_DETAIL_CHANGED_MULTI")
    public object GROUP_MEMBER_ROLE_CHANGED_MULTI : MsgType(117, "EN_MSG_TYPE_GROUP_MEMBER_ROLE_CHANGED_MULTI")
    public object NOTIFY_ANTI_DISTURB : MsgType(118, "EN_MSG_TYPE_NOTIFY_ANTI_DISTURB")
    public object SYS_GROUP_DISSOLVED : MsgType(201, "EN_MSG_TYPE_SYS_GROUP_DISSOLVED")
    public object SYS_GROUP_JOINED : MsgType(202, "EN_MSG_TYPE_SYS_GROUP_JOINED")
    public object SYS_GROUP_MEMBER_EXITED : MsgType(203, "EN_MSG_TYPE_SYS_GROUP_MEMBER_EXITED")
    public object SYS_GROUP_ADMIN_FIRED : MsgType(204, "EN_MSG_TYPE_SYS_GROUP_ADMIN_FIRED")
    public object SYS_GROUP_MEMBER_KICKED : MsgType(205, "EN_MSG_TYPE_SYS_GROUP_MEMBER_KICKED")
    public object SYS_GROUP_ADMIN_KICK_OFF : MsgType(206, "EN_MSG_TYPE_SYS_GROUP_ADMIN_KICK_OFF")
    public object SYS_GROUP_ADMIN_DUTY : MsgType(207, "EN_MSG_TYPE_SYS_GROUP_ADMIN_DUTY")
    public object SYS_GROUP_AUTO_CREATED : MsgType(208, "EN_MSG_TYPE_SYS_GROUP_AUTO_CREATED")
    public object SYS_FRIEND_APPLY : MsgType(210, "EN_MSG_TYPE_SYS_FRIEND_APPLY")
    public object SYS_FRIEND_APPLY_ACK : MsgType(211, "EN_MSG_TYPE_SYS_FRIEND_APPLY_ACK")
    public object SYS_GROUP_APPLY_FOR_JOINING : MsgType(212, "EN_MSG_TYPE_SYS_GROUP_APPLY_FOR_JOINING")
    public object SYS_GROUP_ADMIN_ACCEPTED_USER_APPLY : MsgType(213, "EN_MSG_TYPE_SYS_GROUP_ADMIN_ACCEPTED_USER_APPLY")
    public object CHAT_MEMBER_JOINED : MsgType(301, "EN_MSG_TYPE_CHAT_MEMBER_JOINED")
    public object CHAT_MEMBER_EXITED : MsgType(302, "EN_MSG_TYPE_CHAT_MEMBER_EXITED")
    public object CHAT_GROUP_FREEZED : MsgType(303, "EN_MSG_TYPE_CHAT_GROUP_FREEZED")
    public object CHAT_GROUP_DISSOLVED : MsgType(304, "EN_MSG_TYPE_CHAT_GROUP_DISSOLVED")
    public object CHAT_GROUP_CREATED : MsgType(305, "EN_MSG_TYPE_CHAT_GROUP_CREATED")
    public object CHAT_POPUP_SESSION : MsgType(306, "EN_MSG_TYPE_CHAT_POPUP_SESSION")
    public class UNRECOGNIZED(value: Int) : MsgType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.MsgType> {
        public val values: List<bilibili.im.type.MsgType> by lazy { listOf(EN_INVALID_MSG_TYPE, TEXT, PIC, AUDIO, SHARE, DRAW_BACK, CUSTOM_FACE, SHARE_V2, SYS_CANCEL, MINI_PROGRAM, NOTIFY_MSG, VIDEO_CARD, ARTICLE_CARD, PICTURE_CARD, COMMON_SHARE_CARD, BIZ_MSG_TYPE, MODIFY_MSG_TYPE, GROUP_MEMBER_CHANGED, GROUP_STATUS_CHANGED, GROUP_DYNAMIC_CHANGED, GROUP_LIST_CHANGED, FRIEND_LIST_CHANGED, GROUP_DETAIL_CHANGED, GROUP_MEMBER_ROLE_CHANGED, NOTICE_WATCH_LIST, NOTIFY_NEW_REPLY_RECIEVED, NOTIFY_NEW_AT_RECIEVED, NOTIFY_NEW_PRAISE_RECIEVED, NOTIFY_NEW_UP_RECIEVED, NOTIFY_NEW_REPLY_RECIEVED_V2, NOTIFY_NEW_AT_RECIEVED_V2, NOTIFY_NEW_PRAISE_RECIEVED_V2, GROUP_DETAIL_CHANGED_MULTI, GROUP_MEMBER_ROLE_CHANGED_MULTI, NOTIFY_ANTI_DISTURB, SYS_GROUP_DISSOLVED, SYS_GROUP_JOINED, SYS_GROUP_MEMBER_EXITED, SYS_GROUP_ADMIN_FIRED, SYS_GROUP_MEMBER_KICKED, SYS_GROUP_ADMIN_KICK_OFF, SYS_GROUP_ADMIN_DUTY, SYS_GROUP_AUTO_CREATED, SYS_FRIEND_APPLY, SYS_FRIEND_APPLY_ACK, SYS_GROUP_APPLY_FOR_JOINING, SYS_GROUP_ADMIN_ACCEPTED_USER_APPLY, CHAT_MEMBER_JOINED, CHAT_MEMBER_EXITED, CHAT_GROUP_FREEZED, CHAT_GROUP_DISSOLVED, CHAT_GROUP_CREATED, CHAT_POPUP_SESSION) }
        override fun fromValue(value: Int): bilibili.im.type.MsgType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.MsgType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No MsgType with name: $name")
    }
}

@pbandk.Export
public sealed class RecverType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.RecverType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "RecverType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object EN_NO_MEANING : RecverType(0, "EN_NO_MEANING")
    public object PEER : RecverType(1, "EN_RECVER_TYPE_PEER")
    public object GROUP : RecverType(2, "EN_RECVER_TYPE_GROUP")
    public object PEERS : RecverType(3, "EN_RECVER_TYPE_PEERS")
    public class UNRECOGNIZED(value: Int) : RecverType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.RecverType> {
        public val values: List<bilibili.im.type.RecverType> by lazy { listOf(EN_NO_MEANING, PEER, GROUP, PEERS) }
        override fun fromValue(value: Int): bilibili.im.type.RecverType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.RecverType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RecverType with name: $name")
    }
}

@pbandk.Export
public sealed class RelationLogType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.RelationLogType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "RelationLogType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object EN_INVALID_LOG_TYPE : RelationLogType(0, "EN_INVALID_LOG_TYPE")
    public object EN_ADD_FRIEND : RelationLogType(1, "EN_ADD_FRIEND")
    public object EN_REMOVE_FRIEND : RelationLogType(2, "EN_REMOVE_FRIEND")
    public object EN_JOIN_GROUP : RelationLogType(3, "EN_JOIN_GROUP")
    public object EN_EXIT_GROUP : RelationLogType(4, "EN_EXIT_GROUP")
    public class UNRECOGNIZED(value: Int) : RelationLogType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.RelationLogType> {
        public val values: List<bilibili.im.type.RelationLogType> by lazy { listOf(EN_INVALID_LOG_TYPE, EN_ADD_FRIEND, EN_REMOVE_FRIEND, EN_JOIN_GROUP, EN_EXIT_GROUP) }
        override fun fromValue(value: Int): bilibili.im.type.RelationLogType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.RelationLogType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No RelationLogType with name: $name")
    }
}

@pbandk.Export
public sealed class SESSIONTYPE(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.im.type.SESSIONTYPE && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "SESSIONTYPE.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object INVALID_SESSION_TYPE : SESSIONTYPE(0, "INVALID_SESSION_TYPE")
    public object UN_FOLD_SESSION : SESSIONTYPE(1, "UN_FOLD_SESSION")
    public object UN_FOLLOW_SINGLE_SESSION : SESSIONTYPE(2, "UN_FOLLOW_SINGLE_SESSION")
    public object MY_GROUP_SESSION : SESSIONTYPE(3, "MY_GROUP_SESSION")
    public object ALL_SESSION : SESSIONTYPE(4, "ALL_SESSION")
    public class UNRECOGNIZED(value: Int) : SESSIONTYPE(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.im.type.SESSIONTYPE> {
        public val values: List<bilibili.im.type.SESSIONTYPE> by lazy { listOf(INVALID_SESSION_TYPE, UN_FOLD_SESSION, UN_FOLLOW_SINGLE_SESSION, MY_GROUP_SESSION, ALL_SESSION) }
        override fun fromValue(value: Int): bilibili.im.type.SESSIONTYPE = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.im.type.SESSIONTYPE = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No SESSIONTYPE with name: $name")
    }
}

@pbandk.Export
public data class AccountInfo(
    val name: String = "",
    val picUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.AccountInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.AccountInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.AccountInfo> {
        public val defaultInstance: bilibili.im.type.AccountInfo by lazy { bilibili.im.type.AccountInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.AccountInfo = bilibili.im.type.AccountInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.AccountInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.AccountInfo",
            messageClass = bilibili.im.type.AccountInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.im.type.AccountInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "picUrl",
                        value = bilibili.im.type.AccountInfo::picUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FriendRelation(
    val uid: Long = 0L,
    val userName: String = "",
    val face: String = "",
    val vipLevel: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.FriendRelation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.FriendRelation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.FriendRelation> {
        public val defaultInstance: bilibili.im.type.FriendRelation by lazy { bilibili.im.type.FriendRelation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.FriendRelation = bilibili.im.type.FriendRelation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.FriendRelation> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.FriendRelation",
            messageClass = bilibili.im.type.FriendRelation::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "uid",
                        value = bilibili.im.type.FriendRelation::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "userName",
                        value = bilibili.im.type.FriendRelation::userName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.im.type.FriendRelation::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vip_level",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "vipLevel",
                        value = bilibili.im.type.FriendRelation::vipLevel
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GroupRelation(
    val groupId: Long = 0L,
    val ownerUid: Long = 0L,
    val groupType: Int = 0,
    val groupLevel: Int = 0,
    val groupCover: String = "",
    val groupName: String = "",
    val groupNotice: String = "",
    val status: Int = 0,
    val memberRole: Int = 0,
    val fansMedalName: String = "",
    val roomId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.GroupRelation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.GroupRelation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.GroupRelation> {
        public val defaultInstance: bilibili.im.type.GroupRelation by lazy { bilibili.im.type.GroupRelation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.GroupRelation = bilibili.im.type.GroupRelation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.GroupRelation> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.GroupRelation",
            messageClass = bilibili.im.type.GroupRelation::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "groupId",
                        value = bilibili.im.type.GroupRelation::groupId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner_uid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "ownerUid",
                        value = bilibili.im.type.GroupRelation::ownerUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "groupType",
                        value = bilibili.im.type.GroupRelation::groupType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_level",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "groupLevel",
                        value = bilibili.im.type.GroupRelation::groupLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupCover",
                        value = bilibili.im.type.GroupRelation::groupCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_name",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupName",
                        value = bilibili.im.type.GroupRelation::groupName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_notice",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupNotice",
                        value = bilibili.im.type.GroupRelation::groupNotice
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.im.type.GroupRelation::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "member_role",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "memberRole",
                        value = bilibili.im.type.GroupRelation::memberRole
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans_medal_name",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fansMedalName",
                        value = bilibili.im.type.GroupRelation::fansMedalName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "roomId",
                        value = bilibili.im.type.GroupRelation::roomId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HighText(
    val title: String = "",
    val url: String = "",
    val index: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.HighText = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.HighText> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.HighText> {
        public val defaultInstance: bilibili.im.type.HighText by lazy { bilibili.im.type.HighText() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.HighText = bilibili.im.type.HighText.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.HighText> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.HighText",
            messageClass = bilibili.im.type.HighText::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.im.type.HighText::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.im.type.HighText::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "index",
                        value = bilibili.im.type.HighText::index
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ImgInfo(
    val url: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val imageType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.ImgInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.ImgInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.ImgInfo> {
        public val defaultInstance: bilibili.im.type.ImgInfo by lazy { bilibili.im.type.ImgInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.ImgInfo = bilibili.im.type.ImgInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.ImgInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.ImgInfo",
            messageClass = bilibili.im.type.ImgInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.im.type.ImgInfo::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.im.type.ImgInfo::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.im.type.ImgInfo::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "imageType",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imageType",
                        value = bilibili.im.type.ImgInfo::imageType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class KeyHitInfos(
    val toast: String = "",
    val ruleId: Int = 0,
    val highText: List<bilibili.im.type.HighText> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.KeyHitInfos = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.KeyHitInfos> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.KeyHitInfos> {
        public val defaultInstance: bilibili.im.type.KeyHitInfos by lazy { bilibili.im.type.KeyHitInfos() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.KeyHitInfos = bilibili.im.type.KeyHitInfos.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.KeyHitInfos> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.KeyHitInfos",
            messageClass = bilibili.im.type.KeyHitInfos::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.im.type.KeyHitInfos::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rule_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "ruleId",
                        value = bilibili.im.type.KeyHitInfos::ruleId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "high_text",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.type.HighText>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.HighText.Companion)),
                        jsonName = "highText",
                        value = bilibili.im.type.KeyHitInfos::highText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Medal(
    val uid: Long = 0L,
    val medalId: Int = 0,
    val level: Int = 0,
    val medalName: String = "",
    val score: Int = 0,
    val intimacy: Int = 0,
    val masterStatus: Int = 0,
    val isReceive: Int = 0,
    val medalColorStart: Long = 0L,
    val medalColorEnd: Long = 0L,
    val medalColorBorder: Long = 0L,
    val medalColorName: Long = 0L,
    val medalColorLevel: Long = 0L,
    val guardLevel: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.Medal = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.Medal> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.Medal> {
        public val defaultInstance: bilibili.im.type.Medal by lazy { bilibili.im.type.Medal() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.Medal = bilibili.im.type.Medal.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.Medal> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.Medal",
            messageClass = bilibili.im.type.Medal::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.im.type.Medal::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "medalId",
                        value = bilibili.im.type.Medal::medalId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "level",
                        value = bilibili.im.type.Medal::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "medalName",
                        value = bilibili.im.type.Medal::medalName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "score",
                        value = bilibili.im.type.Medal::score
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "intimacy",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "intimacy",
                        value = bilibili.im.type.Medal::intimacy
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "master_status",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "masterStatus",
                        value = bilibili.im.type.Medal::masterStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_receive",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isReceive",
                        value = bilibili.im.type.Medal::isReceive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_start",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorStart",
                        value = bilibili.im.type.Medal::medalColorStart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_end",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorEnd",
                        value = bilibili.im.type.Medal::medalColorEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_border",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorBorder",
                        value = bilibili.im.type.Medal::medalColorBorder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_name",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorName",
                        value = bilibili.im.type.Medal::medalColorName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_level",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorLevel",
                        value = bilibili.im.type.Medal::medalColorLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guard_level",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "guardLevel",
                        value = bilibili.im.type.Medal::guardLevel
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Msg(
    val senderUid: Long = 0L,
    val receiverType: bilibili.im.type.RecverType = bilibili.im.type.RecverType.fromValue(0),
    val receiverId: Long = 0L,
    val cliMsgId: Long = 0L,
    val msgType: bilibili.im.type.MsgType = bilibili.im.type.MsgType.fromValue(0),
    val content: String = "",
    val msgSeqno: Long = 0L,
    val timestamp: Long = 0L,
    val atUids: List<Long> = emptyList(),
    val recverIds: List<Long> = emptyList(),
    val msgKey: Long = 0L,
    val msgStatus: Int = 0,
    val sysCancel: Boolean = false,
    val notifyCode: String = "",
    val msgSource: bilibili.im.type.MsgSource = bilibili.im.type.MsgSource.fromValue(0),
    val newFaceVersion: Int = 0,
    val keyHitInfos: bilibili.im.type.KeyHitInfos? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.Msg = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.Msg> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.Msg> {
        public val defaultInstance: bilibili.im.type.Msg by lazy { bilibili.im.type.Msg() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.Msg = bilibili.im.type.Msg.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.Msg> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.Msg",
            messageClass = bilibili.im.type.Msg::class,
            messageCompanion = this,
            fields = buildList(17) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sender_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "senderUid",
                        value = bilibili.im.type.Msg::senderUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "receiver_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.im.type.RecverType.Companion),
                        jsonName = "receiverType",
                        value = bilibili.im.type.Msg::receiverType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "receiver_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "receiverId",
                        value = bilibili.im.type.Msg::receiverId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cli_msg_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "cliMsgId",
                        value = bilibili.im.type.Msg::cliMsgId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.im.type.MsgType.Companion),
                        jsonName = "msgType",
                        value = bilibili.im.type.Msg::msgType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.im.type.Msg::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_seqno",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "msgSeqno",
                        value = bilibili.im.type.Msg::msgSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "timestamp",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "timestamp",
                        value = bilibili.im.type.Msg::timestamp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "at_uids",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.UInt64(), packed = true),
                        jsonName = "atUids",
                        value = bilibili.im.type.Msg::atUids
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "recver_ids",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.UInt64(), packed = true),
                        jsonName = "recverIds",
                        value = bilibili.im.type.Msg::recverIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_key",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "msgKey",
                        value = bilibili.im.type.Msg::msgKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_status",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "msgStatus",
                        value = bilibili.im.type.Msg::msgStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sys_cancel",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "sysCancel",
                        value = bilibili.im.type.Msg::sysCancel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "notify_code",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "notifyCode",
                        value = bilibili.im.type.Msg::notifyCode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "msg_source",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.im.type.MsgSource.Companion),
                        jsonName = "msgSource",
                        value = bilibili.im.type.Msg::msgSource
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_face_version",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "newFaceVersion",
                        value = bilibili.im.type.Msg::newFaceVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "key_hit_infos",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.KeyHitInfos.Companion),
                        jsonName = "keyHitInfos",
                        value = bilibili.im.type.Msg::keyHitInfos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RelationLog(
    val logType: bilibili.im.type.RelationLogType = bilibili.im.type.RelationLogType.fromValue(0),
    val oplogSeqno: Long = 0L,
    val friendRelation: bilibili.im.type.FriendRelation? = null,
    val groupRelation: bilibili.im.type.GroupRelation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.RelationLog = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.RelationLog> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.RelationLog> {
        public val defaultInstance: bilibili.im.type.RelationLog by lazy { bilibili.im.type.RelationLog() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.RelationLog = bilibili.im.type.RelationLog.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.RelationLog> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.RelationLog",
            messageClass = bilibili.im.type.RelationLog::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "log_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.im.type.RelationLogType.Companion),
                        jsonName = "logType",
                        value = bilibili.im.type.RelationLog::logType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oplog_seqno",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "oplogSeqno",
                        value = bilibili.im.type.RelationLog::oplogSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "friend_relation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.FriendRelation.Companion),
                        jsonName = "friendRelation",
                        value = bilibili.im.type.RelationLog::friendRelation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_relation",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.GroupRelation.Companion),
                        jsonName = "groupRelation",
                        value = bilibili.im.type.RelationLog::groupRelation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SessionInfo(
    val talkerId: Long = 0L,
    val sessionType: Int = 0,
    val atSeqno: Long = 0L,
    val topTs: Long = 0L,
    val groupName: String = "",
    val groupCover: String = "",
    val isFollow: Int = 0,
    val isDnd: Int = 0,
    val ackSeqno: Long = 0L,
    val ackTs: Long = 0L,
    val sessionTs: Long = 0L,
    val unreadCount: Int = 0,
    val lastMsg: bilibili.im.type.Msg? = null,
    val groupType: Int = 0,
    val canFold: Int = 0,
    val status: Int = 0,
    val maxSeqno: Long = 0L,
    val newPushMsg: Int = 0,
    val setting: Int = 0,
    val isGuardian: Int = 0,
    val isIntercept: Int = 0,
    val isTrust: Int = 0,
    val systemMsgType: Int = 0,
    val accountInfo: bilibili.im.type.AccountInfo? = null,
    val liveStatus: Int = 0,
    val bizMsgUnreadCount: Int = 0,
    val userLabel: bilibili.im.type.UserLabel? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.SessionInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.SessionInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.SessionInfo> {
        public val defaultInstance: bilibili.im.type.SessionInfo by lazy { bilibili.im.type.SessionInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.SessionInfo = bilibili.im.type.SessionInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.SessionInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.SessionInfo",
            messageClass = bilibili.im.type.SessionInfo::class,
            messageCompanion = this,
            fields = buildList(27) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "talker_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "talkerId",
                        value = bilibili.im.type.SessionInfo::talkerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "sessionType",
                        value = bilibili.im.type.SessionInfo::sessionType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "at_seqno",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "atSeqno",
                        value = bilibili.im.type.SessionInfo::atSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_ts",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "topTs",
                        value = bilibili.im.type.SessionInfo::topTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupName",
                        value = bilibili.im.type.SessionInfo::groupName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_cover",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupCover",
                        value = bilibili.im.type.SessionInfo::groupCover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "isFollow",
                        value = bilibili.im.type.SessionInfo::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_dnd",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "isDnd",
                        value = bilibili.im.type.SessionInfo::isDnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ack_seqno",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "ackSeqno",
                        value = bilibili.im.type.SessionInfo::ackSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ack_ts",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "ackTs",
                        value = bilibili.im.type.SessionInfo::ackTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session_ts",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "sessionTs",
                        value = bilibili.im.type.SessionInfo::sessionTs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "unread_count",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "unreadCount",
                        value = bilibili.im.type.SessionInfo::unreadCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_msg",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.Msg.Companion),
                        jsonName = "lastMsg",
                        value = bilibili.im.type.SessionInfo::lastMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_type",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "groupType",
                        value = bilibili.im.type.SessionInfo::groupType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "can_fold",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "canFold",
                        value = bilibili.im.type.SessionInfo::canFold
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "status",
                        value = bilibili.im.type.SessionInfo::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_seqno",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "maxSeqno",
                        value = bilibili.im.type.SessionInfo::maxSeqno
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "new_push_msg",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "newPushMsg",
                        value = bilibili.im.type.SessionInfo::newPushMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "setting",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "setting",
                        value = bilibili.im.type.SessionInfo::setting
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_guardian",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "isGuardian",
                        value = bilibili.im.type.SessionInfo::isGuardian
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_intercept",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isIntercept",
                        value = bilibili.im.type.SessionInfo::isIntercept
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_trust",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isTrust",
                        value = bilibili.im.type.SessionInfo::isTrust
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "system_msg_type",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "systemMsgType",
                        value = bilibili.im.type.SessionInfo::systemMsgType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "account_info",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.AccountInfo.Companion),
                        jsonName = "accountInfo",
                        value = bilibili.im.type.SessionInfo::accountInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_status",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "liveStatus",
                        value = bilibili.im.type.SessionInfo::liveStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_msg_unread_count",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bizMsgUnreadCount",
                        value = bilibili.im.type.SessionInfo::bizMsgUnreadCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_label",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.UserLabel.Companion),
                        jsonName = "userLabel",
                        value = bilibili.im.type.SessionInfo::userLabel
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserLabel(
    val labelType: Int = 0,
    val medal: bilibili.im.type.Medal? = null,
    val guardianRelation: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.type.UserLabel = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.UserLabel> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.type.UserLabel> {
        public val defaultInstance: bilibili.im.type.UserLabel by lazy { bilibili.im.type.UserLabel() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.type.UserLabel = bilibili.im.type.UserLabel.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.type.UserLabel> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.type.UserLabel",
            messageClass = bilibili.im.type.UserLabel::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "labelType",
                        value = bilibili.im.type.UserLabel::labelType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.type.Medal.Companion),
                        jsonName = "medal",
                        value = bilibili.im.type.UserLabel::medal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guardian_relation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "guardianRelation",
                        value = bilibili.im.type.UserLabel::guardianRelation
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAccountInfo")
public fun AccountInfo?.orDefault(): bilibili.im.type.AccountInfo = this ?: AccountInfo.defaultInstance

private fun AccountInfo.protoMergeImpl(plus: pbandk.Message?): AccountInfo = (plus as? AccountInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AccountInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AccountInfo {
    var name = ""
    var picUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> picUrl = _fieldValue as String
        }
    }

    return AccountInfo(name, picUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFriendRelation")
public fun FriendRelation?.orDefault(): bilibili.im.type.FriendRelation = this ?: FriendRelation.defaultInstance

private fun FriendRelation.protoMergeImpl(plus: pbandk.Message?): FriendRelation = (plus as? FriendRelation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FriendRelation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FriendRelation {
    var uid = 0L
    var userName = ""
    var face = ""
    var vipLevel = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> userName = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> vipLevel = _fieldValue as Int
        }
    }

    return FriendRelation(uid, userName, face, vipLevel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGroupRelation")
public fun GroupRelation?.orDefault(): bilibili.im.type.GroupRelation = this ?: GroupRelation.defaultInstance

private fun GroupRelation.protoMergeImpl(plus: pbandk.Message?): GroupRelation = (plus as? GroupRelation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GroupRelation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GroupRelation {
    var groupId = 0L
    var ownerUid = 0L
    var groupType = 0
    var groupLevel = 0
    var groupCover = ""
    var groupName = ""
    var groupNotice = ""
    var status = 0
    var memberRole = 0
    var fansMedalName = ""
    var roomId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groupId = _fieldValue as Long
            2 -> ownerUid = _fieldValue as Long
            3 -> groupType = _fieldValue as Int
            4 -> groupLevel = _fieldValue as Int
            5 -> groupCover = _fieldValue as String
            6 -> groupName = _fieldValue as String
            7 -> groupNotice = _fieldValue as String
            8 -> status = _fieldValue as Int
            9 -> memberRole = _fieldValue as Int
            10 -> fansMedalName = _fieldValue as String
            11 -> roomId = _fieldValue as Long
        }
    }

    return GroupRelation(groupId, ownerUid, groupType, groupLevel,
        groupCover, groupName, groupNotice, status,
        memberRole, fansMedalName, roomId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHighText")
public fun HighText?.orDefault(): bilibili.im.type.HighText = this ?: HighText.defaultInstance

private fun HighText.protoMergeImpl(plus: pbandk.Message?): HighText = (plus as? HighText)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HighText.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HighText {
    var title = ""
    var url = ""
    var index = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> index = _fieldValue as Int
        }
    }

    return HighText(title, url, index, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForImgInfo")
public fun ImgInfo?.orDefault(): bilibili.im.type.ImgInfo = this ?: ImgInfo.defaultInstance

private fun ImgInfo.protoMergeImpl(plus: pbandk.Message?): ImgInfo = (plus as? ImgInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ImgInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ImgInfo {
    var url = ""
    var width = 0
    var height = 0
    var imageType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> width = _fieldValue as Int
            3 -> height = _fieldValue as Int
            4 -> imageType = _fieldValue as String
        }
    }

    return ImgInfo(url, width, height, imageType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForKeyHitInfos")
public fun KeyHitInfos?.orDefault(): bilibili.im.type.KeyHitInfos = this ?: KeyHitInfos.defaultInstance

private fun KeyHitInfos.protoMergeImpl(plus: pbandk.Message?): KeyHitInfos = (plus as? KeyHitInfos)?.let {
    it.copy(
        highText = highText + plus.highText,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun KeyHitInfos.Companion.decodeWithImpl(u: pbandk.MessageDecoder): KeyHitInfos {
    var toast = ""
    var ruleId = 0
    var highText: pbandk.ListWithSize.Builder<bilibili.im.type.HighText>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> toast = _fieldValue as String
            2 -> ruleId = _fieldValue as Int
            3 -> highText = (highText ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.type.HighText> }
        }
    }

    return KeyHitInfos(toast, ruleId, pbandk.ListWithSize.Builder.fixed(highText), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedal")
public fun Medal?.orDefault(): bilibili.im.type.Medal = this ?: Medal.defaultInstance

private fun Medal.protoMergeImpl(plus: pbandk.Message?): Medal = (plus as? Medal)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Medal.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Medal {
    var uid = 0L
    var medalId = 0
    var level = 0
    var medalName = ""
    var score = 0
    var intimacy = 0
    var masterStatus = 0
    var isReceive = 0
    var medalColorStart = 0L
    var medalColorEnd = 0L
    var medalColorBorder = 0L
    var medalColorName = 0L
    var medalColorLevel = 0L
    var guardLevel = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> medalId = _fieldValue as Int
            3 -> level = _fieldValue as Int
            4 -> medalName = _fieldValue as String
            5 -> score = _fieldValue as Int
            6 -> intimacy = _fieldValue as Int
            7 -> masterStatus = _fieldValue as Int
            8 -> isReceive = _fieldValue as Int
            9 -> medalColorStart = _fieldValue as Long
            10 -> medalColorEnd = _fieldValue as Long
            11 -> medalColorBorder = _fieldValue as Long
            12 -> medalColorName = _fieldValue as Long
            13 -> medalColorLevel = _fieldValue as Long
            14 -> guardLevel = _fieldValue as Long
        }
    }

    return Medal(uid, medalId, level, medalName,
        score, intimacy, masterStatus, isReceive,
        medalColorStart, medalColorEnd, medalColorBorder, medalColorName,
        medalColorLevel, guardLevel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMsg")
public fun Msg?.orDefault(): bilibili.im.type.Msg = this ?: Msg.defaultInstance

private fun Msg.protoMergeImpl(plus: pbandk.Message?): Msg = (plus as? Msg)?.let {
    it.copy(
        atUids = atUids + plus.atUids,
        recverIds = recverIds + plus.recverIds,
        keyHitInfos = keyHitInfos?.plus(plus.keyHitInfos) ?: plus.keyHitInfos,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Msg.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Msg {
    var senderUid = 0L
    var receiverType: bilibili.im.type.RecverType = bilibili.im.type.RecverType.fromValue(0)
    var receiverId = 0L
    var cliMsgId = 0L
    var msgType: bilibili.im.type.MsgType = bilibili.im.type.MsgType.fromValue(0)
    var content = ""
    var msgSeqno = 0L
    var timestamp = 0L
    var atUids: pbandk.ListWithSize.Builder<Long>? = null
    var recverIds: pbandk.ListWithSize.Builder<Long>? = null
    var msgKey = 0L
    var msgStatus = 0
    var sysCancel = false
    var notifyCode = ""
    var msgSource: bilibili.im.type.MsgSource = bilibili.im.type.MsgSource.fromValue(0)
    var newFaceVersion = 0
    var keyHitInfos: bilibili.im.type.KeyHitInfos? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> senderUid = _fieldValue as Long
            2 -> receiverType = _fieldValue as bilibili.im.type.RecverType
            3 -> receiverId = _fieldValue as Long
            4 -> cliMsgId = _fieldValue as Long
            5 -> msgType = _fieldValue as bilibili.im.type.MsgType
            6 -> content = _fieldValue as String
            7 -> msgSeqno = _fieldValue as Long
            8 -> timestamp = _fieldValue as Long
            9 -> atUids = (atUids ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            10 -> recverIds = (recverIds ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            11 -> msgKey = _fieldValue as Long
            12 -> msgStatus = _fieldValue as Int
            13 -> sysCancel = _fieldValue as Boolean
            14 -> notifyCode = _fieldValue as String
            15 -> msgSource = _fieldValue as bilibili.im.type.MsgSource
            16 -> newFaceVersion = _fieldValue as Int
            17 -> keyHitInfos = _fieldValue as bilibili.im.type.KeyHitInfos
        }
    }

    return Msg(senderUid, receiverType, receiverId, cliMsgId,
        msgType, content, msgSeqno, timestamp,
        pbandk.ListWithSize.Builder.fixed(atUids), pbandk.ListWithSize.Builder.fixed(recverIds), msgKey, msgStatus,
        sysCancel, notifyCode, msgSource, newFaceVersion,
        keyHitInfos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelationLog")
public fun RelationLog?.orDefault(): bilibili.im.type.RelationLog = this ?: RelationLog.defaultInstance

private fun RelationLog.protoMergeImpl(plus: pbandk.Message?): RelationLog = (plus as? RelationLog)?.let {
    it.copy(
        friendRelation = friendRelation?.plus(plus.friendRelation) ?: plus.friendRelation,
        groupRelation = groupRelation?.plus(plus.groupRelation) ?: plus.groupRelation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RelationLog.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RelationLog {
    var logType: bilibili.im.type.RelationLogType = bilibili.im.type.RelationLogType.fromValue(0)
    var oplogSeqno = 0L
    var friendRelation: bilibili.im.type.FriendRelation? = null
    var groupRelation: bilibili.im.type.GroupRelation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> logType = _fieldValue as bilibili.im.type.RelationLogType
            2 -> oplogSeqno = _fieldValue as Long
            3 -> friendRelation = _fieldValue as bilibili.im.type.FriendRelation
            4 -> groupRelation = _fieldValue as bilibili.im.type.GroupRelation
        }
    }

    return RelationLog(logType, oplogSeqno, friendRelation, groupRelation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSessionInfo")
public fun SessionInfo?.orDefault(): bilibili.im.type.SessionInfo = this ?: SessionInfo.defaultInstance

private fun SessionInfo.protoMergeImpl(plus: pbandk.Message?): SessionInfo = (plus as? SessionInfo)?.let {
    it.copy(
        lastMsg = lastMsg?.plus(plus.lastMsg) ?: plus.lastMsg,
        accountInfo = accountInfo?.plus(plus.accountInfo) ?: plus.accountInfo,
        userLabel = userLabel?.plus(plus.userLabel) ?: plus.userLabel,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SessionInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SessionInfo {
    var talkerId = 0L
    var sessionType = 0
    var atSeqno = 0L
    var topTs = 0L
    var groupName = ""
    var groupCover = ""
    var isFollow = 0
    var isDnd = 0
    var ackSeqno = 0L
    var ackTs = 0L
    var sessionTs = 0L
    var unreadCount = 0
    var lastMsg: bilibili.im.type.Msg? = null
    var groupType = 0
    var canFold = 0
    var status = 0
    var maxSeqno = 0L
    var newPushMsg = 0
    var setting = 0
    var isGuardian = 0
    var isIntercept = 0
    var isTrust = 0
    var systemMsgType = 0
    var accountInfo: bilibili.im.type.AccountInfo? = null
    var liveStatus = 0
    var bizMsgUnreadCount = 0
    var userLabel: bilibili.im.type.UserLabel? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> talkerId = _fieldValue as Long
            2 -> sessionType = _fieldValue as Int
            3 -> atSeqno = _fieldValue as Long
            4 -> topTs = _fieldValue as Long
            5 -> groupName = _fieldValue as String
            6 -> groupCover = _fieldValue as String
            7 -> isFollow = _fieldValue as Int
            8 -> isDnd = _fieldValue as Int
            9 -> ackSeqno = _fieldValue as Long
            10 -> ackTs = _fieldValue as Long
            11 -> sessionTs = _fieldValue as Long
            12 -> unreadCount = _fieldValue as Int
            13 -> lastMsg = _fieldValue as bilibili.im.type.Msg
            14 -> groupType = _fieldValue as Int
            15 -> canFold = _fieldValue as Int
            16 -> status = _fieldValue as Int
            17 -> maxSeqno = _fieldValue as Long
            18 -> newPushMsg = _fieldValue as Int
            19 -> setting = _fieldValue as Int
            20 -> isGuardian = _fieldValue as Int
            21 -> isIntercept = _fieldValue as Int
            22 -> isTrust = _fieldValue as Int
            23 -> systemMsgType = _fieldValue as Int
            24 -> accountInfo = _fieldValue as bilibili.im.type.AccountInfo
            25 -> liveStatus = _fieldValue as Int
            26 -> bizMsgUnreadCount = _fieldValue as Int
            27 -> userLabel = _fieldValue as bilibili.im.type.UserLabel
        }
    }

    return SessionInfo(talkerId, sessionType, atSeqno, topTs,
        groupName, groupCover, isFollow, isDnd,
        ackSeqno, ackTs, sessionTs, unreadCount,
        lastMsg, groupType, canFold, status,
        maxSeqno, newPushMsg, setting, isGuardian,
        isIntercept, isTrust, systemMsgType, accountInfo,
        liveStatus, bizMsgUnreadCount, userLabel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserLabel")
public fun UserLabel?.orDefault(): bilibili.im.type.UserLabel = this ?: UserLabel.defaultInstance

private fun UserLabel.protoMergeImpl(plus: pbandk.Message?): UserLabel = (plus as? UserLabel)?.let {
    it.copy(
        medal = medal?.plus(plus.medal) ?: plus.medal,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserLabel.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserLabel {
    var labelType = 0
    var medal: bilibili.im.type.Medal? = null
    var guardianRelation = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> labelType = _fieldValue as Int
            2 -> medal = _fieldValue as bilibili.im.type.Medal
            3 -> guardianRelation = _fieldValue as Int
        }
    }

    return UserLabel(labelType, medal, guardianRelation, unknownFields)
}
