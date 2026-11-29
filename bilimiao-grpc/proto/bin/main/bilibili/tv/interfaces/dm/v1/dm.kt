@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.tv.interfaces.dm.v1

@pbandk.Export
public data class Chronos(
    val md5: String = "",
    val file: String = "",
    val sign: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.Chronos = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.Chronos> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.Chronos> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.Chronos by lazy { bilibili.tv.interfaces.dm.v1.Chronos() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.Chronos = bilibili.tv.interfaces.dm.v1.Chronos.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.Chronos> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.Chronos",
            messageClass = bilibili.tv.interfaces.dm.v1.Chronos::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.tv.interfaces.dm.v1.Chronos::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "file",
                        value = bilibili.tv.interfaces.dm.v1.Chronos::file
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.tv.interfaces.dm.v1.Chronos::sign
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
    val display: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.CommandDm = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDm> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.CommandDm> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.CommandDm by lazy { bilibili.tv.interfaces.dm.v1.CommandDm() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.CommandDm = bilibili.tv.interfaces.dm.v1.CommandDm.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDm> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.CommandDm",
            messageClass = bilibili.tv.interfaces.dm.v1.CommandDm::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "command",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::command
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctime",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mtime",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extra",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idStr",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::idStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "display",
                        value = bilibili.tv.interfaces.dm.v1.CommandDm::display
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CommandDmOtt(
    val id: Long = 0L,
    val oid: Long = 0L,
    val mid: Long = 0L,
    val type: Int = 0,
    val command: String = "",
    val content: String = "",
    val state: Int = 0,
    val progress: Int = 0,
    val ctime: String = "",
    val mtime: String = "",
    val extra: String = "",
    val idStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.CommandDmOtt = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmOtt> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.CommandDmOtt> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.CommandDmOtt by lazy { bilibili.tv.interfaces.dm.v1.CommandDmOtt() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.CommandDmOtt = bilibili.tv.interfaces.dm.v1.CommandDmOtt.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmOtt> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.CommandDmOtt",
            messageClass = bilibili.tv.interfaces.dm.v1.CommandDmOtt::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "command",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::command
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ctime",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mtime",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "extra",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id_str",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmOtt::idStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CommandDmsOttReply(
    val commandDmsOtt: List<bilibili.tv.interfaces.dm.v1.CommandDmOtt> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.CommandDmsOttReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmsOttReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.CommandDmsOttReply> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.CommandDmsOttReply by lazy { bilibili.tv.interfaces.dm.v1.CommandDmsOttReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.CommandDmsOttReply = bilibili.tv.interfaces.dm.v1.CommandDmsOttReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmsOttReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.CommandDmsOttReply",
            messageClass = bilibili.tv.interfaces.dm.v1.CommandDmsOttReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command_dms_ott",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.CommandDmOtt>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.CommandDmOtt.Companion)),
                        jsonName = "commandDmsOtt",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmsOttReply::commandDmsOtt
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CommandDmsOttReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.CommandDmsOttReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmsOttReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.CommandDmsOttReq> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.CommandDmsOttReq by lazy { bilibili.tv.interfaces.dm.v1.CommandDmsOttReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.CommandDmsOttReq = bilibili.tv.interfaces.dm.v1.CommandDmsOttReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.CommandDmsOttReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.CommandDmsOttReq",
            messageClass = bilibili.tv.interfaces.dm.v1.CommandDmsOttReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmsOttReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmsOttReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.tv.interfaces.dm.v1.CommandDmsOttReq::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmakuAIFlag(
    val dmFlags: List<bilibili.tv.interfaces.dm.v1.DanmakuFlag> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmakuAIFlag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuAIFlag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmakuAIFlag> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmakuAIFlag by lazy { bilibili.tv.interfaces.dm.v1.DanmakuAIFlag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmakuAIFlag = bilibili.tv.interfaces.dm.v1.DanmakuAIFlag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuAIFlag> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmakuAIFlag",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmakuAIFlag::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dm_flags",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.DanmakuFlag>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmakuFlag.Companion)),
                        jsonName = "dmFlags",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuAIFlag::dmFlags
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
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmakuElem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuElem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmakuElem> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmakuElem by lazy { bilibili.tv.interfaces.dm.v1.DanmakuElem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmakuElem = bilibili.tv.interfaces.dm.v1.DanmakuElem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuElem> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmakuElem",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmakuElem::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "mode",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::mode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fontsize",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fontsize",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::fontsize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "color",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "midHash",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "midHash",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::midHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "content",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "weight",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "weight",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::weight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "action",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pool",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pool",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::pool
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idStr",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::idStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attr",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuElem::attr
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
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmakuFlag = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuFlag> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmakuFlag> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmakuFlag by lazy { bilibili.tv.interfaces.dm.v1.DanmakuFlag() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmakuFlag = bilibili.tv.interfaces.dm.v1.DanmakuFlag.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuFlag> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmakuFlag",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmakuFlag::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dmid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dmid",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuFlag::dmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flag",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.UInt32(),
                        jsonName = "flag",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuFlag::flag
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
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig by lazy { bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_flag",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "recFlag",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig::recFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "recText",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig::recText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rec_switch",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "recSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig::recSwitch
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
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig by lazy { bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_use_default_config",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuUseDefaultConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuUseDefaultConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_switch",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuAiRecommendedSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevel",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuAiRecommendedLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blocktop",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlocktop",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockscroll",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockscroll",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockbottom",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockbottom",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockcolorful",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockcolorful",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockcolorful
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockrepeat",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockrepeat",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockrepeat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockspecial",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockspecial",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuBlockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_opacity",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuOpacity",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_scalingfactor",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuScalingfactor",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuScalingfactor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuDomain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_speed",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSpeed",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuSpeed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_switch",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "inlinePlayerDanmakuSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::inlinePlayerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_senior_mode_switch",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSeniorModeSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig::playerDanmakuSeniorModeSwitch
                    )
                )
            }
        )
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
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig by lazy { bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::class,
            messageCompanion = this,
            fields = buildList(19) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_switch",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_switch_save",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuSwitchSave",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuSwitchSave
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_use_default_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuUseDefaultConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuUseDefaultConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_switch",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuAiRecommendedSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ai_recommended_level",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuAiRecommendedLevel",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuAiRecommendedLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blocktop",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlocktop",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlocktop
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockscroll",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockscroll",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlockscroll
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockbottom",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockbottom",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlockbottom
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockcolorful",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockcolorful",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlockcolorful
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockrepeat",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockrepeat",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlockrepeat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_blockspecial",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuBlockspecial",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuBlockspecial
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_opacity",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuOpacity",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_scalingfactor",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuScalingfactor",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuScalingfactor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuDomain
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_speed",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuSpeed",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuSpeed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_enableblocklist",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playerDanmakuEnableblocklist",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuEnableblocklist
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_switch",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "inlinePlayerDanmakuSwitch",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::inlinePlayerDanmakuSwitch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "inline_player_danmaku_config",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "inlinePlayerDanmakuConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::inlinePlayerDanmakuConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_ios_switch_save",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playerDanmakuIosSwitchSave",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig::playerDanmakuIosSwitchSave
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
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig by lazy { bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig = bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "progress",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_danmaku_domain",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "playerDanmakuDomain",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig::playerDanmakuDomain
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DanmuPlayerViewConfig(
    val danmukuDefaultPlayerConfig: bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig? = null,
    val danmukuPlayerConfig: bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig? = null,
    val danmukuPlayerDynamicConfig: List<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig by lazy { bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig",
            messageClass = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_default_player_config",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig.Companion),
                        jsonName = "danmukuDefaultPlayerConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig::danmukuDefaultPlayerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_player_config",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig.Companion),
                        jsonName = "danmukuPlayerConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig::danmukuPlayerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "danmuku_player_dynamic_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig.Companion)),
                        jsonName = "danmukuPlayerDynamicConfig",
                        value = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig::danmukuPlayerDynamicConfig
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmSegMobileReply(
    val elems: List<bilibili.tv.interfaces.dm.v1.DanmakuElem> = emptyList(),
    val state: Int = 0,
    val aiFlag: bilibili.tv.interfaces.dm.v1.DanmakuAIFlag? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DmSegMobileReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmSegMobileReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DmSegMobileReply> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DmSegMobileReply by lazy { bilibili.tv.interfaces.dm.v1.DmSegMobileReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DmSegMobileReply = bilibili.tv.interfaces.dm.v1.DmSegMobileReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmSegMobileReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DmSegMobileReply",
            messageClass = bilibili.tv.interfaces.dm.v1.DmSegMobileReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "elems",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.DanmakuElem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmakuElem.Companion)),
                        jsonName = "elems",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReply::elems
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReply::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_flag",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmakuAIFlag.Companion),
                        jsonName = "aiFlag",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReply::aiFlag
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
    val from: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DmSegMobileReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmSegMobileReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DmSegMobileReq> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DmSegMobileReq by lazy { bilibili.tv.interfaces.dm.v1.DmSegMobileReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DmSegMobileReq = bilibili.tv.interfaces.dm.v1.DmSegMobileReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmSegMobileReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DmSegMobileReq",
            messageClass = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_index",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "segmentIndex",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::segmentIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "from",
                        value = bilibili.tv.interfaces.dm.v1.DmSegMobileReq::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DmViewReply(
    val closed: Boolean = false,
    val mask: bilibili.tv.interfaces.dm.v1.VideoMask? = null,
    val subtitle: bilibili.tv.interfaces.dm.v1.VideoSubtitle? = null,
    val specialDms: List<String> = emptyList(),
    val aiFlag: bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig? = null,
    val playerConfig: bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig? = null,
    val sendBoxStyle: Int = 0,
    val allow: Boolean = false,
    val checkBox: String = "",
    val checkBoxShowMsg: String = "",
    val textPlaceholder: String = "",
    val inputPlaceholder: String = "",
    val commandClose: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DmViewReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmViewReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DmViewReply> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DmViewReply by lazy { bilibili.tv.interfaces.dm.v1.DmViewReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DmViewReply = bilibili.tv.interfaces.dm.v1.DmViewReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmViewReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DmViewReply",
            messageClass = bilibili.tv.interfaces.dm.v1.DmViewReply::class,
            messageCompanion = this,
            fields = buildList(13) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "closed",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "closed",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::closed
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.VideoMask.Companion),
                        jsonName = "mask",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::mask
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.VideoSubtitle.Companion),
                        jsonName = "subtitle",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "special_dms",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "specialDms",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::specialDms
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ai_flag",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig.Companion),
                        jsonName = "aiFlag",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::aiFlag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_config",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig.Companion),
                        jsonName = "playerConfig",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::playerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "send_box_style",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sendBoxStyle",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::sendBoxStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "allow",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::allow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkBox",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::checkBox
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "check_box_show_msg",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "checkBoxShowMsg",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::checkBoxShowMsg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_placeholder",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textPlaceholder",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::textPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "input_placeholder",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "inputPlaceholder",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::inputPlaceholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command_close",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "commandClose",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReply::commandClose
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
    val from: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.DmViewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmViewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.DmViewReq> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.DmViewReq by lazy { bilibili.tv.interfaces.dm.v1.DmViewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.DmViewReq = bilibili.tv.interfaces.dm.v1.DmViewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.DmViewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.DmViewReq",
            messageClass = bilibili.tv.interfaces.dm.v1.DmViewReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_hard_boot",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isHardBoot",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::isHardBoot
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "from",
                        value = bilibili.tv.interfaces.dm.v1.DmViewReq::from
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
    val author: bilibili.tv.interfaces.dm.v1.UserInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.SubtitleItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.SubtitleItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.SubtitleItem> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.SubtitleItem by lazy { bilibili.tv.interfaces.dm.v1.SubtitleItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.SubtitleItem = bilibili.tv.interfaces.dm.v1.SubtitleItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.SubtitleItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.SubtitleItem",
            messageClass = bilibili.tv.interfaces.dm.v1.SubtitleItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id_str",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "idStr",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::idStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lan",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::lan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan_doc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDoc",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::lanDoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitleUrl",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::subtitleUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.UserInfo.Companion),
                        jsonName = "author",
                        value = bilibili.tv.interfaces.dm.v1.SubtitleItem::author
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TvViewProgressReply(
    val videoGuide: bilibili.tv.interfaces.dm.v1.VideoGuide? = null,
    val chronos: bilibili.tv.interfaces.dm.v1.Chronos? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.TvViewProgressReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.TvViewProgressReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.TvViewProgressReply> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.TvViewProgressReply by lazy { bilibili.tv.interfaces.dm.v1.TvViewProgressReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.TvViewProgressReply = bilibili.tv.interfaces.dm.v1.TvViewProgressReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.TvViewProgressReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.TvViewProgressReply",
            messageClass = bilibili.tv.interfaces.dm.v1.TvViewProgressReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_guide",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.VideoGuide.Companion),
                        jsonName = "videoGuide",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReply::videoGuide
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "chronos",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.Chronos.Companion),
                        jsonName = "chronos",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReply::chronos
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TvViewProgressReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val upMid: Long = 0L,
    val engineVersion: String = "",
    val messageProtocol: String = "",
    val serviceKey: String = "",
    val sid: Long = 0L,
    val pid: Long = 0L,
    val from: Long = 0L,
    val guestAccessKey: String = "",
    val epid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.TvViewProgressReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.TvViewProgressReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.TvViewProgressReq> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.TvViewProgressReq by lazy { bilibili.tv.interfaces.dm.v1.TvViewProgressReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.TvViewProgressReq = bilibili.tv.interfaces.dm.v1.TvViewProgressReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.TvViewProgressReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.TvViewProgressReq",
            messageClass = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "engine_version",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "engineVersion",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::engineVersion
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message_protocol",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "messageProtocol",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::messageProtocol
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "service_key",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "serviceKey",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::serviceKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pid",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::pid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "from",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guest_access_key",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "guestAccessKey",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::guestAccessKey
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epid",
                        value = bilibili.tv.interfaces.dm.v1.TvViewProgressReq::epid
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
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.UserInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.UserInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.UserInfo> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.UserInfo by lazy { bilibili.tv.interfaces.dm.v1.UserInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.UserInfo = bilibili.tv.interfaces.dm.v1.UserInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.UserInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.UserInfo",
            messageClass = bilibili.tv.interfaces.dm.v1.UserInfo::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sex",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sex",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::sex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sign",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sign",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::sign
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rank",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rank",
                        value = bilibili.tv.interfaces.dm.v1.UserInfo::rank
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class VideoGuide(
    val commandDms: List<bilibili.tv.interfaces.dm.v1.CommandDm> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.VideoGuide = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoGuide> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.VideoGuide> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.VideoGuide by lazy { bilibili.tv.interfaces.dm.v1.VideoGuide() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.VideoGuide = bilibili.tv.interfaces.dm.v1.VideoGuide.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoGuide> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.VideoGuide",
            messageClass = bilibili.tv.interfaces.dm.v1.VideoGuide::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "command_dms",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.CommandDm>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.CommandDm.Companion)),
                        jsonName = "commandDms",
                        value = bilibili.tv.interfaces.dm.v1.VideoGuide::commandDms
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
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.VideoMask = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoMask> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.VideoMask> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.VideoMask by lazy { bilibili.tv.interfaces.dm.v1.VideoMask() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.VideoMask = bilibili.tv.interfaces.dm.v1.VideoMask.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoMask> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.VideoMask",
            messageClass = bilibili.tv.interfaces.dm.v1.VideoMask::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.tv.interfaces.dm.v1.VideoMask::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plat",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "plat",
                        value = bilibili.tv.interfaces.dm.v1.VideoMask::plat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fps",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fps",
                        value = bilibili.tv.interfaces.dm.v1.VideoMask::fps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "time",
                        value = bilibili.tv.interfaces.dm.v1.VideoMask::time
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "maskUrl",
                        value = bilibili.tv.interfaces.dm.v1.VideoMask::maskUrl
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
    val subtitles: List<bilibili.tv.interfaces.dm.v1.SubtitleItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.tv.interfaces.dm.v1.VideoSubtitle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoSubtitle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.tv.interfaces.dm.v1.VideoSubtitle> {
        public val defaultInstance: bilibili.tv.interfaces.dm.v1.VideoSubtitle by lazy { bilibili.tv.interfaces.dm.v1.VideoSubtitle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.tv.interfaces.dm.v1.VideoSubtitle = bilibili.tv.interfaces.dm.v1.VideoSubtitle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.tv.interfaces.dm.v1.VideoSubtitle> = pbandk.MessageDescriptor(
            fullName = "bilibili.tv.interfaces.dm.v1.VideoSubtitle",
            messageClass = bilibili.tv.interfaces.dm.v1.VideoSubtitle::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lan",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lan",
                        value = bilibili.tv.interfaces.dm.v1.VideoSubtitle::lan
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lanDoc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lanDoc",
                        value = bilibili.tv.interfaces.dm.v1.VideoSubtitle::lanDoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitles",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.tv.interfaces.dm.v1.SubtitleItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.tv.interfaces.dm.v1.SubtitleItem.Companion)),
                        jsonName = "subtitles",
                        value = bilibili.tv.interfaces.dm.v1.VideoSubtitle::subtitles
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForChronos")
public fun Chronos?.orDefault(): bilibili.tv.interfaces.dm.v1.Chronos = this ?: Chronos.defaultInstance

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
@pbandk.JsName("orDefaultForCommandDm")
public fun CommandDm?.orDefault(): bilibili.tv.interfaces.dm.v1.CommandDm = this ?: CommandDm.defaultInstance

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
    var display = 0L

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
            11 -> display = _fieldValue as Long
        }
    }

    return CommandDm(id, oid, mid, command,
        content, progress, ctime, mtime,
        extra, idStr, display, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommandDmOtt")
public fun CommandDmOtt?.orDefault(): bilibili.tv.interfaces.dm.v1.CommandDmOtt = this ?: CommandDmOtt.defaultInstance

private fun CommandDmOtt.protoMergeImpl(plus: pbandk.Message?): CommandDmOtt = (plus as? CommandDmOtt)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommandDmOtt.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommandDmOtt {
    var id = 0L
    var oid = 0L
    var mid = 0L
    var type = 0
    var command = ""
    var content = ""
    var state = 0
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
            4 -> type = _fieldValue as Int
            5 -> command = _fieldValue as String
            6 -> content = _fieldValue as String
            7 -> state = _fieldValue as Int
            8 -> progress = _fieldValue as Int
            9 -> ctime = _fieldValue as String
            10 -> mtime = _fieldValue as String
            11 -> extra = _fieldValue as String
            12 -> idStr = _fieldValue as String
        }
    }

    return CommandDmOtt(id, oid, mid, type,
        command, content, state, progress,
        ctime, mtime, extra, idStr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommandDmsOttReply")
public fun CommandDmsOttReply?.orDefault(): bilibili.tv.interfaces.dm.v1.CommandDmsOttReply = this ?: CommandDmsOttReply.defaultInstance

private fun CommandDmsOttReply.protoMergeImpl(plus: pbandk.Message?): CommandDmsOttReply = (plus as? CommandDmsOttReply)?.let {
    it.copy(
        commandDmsOtt = commandDmsOtt + plus.commandDmsOtt,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommandDmsOttReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommandDmsOttReply {
    var commandDmsOtt: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.CommandDmOtt>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> commandDmsOtt = (commandDmsOtt ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.CommandDmOtt> }
        }
    }

    return CommandDmsOttReply(pbandk.ListWithSize.Builder.fixed(commandDmsOtt), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommandDmsOttReq")
public fun CommandDmsOttReq?.orDefault(): bilibili.tv.interfaces.dm.v1.CommandDmsOttReq = this ?: CommandDmsOttReq.defaultInstance

private fun CommandDmsOttReq.protoMergeImpl(plus: pbandk.Message?): CommandDmsOttReq = (plus as? CommandDmsOttReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommandDmsOttReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommandDmsOttReq {
    var aid = 0L
    var cid = 0L
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> mid = _fieldValue as Long
        }
    }

    return CommandDmsOttReq(aid, cid, mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuAIFlag")
public fun DanmakuAIFlag?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmakuAIFlag = this ?: DanmakuAIFlag.defaultInstance

private fun DanmakuAIFlag.protoMergeImpl(plus: pbandk.Message?): DanmakuAIFlag = (plus as? DanmakuAIFlag)?.let {
    it.copy(
        dmFlags = dmFlags + plus.dmFlags,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmakuAIFlag.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmakuAIFlag {
    var dmFlags: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.DanmakuFlag>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dmFlags = (dmFlags ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.DanmakuFlag> }
        }
    }

    return DanmakuAIFlag(pbandk.ListWithSize.Builder.fixed(dmFlags), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuElem")
public fun DanmakuElem?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmakuElem = this ?: DanmakuElem.defaultInstance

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
        }
    }

    return DanmakuElem(id, progress, mode, fontsize,
        color, midHash, content, ctime,
        weight, action, pool, idStr,
        attr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmakuFlag")
public fun DanmakuFlag?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmakuFlag = this ?: DanmakuFlag.defaultInstance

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
public fun DanmakuFlagConfig?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig = this ?: DanmakuFlagConfig.defaultInstance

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
public fun DanmuDefaultPlayerConfig?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig = this ?: DanmuDefaultPlayerConfig.defaultInstance

private fun DanmuDefaultPlayerConfig.protoMergeImpl(plus: pbandk.Message?): DanmuDefaultPlayerConfig = (plus as? DanmuDefaultPlayerConfig)?.let {
    it.copy(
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
        }
    }

    return DanmuDefaultPlayerConfig(playerDanmakuUseDefaultConfig, playerDanmakuAiRecommendedSwitch, playerDanmakuAiRecommendedLevel, playerDanmakuBlocktop,
        playerDanmakuBlockscroll, playerDanmakuBlockbottom, playerDanmakuBlockcolorful, playerDanmakuBlockrepeat,
        playerDanmakuBlockspecial, playerDanmakuOpacity, playerDanmakuScalingfactor, playerDanmakuDomain,
        playerDanmakuSpeed, inlinePlayerDanmakuSwitch, playerDanmakuSeniorModeSwitch, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerConfig")
public fun DanmuPlayerConfig?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig = this ?: DanmuPlayerConfig.defaultInstance

private fun DanmuPlayerConfig.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerConfig = (plus as? DanmuPlayerConfig)?.let {
    it.copy(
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
        }
    }

    return DanmuPlayerConfig(playerDanmakuSwitch, playerDanmakuSwitchSave, playerDanmakuUseDefaultConfig, playerDanmakuAiRecommendedSwitch,
        playerDanmakuAiRecommendedLevel, playerDanmakuBlocktop, playerDanmakuBlockscroll, playerDanmakuBlockbottom,
        playerDanmakuBlockcolorful, playerDanmakuBlockrepeat, playerDanmakuBlockspecial, playerDanmakuOpacity,
        playerDanmakuScalingfactor, playerDanmakuDomain, playerDanmakuSpeed, playerDanmakuEnableblocklist,
        inlinePlayerDanmakuSwitch, inlinePlayerDanmakuConfig, playerDanmakuIosSwitchSave, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDanmuPlayerDynamicConfig")
public fun DanmuPlayerDynamicConfig?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig = this ?: DanmuPlayerDynamicConfig.defaultInstance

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
public fun DanmuPlayerViewConfig?.orDefault(): bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig = this ?: DanmuPlayerViewConfig.defaultInstance

private fun DanmuPlayerViewConfig.protoMergeImpl(plus: pbandk.Message?): DanmuPlayerViewConfig = (plus as? DanmuPlayerViewConfig)?.let {
    it.copy(
        danmukuDefaultPlayerConfig = danmukuDefaultPlayerConfig?.plus(plus.danmukuDefaultPlayerConfig) ?: plus.danmukuDefaultPlayerConfig,
        danmukuPlayerConfig = danmukuPlayerConfig?.plus(plus.danmukuPlayerConfig) ?: plus.danmukuPlayerConfig,
        danmukuPlayerDynamicConfig = danmukuPlayerDynamicConfig + plus.danmukuPlayerDynamicConfig,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DanmuPlayerViewConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DanmuPlayerViewConfig {
    var danmukuDefaultPlayerConfig: bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig? = null
    var danmukuPlayerConfig: bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig? = null
    var danmukuPlayerDynamicConfig: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> danmukuDefaultPlayerConfig = _fieldValue as bilibili.tv.interfaces.dm.v1.DanmuDefaultPlayerConfig
            2 -> danmukuPlayerConfig = _fieldValue as bilibili.tv.interfaces.dm.v1.DanmuPlayerConfig
            3 -> danmukuPlayerDynamicConfig = (danmukuPlayerDynamicConfig ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.DanmuPlayerDynamicConfig> }
        }
    }

    return DanmuPlayerViewConfig(danmukuDefaultPlayerConfig, danmukuPlayerConfig, pbandk.ListWithSize.Builder.fixed(danmukuPlayerDynamicConfig), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegMobileReply")
public fun DmSegMobileReply?.orDefault(): bilibili.tv.interfaces.dm.v1.DmSegMobileReply = this ?: DmSegMobileReply.defaultInstance

private fun DmSegMobileReply.protoMergeImpl(plus: pbandk.Message?): DmSegMobileReply = (plus as? DmSegMobileReply)?.let {
    it.copy(
        elems = elems + plus.elems,
        aiFlag = aiFlag?.plus(plus.aiFlag) ?: plus.aiFlag,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmSegMobileReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmSegMobileReply {
    var elems: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.DanmakuElem>? = null
    var state = 0
    var aiFlag: bilibili.tv.interfaces.dm.v1.DanmakuAIFlag? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> elems = (elems ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.DanmakuElem> }
            2 -> state = _fieldValue as Int
            3 -> aiFlag = _fieldValue as bilibili.tv.interfaces.dm.v1.DanmakuAIFlag
        }
    }

    return DmSegMobileReply(pbandk.ListWithSize.Builder.fixed(elems), state, aiFlag, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmSegMobileReq")
public fun DmSegMobileReq?.orDefault(): bilibili.tv.interfaces.dm.v1.DmSegMobileReq = this ?: DmSegMobileReq.defaultInstance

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
    var from = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> segmentIndex = _fieldValue as Long
            5 -> teenagersMode = _fieldValue as Int
            6 -> from = _fieldValue as Long
        }
    }

    return DmSegMobileReq(pid, oid, type, segmentIndex,
        teenagersMode, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmViewReply")
public fun DmViewReply?.orDefault(): bilibili.tv.interfaces.dm.v1.DmViewReply = this ?: DmViewReply.defaultInstance

private fun DmViewReply.protoMergeImpl(plus: pbandk.Message?): DmViewReply = (plus as? DmViewReply)?.let {
    it.copy(
        mask = mask?.plus(plus.mask) ?: plus.mask,
        subtitle = subtitle?.plus(plus.subtitle) ?: plus.subtitle,
        specialDms = specialDms + plus.specialDms,
        aiFlag = aiFlag?.plus(plus.aiFlag) ?: plus.aiFlag,
        playerConfig = playerConfig?.plus(plus.playerConfig) ?: plus.playerConfig,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DmViewReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DmViewReply {
    var closed = false
    var mask: bilibili.tv.interfaces.dm.v1.VideoMask? = null
    var subtitle: bilibili.tv.interfaces.dm.v1.VideoSubtitle? = null
    var specialDms: pbandk.ListWithSize.Builder<String>? = null
    var aiFlag: bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig? = null
    var playerConfig: bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig? = null
    var sendBoxStyle = 0
    var allow = false
    var checkBox = ""
    var checkBoxShowMsg = ""
    var textPlaceholder = ""
    var inputPlaceholder = ""
    var commandClose = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> closed = _fieldValue as Boolean
            2 -> mask = _fieldValue as bilibili.tv.interfaces.dm.v1.VideoMask
            3 -> subtitle = _fieldValue as bilibili.tv.interfaces.dm.v1.VideoSubtitle
            4 -> specialDms = (specialDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            5 -> aiFlag = _fieldValue as bilibili.tv.interfaces.dm.v1.DanmakuFlagConfig
            6 -> playerConfig = _fieldValue as bilibili.tv.interfaces.dm.v1.DanmuPlayerViewConfig
            7 -> sendBoxStyle = _fieldValue as Int
            8 -> allow = _fieldValue as Boolean
            9 -> checkBox = _fieldValue as String
            10 -> checkBoxShowMsg = _fieldValue as String
            11 -> textPlaceholder = _fieldValue as String
            12 -> inputPlaceholder = _fieldValue as String
            13 -> commandClose = _fieldValue as Boolean
        }
    }

    return DmViewReply(closed, mask, subtitle, pbandk.ListWithSize.Builder.fixed(specialDms),
        aiFlag, playerConfig, sendBoxStyle, allow,
        checkBox, checkBoxShowMsg, textPlaceholder, inputPlaceholder,
        commandClose, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDmViewReq")
public fun DmViewReq?.orDefault(): bilibili.tv.interfaces.dm.v1.DmViewReq = this ?: DmViewReq.defaultInstance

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
    var from = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pid = _fieldValue as Long
            2 -> oid = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> spmid = _fieldValue as String
            5 -> isHardBoot = _fieldValue as Int
            6 -> from = _fieldValue as Long
        }
    }

    return DmViewReq(pid, oid, type, spmid,
        isHardBoot, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubtitleItem")
public fun SubtitleItem?.orDefault(): bilibili.tv.interfaces.dm.v1.SubtitleItem = this ?: SubtitleItem.defaultInstance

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
    var author: bilibili.tv.interfaces.dm.v1.UserInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> idStr = _fieldValue as String
            3 -> lan = _fieldValue as String
            4 -> lanDoc = _fieldValue as String
            5 -> subtitleUrl = _fieldValue as String
            6 -> author = _fieldValue as bilibili.tv.interfaces.dm.v1.UserInfo
        }
    }

    return SubtitleItem(id, idStr, lan, lanDoc,
        subtitleUrl, author, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTvViewProgressReply")
public fun TvViewProgressReply?.orDefault(): bilibili.tv.interfaces.dm.v1.TvViewProgressReply = this ?: TvViewProgressReply.defaultInstance

private fun TvViewProgressReply.protoMergeImpl(plus: pbandk.Message?): TvViewProgressReply = (plus as? TvViewProgressReply)?.let {
    it.copy(
        videoGuide = videoGuide?.plus(plus.videoGuide) ?: plus.videoGuide,
        chronos = chronos?.plus(plus.chronos) ?: plus.chronos,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TvViewProgressReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TvViewProgressReply {
    var videoGuide: bilibili.tv.interfaces.dm.v1.VideoGuide? = null
    var chronos: bilibili.tv.interfaces.dm.v1.Chronos? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> videoGuide = _fieldValue as bilibili.tv.interfaces.dm.v1.VideoGuide
            2 -> chronos = _fieldValue as bilibili.tv.interfaces.dm.v1.Chronos
        }
    }

    return TvViewProgressReply(videoGuide, chronos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTvViewProgressReq")
public fun TvViewProgressReq?.orDefault(): bilibili.tv.interfaces.dm.v1.TvViewProgressReq = this ?: TvViewProgressReq.defaultInstance

private fun TvViewProgressReq.protoMergeImpl(plus: pbandk.Message?): TvViewProgressReq = (plus as? TvViewProgressReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TvViewProgressReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TvViewProgressReq {
    var aid = 0L
    var cid = 0L
    var upMid = 0L
    var engineVersion = ""
    var messageProtocol = ""
    var serviceKey = ""
    var sid = 0L
    var pid = 0L
    var from = 0L
    var guestAccessKey = ""
    var epid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> upMid = _fieldValue as Long
            4 -> engineVersion = _fieldValue as String
            5 -> messageProtocol = _fieldValue as String
            6 -> serviceKey = _fieldValue as String
            7 -> sid = _fieldValue as Long
            8 -> pid = _fieldValue as Long
            9 -> from = _fieldValue as Long
            10 -> guestAccessKey = _fieldValue as String
            11 -> epid = _fieldValue as Long
        }
    }

    return TvViewProgressReq(aid, cid, upMid, engineVersion,
        messageProtocol, serviceKey, sid, pid,
        from, guestAccessKey, epid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserInfo")
public fun UserInfo?.orDefault(): bilibili.tv.interfaces.dm.v1.UserInfo = this ?: UserInfo.defaultInstance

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
@pbandk.JsName("orDefaultForVideoGuide")
public fun VideoGuide?.orDefault(): bilibili.tv.interfaces.dm.v1.VideoGuide = this ?: VideoGuide.defaultInstance

private fun VideoGuide.protoMergeImpl(plus: pbandk.Message?): VideoGuide = (plus as? VideoGuide)?.let {
    it.copy(
        commandDms = commandDms + plus.commandDms,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun VideoGuide.Companion.decodeWithImpl(u: pbandk.MessageDecoder): VideoGuide {
    var commandDms: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.CommandDm>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            2 -> commandDms = (commandDms ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.CommandDm> }
        }
    }

    return VideoGuide(pbandk.ListWithSize.Builder.fixed(commandDms), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForVideoMask")
public fun VideoMask?.orDefault(): bilibili.tv.interfaces.dm.v1.VideoMask = this ?: VideoMask.defaultInstance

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
public fun VideoSubtitle?.orDefault(): bilibili.tv.interfaces.dm.v1.VideoSubtitle = this ?: VideoSubtitle.defaultInstance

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
    var subtitles: pbandk.ListWithSize.Builder<bilibili.tv.interfaces.dm.v1.SubtitleItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lan = _fieldValue as String
            2 -> lanDoc = _fieldValue as String
            3 -> subtitles = (subtitles ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.tv.interfaces.dm.v1.SubtitleItem> }
        }
    }

    return VideoSubtitle(lan, lanDoc, pbandk.ListWithSize.Builder.fixed(subtitles), unknownFields)
}
