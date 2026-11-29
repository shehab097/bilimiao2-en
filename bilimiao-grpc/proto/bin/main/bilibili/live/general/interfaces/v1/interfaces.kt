@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.live.general.interfaces.v1

@pbandk.Export
public data class GetOnlineRankReq(
    val ruid: Long = 0L,
    val roomId: Long = 0L,
    val page: Long = 0L,
    val pageSize: Long = 0L,
    val platform: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.live.general.interfaces.v1.GetOnlineRankReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.live.general.interfaces.v1.GetOnlineRankReq> {
        public val defaultInstance: bilibili.live.general.interfaces.v1.GetOnlineRankReq by lazy { bilibili.live.general.interfaces.v1.GetOnlineRankReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.general.interfaces.v1.GetOnlineRankReq = bilibili.live.general.interfaces.v1.GetOnlineRankReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.live.general.interfaces.v1.GetOnlineRankReq",
            messageClass = bilibili.live.general.interfaces.v1.GetOnlineRankReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ruid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ruid",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankReq::ruid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankReq::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "page",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pageSize",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankReq::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "platform",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankReq::platform
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetOnlineRankResp(
    val item: bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem? = null,
    val onlineNum: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.live.general.interfaces.v1.GetOnlineRankResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.live.general.interfaces.v1.GetOnlineRankResp> {
        public val defaultInstance: bilibili.live.general.interfaces.v1.GetOnlineRankResp by lazy { bilibili.live.general.interfaces.v1.GetOnlineRankResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.general.interfaces.v1.GetOnlineRankResp = bilibili.live.general.interfaces.v1.GetOnlineRankResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.live.general.interfaces.v1.GetOnlineRankResp",
            messageClass = bilibili.live.general.interfaces.v1.GetOnlineRankResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem.Companion),
                        jsonName = "item",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankResp::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "online_num",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlineNum",
                        value = bilibili.live.general.interfaces.v1.GetOnlineRankResp::onlineNum
                    )
                )
            }
        )
    }

    public data class OnlineRankItem(
        val uid: Long = 0L,
        val uname: String = "",
        val face: String = "",
        val continueWatch: Long = 0L,
        val medalInfo: bilibili.live.general.interfaces.v1.MedalInfo? = null,
        val guardLevel: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem> {
            public val defaultInstance: bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem by lazy { bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem> = pbandk.MessageDescriptor(
                fullName = "bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem",
                messageClass = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::class,
                messageCompanion = this,
                fields = buildList(6) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "uid",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "uid",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::uid
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "uname",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "uname",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::uname
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "face",
                            number = 3,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "face",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::face
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "continue_watch",
                            number = 4,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "continueWatch",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::continueWatch
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "medal_info",
                            number = 5,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.live.general.interfaces.v1.MedalInfo.Companion),
                            jsonName = "medalInfo",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::medalInfo
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "guard_level",
                            number = 6,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "guardLevel",
                            value = bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem::guardLevel
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class MedalInfo(
    val guardLevel: Long = 0L,
    val medalColorStart: Long = 0L,
    val medalColorEnd: Long = 0L,
    val medalColorBorder: Long = 0L,
    val medalName: String = "",
    val level: Long = 0L,
    val targetId: Long = 0L,
    val isLight: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.live.general.interfaces.v1.MedalInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.MedalInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.live.general.interfaces.v1.MedalInfo> {
        public val defaultInstance: bilibili.live.general.interfaces.v1.MedalInfo by lazy { bilibili.live.general.interfaces.v1.MedalInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.live.general.interfaces.v1.MedalInfo = bilibili.live.general.interfaces.v1.MedalInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.live.general.interfaces.v1.MedalInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.live.general.interfaces.v1.MedalInfo",
            messageClass = bilibili.live.general.interfaces.v1.MedalInfo::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "guard_level",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "guardLevel",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::guardLevel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_start",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorStart",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::medalColorStart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_end",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorEnd",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::medalColorEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_color_border",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medalColorBorder",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::medalColorBorder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medal_name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "medalName",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::medalName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "level",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "level",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::level
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "targetId",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::targetId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_light",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "isLight",
                        value = bilibili.live.general.interfaces.v1.MedalInfo::isLight
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetOnlineRankReq")
public fun GetOnlineRankReq?.orDefault(): bilibili.live.general.interfaces.v1.GetOnlineRankReq = this ?: GetOnlineRankReq.defaultInstance

private fun GetOnlineRankReq.protoMergeImpl(plus: pbandk.Message?): GetOnlineRankReq = (plus as? GetOnlineRankReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetOnlineRankReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetOnlineRankReq {
    var ruid = 0L
    var roomId = 0L
    var page = 0L
    var pageSize = 0L
    var platform = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ruid = _fieldValue as Long
            2 -> roomId = _fieldValue as Long
            3 -> page = _fieldValue as Long
            4 -> pageSize = _fieldValue as Long
            5 -> platform = _fieldValue as String
        }
    }

    return GetOnlineRankReq(ruid, roomId, page, pageSize,
        platform, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetOnlineRankResp")
public fun GetOnlineRankResp?.orDefault(): bilibili.live.general.interfaces.v1.GetOnlineRankResp = this ?: GetOnlineRankResp.defaultInstance

private fun GetOnlineRankResp.protoMergeImpl(plus: pbandk.Message?): GetOnlineRankResp = (plus as? GetOnlineRankResp)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetOnlineRankResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetOnlineRankResp {
    var item: bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem? = null
    var onlineNum = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem
            2 -> onlineNum = _fieldValue as Long
        }
    }

    return GetOnlineRankResp(item, onlineNum, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetOnlineRankRespOnlineRankItem")
public fun GetOnlineRankResp.OnlineRankItem?.orDefault(): bilibili.live.general.interfaces.v1.GetOnlineRankResp.OnlineRankItem = this ?: GetOnlineRankResp.OnlineRankItem.defaultInstance

private fun GetOnlineRankResp.OnlineRankItem.protoMergeImpl(plus: pbandk.Message?): GetOnlineRankResp.OnlineRankItem = (plus as? GetOnlineRankResp.OnlineRankItem)?.let {
    it.copy(
        medalInfo = medalInfo?.plus(plus.medalInfo) ?: plus.medalInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetOnlineRankResp.OnlineRankItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetOnlineRankResp.OnlineRankItem {
    var uid = 0L
    var uname = ""
    var face = ""
    var continueWatch = 0L
    var medalInfo: bilibili.live.general.interfaces.v1.MedalInfo? = null
    var guardLevel = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> uname = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> continueWatch = _fieldValue as Long
            5 -> medalInfo = _fieldValue as bilibili.live.general.interfaces.v1.MedalInfo
            6 -> guardLevel = _fieldValue as Long
        }
    }

    return GetOnlineRankResp.OnlineRankItem(uid, uname, face, continueWatch,
        medalInfo, guardLevel, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedalInfo")
public fun MedalInfo?.orDefault(): bilibili.live.general.interfaces.v1.MedalInfo = this ?: MedalInfo.defaultInstance

private fun MedalInfo.protoMergeImpl(plus: pbandk.Message?): MedalInfo = (plus as? MedalInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MedalInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MedalInfo {
    var guardLevel = 0L
    var medalColorStart = 0L
    var medalColorEnd = 0L
    var medalColorBorder = 0L
    var medalName = ""
    var level = 0L
    var targetId = 0L
    var isLight = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> guardLevel = _fieldValue as Long
            2 -> medalColorStart = _fieldValue as Long
            3 -> medalColorEnd = _fieldValue as Long
            4 -> medalColorBorder = _fieldValue as Long
            5 -> medalName = _fieldValue as String
            6 -> level = _fieldValue as Long
            7 -> targetId = _fieldValue as Long
            8 -> isLight = _fieldValue as Long
        }
    }

    return MedalInfo(guardLevel, medalColorStart, medalColorEnd, medalColorBorder,
        medalName, level, targetId, isLight, unknownFields)
}
