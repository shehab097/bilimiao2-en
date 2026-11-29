@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.live.app.room.v1

@pbandk.Export
public data class GetStudioListReq(
    val roomId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.live.app.room.v1.GetStudioListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.live.app.room.v1.GetStudioListReq> {
        public val defaultInstance: bilibili.live.app.room.v1.GetStudioListReq by lazy { bilibili.live.app.room.v1.GetStudioListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.app.room.v1.GetStudioListReq = bilibili.live.app.room.v1.GetStudioListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.live.app.room.v1.GetStudioListReq",
            messageClass = bilibili.live.app.room.v1.GetStudioListReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.live.app.room.v1.GetStudioListReq::roomId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetStudioListResp(
    val status: Long = 0L,
    val masterList: List<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.live.app.room.v1.GetStudioListResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.live.app.room.v1.GetStudioListResp> {
        public val defaultInstance: bilibili.live.app.room.v1.GetStudioListResp by lazy { bilibili.live.app.room.v1.GetStudioListResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.app.room.v1.GetStudioListResp = bilibili.live.app.room.v1.GetStudioListResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.live.app.room.v1.GetStudioListResp",
            messageClass = bilibili.live.app.room.v1.GetStudioListResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "status",
                        value = bilibili.live.app.room.v1.GetStudioListResp::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "master_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster.Companion)),
                        jsonName = "masterList",
                        value = bilibili.live.app.room.v1.GetStudioListResp::masterList
                    )
                )
            }
        )
    }

    public data class Pendants(
        val frame: bilibili.live.app.room.v1.GetStudioListResp.Pendant? = null,
        val badge: bilibili.live.app.room.v1.GetStudioListResp.Pendant? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.live.app.room.v1.GetStudioListResp.Pendants = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.Pendants> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.live.app.room.v1.GetStudioListResp.Pendants> {
            public val defaultInstance: bilibili.live.app.room.v1.GetStudioListResp.Pendants by lazy { bilibili.live.app.room.v1.GetStudioListResp.Pendants() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.app.room.v1.GetStudioListResp.Pendants = bilibili.live.app.room.v1.GetStudioListResp.Pendants.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.Pendants> = pbandk.MessageDescriptor(
                fullName = "bilibili.live.app.room.v1.GetStudioListResp.Pendants",
                messageClass = bilibili.live.app.room.v1.GetStudioListResp.Pendants::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "frame",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.app.room.v1.GetStudioListResp.Pendant.Companion),
                            jsonName = "frame",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendants::frame
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "badge",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.app.room.v1.GetStudioListResp.Pendant.Companion),
                            jsonName = "badge",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendants::badge
                        )
                    )
                }
            )
        }
    }

    public data class Pendant(
        val name: String = "",
        val position: Long = 0L,
        val value: String = "",
        val desc: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.live.app.room.v1.GetStudioListResp.Pendant = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.Pendant> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.live.app.room.v1.GetStudioListResp.Pendant> {
            public val defaultInstance: bilibili.live.app.room.v1.GetStudioListResp.Pendant by lazy { bilibili.live.app.room.v1.GetStudioListResp.Pendant() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.app.room.v1.GetStudioListResp.Pendant = bilibili.live.app.room.v1.GetStudioListResp.Pendant.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.Pendant> = pbandk.MessageDescriptor(
                fullName = "bilibili.live.app.room.v1.GetStudioListResp.Pendant",
                messageClass = bilibili.live.app.room.v1.GetStudioListResp.Pendant::class,
                messageCompanion = this,
                fields = buildList(4) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "name",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "name",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendant::name
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "position",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "position",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendant::position
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendant::value
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "desc",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "desc",
                            value = bilibili.live.app.room.v1.GetStudioListResp.Pendant::desc
                        )
                    )
                }
            )
        }
    }

    public data class StudioMaster(
        val uid: Long = 0L,
        val roomId: Long = 0L,
        val uname: String = "",
        val face: String = "",
        val pendants: bilibili.live.app.room.v1.GetStudioListResp.Pendants? = null,
        val tag: String = "",
        val tagType: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.live.app.room.v1.GetStudioListResp.StudioMaster = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster> {
            public val defaultInstance: bilibili.live.app.room.v1.GetStudioListResp.StudioMaster by lazy { bilibili.live.app.room.v1.GetStudioListResp.StudioMaster() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.app.room.v1.GetStudioListResp.StudioMaster = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster> = pbandk.MessageDescriptor(
                fullName = "bilibili.live.app.room.v1.GetStudioListResp.StudioMaster",
                messageClass = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::class,
                messageCompanion = this,
                fields = buildList(7) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "uid",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "uid",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::uid
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "room_id",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "roomId",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::roomId
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "uname",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "uname",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::uname
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "face",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "face",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::face
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "pendants",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.app.room.v1.GetStudioListResp.Pendants.Companion),
                            jsonName = "pendants",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::pendants
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "tag",
                            number = 6,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "tag",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::tag
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "tag_type",
                            number = 7,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "tagType",
                            value = bilibili.live.app.room.v1.GetStudioListResp.StudioMaster::tagType
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetStudioListReq")
public fun GetStudioListReq?.orDefault(): bilibili.live.app.room.v1.GetStudioListReq = this ?: GetStudioListReq.defaultInstance

private fun GetStudioListReq.protoMergeImpl(plus: pbandk.Message?): GetStudioListReq = (plus as? GetStudioListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetStudioListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetStudioListReq {
    var roomId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> roomId = _fieldValue as Long
        }
    }

    return GetStudioListReq(roomId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetStudioListResp")
public fun GetStudioListResp?.orDefault(): bilibili.live.app.room.v1.GetStudioListResp = this ?: GetStudioListResp.defaultInstance

private fun GetStudioListResp.protoMergeImpl(plus: pbandk.Message?): GetStudioListResp = (plus as? GetStudioListResp)?.let {
    it.copy(
        masterList = masterList + plus.masterList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetStudioListResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetStudioListResp {
    var status = 0L
    var masterList: pbandk.ListWithSize.Builder<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Long
            2 -> masterList = (masterList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.live.app.room.v1.GetStudioListResp.StudioMaster> }
        }
    }

    return GetStudioListResp(status, pbandk.ListWithSize.Builder.fixed(masterList), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetStudioListRespPendants")
public fun GetStudioListResp.Pendants?.orDefault(): bilibili.live.app.room.v1.GetStudioListResp.Pendants = this ?: GetStudioListResp.Pendants.defaultInstance

private fun GetStudioListResp.Pendants.protoMergeImpl(plus: pbandk.Message?): GetStudioListResp.Pendants = (plus as? GetStudioListResp.Pendants)?.let {
    it.copy(
        frame = frame?.plus(plus.frame) ?: plus.frame,
        badge = badge?.plus(plus.badge) ?: plus.badge,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetStudioListResp.Pendants.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetStudioListResp.Pendants {
    var frame: bilibili.live.app.room.v1.GetStudioListResp.Pendant? = null
    var badge: bilibili.live.app.room.v1.GetStudioListResp.Pendant? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> frame = _fieldValue as bilibili.live.app.room.v1.GetStudioListResp.Pendant
            2 -> badge = _fieldValue as bilibili.live.app.room.v1.GetStudioListResp.Pendant
        }
    }

    return GetStudioListResp.Pendants(frame, badge, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetStudioListRespPendant")
public fun GetStudioListResp.Pendant?.orDefault(): bilibili.live.app.room.v1.GetStudioListResp.Pendant = this ?: GetStudioListResp.Pendant.defaultInstance

private fun GetStudioListResp.Pendant.protoMergeImpl(plus: pbandk.Message?): GetStudioListResp.Pendant = (plus as? GetStudioListResp.Pendant)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetStudioListResp.Pendant.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetStudioListResp.Pendant {
    var name = ""
    var position = 0L
    var value = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> position = _fieldValue as Long
            3 -> value = _fieldValue as String
            4 -> desc = _fieldValue as String
        }
    }

    return GetStudioListResp.Pendant(name, position, value, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetStudioListRespStudioMaster")
public fun GetStudioListResp.StudioMaster?.orDefault(): bilibili.live.app.room.v1.GetStudioListResp.StudioMaster = this ?: GetStudioListResp.StudioMaster.defaultInstance

private fun GetStudioListResp.StudioMaster.protoMergeImpl(plus: pbandk.Message?): GetStudioListResp.StudioMaster = (plus as? GetStudioListResp.StudioMaster)?.let {
    it.copy(
        pendants = pendants?.plus(plus.pendants) ?: plus.pendants,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetStudioListResp.StudioMaster.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetStudioListResp.StudioMaster {
    var uid = 0L
    var roomId = 0L
    var uname = ""
    var face = ""
    var pendants: bilibili.live.app.room.v1.GetStudioListResp.Pendants? = null
    var tag = ""
    var tagType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> roomId = _fieldValue as Long
            3 -> uname = _fieldValue as String
            4 -> face = _fieldValue as String
            5 -> pendants = _fieldValue as bilibili.live.app.room.v1.GetStudioListResp.Pendants
            6 -> tag = _fieldValue as String
            7 -> tagType = _fieldValue as Long
        }
    }

    return GetStudioListResp.StudioMaster(uid, roomId, uname, face,
        pendants, tag, tagType, unknownFields)
}
