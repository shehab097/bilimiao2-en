@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.dynamic.v2

@pbandk.Export
public data class CampusWaterFlowItem(
    val itemType: Int = 0,
    val whRatio: bilibili.app.dynamic.common.ItemWHRatio? = null,
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ItemDefault(itemDefault: bilibili.app.dynamic.v2.WFItemDefault) : Item<bilibili.app.dynamic.v2.WFItemDefault>(itemDefault)
    }

    val itemDefault: bilibili.app.dynamic.v2.WFItemDefault?
        get() = (item as? Item.ItemDefault)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.CampusWaterFlowItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.CampusWaterFlowItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.CampusWaterFlowItem> {
        public val defaultInstance: bilibili.app.dynamic.v2.CampusWaterFlowItem by lazy { bilibili.app.dynamic.v2.CampusWaterFlowItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.CampusWaterFlowItem = bilibili.app.dynamic.v2.CampusWaterFlowItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.CampusWaterFlowItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.CampusWaterFlowItem",
            messageClass = bilibili.app.dynamic.v2.CampusWaterFlowItem::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "itemType",
                        value = bilibili.app.dynamic.v2.CampusWaterFlowItem::itemType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "wh_ratio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.common.ItemWHRatio.Companion),
                        jsonName = "whRatio",
                        value = bilibili.app.dynamic.v2.CampusWaterFlowItem::whRatio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_default",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.WFItemDefault.Companion),
                        oneofMember = true,
                        jsonName = "itemDefault",
                        value = bilibili.app.dynamic.v2.CampusWaterFlowItem::itemDefault
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WaterFlowRcmdReq(
    val campusId: Long = 0L,
    val page: Int = 0,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val from: bilibili.app.dynamic.v2.CampusRcmdReqFrom = bilibili.app.dynamic.v2.CampusRcmdReqFrom.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.WaterFlowRcmdReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WaterFlowRcmdReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.WaterFlowRcmdReq> {
        public val defaultInstance: bilibili.app.dynamic.v2.WaterFlowRcmdReq by lazy { bilibili.app.dynamic.v2.WaterFlowRcmdReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.WaterFlowRcmdReq = bilibili.app.dynamic.v2.WaterFlowRcmdReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WaterFlowRcmdReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.WaterFlowRcmdReq",
            messageClass = bilibili.app.dynamic.v2.WaterFlowRcmdReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "campus_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "campusId",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdReq::campusId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.dynamic.v2.CampusRcmdReqFrom.Companion),
                        jsonName = "from",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdReq::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WaterFlowRcmdResp(
    val items: List<bilibili.app.dynamic.v2.CampusWaterFlowItem> = emptyList(),
    val offset: bilibili.pagination.FeedPaginationReply? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.WaterFlowRcmdResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WaterFlowRcmdResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.WaterFlowRcmdResp> {
        public val defaultInstance: bilibili.app.dynamic.v2.WaterFlowRcmdResp by lazy { bilibili.app.dynamic.v2.WaterFlowRcmdResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.WaterFlowRcmdResp = bilibili.app.dynamic.v2.WaterFlowRcmdResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WaterFlowRcmdResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.WaterFlowRcmdResp",
            messageClass = bilibili.app.dynamic.v2.WaterFlowRcmdResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.dynamic.v2.CampusWaterFlowItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.CampusWaterFlowItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdResp::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.pagination.FeedPaginationReply.Companion),
                        jsonName = "offset",
                        value = bilibili.app.dynamic.v2.WaterFlowRcmdResp::offset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WFItemDefault(
    val title: String = "",
    val cover: String = "",
    val bottomLeft1: bilibili.app.dynamic.v2.CoverIconWithText? = null,
    val bottomLeft2: bilibili.app.dynamic.v2.CoverIconWithText? = null,
    val bottomRight1: bilibili.app.dynamic.v2.CoverIconWithText? = null,
    val uri: String = "",
    val rcmdReason: bilibili.app.dynamic.v2.RcmdReason? = null,
    val annotations: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.WFItemDefault = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WFItemDefault> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.WFItemDefault> {
        public val defaultInstance: bilibili.app.dynamic.v2.WFItemDefault by lazy { bilibili.app.dynamic.v2.WFItemDefault() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.WFItemDefault = bilibili.app.dynamic.v2.WFItemDefault.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WFItemDefault> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.v2.WFItemDefault",
            messageClass = bilibili.app.dynamic.v2.WFItemDefault::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.dynamic.v2.WFItemDefault::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.dynamic.v2.WFItemDefault::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_left_1",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.CoverIconWithText.Companion),
                        jsonName = "bottomLeft1",
                        value = bilibili.app.dynamic.v2.WFItemDefault::bottomLeft1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_left_2",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.CoverIconWithText.Companion),
                        jsonName = "bottomLeft2",
                        value = bilibili.app.dynamic.v2.WFItemDefault::bottomLeft2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_right_1",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.CoverIconWithText.Companion),
                        jsonName = "bottomRight1",
                        value = bilibili.app.dynamic.v2.WFItemDefault::bottomRight1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.dynamic.v2.WFItemDefault::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_reason",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.RcmdReason.Companion),
                        jsonName = "rcmdReason",
                        value = bilibili.app.dynamic.v2.WFItemDefault::rcmdReason
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "annotations",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "annotations",
                        value = bilibili.app.dynamic.v2.WFItemDefault::annotations
                    )
                )
            }
        )
    }

    public data class AnnotationsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry> {
            public val defaultInstance: bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry by lazy { bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry = bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry",
                messageClass = bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForCampusWaterFlowItem")
public fun CampusWaterFlowItem?.orDefault(): bilibili.app.dynamic.v2.CampusWaterFlowItem = this ?: CampusWaterFlowItem.defaultInstance

private fun CampusWaterFlowItem.protoMergeImpl(plus: pbandk.Message?): CampusWaterFlowItem = (plus as? CampusWaterFlowItem)?.let {
    it.copy(
        whRatio = whRatio?.plus(plus.whRatio) ?: plus.whRatio,
        item = when {
            item is CampusWaterFlowItem.Item.ItemDefault && plus.item is CampusWaterFlowItem.Item.ItemDefault ->
                CampusWaterFlowItem.Item.ItemDefault(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CampusWaterFlowItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CampusWaterFlowItem {
    var itemType = 0
    var whRatio: bilibili.app.dynamic.common.ItemWHRatio? = null
    var item: CampusWaterFlowItem.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemType = _fieldValue as Int
            2 -> whRatio = _fieldValue as bilibili.app.dynamic.common.ItemWHRatio
            3 -> item = CampusWaterFlowItem.Item.ItemDefault(_fieldValue as bilibili.app.dynamic.v2.WFItemDefault)
        }
    }

    return CampusWaterFlowItem(itemType, whRatio, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWaterFlowRcmdReq")
public fun WaterFlowRcmdReq?.orDefault(): bilibili.app.dynamic.v2.WaterFlowRcmdReq = this ?: WaterFlowRcmdReq.defaultInstance

private fun WaterFlowRcmdReq.protoMergeImpl(plus: pbandk.Message?): WaterFlowRcmdReq = (plus as? WaterFlowRcmdReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WaterFlowRcmdReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WaterFlowRcmdReq {
    var campusId = 0L
    var page = 0
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var from: bilibili.app.dynamic.v2.CampusRcmdReqFrom = bilibili.app.dynamic.v2.CampusRcmdReqFrom.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> campusId = _fieldValue as Long
            2 -> page = _fieldValue as Int
            3 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            4 -> from = _fieldValue as bilibili.app.dynamic.v2.CampusRcmdReqFrom
        }
    }

    return WaterFlowRcmdReq(campusId, page, playerArgs, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWaterFlowRcmdResp")
public fun WaterFlowRcmdResp?.orDefault(): bilibili.app.dynamic.v2.WaterFlowRcmdResp = this ?: WaterFlowRcmdResp.defaultInstance

private fun WaterFlowRcmdResp.protoMergeImpl(plus: pbandk.Message?): WaterFlowRcmdResp = (plus as? WaterFlowRcmdResp)?.let {
    it.copy(
        items = items + plus.items,
        offset = offset?.plus(plus.offset) ?: plus.offset,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WaterFlowRcmdResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WaterFlowRcmdResp {
    var items: pbandk.ListWithSize.Builder<bilibili.app.dynamic.v2.CampusWaterFlowItem>? = null
    var offset: bilibili.pagination.FeedPaginationReply? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.dynamic.v2.CampusWaterFlowItem> }
            2 -> offset = _fieldValue as bilibili.pagination.FeedPaginationReply
        }
    }

    return WaterFlowRcmdResp(pbandk.ListWithSize.Builder.fixed(items), offset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWFItemDefault")
public fun WFItemDefault?.orDefault(): bilibili.app.dynamic.v2.WFItemDefault = this ?: WFItemDefault.defaultInstance

private fun WFItemDefault.protoMergeImpl(plus: pbandk.Message?): WFItemDefault = (plus as? WFItemDefault)?.let {
    it.copy(
        bottomLeft1 = bottomLeft1?.plus(plus.bottomLeft1) ?: plus.bottomLeft1,
        bottomLeft2 = bottomLeft2?.plus(plus.bottomLeft2) ?: plus.bottomLeft2,
        bottomRight1 = bottomRight1?.plus(plus.bottomRight1) ?: plus.bottomRight1,
        rcmdReason = rcmdReason?.plus(plus.rcmdReason) ?: plus.rcmdReason,
        annotations = annotations + plus.annotations,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WFItemDefault.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WFItemDefault {
    var title = ""
    var cover = ""
    var bottomLeft1: bilibili.app.dynamic.v2.CoverIconWithText? = null
    var bottomLeft2: bilibili.app.dynamic.v2.CoverIconWithText? = null
    var bottomRight1: bilibili.app.dynamic.v2.CoverIconWithText? = null
    var uri = ""
    var rcmdReason: bilibili.app.dynamic.v2.RcmdReason? = null
    var annotations: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> cover = _fieldValue as String
            3 -> bottomLeft1 = _fieldValue as bilibili.app.dynamic.v2.CoverIconWithText
            4 -> bottomLeft2 = _fieldValue as bilibili.app.dynamic.v2.CoverIconWithText
            5 -> bottomRight1 = _fieldValue as bilibili.app.dynamic.v2.CoverIconWithText
            6 -> uri = _fieldValue as String
            7 -> rcmdReason = _fieldValue as bilibili.app.dynamic.v2.RcmdReason
            8 -> annotations = (annotations ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return WFItemDefault(title, cover, bottomLeft1, bottomLeft2,
        bottomRight1, uri, rcmdReason, pbandk.MessageMap.Builder.fixed(annotations), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWFItemDefaultAnnotationsEntry")
public fun WFItemDefault.AnnotationsEntry?.orDefault(): bilibili.app.dynamic.v2.WFItemDefault.AnnotationsEntry = this ?: WFItemDefault.AnnotationsEntry.defaultInstance

private fun WFItemDefault.AnnotationsEntry.protoMergeImpl(plus: pbandk.Message?): WFItemDefault.AnnotationsEntry = (plus as? WFItemDefault.AnnotationsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WFItemDefault.AnnotationsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WFItemDefault.AnnotationsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return WFItemDefault.AnnotationsEntry(key, value, unknownFields)
}
