@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.im.interfaces.inner.interfaces.v1

@pbandk.Export
public data class BanUser(
    val uid: Long = 0L,
    val limit: Int = 0,
    val time: Int = 0,
    val mode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.inner.interfaces.v1.BanUser = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.BanUser> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.inner.interfaces.v1.BanUser> {
        public val defaultInstance: bilibili.im.interfaces.inner.interfaces.v1.BanUser by lazy { bilibili.im.interfaces.inner.interfaces.v1.BanUser() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.inner.interfaces.v1.BanUser = bilibili.im.interfaces.inner.interfaces.v1.BanUser.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.BanUser> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.inner.interface.v1.BanUser",
            messageClass = bilibili.im.interfaces.inner.interfaces.v1.BanUser::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt64(),
                        jsonName = "uid",
                        value = bilibili.im.interfaces.inner.interfaces.v1.BanUser::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "limit",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "limit",
                        value = bilibili.im.interfaces.inner.interfaces.v1.BanUser::limit
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "time",
                        value = bilibili.im.interfaces.inner.interfaces.v1.BanUser::time
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "mode",
                        value = bilibili.im.interfaces.inner.interfaces.v1.BanUser::mode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReqOpBlacklist(
    val banUsers: List<bilibili.im.interfaces.inner.interfaces.v1.BanUser> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist> {
        public val defaultInstance: bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist by lazy { bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist = bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.inner.interface.v1.ReqOpBlacklist",
            messageClass = bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ban_users",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.im.interfaces.inner.interfaces.v1.BanUser>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.im.interfaces.inner.interfaces.v1.BanUser.Companion)),
                        jsonName = "banUsers",
                        value = bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist::banUsers
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RspOpBlacklist(
    val failedUsers: List<Long> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist> {
        public val defaultInstance: bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist by lazy { bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist = bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist> = pbandk.MessageDescriptor(
            fullName = "bilibili.im.interface.inner.interface.v1.RspOpBlacklist",
            messageClass = bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "failed_users",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.UInt64(), packed = true),
                        jsonName = "failedUsers",
                        value = bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist::failedUsers
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForBanUser")
public fun BanUser?.orDefault(): bilibili.im.interfaces.inner.interfaces.v1.BanUser = this ?: BanUser.defaultInstance

private fun BanUser.protoMergeImpl(plus: pbandk.Message?): BanUser = (plus as? BanUser)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BanUser.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BanUser {
    var uid = 0L
    var limit = 0
    var time = 0
    var mode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> limit = _fieldValue as Int
            3 -> time = _fieldValue as Int
            4 -> mode = _fieldValue as Int
        }
    }

    return BanUser(uid, limit, time, mode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReqOpBlacklist")
public fun ReqOpBlacklist?.orDefault(): bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist = this ?: ReqOpBlacklist.defaultInstance

private fun ReqOpBlacklist.protoMergeImpl(plus: pbandk.Message?): ReqOpBlacklist = (plus as? ReqOpBlacklist)?.let {
    it.copy(
        banUsers = banUsers + plus.banUsers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReqOpBlacklist.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReqOpBlacklist {
    var banUsers: pbandk.ListWithSize.Builder<bilibili.im.interfaces.inner.interfaces.v1.BanUser>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> banUsers = (banUsers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.im.interfaces.inner.interfaces.v1.BanUser> }
        }
    }

    return ReqOpBlacklist(pbandk.ListWithSize.Builder.fixed(banUsers), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRspOpBlacklist")
public fun RspOpBlacklist?.orDefault(): bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist = this ?: RspOpBlacklist.defaultInstance

private fun RspOpBlacklist.protoMergeImpl(plus: pbandk.Message?): RspOpBlacklist = (plus as? RspOpBlacklist)?.let {
    it.copy(
        failedUsers = failedUsers + plus.failedUsers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RspOpBlacklist.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RspOpBlacklist {
    var failedUsers: pbandk.ListWithSize.Builder<Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> failedUsers = (failedUsers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
        }
    }

    return RspOpBlacklist(pbandk.ListWithSize.Builder.fixed(failedUsers), unknownFields)
}
