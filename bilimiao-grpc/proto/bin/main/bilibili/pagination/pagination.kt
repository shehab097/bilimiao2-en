@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.pagination

@pbandk.Export
public data class FeedPagination(
    val pageSize: Int = 0,
    val offset: String = "",
    val isRefresh: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pagination.FeedPagination = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.FeedPagination> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pagination.FeedPagination> {
        public val defaultInstance: bilibili.pagination.FeedPagination by lazy { bilibili.pagination.FeedPagination() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pagination.FeedPagination = bilibili.pagination.FeedPagination.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.FeedPagination> = pbandk.MessageDescriptor(
            fullName = "bilibili.pagination.FeedPagination",
            messageClass = bilibili.pagination.FeedPagination::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.pagination.FeedPagination::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.pagination.FeedPagination::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_refresh",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isRefresh",
                        value = bilibili.pagination.FeedPagination::isRefresh
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FeedPaginationReply(
    val nextOffset: String = "",
    val prevOffset: String = "",
    val lastReadOffset: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pagination.FeedPaginationReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.FeedPaginationReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pagination.FeedPaginationReply> {
        public val defaultInstance: bilibili.pagination.FeedPaginationReply by lazy { bilibili.pagination.FeedPaginationReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pagination.FeedPaginationReply = bilibili.pagination.FeedPaginationReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.FeedPaginationReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.pagination.FeedPaginationReply",
            messageClass = bilibili.pagination.FeedPaginationReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next_offset",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nextOffset",
                        value = bilibili.pagination.FeedPaginationReply::nextOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prev_offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "prevOffset",
                        value = bilibili.pagination.FeedPaginationReply::prevOffset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_read_offset",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lastReadOffset",
                        value = bilibili.pagination.FeedPaginationReply::lastReadOffset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Pagination(
    val pageSize: Int = 0,
    val next: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pagination.Pagination = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.Pagination> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pagination.Pagination> {
        public val defaultInstance: bilibili.pagination.Pagination by lazy { bilibili.pagination.Pagination() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pagination.Pagination = bilibili.pagination.Pagination.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.Pagination> = pbandk.MessageDescriptor(
            fullName = "bilibili.pagination.Pagination",
            messageClass = bilibili.pagination.Pagination::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.pagination.Pagination::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "next",
                        value = bilibili.pagination.Pagination::next
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PaginationReply(
    val next: String = "",
    val prev: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.pagination.PaginationReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.PaginationReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.pagination.PaginationReply> {
        public val defaultInstance: bilibili.pagination.PaginationReply by lazy { bilibili.pagination.PaginationReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.pagination.PaginationReply = bilibili.pagination.PaginationReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.pagination.PaginationReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.pagination.PaginationReply",
            messageClass = bilibili.pagination.PaginationReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "next",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "next",
                        value = bilibili.pagination.PaginationReply::next
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "prev",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "prev",
                        value = bilibili.pagination.PaginationReply::prev
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForFeedPagination")
public fun FeedPagination?.orDefault(): bilibili.pagination.FeedPagination = this ?: FeedPagination.defaultInstance

private fun FeedPagination.protoMergeImpl(plus: pbandk.Message?): FeedPagination = (plus as? FeedPagination)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FeedPagination.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FeedPagination {
    var pageSize = 0
    var offset = ""
    var isRefresh = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pageSize = _fieldValue as Int
            2 -> offset = _fieldValue as String
            3 -> isRefresh = _fieldValue as Boolean
        }
    }

    return FeedPagination(pageSize, offset, isRefresh, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFeedPaginationReply")
public fun FeedPaginationReply?.orDefault(): bilibili.pagination.FeedPaginationReply = this ?: FeedPaginationReply.defaultInstance

private fun FeedPaginationReply.protoMergeImpl(plus: pbandk.Message?): FeedPaginationReply = (plus as? FeedPaginationReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FeedPaginationReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FeedPaginationReply {
    var nextOffset = ""
    var prevOffset = ""
    var lastReadOffset = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nextOffset = _fieldValue as String
            2 -> prevOffset = _fieldValue as String
            3 -> lastReadOffset = _fieldValue as String
        }
    }

    return FeedPaginationReply(nextOffset, prevOffset, lastReadOffset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPagination")
public fun Pagination?.orDefault(): bilibili.pagination.Pagination = this ?: Pagination.defaultInstance

private fun Pagination.protoMergeImpl(plus: pbandk.Message?): Pagination = (plus as? Pagination)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Pagination.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Pagination {
    var pageSize = 0
    var next = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pageSize = _fieldValue as Int
            2 -> next = _fieldValue as String
        }
    }

    return Pagination(pageSize, next, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPaginationReply")
public fun PaginationReply?.orDefault(): bilibili.pagination.PaginationReply = this ?: PaginationReply.defaultInstance

private fun PaginationReply.protoMergeImpl(plus: pbandk.Message?): PaginationReply = (plus as? PaginationReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PaginationReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PaginationReply {
    var next = ""
    var prev = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> next = _fieldValue as String
            2 -> prev = _fieldValue as String
        }
    }

    return PaginationReply(next, prev, unknownFields)
}
