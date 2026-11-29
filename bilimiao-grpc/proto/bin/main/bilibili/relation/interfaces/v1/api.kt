@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.relation.interfaces.v1

@pbandk.Export
public data class AtSearchReq(
    val mid: Long = 0L,
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.relation.interfaces.v1.AtSearchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtSearchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.relation.interfaces.v1.AtSearchReq> {
        public val defaultInstance: bilibili.relation.interfaces.v1.AtSearchReq by lazy { bilibili.relation.interfaces.v1.AtSearchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.relation.interfaces.v1.AtSearchReq = bilibili.relation.interfaces.v1.AtSearchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtSearchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.relation.interface.v1.AtSearchReq",
            messageClass = bilibili.relation.interfaces.v1.AtSearchReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.relation.interfaces.v1.AtSearchReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.relation.interfaces.v1.AtSearchReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtSearchReply(
    val items: List<bilibili.relation.interfaces.v1.AtGroup> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.relation.interfaces.v1.AtSearchReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtSearchReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.relation.interfaces.v1.AtSearchReply> {
        public val defaultInstance: bilibili.relation.interfaces.v1.AtSearchReply by lazy { bilibili.relation.interfaces.v1.AtSearchReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.relation.interfaces.v1.AtSearchReply = bilibili.relation.interfaces.v1.AtSearchReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtSearchReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.relation.interface.v1.AtSearchReply",
            messageClass = bilibili.relation.interfaces.v1.AtSearchReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.relation.interfaces.v1.AtGroup>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.relation.interfaces.v1.AtGroup.Companion)),
                        jsonName = "items",
                        value = bilibili.relation.interfaces.v1.AtSearchReply::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtGroup(
    val groupType: Int = 0,
    val groupName: String = "",
    val items: List<bilibili.relation.interfaces.v1.AtItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.relation.interfaces.v1.AtGroup = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtGroup> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.relation.interfaces.v1.AtGroup> {
        public val defaultInstance: bilibili.relation.interfaces.v1.AtGroup by lazy { bilibili.relation.interfaces.v1.AtGroup() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.relation.interfaces.v1.AtGroup = bilibili.relation.interfaces.v1.AtGroup.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtGroup> = pbandk.MessageDescriptor(
            fullName = "bilibili.relation.interface.v1.AtGroup",
            messageClass = bilibili.relation.interfaces.v1.AtGroup::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "groupType",
                        value = bilibili.relation.interfaces.v1.AtGroup::groupType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupName",
                        value = bilibili.relation.interfaces.v1.AtGroup::groupName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.relation.interfaces.v1.AtItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.relation.interfaces.v1.AtItem.Companion)),
                        jsonName = "items",
                        value = bilibili.relation.interfaces.v1.AtGroup::items
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AtItem(
    val mid: Long = 0L,
    val name: String = "",
    val face: String = "",
    val fans: Int = 0,
    val officialVerifyType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.relation.interfaces.v1.AtItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.relation.interfaces.v1.AtItem> {
        public val defaultInstance: bilibili.relation.interfaces.v1.AtItem by lazy { bilibili.relation.interfaces.v1.AtItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.relation.interfaces.v1.AtItem = bilibili.relation.interfaces.v1.AtItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.relation.interfaces.v1.AtItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.relation.interface.v1.AtItem",
            messageClass = bilibili.relation.interfaces.v1.AtItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.relation.interfaces.v1.AtItem::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.relation.interfaces.v1.AtItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "face",
                        value = bilibili.relation.interfaces.v1.AtItem::face
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fans",
                        value = bilibili.relation.interfaces.v1.AtItem::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_verify_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialVerifyType",
                        value = bilibili.relation.interfaces.v1.AtItem::officialVerifyType
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtSearchReq")
public fun AtSearchReq?.orDefault(): bilibili.relation.interfaces.v1.AtSearchReq = this ?: AtSearchReq.defaultInstance

private fun AtSearchReq.protoMergeImpl(plus: pbandk.Message?): AtSearchReq = (plus as? AtSearchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtSearchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtSearchReq {
    var mid = 0L
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> keyword = _fieldValue as String
        }
    }

    return AtSearchReq(mid, keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtSearchReply")
public fun AtSearchReply?.orDefault(): bilibili.relation.interfaces.v1.AtSearchReply = this ?: AtSearchReply.defaultInstance

private fun AtSearchReply.protoMergeImpl(plus: pbandk.Message?): AtSearchReply = (plus as? AtSearchReply)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtSearchReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtSearchReply {
    var items: pbandk.ListWithSize.Builder<bilibili.relation.interfaces.v1.AtGroup>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.relation.interfaces.v1.AtGroup> }
        }
    }

    return AtSearchReply(pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtGroup")
public fun AtGroup?.orDefault(): bilibili.relation.interfaces.v1.AtGroup = this ?: AtGroup.defaultInstance

private fun AtGroup.protoMergeImpl(plus: pbandk.Message?): AtGroup = (plus as? AtGroup)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtGroup.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtGroup {
    var groupType = 0
    var groupName = ""
    var items: pbandk.ListWithSize.Builder<bilibili.relation.interfaces.v1.AtItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groupType = _fieldValue as Int
            2 -> groupName = _fieldValue as String
            3 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.relation.interfaces.v1.AtItem> }
        }
    }

    return AtGroup(groupType, groupName, pbandk.ListWithSize.Builder.fixed(items), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAtItem")
public fun AtItem?.orDefault(): bilibili.relation.interfaces.v1.AtItem = this ?: AtItem.defaultInstance

private fun AtItem.protoMergeImpl(plus: pbandk.Message?): AtItem = (plus as? AtItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AtItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AtItem {
    var mid = 0L
    var name = ""
    var face = ""
    var fans = 0
    var officialVerifyType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> face = _fieldValue as String
            4 -> fans = _fieldValue as Int
            5 -> officialVerifyType = _fieldValue as Int
        }
    }

    return AtItem(mid, name, face, fans,
        officialVerifyType, unknownFields)
}
