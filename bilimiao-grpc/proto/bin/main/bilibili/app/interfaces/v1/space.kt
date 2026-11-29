@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.interfaces.v1

@pbandk.Export
public sealed class From(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.interfaces.v1.From && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "From.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object ARCHIVE_TAB : From(0, "ArchiveTab")
    public object DYNAMIC_TAB : From(1, "DynamicTab")
    public class UNRECOGNIZED(value: Int) : From(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.interfaces.v1.From> {
        public val values: List<bilibili.app.interfaces.v1.From> by lazy { listOf(ARCHIVE_TAB, DYNAMIC_TAB) }
        override fun fromValue(value: Int): bilibili.app.interfaces.v1.From = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.interfaces.v1.From = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No From with name: $name")
    }
}

@pbandk.Export
public data class Arc(
    val archive: bilibili.app.archive.v1.Arc? = null,
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Arc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Arc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Arc> {
        public val defaultInstance: bilibili.app.interfaces.v1.Arc by lazy { bilibili.app.interfaces.v1.Arc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Arc = bilibili.app.interfaces.v1.Arc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Arc> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Arc",
            messageClass = bilibili.app.interfaces.v1.Arc::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archive",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.v1.Arc.Companion),
                        jsonName = "archive",
                        value = bilibili.app.interfaces.v1.Arc::archive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.Arc::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Dynamic(
    val dynamic: bilibili.app.dynamic.v2.DynamicItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Dynamic = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Dynamic> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Dynamic> {
        public val defaultInstance: bilibili.app.interfaces.v1.Dynamic by lazy { bilibili.app.interfaces.v1.Dynamic() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Dynamic = bilibili.app.interfaces.v1.Dynamic.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Dynamic> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Dynamic",
            messageClass = bilibili.app.interfaces.v1.Dynamic::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.DynamicItem.Companion),
                        jsonName = "dynamic",
                        value = bilibili.app.interfaces.v1.Dynamic::dynamic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchTabReply(
    val focus: Long = 0L,
    val tabs: List<bilibili.app.interfaces.v1.Tab> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchTabReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchTabReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchTabReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchTabReply by lazy { bilibili.app.interfaces.v1.SearchTabReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchTabReply = bilibili.app.interfaces.v1.SearchTabReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchTabReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchTabReply",
            messageClass = bilibili.app.interfaces.v1.SearchTabReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "focus",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "focus",
                        value = bilibili.app.interfaces.v1.SearchTabReply::focus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tabs",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.Tab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Tab.Companion)),
                        jsonName = "tabs",
                        value = bilibili.app.interfaces.v1.SearchTabReply::tabs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchTabReq(
    val keyword: String = "",
    val mid: Long = 0L,
    val from: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchTabReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchTabReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchTabReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchTabReq by lazy { bilibili.app.interfaces.v1.SearchTabReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchTabReq = bilibili.app.interfaces.v1.SearchTabReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchTabReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchTabReq",
            messageClass = bilibili.app.interfaces.v1.SearchTabReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.SearchTabReq::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.SearchTabReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.app.interfaces.v1.SearchTabReq::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchArchiveReply(
    val archives: List<bilibili.app.interfaces.v1.Arc> = emptyList(),
    val total: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchArchiveReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchArchiveReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchArchiveReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchArchiveReply by lazy { bilibili.app.interfaces.v1.SearchArchiveReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchArchiveReply = bilibili.app.interfaces.v1.SearchArchiveReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchArchiveReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchArchiveReply",
            messageClass = bilibili.app.interfaces.v1.SearchArchiveReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "archives",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.Arc>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Arc.Companion)),
                        jsonName = "archives",
                        value = bilibili.app.interfaces.v1.SearchArchiveReply::archives
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.interfaces.v1.SearchArchiveReply::total
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchArchiveReq(
    val keyword: String = "",
    val mid: Long = 0L,
    val pn: Long = 0L,
    val ps: Long = 0L,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchArchiveReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchArchiveReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchArchiveReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchArchiveReq by lazy { bilibili.app.interfaces.v1.SearchArchiveReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchArchiveReq = bilibili.app.interfaces.v1.SearchArchiveReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchArchiveReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchArchiveReq",
            messageClass = bilibili.app.interfaces.v1.SearchArchiveReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.SearchArchiveReq::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.SearchArchiveReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pn",
                        value = bilibili.app.interfaces.v1.SearchArchiveReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ps",
                        value = bilibili.app.interfaces.v1.SearchArchiveReq::ps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.interfaces.v1.SearchArchiveReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchDynamicReply(
    val dynamics: List<bilibili.app.interfaces.v1.Dynamic> = emptyList(),
    val total: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchDynamicReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchDynamicReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchDynamicReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchDynamicReply by lazy { bilibili.app.interfaces.v1.SearchDynamicReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchDynamicReply = bilibili.app.interfaces.v1.SearchDynamicReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchDynamicReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchDynamicReply",
            messageClass = bilibili.app.interfaces.v1.SearchDynamicReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamics",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.Dynamic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Dynamic.Companion)),
                        jsonName = "dynamics",
                        value = bilibili.app.interfaces.v1.SearchDynamicReply::dynamics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.interfaces.v1.SearchDynamicReply::total
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchDynamicReq(
    val keyword: String = "",
    val mid: Long = 0L,
    val pn: Long = 0L,
    val ps: Long = 0L,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchDynamicReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchDynamicReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchDynamicReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchDynamicReq by lazy { bilibili.app.interfaces.v1.SearchDynamicReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchDynamicReq = bilibili.app.interfaces.v1.SearchDynamicReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchDynamicReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchDynamicReq",
            messageClass = bilibili.app.interfaces.v1.SearchDynamicReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.SearchDynamicReq::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.SearchDynamicReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pn",
                        value = bilibili.app.interfaces.v1.SearchDynamicReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ps",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ps",
                        value = bilibili.app.interfaces.v1.SearchDynamicReq::ps
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.interfaces.v1.SearchDynamicReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Tab(
    val title: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Tab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Tab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Tab> {
        public val defaultInstance: bilibili.app.interfaces.v1.Tab by lazy { bilibili.app.interfaces.v1.Tab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Tab = bilibili.app.interfaces.v1.Tab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Tab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Tab",
            messageClass = bilibili.app.interfaces.v1.Tab::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.Tab::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.Tab::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArc")
public fun Arc?.orDefault(): bilibili.app.interfaces.v1.Arc = this ?: Arc.defaultInstance

private fun Arc.protoMergeImpl(plus: pbandk.Message?): Arc = (plus as? Arc)?.let {
    it.copy(
        archive = archive?.plus(plus.archive) ?: plus.archive,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Arc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Arc {
    var archive: bilibili.app.archive.v1.Arc? = null
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> archive = _fieldValue as bilibili.app.archive.v1.Arc
            2 -> uri = _fieldValue as String
        }
    }

    return Arc(archive, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamic")
public fun Dynamic?.orDefault(): bilibili.app.interfaces.v1.Dynamic = this ?: Dynamic.defaultInstance

private fun Dynamic.protoMergeImpl(plus: pbandk.Message?): Dynamic = (plus as? Dynamic)?.let {
    it.copy(
        dynamic = dynamic?.plus(plus.dynamic) ?: plus.dynamic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Dynamic.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Dynamic {
    var dynamic: bilibili.app.dynamic.v2.DynamicItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamic = _fieldValue as bilibili.app.dynamic.v2.DynamicItem
        }
    }

    return Dynamic(dynamic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchTabReply")
public fun SearchTabReply?.orDefault(): bilibili.app.interfaces.v1.SearchTabReply = this ?: SearchTabReply.defaultInstance

private fun SearchTabReply.protoMergeImpl(plus: pbandk.Message?): SearchTabReply = (plus as? SearchTabReply)?.let {
    it.copy(
        tabs = tabs + plus.tabs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchTabReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchTabReply {
    var focus = 0L
    var tabs: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.Tab>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> focus = _fieldValue as Long
            2 -> tabs = (tabs ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.Tab> }
        }
    }

    return SearchTabReply(focus, pbandk.ListWithSize.Builder.fixed(tabs), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchTabReq")
public fun SearchTabReq?.orDefault(): bilibili.app.interfaces.v1.SearchTabReq = this ?: SearchTabReq.defaultInstance

private fun SearchTabReq.protoMergeImpl(plus: pbandk.Message?): SearchTabReq = (plus as? SearchTabReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchTabReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchTabReq {
    var keyword = ""
    var mid = 0L
    var from = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> mid = _fieldValue as Long
            3 -> from = _fieldValue as Int
        }
    }

    return SearchTabReq(keyword, mid, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchArchiveReply")
public fun SearchArchiveReply?.orDefault(): bilibili.app.interfaces.v1.SearchArchiveReply = this ?: SearchArchiveReply.defaultInstance

private fun SearchArchiveReply.protoMergeImpl(plus: pbandk.Message?): SearchArchiveReply = (plus as? SearchArchiveReply)?.let {
    it.copy(
        archives = archives + plus.archives,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchArchiveReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchArchiveReply {
    var archives: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.Arc>? = null
    var total = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> archives = (archives ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.Arc> }
            2 -> total = _fieldValue as Long
        }
    }

    return SearchArchiveReply(pbandk.ListWithSize.Builder.fixed(archives), total, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchArchiveReq")
public fun SearchArchiveReq?.orDefault(): bilibili.app.interfaces.v1.SearchArchiveReq = this ?: SearchArchiveReq.defaultInstance

private fun SearchArchiveReq.protoMergeImpl(plus: pbandk.Message?): SearchArchiveReq = (plus as? SearchArchiveReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchArchiveReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchArchiveReq {
    var keyword = ""
    var mid = 0L
    var pn = 0L
    var ps = 0L
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> mid = _fieldValue as Long
            3 -> pn = _fieldValue as Long
            4 -> ps = _fieldValue as Long
            5 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return SearchArchiveReq(keyword, mid, pn, ps,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchDynamicReply")
public fun SearchDynamicReply?.orDefault(): bilibili.app.interfaces.v1.SearchDynamicReply = this ?: SearchDynamicReply.defaultInstance

private fun SearchDynamicReply.protoMergeImpl(plus: pbandk.Message?): SearchDynamicReply = (plus as? SearchDynamicReply)?.let {
    it.copy(
        dynamics = dynamics + plus.dynamics,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchDynamicReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchDynamicReply {
    var dynamics: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.Dynamic>? = null
    var total = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynamics = (dynamics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.Dynamic> }
            2 -> total = _fieldValue as Long
        }
    }

    return SearchDynamicReply(pbandk.ListWithSize.Builder.fixed(dynamics), total, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchDynamicReq")
public fun SearchDynamicReq?.orDefault(): bilibili.app.interfaces.v1.SearchDynamicReq = this ?: SearchDynamicReq.defaultInstance

private fun SearchDynamicReq.protoMergeImpl(plus: pbandk.Message?): SearchDynamicReq = (plus as? SearchDynamicReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchDynamicReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchDynamicReq {
    var keyword = ""
    var mid = 0L
    var pn = 0L
    var ps = 0L
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> mid = _fieldValue as Long
            3 -> pn = _fieldValue as Long
            4 -> ps = _fieldValue as Long
            5 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return SearchDynamicReq(keyword, mid, pn, ps,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTab")
public fun Tab?.orDefault(): bilibili.app.interfaces.v1.Tab = this ?: Tab.defaultInstance

private fun Tab.protoMergeImpl(plus: pbandk.Message?): Tab = (plus as? Tab)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Tab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Tab {
    var title = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> uri = _fieldValue as String
        }
    }

    return Tab(title, uri, unknownFields)
}
